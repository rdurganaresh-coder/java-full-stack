package leetcode.math_bits.lc_0587_erect_the_fence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0587_ErectTheFence}.
 * Problem: Erect the Fence - https://leetcode.com/problems/erect-the-fence/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0587_ErectTheFenceTest {

    private final Solution0587_ErectTheFence solution = new Solution0587_ErectTheFence();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  trees = [[1,1],[2,2],[2,0],[2,4],[3,3],[4,2]]
        // Output: [[1,1],[2,0],[4,2],[3,3],[2,4]]
        int[][] trees = new int[][]{{1, 1}, {2, 2}, {2, 0}, {2, 4}, {3, 3}, {4, 2}};
        int[][] expected = new int[][]{{1, 1}, {2, 0}, {4, 2}, {3, 3}, {2, 4}};

        int[][] actual = solution.outerTrees(trees);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  trees = [[1,2],[2,2],[4,2]]
        // Output: [[4,2],[2,2],[1,2]]
        int[][] trees = new int[][]{{1, 2}, {2, 2}, {4, 2}};
        int[][] expected = new int[][]{{4, 2}, {2, 2}, {1, 2}};

        int[][] actual = solution.outerTrees(trees);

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
