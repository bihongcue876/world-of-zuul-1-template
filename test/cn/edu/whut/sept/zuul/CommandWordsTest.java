package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 测试命令词表。
 *
 * @author bihongcue876
 * @version 1.0
 */
class CommandWordsTest
{
    /**
     * 只识别注册过的命令词。
     */
    @Test
    void recognisesRegisteredCommands()
    {
        CommandWords words = new CommandWords(List.of("go", "quit"));

        assertTrue(words.isCommand("go"));
        assertTrue(words.isCommand("quit"));
        assertFalse(words.isCommand("back"));
        assertFalse(words.isCommand(null));
    }

    /**
     * 打印全部注册命令词。
     */
    @Test
    void printsAllCommands()
    {
        CommandWords words = new CommandWords(List.of("go", "quit"));

        String output = TestSupport.capture(words::showAll);

        assertTrue(output.contains("go"));
        assertTrue(output.contains("quit"));
    }
}
