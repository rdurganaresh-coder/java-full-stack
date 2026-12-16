package leetcode.matrix.lc_1030_matrix_cells_in_distance_order.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1030_MatrixCellsInDistanceOrder_Approach2}.
 * Problem: Matrix Cells in Distance Order - https://leetcode.com/problems/matrix-cells-in-distance-order/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1030_MatrixCellsInDistanceOrder_Approach2Test {

    private final Solution1030_MatrixCellsInDistanceOrder_Approach2 solution = new Solution1030_MatrixCellsInDistanceOrder_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rows = 1, cols = 2, rCenter = 0, cCenter = 0
        // Output: [[0,0],[0,1]]
        int rows = 1;
        int cols = 2;
        int rCenter = 0;
        int cCenter = 0;
        int[][] expected = new int[][]{{0, 0}, {0, 1}};

        int[][] actual = solution.allCellsDistOrder(rows, cols, rCenter, cCenter);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rows = 2, cols = 2, rCenter = 0, cCenter = 1
        // Output: [[0,1],[0,0],[1,1],[1,0]]
        int rows = 2;
        int cols = 2;
        int rCenter = 0;
        int cCenter = 1;
        int[][] expected = new int[][]{{0, 1}, {0, 0}, {1, 1}, {1, 0}};

        int[][] actual = solution.allCellsDistOrder(rows, cols, rCenter, cCenter);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  rows = 2, cols = 3, rCenter = 1, cCenter = 2
        // Output: [[1,2],[0,2],[1,1],[0,1],[1,0],[0,0]]
        int rows = 2;
        int cols = 3;
        int rCenter = 1;
        int cCenter = 2;
        int[][] expected = new int[][]{{1, 2}, {0, 2}, {1, 1}, {0, 1}, {1, 0}, {0, 0}};

        int[][] actual = solution.allCellsDistOrder(rows, cols, rCenter, cCenter);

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
