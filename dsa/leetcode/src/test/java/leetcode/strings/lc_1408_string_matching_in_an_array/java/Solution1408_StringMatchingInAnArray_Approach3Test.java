package leetcode.strings.lc_1408_string_matching_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1408_StringMatchingInAnArray_Approach3}.
 * Problem: String Matching in an Array - https://leetcode.com/problems/string-matching-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1408_StringMatchingInAnArray_Approach3Test {

    private final Solution1408_StringMatchingInAnArray_Approach3 solution = new Solution1408_StringMatchingInAnArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["mass","as","hero","superhero"]
        // Output: ["as","hero"]
        String[] words = new String[]{"mass", "as", "hero", "superhero"};
        List<String> expected = List.of("as", "hero");

        List<String> actual = solution.stringMatching(words);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["leetcode","et","code"]
        // Output: ["et","code"]
        String[] words = new String[]{"leetcode", "et", "code"};
        List<String> expected = List.of("et", "code");

        List<String> actual = solution.stringMatching(words);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["blue","green","bu"]
        // Output: []
        String[] words = new String[]{"blue", "green", "bu"};
        List<String> expected = List.of();

        List<String> actual = solution.stringMatching(words);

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
