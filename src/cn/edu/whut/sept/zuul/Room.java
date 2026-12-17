package cn.edu.whut.sept.zuul;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.HashMap;

/**
 * 表示游戏中的一个房间。
 *
 * 房间保存一个稳定标识、一句描述，以方向名称为键、相邻房间为值的出口表，
 * 以及房间内放置的物品列表。玩家通过出口在房间之间移动。
 *
 * @author Michael Kölling and David J. Barnes
 * @author bihongcue876
 * @version 1.0
 */
public class Room
{
    /** 房间的稳定标识，用于存档定位，取小写房间名。 */
    private final String id;

    /** 房间的描述，用于向玩家说明所处位置。 */
    private String description;

    /** 出口表，键为方向名称，值为该方向上的相邻房间。 */
    private HashMap<String, Room> exits;

    /** 房间内放置的物品，按放入顺序保存。 */
    private final List<Item> items;

    /**
     * 创建一个房间。
     *
     * @param id          房间的稳定标识，取小写房间名。
     * @param description 房间的描述。
     */
    public Room(String id, String description)
    {
        this.id = id;
        this.description = description;
        exits = new HashMap<>();
        items = new ArrayList<>();
    }

    /**
     * 获取房间的稳定标识。
     *
     * @return 房间的小写名称。
     */
    public String getId()
    {
        return id;
    }

    /**
     * 设置房间在指定方向上的出口。
     *
     * @param direction 方向名称，例如 east、west。
     * @param neighbor  该方向上的相邻房间。
     */
    public void setExit(String direction, Room neighbor)
    {
        exits.put(direction, neighbor);
    }

    /**
     * 获取房间的简短描述。
     *
     * @return 房间的描述。
     */
    public String getShortDescription()
    {
        return description;
    }

    /**
     * 获取房间的完整描述，包括房间描述与出口列表。
     *
     * @return 由房间描述和全部出口名称组成的字符串。
     */
    public String getLongDescription()
    {
        return "You are " + description + ".\n" + getExitString();
    }

    /**
     * 生成出口列表文本。
     *
     * @return 以“Exits:”开头、后接全部方向名称的字符串。
     */
    private String getExitString()
    {
        String returnString = "Exits:";
        Set<String> keys = exits.keySet();
        for(String exit : keys) {
            returnString += " " + exit;
        }
        return returnString;
    }

    /**
     * 获取指定方向上的相邻房间。
     *
     * @param direction 方向名称。
     * @return 该方向上的相邻房间；该方向没有出口时返回 null。
     */
    public Room getExit(String direction)
    {
        return exits.get(direction);
    }

    /**
     * 把一件物品放入房间。
     *
     * @param item 待放入的物品。
     */
    public void addItem(Item item)
    {
        items.add(item);
    }

    /**
     * 从房间移出指定名称的物品。
     *
     * @param name 物品名称。
     * @return 被移出的物品；房间内没有该物品时返回 null。
     */
    public Item removeItem(String name)
    {
        Item removed = getItem(name);
        if (removed != null) {
            items.remove(removed);
        }
        return removed;
    }

    /**
     * 获取房间内指定名称的物品。
     *
     * @param name 物品名称。
     * @return 房间内的物品；没有该物品时返回 null。
     */
    public Item getItem(String name)
    {
        for (Item item : items) {
            if (item.getName().equals(name)) {
                return item;
            }
        }
        return null;
    }

    /**
     * 获取房间内的全部物品。
     *
     * @return 物品列表的只读视图。
     */
    public List<Item> getItems()
    {
        return Collections.unmodifiableList(items);
    }

    /**
     * 判断房间内是否存在指定名称的物品。
     *
     * @param name 物品名称。
     * @return 存在时返回 true；否则返回 false。
     */
    public boolean containsItem(String name)
    {
        return getItem(name) != null;
    }

    /**
     * 用给定物品重建房间内的物品，供读档使用。
     *
     * 先清空原有物品再按传入顺序放入，使一次调用构成语义完整的恢复操作。
     *
     * @param items 恢复后的房间物品，按放入顺序排列。
     */
    void restoreItems(List<Item> items)
    {
        this.items.clear();
        this.items.addAll(items);
    }
}
