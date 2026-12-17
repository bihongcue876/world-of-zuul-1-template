package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 测试 items 命令处理器。
 *
 * @author bihongcue876
 * @version 1.0
 */
class ItemsHandlerTest
{
    /**
     * 空房间与空背包应分别输出 nothing。
     */
    @Test
    void printsNothingWhenBothEmpty()
    {
        Game game = new Game();
        game.moveTo(game.getWorld().getRoom("outside"));

        String output = TestSupport.capture(() -> new ItemsHandler().execute(new Command("items", null), game));

        assertTrue(output.contains("In this room: nothing."));
        assertTrue(output.contains("You are carrying: nothing."));
    }

    /**
     * 非空输出应列出物品、单件重量与总重量。
     */
    @Test
    void printsItemsWithTotals()
    {
        Game game = new Game();
        Room office = game.getWorld().getRoom("office");
        game.moveTo(office);
        new TakeHandler().execute(new Command("take", "book"), game);

        String output = TestSupport.capture(() -> new ItemsHandler().execute(new Command("items", null), game));

        assertTrue(output.contains("In this room: bench (3000g) (total 3000g)"));
        assertTrue(output.contains("You are carrying: book (400g) (total 400g)"));
        assertFalse(output.contains("In this room: notebook"));
    }
}
