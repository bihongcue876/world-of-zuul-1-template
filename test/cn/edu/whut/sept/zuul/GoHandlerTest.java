package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 测试 go 命令处理器。
 *
 * @author bihongcue876
 * @version 1.0
 */
class GoHandlerTest
{
    /**
     * 移动成功后玩家应位于目标房间。
     */
    @Test
    void movesToRoomConnectedByExit()
    {
        Game game = new Game();

        boolean finished = new GoHandler().execute(new Command("go", "east"), game);

        assertFalse(finished);
        assertEquals("in a lecture theater", game.getCurrentRoom().getShortDescription());
    }

    /**
     * 指定方向没有出口时提示无门，玩家不移动。
     */
    @Test
    void printsMessageWhenExitMissing()
    {
        Game game = new Game();
        Room theater = game.getWorld().getRoom("theater");
        game.moveTo(theater);

        String output = TestSupport.capture(() -> new GoHandler().execute(new Command("go", "north"), game));

        assertTrue(output.contains("There is no door!"));
        assertEquals("in a lecture theater", game.getCurrentRoom().getShortDescription());
    }

    /**
     * 命令缺少方向时提示。
     */
    @Test
    void printsMessageWhenDirectionMissing()
    {
        Game game = new Game();

        String output = TestSupport.capture(() -> new GoHandler().execute(new Command("go", null), game));

        assertTrue(output.contains("Go where?"));
    }
}
