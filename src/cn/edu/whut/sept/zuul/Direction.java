package cn.edu.whut.sept.zuul;

/**
 * 方向工具。
 *
 * 建图时需要为双向出口推导反方向，本类集中保存该对应关系。
 * 世界构建器与地图测试共用同一份实现，避免规则在两处各写一遍。
 *
 * @author bihongcue876
 * @version 1.0
 */
final class Direction
{
    /**
     * 私有构造器，工具类不实例化。
     */
    private Direction()
    {
    }

    /**
     * 求一个方向的反方向。
     *
     * @param direction 方向名称，取值 north、south、east、west。
     * @return 反方向名称；传入非水平或垂直方向时原样返回。
     */
    static String reverseOf(String direction)
    {
        switch (direction) {
            case "east":
                return "west";
            case "west":
                return "east";
            case "north":
                return "south";
            case "south":
                return "north";
            default:
                return direction;
        }
    }
}
