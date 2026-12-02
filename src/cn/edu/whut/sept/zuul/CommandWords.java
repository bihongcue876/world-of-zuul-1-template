package cn.edu.whut.sept.zuul;

/**
 * 维护游戏支持的合法命令集合。
 *
 * 命令集合以字符串数组保存，用于校验命令词，并可打印全部命令。
 *
 * @author Michael Kölling and David J. Barnes
 * @author bihongcue876
 * @version 1.0
 */
public class CommandWords
{
    /** 合法命令词，游戏支持的命令均在此列出。 */
    private static final String[] validCommands = {
            "go", "quit", "help"
    };

    /**
     * 创建一个命令集合。
     */
    public CommandWords()
    {
        // nothing to do at the moment...
    }

    /**
     * 判断字符串是否为合法命令词。
     *
     * @param aString 待判断的字符串。
     * @return 该字符串属于合法命令词时返回 true；否则返回 false。
     */
    public boolean isCommand(String aString)
    {
        for(int i = 0; i < validCommands.length; i++) {
            if(validCommands[i].equals(aString))
                return true;
        }
        return false;
    }

    /**
     * 打印全部合法命令词。
     */
    public void showAll()
    {
        for(String command: validCommands) {
            System.out.print(command + "  ");
        }
        System.out.println();
    }
}
