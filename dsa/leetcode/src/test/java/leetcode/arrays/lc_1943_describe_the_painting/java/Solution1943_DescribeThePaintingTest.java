package leetcode.arrays.lc_1943_describe_the_painting.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1943_DescribeThePainting}.
 * Problem: Describe the Painting - https://leetcode.com/problems/describe-the-painting/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1943_DescribeThePaintingTest {

    private final Solution1943_DescribeThePainting solution = new Solution1943_DescribeThePainting();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  segments = [[1,4,5],[4,7,7],[1,7,9]]
        // Output: [[1,4,14],[4,7,16]]
        int[][] segments = new int[][]{{1, 4, 5}, {4, 7, 7}, {1, 7, 9}};
        List<List<Long>> expected = List.of(List.of(1L, 4L, 14L), List.of(4L, 7L, 16L));

        List<List<Long>> actual = solution.splitPainting(segments);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  segments = [[1,7,9],[6,8,15],[8,10,7]]
        // Output: [[1,6,9],[6,7,24],[7,8,15],[8,10,7]]
        int[][] segments = new int[][]{{1, 7, 9}, {6, 8, 15}, {8, 10, 7}};
        List<List<Long>> expected = List.of(List.of(1L, 6L, 9L), List.of(6L, 7L, 24L), List.of(7L, 8L, 15L), List.of(8L, 10L, 7L));

        List<List<Long>> actual = solution.splitPainting(segments);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  segments = [[1,4,5],[1,4,7],[4,7,1],[4,7,11]]
        // Output: [[1,4,12],[4,7,12]]
        int[][] segments = new int[][]{{1, 4, 5}, {1, 4, 7}, {4, 7, 1}, {4, 7, 11}};
        List<List<Long>> expected = List.of(List.of(1L, 4L, 12L), List.of(4L, 7L, 12L));

        List<List<Long>> actual = solution.splitPainting(segments);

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
