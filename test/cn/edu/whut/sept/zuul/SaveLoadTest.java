package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 测试存档读档的完整性与容错。
 *
 * 覆盖：存档内容、恢复全部状态、损坏文件整体失败且状态不变、
 * 文件不存在失败。临时目录建于构建输出目录 target 下并在
 * 用例结束后删除，不依赖系统临时目录，也不污染工作区。
 *
 * @author bihongcue876
 * @version 1.0
 */
class SaveLoadTest
{
    /** 本类创建的临时目录，用例结束后删除。 */
    private final List<Path> tempDirs = new ArrayList<>();

    /**
     * 用例结束后删除全部临时目录。
     */
    @AfterEach
    void removeTempDirs()
    {
        for (Path dir : tempDirs) {
            deleteRecursively(dir);
        }
    }

    /**
     * 存档文件应包含位置、上限、背包与房间物品的键值行。
     */
    @Test
    void writesExpectedLines()
    {
        Game game = new Game();
        Room pub = game.getWorld().getRoom("pub");
        game.moveTo(pub);
        new TakeHandler().execute(new Command("take", "cookie"), game);
        Path file = newTempDir().resolve("save.txt");

        assertTrue(new SaveLoad().save(game, file));

        String content = readAll(file);
        assertTrue(content.contains("currentRoom pub"));
        assertTrue(content.contains("maxWeight 1000"));
        assertTrue(content.contains("bag cookie"));
        assertTrue(content.contains("roomItems theater notebook projector"));
        assertTrue(content.contains("roomItems serverroom cookie"));
        assertFalse(content.contains("roomItems outside"));
    }

    /**
     * 读档应恢复位置、上限、背包与各房间物品。
     */
    @Test
    void restoresFullState()
    {
        Game game = new Game();
        Room pub = game.getWorld().getRoom("pub");
        game.moveTo(pub);
        new TakeHandler().execute(new Command("take", "cookie"), game);
        new EatHandler().execute(new Command("eat", "cookie"), game);
        Path file = newTempDir().resolve("save.txt");
        assertTrue(new SaveLoad().save(game, file));

        Game restored = new Game();
        assertTrue(new SaveLoad().load(restored, file));

        assertEquals("pub", restored.getCurrentRoom().getId());
        assertEquals(1500, restored.getPlayer().getMaxWeight());
        assertEquals(0, restored.getPlayer().getItems().size());
        assertTrue(restored.getWorld().getRoom("pub").getItems().isEmpty());
        assertTrue(restored.getWorld().getRoom("theater").containsItem("notebook"));
        assertTrue(restored.getWorld().getRoom("serverroom").containsItem("cookie"));
        assertTrue(restored.getWorld().getRoom("office").containsItem("bench"));
    }

    /**
     * 读档应恢复背包内的物品。
     */
    @Test
    void restoresBagItems()
    {
        Game game = new Game();
        Room dining = game.getWorld().getRoom("dining");
        game.moveTo(dining);
        new TakeHandler().execute(new Command("take", "apple"), game);
        Path file = newTempDir().resolve("save.txt");
        assertTrue(new SaveLoad().save(game, file));

        Game restored = new Game();
        assertTrue(new SaveLoad().load(restored, file));

        assertEquals(1, restored.getPlayer().getItems().size());
        assertEquals("apple", restored.getPlayer().getItem("apple").getName());
        assertTrue(restored.getWorld().getRoom("dining").getItems().isEmpty());
    }

    /**
     * 同名物品在存读档后仍各占一件，拾取顺序与重量不变。
     */
    @Test
    void preservesRepeatedNamesAndOrder()
    {
        Game game = new Game();
        game.moveTo(game.getWorld().getRoom("pub"));
        game.processCommand(new Command("take", "cookie"));
        game.moveTo(game.getWorld().getRoom("dining"));
        game.processCommand(new Command("take", "apple"));
        game.moveTo(game.getWorld().getRoom("serverroom"));
        game.processCommand(new Command("take", "cookie"));
        Path file = newTempDir().resolve("save.txt");
        SaveLoad saves = new SaveLoad();

        assertTrue(saves.save(game, file));
        assertTrue(readAll(file).lines().anyMatch("bag cookie apple cookie"::equals));
        Game restored = new Game();
        assertTrue(saves.load(restored, file));
        assertEquals(List.of("cookie", "apple", "cookie"),
                restored.getPlayer().getItems().stream().map(Item::getName).toList());
        assertEquals(200, restored.getPlayer().carryWeight());
        assertFalse(restored.getWorld().getRoom("pub").containsItem("cookie"));
        assertFalse(restored.getWorld().getRoom("serverroom").containsItem("cookie"));
    }

