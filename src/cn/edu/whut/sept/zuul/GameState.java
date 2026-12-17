package cn.edu.whut.sept.zuul;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 一份完整的游戏状态快照。
 *
 * 快照记录玩家所在房间、负重上限、背包物品与各房间物品，是存档序列化与
 * 反序列化的中间数据。把快照应用到游戏是恢复状态的唯一入口，解析与应用的
 * 职责因此与文本格式的读写分离。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class GameState
{
    /** 玩家所在房间的标识。 */
    private final String currentRoomId;

    /** 玩家的负重上限，单位为克。 */
    private final int maxWeight;

    /** 背包内物品的名称，按拾取顺序排列。 */
    private final List<String> bagNames;

    /** 各房间物品的名称，键为房间标识，仅包含有物品的房间。 */
    private final Map<String, List<String>> roomItemNames;

    /**
     * 创建一份状态快照。
     *
     * @param currentRoomId  玩家所在房间的标识。
     * @param maxWeight      玩家的负重上限，单位为克。
     * @param bagNames       背包内物品的名称，按拾取顺序排列。
     * @param roomItemNames  各房间物品的名称，键为房间标识。
     */
    public GameState(String currentRoomId, int maxWeight, List<String> bagNames,
            Map<String, List<String>> roomItemNames)
    {
        this.currentRoomId = currentRoomId;
        this.maxWeight = maxWeight;
        this.bagNames = List.copyOf(bagNames);
        this.roomItemNames = new LinkedHashMap<>();
        for (Map.Entry<String, List<String>> entry : roomItemNames.entrySet()) {
            this.roomItemNames.put(entry.getKey(), List.copyOf(entry.getValue()));
        }
    }

    /**
     * 从游戏当前状态生成快照。
     *
     * @param game 游戏上下文。
     * @return 反映当前状态的快照。
     */
    public static GameState from(GameContext game)
    {
        List<String> bagNames = new ArrayList<>();
        for (Item item : game.getPlayer().getItems()) {
            bagNames.add(item.getName());
        }

        Map<String, List<String>> roomItemNames = new LinkedHashMap<>();
        for (Room room : game.getWorld().getRooms()) {
            if (!room.getItems().isEmpty()) {
                List<String> names = new ArrayList<>();
                for (Item item : room.getItems()) {
                    names.add(item.getName());
                }
                roomItemNames.put(room.getId(), names);
            }
        }

        return new GameState(game.getCurrentRoom().getId(), game.getPlayer().getMaxWeight(),
                bagNames, roomItemNames);
    }

    /**
     * 把快照应用到游戏状态。
     *
     * 读档时由 SaveLoad 在应用快照前校验背包。各房间物品与背包按快照
     * 原样重建，恢复过程中不裁剪物品。
     * 快照中的房间标识不存在时保持当前位置不变。
     *
     * @param game 游戏上下文。
     */
    public void applyTo(GameContext game)
    {
        for (Room room : game.getWorld().getRooms()) {
            room.restoreItems(createItems(game, roomItemNames.getOrDefault(room.getId(), List.of())));
        }

        game.getPlayer().restore(maxWeight, createItems(game, bagNames));

        Room targetRoom = game.getWorld().getRoom(currentRoomId);
        if (targetRoom != null) {
            game.moveTo(targetRoom);
        }
    }

    /**
     * 获取玩家所在房间的标识。
     *
     * @return 房间标识。
     */
    public String getCurrentRoomId()
    {
        return currentRoomId;
    }

    /**
     * 获取玩家的负重上限。
     *
     * @return 负重上限，单位为克。
     */
    public int getMaxWeight()
    {
        return maxWeight;
    }

    /**
     * 获取背包内物品的名称。
     *
     * @return 物品名称列表的只读视图，按拾取顺序排列。
     */
    public List<String> getBagNames()
    {
        return bagNames;
    }

    /**
     * 获取各房间物品的名称。
     *
     * @return 键为房间标识、值为物品名称列表的只读视图。
     */
    public Map<String, List<String>> getRoomItemNames()
    {
        return Collections.unmodifiableMap(roomItemNames);
    }

    /**
     * 按名称列表重建物品实例。
     *
     * @param game  游戏上下文，用于按原型创建物品。
     * @param names 物品名称列表。
     * @return 新建的物品实例列表。
     */
    private List<Item> createItems(GameContext game, List<String> names)
    {
        List<Item> items = new ArrayList<>();
        for (String name : names) {
            items.add(game.getWorld().createItem(name));
        }
        return items;
    }
}
