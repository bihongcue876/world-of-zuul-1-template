package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 测试 quit 命令处理器。
 *
 * @author bihongcue876
 * @version 1.0
 */
class QuitHandlerTest
{
    /**
     * 不带参数时结束游戏。
     */
    @Test
    void finishesWhenNoArgument()
    {
        Game game = new Game();

        boolean finished = new QuitHandler().execute(new Command("quit", null), game);

        assertTrue(finished);
    }

    /**
     * 带参数时给出提示并继续游戏。
     */
    @Test
    void continuesWhenArgumentPresent()
    {
        Game game = new Game();
        boolean[] finished = new boolean[1];

        String output = TestSupport.capture(
                () -> finished[0] = new QuitHandler().execute(new Command("quit", "now"), game));

        assertFalse(finished[0]);
        assertTrue(output.contains("Quit what?"));
    }
}
