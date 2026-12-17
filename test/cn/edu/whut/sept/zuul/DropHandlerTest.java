package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 测试 drop 命令处理器的正常路径与边界。
 *
 * @author bihongcue876
 * @version 1.0
 */
class DropHandlerTest
{
    /**
     * 丢弃后物品应从背包回到当前房间。
     */
    @Test
    void returnsItemFromBagToRoom()
    {
        Game game = new Game();
        Room dining = game.getWorld().getRoom("dining");
        game.moveTo(dining);
        new TakeHandler().execute(new Command("take", "apple"), game);
        game.moveTo(game.getWorld().getRoom("outside"));

        boolean finished = new DropHandler().execute(new Command("drop", "apple"), game);

        assertFalse(finished);
        assertTrue(game.getWorld().getRoom("outside").containsItem("apple"));
        assertNull(game.getPlayer().getItem("apple"));
    }

    /**
     * 背包中没有该物品时应给出提示。
     */
    @Test
    void printsMessageWhenNotCarrying()
    {
        Game game = new Game();

        String output = TestSupport.capture(() -> new DropHandler().execute(new Command("drop", "apple"), game));

        assertTrue(output.contains("You are not carrying a apple."));
    }

    /**
     * 命令缺少物品名时应给出提示。
     */
    @Test
    void printsMessageWhenNameMissing()
    {
        Game game = new Game();

        String output = TestSupport.capture(() -> new DropHandler().execute(new Command("drop", null), game));

        assertTrue(output.contains("Drop what?"));
    }
}
