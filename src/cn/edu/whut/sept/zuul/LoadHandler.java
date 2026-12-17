package cn.edu.whut.sept.zuul;

import java.nio.file.Paths;

/**
 * 处理 load 命令，从文本存档恢复游戏状态。
 *
 * 命令不接受参数；文件不存在、内容损坏时保持游戏状态不变并给出
 * 提示，恢复成功后输出当前房间的完整描述。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class LoadHandler implements CommandHandler
{
    /**
     * 创建 load 命令处理器。
     */
    public LoadHandler()
    {
    }

    /**
     * 执行 load 命令。
     *
     * @param command 待执行的命令。
     * @param game    游戏上下文。
     * @return 始终返回 false，load 命令不结束游戏。
     */
    @Override
    public boolean execute(Command command, GameContext game)
    {
        if (command.hasSecondWord()) {
            System.out.println("Usage: load");
            return false;
        }

        boolean loaded = new SaveLoad().load(game, Paths.get(SaveLoad.SAVE_FILE));
        if (!loaded) {
            System.out.println("Could not load save file.");
            return false;
        }

        System.out.println("Game loaded.");
        System.out.println(game.getCurrentRoom().getLongDescription());
        return false;
    }
}
