package leetcode.strings.lc_1520_maximum_number_of_non_overlapping_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3}.
 * Problem: Maximum Number of Non-Overlapping Substrings - https://leetcode.com/problems/maximum-number-of-non-overlapping-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3Test {

    private final Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3 solution = new Solution1520_MaximumNumberOfNonOverlappingSubstrings_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "adefaddaccc"
        // Output: ["e","f","ccc"]
        String s = "adefaddaccc";
        List<String> expected = List.of("e", "f", "ccc");

        List<String> actual = solution.maxNumOfSubstrings(s);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abbaccd"
        // Output: ["d","bb","cc"]
        String s = "abbaccd";
        List<String> expected = List.of("d", "bb", "cc");

        List<String> actual = solution.maxNumOfSubstrings(s);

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
