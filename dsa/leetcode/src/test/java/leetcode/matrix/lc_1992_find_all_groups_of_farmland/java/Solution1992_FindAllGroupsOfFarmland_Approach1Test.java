package leetcode.matrix.lc_1992_find_all_groups_of_farmland.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1992_FindAllGroupsOfFarmland_Approach1}.
 * Problem: Find All Groups of Farmland - https://leetcode.com/problems/find-all-groups-of-farmland/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1992_FindAllGroupsOfFarmland_Approach1Test {

    private final Solution1992_FindAllGroupsOfFarmland_Approach1 solution = new Solution1992_FindAllGroupsOfFarmland_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  land = [[1,0,0],[0,1,1],[0,1,1]]
        // Output: [[0,0,0,0],[1,1,2,2]]
        int[][] land = new int[][]{{1, 0, 0}, {0, 1, 1}, {0, 1, 1}};
        int[][] expected = new int[][]{{0, 0, 0, 0}, {1, 1, 2, 2}};

        int[][] actual = solution.findFarmland(land);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  land = [[1,1],[1,1]]
        // Output: [[0,0,1,1]]
        int[][] land = new int[][]{{1, 1}, {1, 1}};
        int[][] expected = new int[][]{{0, 0, 1, 1}};

        int[][] actual = solution.findFarmland(land);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  land = [[0]]
        // Output: []
        int[][] land = new int[][]{{0}};
        int[][] expected = new int[][]{};

        int[][] actual = solution.findFarmland(land);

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
