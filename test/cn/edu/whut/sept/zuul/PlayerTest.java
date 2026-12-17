package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 测试玩家的背包与负重管理。
 *
 * @author bihongcue876
 * @version 1.0
 */
class PlayerTest
{
    /**
     * 背包总重应等于各物品重量之和。
     */
    @Test
    void computesCarryWeight()
    {
        Player player = new Player("student", 1000);
        player.addItem(new Item("apple", "a fresh apple", 100, true));
        player.addItem(new Item("notebook", "a lecture notebook", 200, true));

        assertEquals(300, player.carryWeight());
    }

    /**
     * 未超上限的物品可以放入背包。
     */
    @Test
    void addItemWithinLimit()
    {
        Player player = new Player("student", 1000);

        boolean added = player.addItem(new Item("notebook", "a lecture notebook", 200, true));

        assertTrue(added);
        assertEquals(200, player.carryWeight());
    }

    /**
     * 超出上限的物品放入被拒绝，背包保持不变。
     */
    @Test
    void addItemRejectsOverweight()
    {
        Player player = new Player("student", 1000);
        player.addItem(new Item("notebook", "a lecture notebook", 200, true));

        boolean added = player.addItem(new Item("bench", "a heavy wooden bench", 3000, true));

        assertFalse(added);
        assertEquals(200, player.carryWeight());
    }

    /**
     * 移出的物品应从背包消失，移出不存在的物品返回 null。
     */
    @Test
    void removesItemFromBag()
    {
        Player player = new Player("student", 1000);
        Item apple = new Item("apple", "a fresh apple", 100, true);
        player.addItem(apple);

        assertEquals(apple, player.removeItem("apple"));
        assertNull(player.getItem("apple"));
        assertNull(player.removeItem("apple"));
    }

    /**
     * 同名物品逐件计重，恰好满载时仍可放入最后一件，移出时按拾取顺序取一件。
     */
    @Test
    void keepsBothCopiesAtWeightLimit()
    {
        Player player = new Player("student", 100);
        Item first = new Item("cookie", "a magic cookie", 50, true);
        Item second = new Item("cookie", "a magic cookie", 50, true);

        assertTrue(player.addItem(first));
        assertTrue(player.addItem(second));
        assertEquals(100, player.carryWeight());
        assertFalse(player.addItem(new Item("note", "a note", 1, true)));
        assertEquals(List.of(first, second), player.getItems());
        assertEquals(first, player.removeItem("cookie"));
        assertEquals(second, player.getItem("cookie"));
        assertEquals(50, player.carryWeight());
    }

    /**
     * 提高负重上限后，原来总重超限的物品可以放入背包。
     */
    @Test
    void increasesMaxWeight()
    {
        Player player = new Player("student", 1000);
        Item notebook = new Item("notebook", "a lecture notebook", 200, true);
        Item textbook = new Item("textbook", "a thick textbook", 600, true);
        Item book = new Item("book", "an admin record book", 400, true);
        assertTrue(player.addItem(notebook));
        assertTrue(player.addItem(textbook));

        assertFalse(player.addItem(book));

        player.increaseMaxWeight(500);

        assertEquals(1500, player.getMaxWeight());
        assertTrue(player.addItem(book));
        assertEquals(1200, player.carryWeight());
    }
}
