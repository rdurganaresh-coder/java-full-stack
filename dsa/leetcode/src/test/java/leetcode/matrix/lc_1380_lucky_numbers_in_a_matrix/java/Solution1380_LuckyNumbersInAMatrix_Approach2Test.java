package leetcode.matrix.lc_1380_lucky_numbers_in_a_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1380_LuckyNumbersInAMatrix_Approach2}.
 * Problem: Lucky Numbers in a Matrix - https://leetcode.com/problems/lucky-numbers-in-a-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1380_LuckyNumbersInAMatrix_Approach2Test {

    private final Solution1380_LuckyNumbersInAMatrix_Approach2 solution = new Solution1380_LuckyNumbersInAMatrix_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[3,7,8],[9,11,13],[15,16,17]]
        // Output: [15]
        int[][] matrix = new int[][]{{3, 7, 8}, {9, 11, 13}, {15, 16, 17}};
        List<Integer> expected = List.of(15);

        List<Integer> actual = solution.luckyNumbers(matrix);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[1,10,4,2],[9,3,8,7],[15,16,17,12]]
        // Output: [12]
        int[][] matrix = new int[][]{{1, 10, 4, 2}, {9, 3, 8, 7}, {15, 16, 17, 12}};
        List<Integer> expected = List.of(12);

        List<Integer> actual = solution.luckyNumbers(matrix);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  matrix = [[7,8],[1,2]]
        // Output: [7]
        int[][] matrix = new int[][]{{7, 8}, {1, 2}};
        List<Integer> expected = List.of(7);

        List<Integer> actual = solution.luckyNumbers(matrix);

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
