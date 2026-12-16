package leetcode.strings.lc_0890_find_and_replace_pattern.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0890_FindAndReplacePattern}.
 * Problem: Find and Replace Pattern - https://leetcode.com/problems/find-and-replace-pattern/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0890_FindAndReplacePatternTest {

    private final Solution0890_FindAndReplacePattern solution = new Solution0890_FindAndReplacePattern();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["abc","deq","mee","aqq","dkd","ccc"], pattern = "abb"
        // Output: ["mee","aqq"]
        String[] words = new String[]{"abc", "deq", "mee", "aqq", "dkd", "ccc"};
        String pattern = "abb";
        List<String> expected = List.of("mee", "aqq");

        List<String> actual = solution.findAndReplacePattern(words, pattern);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["a","b","c"], pattern = "a"
        // Output: ["a","b","c"]
        String[] words = new String[]{"a", "b", "c"};
        String pattern = "a";
        List<String> expected = List.of("a", "b", "c");

        List<String> actual = solution.findAndReplacePattern(words, pattern);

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
