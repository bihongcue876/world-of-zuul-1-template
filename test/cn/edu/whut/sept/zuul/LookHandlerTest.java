package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 测试 look 命令处理器。
 *
 * @author bihongcue876
 * @version 1.0
 */
class LookHandlerTest
{
    /**
     * look 应列出房间内物品的名称、重量与描述。
     */
    @Test
    void listsItemsWithWeightsAndDescriptions()
    {
        Game game = new Game();
        Room office = game.getWorld().getRoom("office");
        game.moveTo(office);

        String output = TestSupport.capture(() -> new LookHandler().execute(new Command("look", null), game));

        assertTrue(output.contains("in the computing admin office"));
        assertTrue(output.contains("Items in this room:"));
        assertTrue(output.contains("book"));
        assertTrue(output.contains("(400g)"));
        assertTrue(output.contains("a heavy wooden bench"));
    }

    /**
     * 空房间应输出 nothing。
     */
    @Test
    void printsNothingForEmptyRoom()
    {
        Game game = new Game();
        Room outside = game.getWorld().getRoom("outside");
        game.moveTo(outside);

        String output = TestSupport.capture(() -> new LookHandler().execute(new Command("look", null), game));

        assertTrue(output.contains("Items in this room: nothing."));
    }
}
