package cn.edu.whut.sept.zuul;

/**
 * 处理 drop 命令，把背包中的物品放回当前房间。
 *
 * 命令缺少参数或背包中没有该物品时给出提示；
 * 丢弃成功后物品从背包移出并放回房间。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class DropHandler implements CommandHandler
{
    /**
     * 创建 drop 命令处理器。
     */
    public DropHandler()
    {
    }

    /**
     * 执行 drop 命令。
     *
     * @param command 待执行的命令。
     * @param game    游戏上下文。
     * @return 始终返回 false，drop 命令不结束游戏。
     */
    @Override
    public boolean execute(Command command, GameContext game)
    {
        if (!command.hasSecondWord()) {
            System.out.println("Drop what?");
            return false;
        }

        String name = command.getSecondWord();
        Item item = game.getPlayer().removeItem(name);
        if (item == null) {
            System.out.println("You are not carrying a " + name + ".");
            return false;
        }

        game.getCurrentRoom().addItem(item);
        System.out.println("You dropped the " + name + ".");
        return false;
    }
}
