package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 测试 help 命令处理器。
 *
 * @author bihongcue876
 * @version 1.0
 */
class HelpHandlerTest
{
    /**
     * 输出帮助文本和全部命令词。
     */
    @Test
    void printsHelpAndCommandWords()
    {
        Game game = new Game();

        String output = TestSupport.capture(() -> new HelpHandler().execute(new Command("help", null), game));

        assertTrue(output.contains("Your command words are:"));
        assertTrue(output.contains("go"));
        assertTrue(output.contains("quit"));
        assertTrue(output.contains("help"));
    }

    /**
     * help 命令不结束游戏。
     */
    @Test
    void doesNotFinishGame()
    {
        Game game = new Game();

        boolean finished = new HelpHandler().execute(new Command("help", null), game);

        assertFalse(finished);
    }
}
