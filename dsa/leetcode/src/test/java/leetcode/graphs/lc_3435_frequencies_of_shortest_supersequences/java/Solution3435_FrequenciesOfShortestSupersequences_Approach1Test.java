package leetcode.graphs.lc_3435_frequencies_of_shortest_supersequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3435_FrequenciesOfShortestSupersequences_Approach1}.
 * Problem: Frequencies of Shortest Supersequences - https://leetcode.com/problems/frequencies-of-shortest-supersequences/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution3435_FrequenciesOfShortestSupersequences_Approach1Test {

    private final Solution3435_FrequenciesOfShortestSupersequences_Approach1 solution = new Solution3435_FrequenciesOfShortestSupersequences_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["ab","ba"]
        // Output: [[1,2,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0],[2,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]]
        String[] words = new String[]{"ab", "ba"};
        List<List<Integer>> expected = List.of(List.of(1, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0), List.of(2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0));

        List<List<Integer>> actual = solution.supersequences(words);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["aa","ac"]
        // Output: [[2,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]]
        String[] words = new String[]{"aa", "ac"};
        List<List<Integer>> expected = List.of(List.of(2, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0));

        List<List<Integer>> actual = solution.supersequences(words);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["aa","bb","cc"]
        // Output: [[2,2,2,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]]
        String[] words = new String[]{"aa", "bb", "cc"};
        List<List<Integer>> expected = List.of(List.of(2, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0));

        List<List<Integer>> actual = solution.supersequences(words);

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
