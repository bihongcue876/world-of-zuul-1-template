package cn.edu.whut.sept.zuul;

import java.util.Scanner;

/**
 * 解析用户输入，生成命令对象。
 *
 * 解析器从标准输入读取一行文本，将其拆分为命令词和第二个词，
 * 再依据合法命令集合判断命令是否有效，最后生成对应的 Command 对象。
 *
 * @author Michael Kölling and David J. Barnes
 * @author bihongcue876
 * @version 1.0
 */
public class Parser
{
    /** 合法命令集合，用于校验命令词。 */
    private CommandWords commands;

    /** 标准输入读取器，用于读取用户输入的一行文本。 */
    private Scanner reader;

    /**
     * 创建解析器，初始化命令集合与输入读取器。
     */
    public Parser()
    {
        commands = new CommandWords();
        reader = new Scanner(System.in);
    }

    /**
     * 读取一行用户输入，生成对应的命令对象。
     *
     * 输入中的第一个词作为命令词，第二个词作为命令参数。
     * 命令词不在合法命令集合中时，生成的命令无效。
     *
     * @return 解析得到的命令对象。
     */
    public Command getCommand()
    {
        String inputLine;
        String word1 = null;
        String word2 = null;

        System.out.print("> ");

        inputLine = reader.nextLine();

        Scanner tokenizer = new Scanner(inputLine);
        if(tokenizer.hasNext()) {
            word1 = tokenizer.next();   
            if(tokenizer.hasNext()) {
                word2 = tokenizer.next();
            }
        }

        if(commands.isCommand(word1)) {
            return new Command(word1, word2);
        }
        else {
            return new Command(null, word2);
        }
    }

    /**
     * 打印全部合法命令。
     */
    public void showCommands()
    {
        commands.showAll();
    }
}
