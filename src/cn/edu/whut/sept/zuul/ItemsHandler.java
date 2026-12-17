package cn.edu.whut.sept.zuul;

import java.util.List;

/**
 * 处理 items 命令，打印当前房间内与玩家随身的全部物品及总重量。
 *
 * 输出分两段：房间内物件及总重、随身物件及总重，
 * 与 README 参考项中 items 命令的定义一致。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class ItemsHandler implements CommandHandler
{
    /**
     * 创建 items 命令处理器。
     */
    public ItemsHandler()
    {
    }

    /**
     * 执行 items 命令。
     *
     * @param command 待执行的命令。
     * @param game    游戏上下文。
     * @return 始终返回 false，items 命令不结束游戏。
     */
    @Override
    public boolean execute(Command command, GameContext game)
    {
        Room room = game.getCurrentRoom();
        Player player = game.getPlayer();

        System.out.println("In this room: " + summarize(room.getItems()));
        System.out.println("You are carrying: " + summarize(player.getItems()));
        return false;
    }

    /**
     * 把物品列表汇总成一行文本，附总重量。
     *
     * @param items 物品列表。
     * @return 形如“notebook (200g), apple (100g) (total 300g)”的文本；
     *         列表为空时返回“nothing.”。
     */
    private String summarize(List<Item> items)
    {
        if (items.isEmpty()) {
            return "nothing.";
        }

        StringBuilder text = new StringBuilder();
        int total = 0;
        for (Item item : items) {
            if (text.length() > 0) {
                text.append(", ");
            }
            text.append(item.getName()).append(" (").append(item.getWeight()).append("g)");
            total += item.getWeight();
        }
        text.append(" (total ").append(total).append("g)");
        return text.toString();
    }
}