    /**
     * 格式有误或背包内容不合法时，即使部分行正确也不能覆盖当前进度。
     *
     * @param text 不合法的存档内容。
     */
    @ParameterizedTest
    @ValueSource(strings = {
        "currentRoom pub extra\nmaxWeight 1000",
        "currentRoom pub\nmaxWeight 1000 extra",
        "currentRoom pub\ncurrentRoom lab\nmaxWeight 1000",
        "currentRoom pub\nmaxWeight 1000\nmaxWeight 1500",
        "currentRoom pub\nmaxWeight 1000\nbag apple\nbag book",
        "currentRoom pub\nmaxWeight 1000\nroomItems lab",
        "currentRoom pub\nmaxWeight 1000\nroomItems lab book\nroomItems lab charger",
        "currentRoom pub\nmaxWeight 1000\nbag textbook book apple",
        "currentRoom pub\nmaxWeight 9000\nbag projector"
    })
    void rejectsInvalidSaveWithoutChangingProgress(String text)
    {
        Game game = new Game();
        game.moveTo(game.getWorld().getRoom("dining"));
        game.processCommand(new Command("take", "apple"));
        GameState before = GameState.from(game);
        Path file = newTempDir().resolve("invalid.txt");
        writeAll(file, text);

        assertFalse(new SaveLoad().load(game, file));
        GameState after = GameState.from(game);
        assertEquals(before.getCurrentRoomId(), after.getCurrentRoomId());
        assertEquals(before.getMaxWeight(), after.getMaxWeight());
        assertEquals(before.getBagNames(), after.getBagNames());
        assertEquals(before.getRoomItemNames(), after.getRoomItemNames());
    }

    /**
     * 损坏的存档应整体失败，游戏状态保持不变。
     */
    @Test
    void corruptedFileKeepsStateUnchanged()
    {
        Game game = new Game();
        Room roomBefore = game.getCurrentRoom();
        Path file = newTempDir().resolve("broken.txt");
        writeAll(file, "garbage line\nanother one\n");

        assertFalse(new SaveLoad().load(game, file));
        assertEquals(roomBefore, game.getCurrentRoom());
        assertEquals(1000, game.getPlayer().getMaxWeight());
    }

    /**
     * 引用未知物品的存档应整体失败。
     */
    @Test
    void unknownItemFailsLoad()
    {
        Game game = new Game();
        Room roomBefore = game.getCurrentRoom();
        Path file = newTempDir().resolve("bad.txt");
        writeAll(file, "currentRoom pub\nmaxWeight 1000\nbag dragon\n");

        assertFalse(new SaveLoad().load(game, file));
        assertEquals(roomBefore, game.getCurrentRoom());
    }

    /**
     * 不存在的文件应失败且不抛出异常。
     */
    @Test
    void missingFileFails()
    {
        Game game = new Game();

        assertFalse(new SaveLoad().load(game, newTempDir().resolve("absent.txt")));
    }

    /**
     * 在构建输出目录下创建一个临时目录并登记。
     *
     * @return 新建的临时目录路径。
     */
    private Path newTempDir()
    {
        Path dir = Path.of("target", "saveload-" + UUID.randomUUID());
        try {
            Files.createDirectories(dir);
        }
        catch (IOException e) {
            throw new IllegalStateException(e);
        }
        tempDirs.add(dir);
        return dir;
    }

    /**
     * 删除一个目录及其全部内容。
     *
     * @param dir 待删除的目录。
     */
    private void deleteRecursively(Path dir)
    {
        try {
            Files.walk(dir)
                    .sorted(Comparator.reverseOrder())
                    .forEach(path -> {
                        try {
                            Files.delete(path);
                        }
                        catch (IOException ignored) {
                            // 删除失败不影响测试结论
                        }
                    });
        }
        catch (IOException ignored) {
            // 目录不存在时无需清理
        }
    }

    /**
     * 读取文本文件的全部内容。
     *
     * @param path 文件路径。
     * @return 文件文本内容。
     */
    private String readAll(Path path)
    {
        try {
            return Files.readString(path);
        }
        catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    /**
     * 向文本文件写入全部内容。
     *
     * @param path 文件路径。
     * @param text 待写入的文本。
     */
    private void writeAll(Path path, String text)
    {
        try {
            Files.writeString(path, text);
        }
        catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }
}
