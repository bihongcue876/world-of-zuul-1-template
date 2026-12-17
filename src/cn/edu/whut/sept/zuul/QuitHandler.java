package cn.edu.whut.sept.zuul;

/**
 * 处理 quit 命令，决定是否结束游戏。
 *
 * 命令带有第二个词时视为无效的退出请求，给出提示并继续游戏。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class QuitHandler implements CommandHandler
{
    /**
     * 创建 quit 命令处理器。
     */
    public QuitHandler()
    {
    }

    /**
     * 执行 quit 命令。
     *
     * @param command 待执行的命令。
     * @param game    游戏上下文。
     * @return 命令不带参数时返回 true，表示结束游戏；否则返回 false。
     */
    @Override
    public boolean execute(Command command, GameContext game)
    {
        if (command.hasSecondWord()) {
            System.out.println("Quit what?");
            return false;
        }
        return true;
    }
}
