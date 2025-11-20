package testingTutorial;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

public class TestUnmodfiableLists {

    @Test
    void addThrowsException() {
        List<String> original = new ArrayList<>();
        original.add("A");
        List<String> unmod = Collections.unmodifiableList(original);

        assertThrows(UnsupportedOperationException.class,
                () -> unmod.add("B"),
                "unmodifiableList.add() 应抛 UnsupportedOperationException");
    }

    @Test
    void canStillIterate() {
        List<String> original = new ArrayList<>(Arrays.asList("A", "B"));
        List<String> unmod = Collections.unmodifiableList(original);

        List<String> tmp = new ArrayList<>();
        for (String s : unmod) tmp.add(s);
        assertEquals(Arrays.asList("A", "B"), tmp);
    }

    @Test
    void changesInOriginalAreVisible() {
        List<String> original = new ArrayList<>(Arrays.asList("A"));
        List<String> unmod = Collections.unmodifiableList(original);

        original.add("B");          // 修改原列表
        assertEquals(Arrays.asList("A", "B"), unmod,
                "不可修改视图应反映原始列表的变化");
    }
}