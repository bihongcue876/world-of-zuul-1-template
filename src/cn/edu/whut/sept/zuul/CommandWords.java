package cn.edu.whut.sept.zuul;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * 维护游戏支持的合法命令集合。
 *
 * 命令集合由游戏初始化时注册的命令处理器键生成，命令词与处理器
 * 一一对应，命令白名单不再单独维护。
 *
 * @author Michael Kölling and David J. Barnes
 * @author bihongcue876
 * @version 1.0
 */
public class CommandWords
{
    /** 合法命令词，按注册顺序保存。 */
    private final Set<String> validCommands;

    /**
     * 创建一个命令集合。
     *
     * @param commands 合法命令词，来自命令处理器注册表。
     */
    public CommandWords(Collection<String> commands)
    {
        validCommands = new LinkedHashSet<>(commands);
    }

    /**
     * 判断字符串是否为合法命令词。
     *
     * @param aString 待判断的字符串。
     * @return 该字符串属于合法命令词时返回 true；否则返回 false。
     */
    public boolean isCommand(String aString)
    {
        return aString != null && validCommands.contains(aString);
    }

    /**
     * 打印全部合法命令词。
     */
    public void showAll()
    {
        for (String command : validCommands) {
            System.out.print(command + "  ");
        }
        System.out.println();
    }
}
