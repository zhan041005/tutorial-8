package testingTutorial;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class TestMaps {

    @Test
    void hashMapUsesEquals() {
        Map<String, String> map = new HashMap<>();
        String k1 = new String("Auckland");
        String k2 = new String("Auckland");

        map.put(k1, "sachin");
        assertEquals("sachin", map.get(k2),
                "HashMap 应使用 equals()，k2 应能查到值");
    }

    @Test
    void identityHashMapUsesReference() {
        Map<String, String> map = new IdentityHashMap<>();
        String k1 = new String("Auckland");
        String k2 = new String("Auckland");

        map.put(k1, "sachin");
        assertNull(map.get(k2),
                "IdentityHashMap 应使用 ==，k2 应查不到值");
    }
}
