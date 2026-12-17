package cn.edu.whut.sept.zuul;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 构建游戏世界。
 *
 * 负责创建全部房间、连接出口、放置物品，并维护物品原型目录。
 * 物品原型记录各物品的名称、描述、重量与可拾取性，读档时按原型
 * 重建新的物品实例。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class WorldBuilder
{
    /** 全部房间，键为房间标识。 */
    private final Map<String, Room> rooms;

    /** 物品原型目录，键为物品名称。 */
    private final Map<String, Item> prototypes;

    /**
     * 创建世界构建器并完成建图与物品放置。
     */
    public WorldBuilder()
    {
        rooms = new LinkedHashMap<>();
        prototypes = new LinkedHashMap<>();
        createRooms();
        createPrototypes();
        placeItems();
    }

    /**
     * 创建全部房间并连接出口。
     */
    private void createRooms()
    {
        addRoom("outside", "outside the main entrance of the university");
        addRoom("theater", "in a lecture theater");
        addRoom("dining", "in the campus dining hall");
        addRoom("pub", "in the campus pub");
        addRoom("lab", "in a computing lab");
        addRoom("office", "in the computing admin office");
        addRoom("serverroom", "in the server room");
        addRoom("library", "in the library");

        connect("outside", "east", "theater");
        connect("outside", "south", "lab");
        connect("outside", "west", "pub");
        connect("outside", "north", "library");
        connect("theater", "south", "dining");
        connect("dining", "east", "pub");
        connect("lab", "east", "office");
        connect("office", "south", "serverroom");
    }

    /**
     * 创建物品原型目录。
     */
    private void createPrototypes()
    {
        addPrototype("notebook", "a lecture notebook", 200, true);
        addPrototype("projector", "a heavy projector fixed to the ceiling", 8000, false);
        addPrototype("apple", "a fresh apple", 100, true);
        addPrototype("cookie", "a magic cookie that increases carrying capacity", 50, true);
        addPrototype("charger", "a laptop charger", 200, true);
        addPrototype("book", "an admin record book", 400, true);
        addPrototype("bench", "a heavy wooden bench", 3000, true);
        addPrototype("textbook", "a thick textbook", 600, true);
    }

    /**
     * 把物品实例放置到各个房间。
     */
    private void placeItems()
    {
        rooms.get("theater").addItem(createItem("notebook"));
        rooms.get("theater").addItem(createItem("projector"));
        rooms.get("dining").addItem(createItem("apple"));
        rooms.get("pub").addItem(createItem("cookie"));
        rooms.get("lab").addItem(createItem("charger"));
        rooms.get("office").addItem(createItem("book"));
        rooms.get("office").addItem(createItem("bench"));
        rooms.get("serverroom").addItem(createItem("cookie"));
        rooms.get("library").addItem(createItem("textbook"));
    }

    /**
     * 新建一个房间并登记。
     *
     * @param id          房间标识，取小写房间名。
     * @param description 房间的描述。
     */
    private void addRoom(String id, String description)
    {
        rooms.put(id, new Room(id, description));
    }

    /**
     * 连接两个房间的双向出口。
     *
     * @param fromId    起始房间标识。
     * @param direction 从起始房间出发的方向。
     * @param toId      目标房间标识。
     */
    private void connect(String fromId, String direction, String toId)
    {
        rooms.get(fromId).setExit(direction, rooms.get(toId));
        rooms.get(toId).setExit(Direction.reverseOf(direction), rooms.get(fromId));
    }

    /**
     * 向原型目录登记一件物品模板。
     *
     * @param name        物品名称。
     * @param description 物品的描述。
     * @param weight      物品重量，单位为克。
     * @param takeable    物品是否可以被玩家拾取。
     */
    private void addPrototype(String name, String description, int weight, boolean takeable)
    {
        prototypes.put(name, new Item(name, description, weight, takeable));
    }

    /**
     * 获取指定标识的房间。
     *
     * @param id 房间标识。
     * @return 对应的房间；不存在时返回 null。
     */
    public Room getRoom(String id)
    {
        return rooms.get(id);
    }

    /**
     * 获取全部房间。
     *
     * @return 房间集合的只读视图。
     */
    public Collection<Room> getRooms()
    {
        return new ArrayList<>(rooms.values());
    }

    /**
     * 按原型新建一件物品实例。
     *
     * @param name 物品名称，须已登记于原型目录。
     * @return 新的物品实例；原型目录中没有该名称时返回 null。
     */
    public Item createItem(String name)
    {
        Item prototype = prototypes.get(name);
        if (prototype == null) {
            return null;
        }
        return new Item(prototype.getName(), prototype.getDescription(),
                prototype.getWeight(), prototype.isTakeable());
    }

    /**
     * 判断原型目录中是否存在指定名称的物品。
     *
     * @param name 物品名称。
     * @return 存在时返回 true；否则返回 false。
     */
    public boolean hasPrototype(String name)
    {
        return prototypes.containsKey(name);
    }
}
