package cn.edu.whut.sept.zuul;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 读写文本存档。
 *
 * 存档记录玩家位置、负重上限、背包物品与各房间物品。文件为
 * 键值对格式，每行一个键值对。本类只做文本与 {@link GameState} 之间的
 * 编解码，状态的落地统一由 {@link GameState#applyTo(GameContext)} 完成。
 *
 * 读取时先解析全部行，全部合法才应用，任何一行不合法则整体失败且状态不变。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class SaveLoad
{
    /** 存档文件名，位于程序运行目录。 */
    public static final String SAVE_FILE = "zuul-save.txt";

    /**
     * 创建存档读写器。
     */
    public SaveLoad()
    {
    }

    /**
     * 把当前游戏状态写入存档文件。
     *
     * @param game 游戏上下文。
     * @param path 存档文件路径。
     * @return 写入成功时返回 true；发生输入输出错误时返回 false。
     */
    public boolean save(GameContext game, Path path)
    {
        GameState state = GameState.from(game);
        StringBuilder text = new StringBuilder();
        text.append("currentRoom ").append(state.getCurrentRoomId()).append('\n');
        text.append("maxWeight ").append(state.getMaxWeight()).append('\n');

        if (!state.getBagNames().isEmpty()) {
            text.append("bag");
            for (String name : state.getBagNames()) {
                text.append(' ').append(name);
            }
            text.append('\n');
        }

        for (Map.Entry<String, List<String>> entry : state.getRoomItemNames().entrySet()) {
            text.append("roomItems ").append(entry.getKey());
            for (String name : entry.getValue()) {
                text.append(' ').append(name);
            }
            text.append('\n');
        }

        try {
            Files.writeString(path, text.toString(), StandardCharsets.UTF_8);
            return true;
        }
        catch (IOException e) {
            return false;
        }
    }

    /**
     * 从存档文件恢复游戏状态。
     *
     * 全部行解析合法后才应用状态；文件不存在、内容损坏或引用了
     * 不存在的房间与物品时整体失败，游戏状态保持不变。
     *
     * @param game 游戏上下文。
     * @param path 存档文件路径。
     * @return 恢复成功时返回 true；否则返回 false。
     */
    public boolean load(GameContext game, Path path)
    {
        List<String> lines;
        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        }
        catch (IOException e) {
            return false;
        }

        GameState state = parse(game.getWorld(), lines);
        if (state == null) {
            return false;
        }

        state.applyTo(game);
        return true;
    }

    /**
     * 把存档文本解析成状态快照。
     *
     * @param world 用于校验房间和物品的游戏世界。
     * @param lines 存档文件的全部行。
     * @return 解析成功时的状态快照；任何一行不合法时返回 null。
     */
    private GameState parse(WorldBuilder world, List<String> lines)
    {
        String targetRoomId = null;
        int targetMaxWeight = -1;
        List<String> bagNames = List.of();
        Map<String, List<String>> roomItemNames = new LinkedHashMap<>();

        for (String line : lines) {
            List<String> parts = List.of(line.trim().split("\\s+"));
            if (parts.size() < 2) {
                return null;
            }
            String value = parts.get(1);
            switch (parts.get(0)) {
                case "currentRoom":
                    if (targetRoomId != null || parts.size() != 2 || world.getRoom(value) == null) {
                        return null;
                    }
                    targetRoomId = value;
                    break;
                case "maxWeight":
                    if (targetMaxWeight >= 0 || parts.size() != 2) {
                        return null;
                    }
                    targetMaxWeight = parseWeight(value);
                    if (targetMaxWeight < 0) {
                        return null;
                    }
                    break;
                case "bag":
                    if (!bagNames.isEmpty()) {
                        return null;
                    }
                    bagNames = parts.subList(1, parts.size());
                    break;
                case "roomItems":
                    if (parts.size() < 3 || world.getRoom(value) == null || roomItemNames.containsKey(value)) {
                        return null;
                    }
                    List<String> names = parts.subList(2, parts.size());
                    if (!names.stream().allMatch(world::hasPrototype)) {
                        return null;
                    }
                    roomItemNames.put(value, names);
                    break;
                default:
                    return null;
            }
        }

        // 背包行可能先于负重上限出现，读完所有行再核对总重。
        if (targetRoomId == null || targetMaxWeight < 0 || !validBag(world, bagNames, targetMaxWeight)) {
            return null;
        }

        return new GameState(targetRoomId, targetMaxWeight, bagNames, roomItemNames);
    }

    /**
     * 判断存档中的背包能否完整恢复，同名物品逐件计重。
     *
     * @param world     提供物品原型的游戏世界。
     * @param names     存档中的背包物品名称。
     * @param maxWeight 存档中的负重上限，单位为克。
     * @return 所有物品都存在、可拾取且总重不超限时返回 true。
     */
    private boolean validBag(WorldBuilder world, List<String> names, int maxWeight)
    {
        long total = 0;
        for (String name : names) {
            Item item = world.createItem(name);
            if (item == null || !item.isTakeable()) {
                return false;
            }
            total += item.getWeight();
        }
        return total <= maxWeight;
    }

    /**
     * 解析负重上限数值。
     *
     * @param text 数值文本。
     * @return 非负整数；文本不合法时返回 -1。
     */
    private int parseWeight(String text)
    {
        try {
            int value = Integer.parseInt(text);
            return value < 0 ? -1 : value;
        }
        catch (NumberFormatException e) {
            return -1;
        }
    }
}
