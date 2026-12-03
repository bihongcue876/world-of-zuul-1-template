package cn.edu.whut.sept.zuul;

/**
 * 命令处理器接口。
 *
 * 每条游戏命令对应一个实现类，负责执行该命令的具体逻辑。
 *
 * @author bihongcue876
 * @version 1.0
 */
public interface CommandHandler
{
    /**
     * 执行命令。
     *
     * @param command 待执行的命令。
     * @param game    游戏实例，处理器通过它访问当前房间和命令列表。
     * @return 如果该命令要求结束游戏则返回 true；否则返回 false。
     */
    boolean execute(Command command, Game game);
}
