package cn.edu.whut.sept.zuul;

import java.nio.file.Paths;

/**
 * 处理 save 命令，把当前游戏状态写入文本存档。
 *
 * 命令不接受参数；存档文件名固定，写入成功或失败分别给出提示。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class SaveHandler implements CommandHandler
{
    /**
     * 创建 save 命令处理器。
     */
    public SaveHandler()
    {
    }

    /**
     * 执行 save 命令。
     *
     * @param command 待执行的命令。
     * @param game    游戏上下文。
     * @return 始终返回 false，save 命令不结束游戏。
     */
    @Override
    public boolean execute(Command command, GameContext game)
    {
        if (command.hasSecondWord()) {
            System.out.println("Usage: save");
            return false;
        }

        boolean saved = new SaveLoad().save(game, Paths.get(SaveLoad.SAVE_FILE));
        if (saved) {
            System.out.println("Game saved to " + SaveLoad.SAVE_FILE + ".");
        }
        else {
            System.out.println("Could not save game.");
        }
        return false;
    }
}
