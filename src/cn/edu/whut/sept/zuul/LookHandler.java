package cn.edu.whut.sept.zuul;

/**
 * 处理 look 命令，查看当前房间的信息与房间内的全部物品。
 *
 * 输出房间的完整描述与出口，随后逐行列出房间内每件物品的
 * 名称、重量与描述；房间没有物品时输出提示。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class LookHandler implements CommandHandler
{
    /**
     * 创建 look 命令处理器。
     */
    public LookHandler()
    {
    }

    /**
     * 执行 look 命令。
     *
     * @param command 待执行的命令。
     * @param game    游戏上下文。
     * @return 始终返回 false，look 命令不结束游戏。
     */
    @Override
    public boolean execute(Command command, GameContext game)
    {
        Room room = game.getCurrentRoom();
        System.out.println(room.getLongDescription());
        if (room.getItems().isEmpty()) {
            System.out.println("Items in this room: nothing.");
        }
        else {
            System.out.println("Items in this room:");
            for (Item item : room.getItems()) {
                System.out.println("  " + item.getName() + " (" + item.getWeight() + "g) "
                        + item.getDescription());
            }
        }
        return false;
    }
}
