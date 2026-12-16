package leetcode.matrix.lc_1222_queens_that_can_attack_the_king.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1222_QueensThatCanAttackTheKing}.
 * Problem: Queens That Can Attack the King - https://leetcode.com/problems/queens-that-can-attack-the-king/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1222_QueensThatCanAttackTheKingTest {

    private final Solution1222_QueensThatCanAttackTheKing solution = new Solution1222_QueensThatCanAttackTheKing();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  queens = [[0,1],[1,0],[4,0],[0,4],[3,3],[2,4]], king = [0,0]
        // Output: [[0,1],[1,0],[3,3]]
        int[][] queens = new int[][]{{0, 1}, {1, 0}, {4, 0}, {0, 4}, {3, 3}, {2, 4}};
        int[] king = new int[]{0, 0};
        List<List<Integer>> expected = List.of(List.of(0, 1), List.of(1, 0), List.of(3, 3));

        List<List<Integer>> actual = solution.queensAttacktheKing(queens, king);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  queens = [[0,0],[1,1],[2,2],[3,4],[3,5],[4,4],[4,5]], king = [3,3]
        // Output: [[2,2],[3,4],[4,4]]
        int[][] queens = new int[][]{{0, 0}, {1, 1}, {2, 2}, {3, 4}, {3, 5}, {4, 4}, {4, 5}};
        int[] king = new int[]{3, 3};
        List<List<Integer>> expected = List.of(List.of(2, 2), List.of(3, 4), List.of(4, 4));

        List<List<Integer>> actual = solution.queensAttacktheKing(queens, king);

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
