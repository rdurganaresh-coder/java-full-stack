package leetcode.graphs.lc_1192_critical_connections_in_a_network.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1192_CriticalConnectionsInANetwork}.
 * Problem: Critical Connections in a Network - https://leetcode.com/problems/critical-connections-in-a-network/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1192_CriticalConnectionsInANetworkTest {

    private final Solution1192_CriticalConnectionsInANetwork solution = new Solution1192_CriticalConnectionsInANetwork();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, connections = [[0,1],[1,2],[2,0],[1,3]]
        // Output: [[1,3]]
        int n = 4;
        List<List<Integer>> connections = new ArrayList<>(List.of(List.of(0, 1), List.of(1, 2), List.of(2, 0), List.of(1, 3)));
        List<List<Integer>> expected = List.of(List.of(1, 3));

        List<List<Integer>> actual = solution.criticalConnections(n, connections);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, connections = [[0,1]]
        // Output: [[0,1]]
        int n = 2;
        List<List<Integer>> connections = new ArrayList<>(List.of(List.of(0, 1)));
        List<List<Integer>> expected = List.of(List.of(0, 1));

        List<List<Integer>> actual = solution.criticalConnections(n, connections);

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
