package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 测试世界构建器生成的地图与物品分布。
 *
 * 覆盖三个不变量：全部房间从起点可达；全部出口方向成对；
 * 物品分布与规约目录一致。
 *
 * @author bihongcue876
 * @version 1.0
 */
class WorldBuilderTest
{
    /**
     * 全部八个房间都应从 outside 可达。
     */
    @Test
    void allRoomsReachableFromOutside()
    {
        WorldBuilder builder = new WorldBuilder();
        Set<String> visited = new HashSet<>();
        Deque<Room> pending = new ArrayDeque<>();
        pending.add(builder.getRoom("outside"));

        while (!pending.isEmpty()) {
            Room room = pending.poll();
            if (!visited.add(room.getId())) {
                continue;
            }
            for (String direction : java.util.List.of("north", "south", "east", "west")) {
                Room neighbor = room.getExit(direction);
                if (neighbor != null) {
                    pending.add(neighbor);
                }
            }
        }

        assertEquals(8, visited.size(), "应恰好可达 8 个房间，实际: " + visited);
    }

    /**
     * 每个出口的反方向都应指回原房间。
     */
    @Test
    void exitsArePairedInBothDirections()
    {
        WorldBuilder builder = new WorldBuilder();

        for (Room room : builder.getRooms()) {
            for (String direction : java.util.List.of("north", "south", "east", "west")) {
                Room neighbor = room.getExit(direction);
                if (neighbor != null) {
                    assertEquals(room, neighbor.getExit(Direction.reverseOf(direction)),
                            room.getId() + " 的 " + direction + " 出口应与 "
                                    + neighbor.getId() + " 反向成对");
                }
            }
        }
    }

    /**
     * 物品分布应与规约目录一致。
     */
    @Test
    void placesItemsPerCatalog()
    {
        WorldBuilder builder = new WorldBuilder();

        assertTrue(builder.getRoom("theater").containsItem("notebook"));
        assertTrue(builder.getRoom("theater").containsItem("projector"));
        assertTrue(builder.getRoom("dining").containsItem("apple"));
        assertTrue(builder.getRoom("pub").containsItem("cookie"));
        assertTrue(builder.getRoom("lab").containsItem("charger"));
        assertTrue(builder.getRoom("office").containsItem("book"));
        assertTrue(builder.getRoom("office").containsItem("bench"));
        assertTrue(builder.getRoom("serverroom").containsItem("cookie"));
        assertTrue(builder.getRoom("library").containsItem("textbook"));
        assertTrue(builder.getRoom("outside").getItems().isEmpty());
    }

    /**
     * 不可拾取与超重演示物品应按规约设置重量与标志。
     */
    @Test
    void setsCatalogWeights()
    {
        WorldBuilder builder = new WorldBuilder();

        Item projector = builder.getRoom("theater").getItem("projector");
        assertNotNull(projector);
        assertEquals(8000, projector.getWeight());
        assertFalse(projector.isTakeable());

        Item bench = builder.getRoom("office").getItem("bench");
        assertNotNull(bench);
        assertEquals(3000, bench.getWeight());
        assertTrue(bench.isTakeable());
    }
}
