package cn.edu.whut.sept.zuul;

/**
 * 处理 take 命令，把当前房间内的物品拾取到背包。
 *
 * 命令缺少参数、物品不存在、物品不可拾取或超出负重上限时
 * 分别给出提示；拾取成功后物品从房间移入背包。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class TakeHandler implements CommandHandler
{
    /**
     * 创建 take 命令处理器。
     */
    public TakeHandler()
    {
    }

    /**
     * 执行 take 命令。
     *
     * @param command 待执行的命令。
     * @param game    游戏上下文。
     * @return 始终返回 false，take 命令不结束游戏。
     */
    @Override
    public boolean execute(Command command, GameContext game)
    {
        if (!command.hasSecondWord()) {
            System.out.println("Take what?");
            return false;
        }

        String name = command.getSecondWord();
        Room room = game.getCurrentRoom();
        Item item = room.getItem(name);
        if (item == null) {
            System.out.println("There is no " + name + " here.");
            return false;
        }

        if (!item.isTakeable()) {
            System.out.println("You cannot take the " + name + ".");
            return false;
        }

        Player player = game.getPlayer();
        if (!player.addItem(item)) {
            System.out.println("That is too heavy for you to carry. (weight " + item.getWeight()
                    + "g, capacity " + player.getMaxWeight() + "g)");
            return false;
        }

        room.removeItem(name);
        System.out.println("You picked up the " + name + ". (" + item.getWeight() + "g)");
        return false;
    }
}
