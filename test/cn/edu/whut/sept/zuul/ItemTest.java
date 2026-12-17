package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 测试物品对象的基本属性。
 *
 * @author bihongcue876
 * @version 1.0
 */
class ItemTest
{
    /**
     * 构造器传入的各属性应可原样读取。
     */
    @Test
    void storesProperties()
    {
        Item item = new Item("notebook", "a lecture notebook", 200, true);

        assertEquals("notebook", item.getName());
        assertEquals("a lecture notebook", item.getDescription());
        assertEquals(200, item.getWeight());
        assertTrue(item.isTakeable());
    }

    /**
     * 重量可以为零，负值不能用于计算负重。
     */
    @Test
    void rejectsNegativeWeightButAllowsZero()
    {
        assertEquals(0, new Item("note", "a note", 0, true).getWeight());
        assertThrows(IllegalArgumentException.class, () -> new Item("note", "a note", -1, true));
    }

    /**
     * 拾取和存档都需要非空的物品名。
     */
    @Test
    void rejectsMissingName()
    {
        assertThrows(IllegalArgumentException.class, () -> new Item(null, "a note", 1, true));
        assertThrows(IllegalArgumentException.class, () -> new Item("  ", "a note", 1, true));
    }

    /**
     * 不可拾取的物品应能通过标志区分。
     */
    @Test
    void distinguishesTakeableFlag()
    {
        Item item = new Item("projector", "a heavy projector", 8000, false);

        assertFalse(item.isTakeable());
    }
}
