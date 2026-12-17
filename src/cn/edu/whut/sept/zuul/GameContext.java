package cn.edu.whut.sept.zuul;

/**
 * 命令处理器可见的游戏上下文。
 *
 * 处理器通过本接口访问当前房间、玩家与世界，并把玩家移动到相邻房间。
 * 读档恢复位置同样经由 {@link #moveTo(Room)}，处理器无法直接改写当前位置，
 * 只能走与 go 命令相同的移动入口。
 * @author bihongcue876
 * @version 1.0
 */
public interface GameContext
{
    /**
     * 获取玩家当前所在的房间。
     *
     * @return 玩家当前所在的房间。
     */
    Room getCurrentRoom();

    /**
     * 获取玩家对象。
     *
     * @return 玩家对象，提供背包与负重上限。
     */
    Player getPlayer();

    /**
     * 获取世界构建器。
     *
     * @return 世界构建器，可查询房间与按原型创建物品。
     */
    WorldBuilder getWorld();

    /**
     * 把玩家移动到指定房间。
     *
     * @param room 目标房间。
     */
    void moveTo(Room room);

    /**
     * 打印全部合法命令。
     */
    void showCommands();
}
