package leetcode.strings.lc_1002_find_common_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1002_FindCommonCharacters}.
 * Problem: Find Common Characters - https://leetcode.com/problems/find-common-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1002_FindCommonCharactersTest {

    private final Solution1002_FindCommonCharacters solution = new Solution1002_FindCommonCharacters();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["bella","label","roller"]
        // Output: ["e","l","l"]
        String[] words = new String[]{"bella", "label", "roller"};
        List<String> expected = List.of("e", "l", "l");

        List<String> actual = solution.commonChars(words);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["cool","lock","cook"]
        // Output: ["c","o"]
        String[] words = new String[]{"cool", "lock", "cook"};
        List<String> expected = List.of("c", "o");

        List<String> actual = solution.commonChars(words);

        assertSameElements(expected, actual);
    }

    // ---- helper: "any order" answers. Top-level order is always ignored; if the strict check fails, inner order is ignored too ----
    private static void assertSameElements(Object expected, Object actual) {
        if (canonicalSorted(expected, false).equals(canonicalSorted(actual, false))) return;
        assertEquals(canonicalSorted(expected, true), canonicalSorted(actual, true));
    }

    private static List<String> canonicalSorted(Object container, boolean sortInner) {
        List<String> out = children(container, sortInner);
        Collections.sort(out);
        return out;
    }

    private static List<String> children(Object container, boolean sortInner) {
        List<String> out = new ArrayList<>();
        if (container instanceof Collection) {
            for (Object e : (Collection<?>) container) out.add(canonical(e, sortInner));
        } else if (container != null && container.getClass().isArray()) {
            for (int i = 0; i < Array.getLength(container); i++) out.add(canonical(Array.get(container, i), sortInner));
        }
        return out;
    }

    private static String canonical(Object e, boolean sortInner) {
        if (e instanceof Collection || (e != null && e.getClass().isArray())) {
            List<String> parts = children(e, sortInner);
            if (sortInner) Collections.sort(parts);
            return parts.toString();
        }
        return String.valueOf(e);
    }
}
