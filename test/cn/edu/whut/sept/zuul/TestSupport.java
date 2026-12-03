package cn.edu.whut.sept.zuul;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * 测试辅助工具。
 *
 * @author bihongcue876
 * @version 1.0
 */
final class TestSupport
{
    /**
     * 私有构造器，工具类不实例化。
     */
    private TestSupport()
    {
    }

    /**
     * 捕获标准输出。
     *
     * @param action 待执行的动作。
     * @return 动作执行期间写入标准输出的文本。
     */
    static String capture(Runnable action)
    {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
        try {
            action.run();
        }
        finally {
            System.setOut(original);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }
}
