package cn.edu.whut.sept.zuul;

import java.util.ArrayList;
import java.util.List;

/**
 * 表示游戏中的玩家。
 *
 * 玩家保存姓名、随身背包与负重上限。背包内的物品按拾取顺序保存，
 * 负重上限决定可同时携带的总重量。
 *
 * 玩家所在房间由 Game 维护，本类只承载随身状态。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class Player
{
    /** 玩家的姓名。 */
    private final String name;

    /** 按拾取顺序逐件保存，同名物品分别计重。 */
    private final List<Item> bag;

    /** 负重上限，单位为克。 */
    private int maxWeight;

    /**
     * 创建一个玩家。
     *
     * @param name      玩家姓名。
     * @param maxWeight 初始负重上限，单位为克。
     */
    public Player(String name, int maxWeight)
    {
        this.name = name;
        this.maxWeight = maxWeight;
        bag = new ArrayList<>();
    }

    /**
     * 获取玩家姓名。
     *
     * @return 玩家姓名。
     */
    public String getName()
    {
        return name;
    }

    /**
     * 计算背包内全部物品的总重量。
     *
     * @return 背包总重，单位为克。
     */
    public int carryWeight()
    {
        int total = 0;
        for (Item item : bag) {
            total += item.getWeight();
        }
        return total;
    }

    /**
     * 判断拾取一件物品后是否仍在负重上限之内。
     *
     * @param item 待拾取的物品。
     * @return 拾取后总重不超过上限时返回 true；否则返回 false。
     */
    public boolean canCarry(Item item)
    {
        return (long) carryWeight() + item.getWeight() <= maxWeight;
    }

    /**
     * 把一件物品放入背包。
     *
     * @param item 待放入的物品。
     * @return 放入后不超上限时放入成功并返回 true；否则背包不变并返回 false。
     */
    public boolean addItem(Item item)
    {
        if (!canCarry(item)) {
            return false;
        }
        bag.add(item);
        return true;
    }

    /**
     * 从背包移出最早拾取的一件同名物品。
     *
     * @param name 物品名称。
     * @return 被移出的物品；背包内没有该物品时返回 null。
     */
    public Item removeItem(String name)
    {
        Item item = getItem(name);
        if (item != null) {
            bag.remove(item);
        }
        return item;
    }

    /**
     * 获取背包内最早拾取的一件同名物品。
     *
     * @param name 物品名称。
     * @return 背包内的物品；没有该物品时返回 null。
     */
    public Item getItem(String name)
    {
        for (Item item : bag) {
            if (item.getName().equals(name)) {
                return item;
            }
        }
        return null;
    }

    /**
     * 获取背包内的全部物品。
     *
     * @return 物品列表的只读副本，按拾取顺序排列。
     */
    public List<Item> getItems()
    {
        return List.copyOf(bag);
    }

    /**
     * 提高负重上限。
     *
     * @param grams 增加的重量，单位为克。
     */
    public void increaseMaxWeight(int grams)
    {
        maxWeight += grams;
    }

    /**
     * 获取负重上限。
     *
     * @return 负重上限，单位为克。
     */
    public int getMaxWeight()
    {
        return maxWeight;
    }

    /**
     * 恢复负重上限与背包，供读档使用。
     *
     * 读档时已校验负重，按原顺序恢复所有物品，保留同名物品的数量。
     *
     * @param maxWeight 恢复后的负重上限，单位为克。
     * @param items     恢复后的背包物品，按拾取顺序排列。
     */
    void restore(int maxWeight, List<Item> items)
    {
        this.maxWeight = maxWeight;
        bag.clear();
        bag.addAll(items);
    }
}
