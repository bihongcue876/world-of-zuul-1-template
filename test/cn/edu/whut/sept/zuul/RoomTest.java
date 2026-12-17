package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 测试房间的出口与物品管理。
 *
 * @author bihongcue876
 * @version 1.0
 */
class RoomTest
{
    /**
     * 房间应返回构造时给定的标识与描述。
     */
    @Test
    void returnsIdAndDescription()
    {
        Room room = new Room("lab", "in a computing lab");

        assertEquals("lab", room.getId());
        assertEquals("in a computing lab", room.getShortDescription());
    }

    /**
     * 出口设置后应能按方向查询到相邻房间。
     */
    @Test
    void connectsExits()
    {
        Room outside = new Room("outside", "outside the main entrance");
        Room lab = new Room("lab", "in a computing lab");

        outside.setExit("south", lab);

        assertEquals(lab, outside.getExit("south"));
        assertNull(outside.getExit("north"));
    }

    /**
     * 物品放入后应可查询、列出，取出后不再存在。
     */
    @Test
    void managesItems()
    {
        Room room = new Room("dining", "in the campus dining hall");
        Item apple = new Item("apple", "a fresh apple", 100, true);

        room.addItem(apple);

        assertTrue(room.containsItem("apple"));
        assertEquals(1, room.getItems().size());
        assertEquals(apple, room.getItem("apple"));

        assertEquals(apple, room.removeItem("apple"));
        assertFalse(room.containsItem("apple"));
        assertNull(room.removeItem("apple"));
    }

    /**
     * 查询不存在的物品应返回 null，不改变物品列表。
     */
    @Test
    void returnsNullForMissingItem()
    {
        Room room = new Room("dining", "in the campus dining hall");

        assertNull(room.getItem("apple"));
        assertEquals(0, room.getItems().size());
    }
}
