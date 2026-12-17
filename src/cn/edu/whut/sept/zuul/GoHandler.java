package cn.edu.whut.sept.zuul;

/**
 * 处理 go 命令，把玩家移动到当前房间的指定出口。
 *
 * 命令缺少方向时给出提示；指定方向没有出口时提示无门；移动成功后
 * 输出目标房间的完整描述。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class GoHandler implements CommandHandler
{
    /**
     * 创建 go 命令处理器。
     */
    public GoHandler()
    {
    }

    /**
     * 执行 go 命令。
     *
     * @param command 待执行的命令。
     * @param game    游戏上下文。
     * @return 始终返回 false，go 命令不结束游戏。
     */
    @Override
    public boolean execute(Command command, GameContext game)
    {
        if (!command.hasSecondWord()) {
            System.out.println("Go where?");
            return false;
        }

        String direction = command.getSecondWord();
        Room nextRoom = game.getCurrentRoom().getExit(direction);
        if (nextRoom == null) {
            System.out.println("There is no door!");
            return false;
        }

        game.moveTo(nextRoom);
        System.out.println(nextRoom.getLongDescription());
        return false;
    }
}
