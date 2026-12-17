package cn.edu.whut.sept.zuul;

/**
 * 表示游戏中的一件物品。
 *
 * 名称用于识别物品种类，同名物品可以有多件。每件物品都带有描述、
 * 重量及可拾取标志。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class Item
{
    /** 物品名称，作为识别物品的键。 */
    private final String name;

    /** 物品的描述，用于向玩家说明物品外观。 */
    private final String description;

    /** 物品重量，单位为克。 */
    private final int weight;

    /** 物品是否可以被玩家拾取。 */
    private final boolean takeable;

    /**
     * 创建一件物品。
     *
     * @param name        物品名称，非空。
     * @param description 物品的描述。
     * @param weight      物品重量，单位为克，非负。
     * @param takeable    物品是否可以被玩家拾取。
     * @throws IllegalArgumentException 名称为空白、为 null 或重量为负时抛出。
     */
    public Item(String name, String description, int weight, boolean takeable)
    {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Item name must not be blank.");
        }
        if (weight < 0) {
            throw new IllegalArgumentException("Item weight must not be negative.");
        }
        this.name = name;
        this.description = description;
        this.weight = weight;
        this.takeable = takeable;
    }

    /**
     * 获取物品名称。
     *
     * @return 物品名称。
     */
    public String getName()
    {
        return name;
    }

    /**
     * 获取物品描述。
     *
     * @return 物品的描述。
     */
    public String getDescription()
    {
        return description;
    }

    /**
     * 获取物品重量。
     *
     * @return 物品重量，单位为克。
     */
    public int getWeight()
    {
        return weight;
    }

    /**
     * 判断物品是否可以被玩家拾取。
     *
     * @return 可以拾取时返回 true；否则返回 false。
     */
    public boolean isTakeable()
    {
        return takeable;
    }
}
