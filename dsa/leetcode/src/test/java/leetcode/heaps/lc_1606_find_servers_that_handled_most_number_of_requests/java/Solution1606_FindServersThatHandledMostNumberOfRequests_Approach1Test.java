package leetcode.heaps.lc_1606_find_servers_that_handled_most_number_of_requests.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1}.
 * Problem: Find Servers That Handled Most Number of Requests - https://leetcode.com/problems/find-servers-that-handled-most-number-of-requests/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1Test {

    private final Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1 solution = new Solution1606_FindServersThatHandledMostNumberOfRequests_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  k = 3, arrival = [1,2,3,4,5], load = [5,2,3,3,3]
        // Output: [1]
        int k = 3;
        int[] arrival = new int[]{1, 2, 3, 4, 5};
        int[] load = new int[]{5, 2, 3, 3, 3};
        List<Integer> expected = List.of(1);

        List<Integer> actual = solution.busiestServers(k, arrival, load);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  k = 3, arrival = [1,2,3,4], load = [1,2,1,2]
        // Output: [0]
        int k = 3;
        int[] arrival = new int[]{1, 2, 3, 4};
        int[] load = new int[]{1, 2, 1, 2};
        List<Integer> expected = List.of(0);

        List<Integer> actual = solution.busiestServers(k, arrival, load);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  k = 3, arrival = [1,2,3], load = [10,12,11]
        // Output: [0,1,2]
        int k = 3;
        int[] arrival = new int[]{1, 2, 3};
        int[] load = new int[]{10, 12, 11};
        List<Integer> expected = List.of(0, 1, 2);

        List<Integer> actual = solution.busiestServers(k, arrival, load);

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
