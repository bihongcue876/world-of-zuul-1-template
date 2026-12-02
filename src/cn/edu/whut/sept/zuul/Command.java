package cn.edu.whut.sept.zuul;

/**
 * 表示由解析器从用户输入中提取的一条命令。
 *
 * 一条命令由命令词和第二个词组成。命令词标识要执行的操作，
 * 第二个词为命令的可选参数，例如“go”命令的移动方向。命令词不在
 * 合法命令集合中时，其取值为 null，此时该命令无效。
 *
 * @author Michael Kölling and David J. Barnes
 * @author bihongcue876
 * @version 1.0
 */
public class Command
{
    /** 命令词，标识要执行的操作；无效命令的取值为 null。 */
    private String commandWord;

    /** 第二个词，作为命令的参数；命令没有参数时取值为 null。 */
    private String secondWord;

    /**
     * 创建一个命令对象。
     *
     * @param firstWord  命令词，标识要执行的操作。
     * @param secondWord 第二个词，作为命令的参数；命令没有参数时传入 null。
     */
    public Command(String firstWord, String secondWord)
    {
        commandWord = firstWord;
        this.secondWord = secondWord;
    }

    /**
     * 获取命令词。
     *
     * @return 命令词；命令无效时返回 null。
     */
    public String getCommandWord()
    {
        return commandWord;
    }

    /**
     * 获取命令的第二个词。
     *
     * @return 第二个词；命令没有参数时返回 null。
     */
    public String getSecondWord()
    {
        return secondWord;
    }

    /**
     * 判断命令是否有效。
     *
     * @return 命令词为 null 时返回 true，表示命令无效；命令词不为 null 时返回 false。
     */
    public boolean isUnknown()
    {
        return (commandWord == null);
    }

    /**
     * 判断命令是否带有第二个词。
     *
     * @return 第二个词不为 null 时返回 true，表示命令带有参数；否则返回 false。
     */
    public boolean hasSecondWord()
    {
        return (secondWord != null);
    }
}
