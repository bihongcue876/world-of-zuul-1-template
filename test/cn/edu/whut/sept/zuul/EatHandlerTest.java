package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 测试 eat 命令处理器的正常路径与边界。
 *
 * @author bihongcue876
 * @version 1.0
 */
class EatHandlerTest
{
    /**
     * 吃掉饼干后上限加 500，饼干从背包消失。
     */
    @Test
    void increasesCapacityByFiveHundred()
    {
        Game game = new Game();
        Room pub = game.getWorld().getRoom("pub");
        game.moveTo(pub);
        new TakeHandler().execute(new Command("take", "cookie"), game);

        boolean finished = new EatHandler().execute(new Command("eat", "cookie"), game);

        assertFalse(finished);
        assertEquals(1500, game.getPlayer().getMaxWeight());
        assertNull(game.getPlayer().getItem("cookie"));
    }

    /**
     * 吃两块饼干效果应叠加。
     */
    @Test
    void stacksEffectsOfTwoCookies()
    {
        Game game = new Game();
        Room pub = game.getWorld().getRoom("pub");
        game.moveTo(pub);
        new TakeHandler().execute(new Command("take", "cookie"), game);
        new EatHandler().execute(new Command("eat", "cookie"), game);
        Room serverroom = game.getWorld().getRoom("serverroom");
        game.moveTo(serverroom);
        new TakeHandler().execute(new Command("take", "cookie"), game);
        new EatHandler().execute(new Command("eat", "cookie"), game);

        assertEquals(2000, game.getPlayer().getMaxWeight());
    }

    /**
     * 先收集两块饼干再吃，每次只能消耗一块并增加一次上限。
     */
    @Test
    void eatsTwoCookiesCollectedBeforeEating()
    {
        Game game = new Game();
        game.moveTo(game.getWorld().getRoom("pub"));
        game.processCommand(new Command("take", "cookie"));
        game.moveTo(game.getWorld().getRoom("serverroom"));
        game.processCommand(new Command("take", "cookie"));

        Player player = game.getPlayer();
        assertEquals(100, player.carryWeight());
        game.processCommand(new Command("eat", "cookie"));
        assertEquals(1500, player.getMaxWeight());
        assertEquals(50, player.carryWeight());
        game.processCommand(new Command("eat", "cookie"));
        assertEquals(2000, player.getMaxWeight());
        assertTrue(player.getItems().isEmpty());
    }

    /**
     * 吃其他物品应给出拒绝提示。
     */
    @Test
    void printsMessageWhenEatingOtherItem()
    {
        Game game = new Game();
        Room dining = game.getWorld().getRoom("dining");
        game.moveTo(dining);
        new TakeHandler().execute(new Command("take", "apple"), game);

        String output = TestSupport.capture(() -> new EatHandler().execute(new Command("eat", "apple"), game));

        assertTrue(output.contains("You cannot eat the apple."));
        assertNotNull(game.getPlayer().getItem("apple"));
    }

    /**
     * 背包中没有饼干应给出提示。
     */
    @Test
    void printsMessageWhenNoCookie()
    {
        Game game = new Game();

        String output = TestSupport.capture(() -> new EatHandler().execute(new Command("eat", "cookie"), game));

        assertTrue(output.contains("You have no cookie to eat."));
    }

    /**
     * 命令缺少参数时应给出提示。
     */
    @Test
    void printsMessageWhenNameMissing()
    {
        Game game = new Game();

        String output = TestSupport.capture(() -> new EatHandler().execute(new Command("eat", null), game));

        assertTrue(output.contains("Eat what?"));
    }
}
