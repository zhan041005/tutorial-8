package testingTutorial;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestEqualsAndHashcode {

    /* ---------- Lecturer 契约失败测试 ---------- */
    @Test
    void lecturerEqualsImpliesSameHashCode() {
        Lecturer l1 = new Lecturer(1, "Alice", "Smith");
        Lecturer l2 = new Lecturer(1, "Alice", "Brown");   // name 不同

        assertEquals(l1, l2, "Lecturer 只比较 id 和 firstName，应相等");
        assertEquals(l1.hashCode(), l2.hashCode(),
                "相等对象 hashCode 必须相同，否则契约被破坏！");
    }

    /* ---------- Student 契约通过测试 ---------- */
    @Test
    void studentEqualsImpliesSameHashCode() {
        Student s1 = new Student(101, "Bob", "Johnson");
        Student s2 = new Student(101, "Bob", "Johnson");

        assertEquals(s1, s2, "两对象相等");
        assertEquals(s1.hashCode(), s2.hashCode(), "相等对象 hashCode 必须相同");
    }
}