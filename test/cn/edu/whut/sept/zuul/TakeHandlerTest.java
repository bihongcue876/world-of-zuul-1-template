package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 测试 take 命令处理器的正常路径与边界。
 *
 * @author bihongcue876
 * @version 1.0
 */
class TakeHandlerTest
{
    /**
     * 拾取成功后物品应从房间进入背包。
     */
    @Test
    void movesItemFromRoomIntoBag()
    {
        Game game = new Game();
        Room dining = game.getWorld().getRoom("dining");
        game.moveTo(dining);

        boolean finished = new TakeHandler().execute(new Command("take", "apple"), game);

        assertFalse(finished);
        assertNull(dining.getItem("apple"));
        assertNotNull(game.getPlayer().getItem("apple"));
    }

    /**
     * 拾取不存在的物品应给出提示。
     */
    @Test
    void printsMessageWhenItemMissing()
    {
        Game game = new Game();

        String output = TestSupport.capture(() -> new TakeHandler().execute(new Command("take", "apple"), game));

        assertTrue(output.contains("There is no apple here."));
    }

    /**
     * 不可拾取的物品应给出拒绝提示。
     */
    @Test
    void printsMessageWhenItemNotTakeable()
    {
        Game game = new Game();
        Room theater = game.getWorld().getRoom("theater");
        game.moveTo(theater);

        String output = TestSupport.capture(() -> new TakeHandler().execute(new Command("take", "projector"), game));

        assertTrue(output.contains("You cannot take the projector."));
        assertTrue(theater.containsItem("projector"));
    }

    /**
     * 超出负重上限应给出带重量与上限数字的拒绝提示。
     */
    @Test
    void printsMessageWhenOverweight()
    {
        Game game = new Game();
        Room office = game.getWorld().getRoom("office");
        game.moveTo(office);

        String output = TestSupport.capture(() -> new TakeHandler().execute(new Command("take", "bench"), game));

        assertTrue(output.contains("That is too heavy for you to carry."));
        assertTrue(output.contains("weight 3000g, capacity 1000g"));
        assertTrue(office.containsItem("bench"));
    }

    /**
     * 命令缺少物品名时应给出提示。
     */
    @Test
    void printsMessageWhenNameMissing()
    {
        Game game = new Game();

        String output = TestSupport.capture(() -> new TakeHandler().execute(new Command("take", null), game));

        assertTrue(output.contains("Take what?"));
    }
}
