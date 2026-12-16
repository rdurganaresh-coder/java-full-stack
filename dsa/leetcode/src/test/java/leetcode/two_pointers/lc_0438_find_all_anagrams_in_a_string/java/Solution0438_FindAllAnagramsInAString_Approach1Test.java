package leetcode.two_pointers.lc_0438_find_all_anagrams_in_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0438_FindAllAnagramsInAString_Approach1}.
 * Problem: Find All Anagrams in a String - https://leetcode.com/problems/find-all-anagrams-in-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0438_FindAllAnagramsInAString_Approach1Test {

    private final Solution0438_FindAllAnagramsInAString_Approach1 solution = new Solution0438_FindAllAnagramsInAString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "cbaebabacd", p = "abc"
        // Output: [0,6]
        String s = "cbaebabacd";
        String p = "abc";
        List<Integer> expected = List.of(0, 6);

        List<Integer> actual = solution.findAnagrams(s, p);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abab", p = "ab"
        // Output: [0,1,2]
        String s = "abab";
        String p = "ab";
        List<Integer> expected = List.of(0, 1, 2);

        List<Integer> actual = solution.findAnagrams(s, p);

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
