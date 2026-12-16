package leetcode.heaps.lc_0973_k_closest_points_to_origin.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0973_KClosestPointsToOrigin}.
 * Problem: K Closest Points to Origin - https://leetcode.com/problems/k-closest-points-to-origin/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0973_KClosestPointsToOriginTest {

    private final Solution0973_KClosestPointsToOrigin solution = new Solution0973_KClosestPointsToOrigin();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[1,3],[-2,2]], k = 1
        // Output: [[-2,2]]
        int[][] points = new int[][]{{1, 3}, {-2, 2}};
        int k = 1;
        int[][] expected = new int[][]{{-2, 2}};

        int[][] actual = solution.kClosest(points, k);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[3,3],[5,-1],[-2,4]], k = 2
        // Output: [[3,3],[-2,4]]
        int[][] points = new int[][]{{3, 3}, {5, -1}, {-2, 4}};
        int k = 2;
        int[][] expected = new int[][]{{3, 3}, {-2, 4}};

        int[][] actual = solution.kClosest(points, k);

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
