package leetcode.arrays.lc_2092_find_all_people_with_secret.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2092_FindAllPeopleWithSecret_Approach1}.
 * Problem: Find All People With Secret - https://leetcode.com/problems/find-all-people-with-secret/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution2092_FindAllPeopleWithSecret_Approach1Test {

    private final Solution2092_FindAllPeopleWithSecret_Approach1 solution = new Solution2092_FindAllPeopleWithSecret_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6, meetings = [[1,2,5],[2,3,8],[1,5,10]], firstPerson = 1
        // Output: [0,1,2,3,5]
        int n = 6;
        int[][] meetings = new int[][]{{1, 2, 5}, {2, 3, 8}, {1, 5, 10}};
        int firstPerson = 1;
        List<Integer> expected = List.of(0, 1, 2, 3, 5);

        List<Integer> actual = solution.findAllPeople(n, meetings, firstPerson);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, meetings = [[3,1,3],[1,2,2],[0,3,3]], firstPerson = 3
        // Output: [0,1,3]
        int n = 4;
        int[][] meetings = new int[][]{{3, 1, 3}, {1, 2, 2}, {0, 3, 3}};
        int firstPerson = 3;
        List<Integer> expected = List.of(0, 1, 3);

        List<Integer> actual = solution.findAllPeople(n, meetings, firstPerson);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5, meetings = [[3,4,2],[1,2,1],[2,3,1]], firstPerson = 1
        // Output: [0,1,2,3,4]
        int n = 5;
        int[][] meetings = new int[][]{{3, 4, 2}, {1, 2, 1}, {2, 3, 1}};
        int firstPerson = 1;
        List<Integer> expected = List.of(0, 1, 2, 3, 4);

        List<Integer> actual = solution.findAllPeople(n, meetings, firstPerson);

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
