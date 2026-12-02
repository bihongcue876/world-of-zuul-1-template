package cn.edu.whut.sept.zuul;

/**
 * 程序入口，创建游戏实例并开始运行。
 *
 * @author bihongcue876
 * @version 1.0
 */
public class Main {

    /**
     * 私有构造器，入口类不对外实例化。
     */
    private Main() {
    }

    /**
     * 启动游戏。
     *
     * @param args 命令行参数，此处不使用。
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.play();
    }
}
