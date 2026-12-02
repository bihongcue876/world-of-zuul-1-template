package cn.edu.whut.sept.zuul;

import java.util.Set;
import java.util.HashMap;

/**
 * 表示游戏中的一个房间。
 *
 * 房间保存一句描述，以及以方向名称为键、相邻房间为值的出口表。
 * 玩家通过出口在房间之间移动。
 *
 * @author Michael Kölling and David J. Barnes
 * @author bihongcue876
 * @version 1.0
 */
public class Room
{
    /** 房间的描述，用于向玩家说明所处位置。 */
    private String description;

    /** 出口表，键为方向名称，值为该方向上的相邻房间。 */
    private HashMap<String, Room> exits;

    /**
     * 创建一个房间。
     *
     * @param description 房间的描述。
     */
    public Room(String description)
    {
        this.description = description;
        exits = new HashMap<>();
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
}
