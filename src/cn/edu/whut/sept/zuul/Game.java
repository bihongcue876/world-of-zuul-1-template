package cn.edu.whut.sept.zuul;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 该类是“World-of-Zuul”应用程序的主类。
 * 《World of Zuul》是一款简单的文本冒险游戏。用户可以在一些房间组成的迷宫中探险。
 * 你们可以通过扩展该游戏的功能使它更有趣!.
 *
 * 如果想开始执行这个游戏，用户需要创建Game类的一个实例并调用“play”方法。
 *
 * Game类的实例将创建并初始化所有其他类:它创建所有房间，并将它们连接成迷宫；它创建解析器
 * 接收用户输入，并将用户输入转换成命令后开始运行游戏。
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Game implements GameContext
{
    /** 初始负重上限，单位为克。 */
    private static final int INITIAL_MAX_WEIGHT = 1000;

    /** 解析用户输入，生成命令对象。 */
    private Parser parser;

    /** 玩家当前所在的房间。 */
    private Room currentRoom;

    /** 游戏世界的构建器，提供房间查询与物品原型。 */
    private WorldBuilder world;

    /** 玩家对象，承载背包与负重上限。 */
    private Player player;

    /** 命令处理器的注册表，键为命令词，值为对应的处理器。 */
    private final Map<String, CommandHandler> handlers;

    /**
     * 创建游戏并初始化内部数据和解析器.
     */
    public Game()
    {
        world = new WorldBuilder();
        currentRoom = world.getRoom("outside");
        player = new Player("student", INITIAL_MAX_WEIGHT);

        handlers = new LinkedHashMap<>();
        handlers.put("go", new GoHandler());
        handlers.put("quit", new QuitHandler());
        handlers.put("help", new HelpHandler());
        handlers.put("look", new LookHandler());
        handlers.put("take", new TakeHandler());
        handlers.put("drop", new DropHandler());
        handlers.put("items", new ItemsHandler());
        handlers.put("eat", new EatHandler());
        handlers.put("save", new SaveHandler());
        handlers.put("load", new LoadHandler());
        parser = new Parser(new CommandWords(handlers.keySet()));
    }

    /**
     *  游戏主控循环，直到用户输入退出命令后结束整个程序.
     */
    public void play()
    {
        printWelcome();

        // Enter the main command loop.  Here we repeatedly read commands and
        // execute them until the game is over.

        boolean finished = false;
        while (! finished) {
            Command command = parser.getCommand();
            if (command == null) {
                break;
            }
            finished = processCommand(command);
        }
        System.out.println("Thank you for playing.  Good bye.");
    }

    /**
     * 向用户输出欢迎信息.
     */
    private void printWelcome()
    {
        System.out.println();
        System.out.println("Welcome to the World of Zuul!");
        System.out.println("World of Zuul is a new, incredibly boring adventure game.");
        System.out.println("Type 'help' if you need help.");
        System.out.println();
        System.out.println(currentRoom.getLongDescription());
    }

    /**
     * 执行用户输入的游戏指令.
     * @param command 待处理的游戏指令，由解析器从用户输入内容生成.
     * @return 如果执行的是游戏结束指令，则返回true，否则返回false.
     */
    boolean processCommand(Command command)
    {
        if (command.isUnknown()) {
            System.out.println("I don't know what you mean...");
            return false;
        }

        CommandHandler handler = handlers.get(command.getCommandWord());
        if (handler == null) {
            // 命令表由 handlers.keySet() 构造，解析器不会产出未注册的命令词，
            // 此分支正常流程不可达，保留作为注册表与解析器失配时的防御。
            System.out.println("I don't know what you mean...");
            return false;
        }
        return handler.execute(command, this);
    }

    /**
     * 获取玩家当前所在的房间.
     *
     * @return 玩家当前所在的房间.
     */
    public Room getCurrentRoom()
    {
        return currentRoom;
    }

    /**
     * 把玩家移动到指定房间.
     *
     * @param room 目标房间.
     */
    public void moveTo(Room room)
    {
        currentRoom = room;
    }

    /**
     * 获取玩家对象.
     *
     * @return 玩家对象，处理器通过它访问背包与负重上限.
     */
    public Player getPlayer()
    {
        return player;
    }

    /**
     * 获取世界构建器.
     *
     * @return 世界构建器，读档时通过它查询房间与重建物品.
     */
    public WorldBuilder getWorld()
    {
        return world;
    }

    /**
     * 打印全部合法命令.
     */
    public void showCommands()
    {
        parser.showCommands();
    }
}
