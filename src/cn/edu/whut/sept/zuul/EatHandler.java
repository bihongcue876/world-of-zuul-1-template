package cn.edu.whut.sept.zuul;

/**
 * 处理 eat 命令，吃掉背包中的魔法饼干以提高负重上限。
 *
 * 参数不是 cookie、背包中没有 cookie 或缺少参数时分别给出提示；
 * 吃掉饼干后负重上限增加 500 克，饼干从背包移除。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class EatHandler implements CommandHandler
{
    /** 吃掉一块魔法饼干增加的负重上限，单位为克。 */
    private static final int COOKIE_GAIN = 500;

    /** 魔法饼干的物品名称。 */
    private static final String COOKIE_NAME = "cookie";

    /**
     * 创建 eat 命令处理器。
     */
    public EatHandler()
    {
    }

    /**
     * 执行 eat 命令。
     *
     * @param command 待执行的命令。
     * @param game    游戏上下文。
     * @return 始终返回 false，eat 命令不结束游戏。
     */
    @Override
    public boolean execute(Command command, GameContext game)
    {
        if (!command.hasSecondWord()) {
            System.out.println("Eat what?");
            return false;
        }

        String name = command.getSecondWord();
        if (!COOKIE_NAME.equals(name)) {
            System.out.println("You cannot eat the " + name + ".");
            return false;
        }

        Player player = game.getPlayer();
        if (player.removeItem(COOKIE_NAME) == null) {
            System.out.println("You have no cookie to eat.");
            return false;
        }

        player.increaseMaxWeight(COOKIE_GAIN);
        System.out.println("You eat the magic cookie. Your carrying capacity increases to "
                + player.getMaxWeight() + "g.");
        return false;
    }
}
