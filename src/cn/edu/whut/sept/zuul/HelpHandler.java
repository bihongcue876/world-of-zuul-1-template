package cn.edu.whut.sept.zuul;

/**
 * 处理 help 命令，输出帮助信息和全部合法命令词。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class HelpHandler implements CommandHandler
{
    /**
     * 创建 help 命令处理器。
     */
    public HelpHandler()
    {
    }

    /**
     * 执行 help 命令。
     *
     * @param command 待执行的命令。
     * @param game    游戏上下文。
     * @return 始终返回 false，help 命令不结束游戏。
     */
    @Override
    public boolean execute(Command command, GameContext game)
    {
        System.out.println("You are lost. You are alone. You wander");
        System.out.println("around at the university.");
        System.out.println();
        System.out.println("Your command words are:");
        game.showCommands();
        return false;
    }
}
