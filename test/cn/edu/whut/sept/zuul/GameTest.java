package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 测试游戏对象的初始化与状态访问。
 *
 * @author bihongcue876
 * @version 1.0
 */
class GameTest
{
    /**
     * 新游戏从校园门口开始。
     */
    @Test
    void startsOutside()
    {
        Game game = new Game();

        assertEquals("outside the main entrance of the university", game.getCurrentRoom().getShortDescription());
    }

    /**
     * moveTo 更新当前房间。
     */
    @Test
    void moveToChangesCurrentRoom()
    {
        Game game = new Game();
        Room theater = new Room("theater", "in a lecture theater");

        game.moveTo(theater);

        assertSame(theater, game.getCurrentRoom());
    }

    /**
     * 命令列表按注册顺序列出全部命令。
     */
    @Test
    void showsRegisteredCommands()
    {
        Game game = new Game();

        String output = TestSupport.capture(game::showCommands);

        assertEquals("go quit help look take drop items eat save load", output.strip().replaceAll("\\s+", " "));
    }

    /**
     * 未知命令给出提示，不结束游戏。
     */
    @Test
    void processCommandWithUnknownCommandPrintsMessage()
    {
        Game game = new Game();

        String output = TestSupport.capture(() -> assertFalse(game.processCommand(new Command(null, null))));

        assertTrue(output.contains("I don't know what you mean..."));
    }

    /**
     * 合法命令按注册表分派到对应处理器。
     */
    @Test
    void processCommandDispatchesToGoHandler()
    {
        Game game = new Game();

        boolean finished = game.processCommand(new Command("go", "east"));

        assertFalse(finished);
        assertEquals("in a lecture theater", game.getCurrentRoom().getShortDescription());
    }
}
