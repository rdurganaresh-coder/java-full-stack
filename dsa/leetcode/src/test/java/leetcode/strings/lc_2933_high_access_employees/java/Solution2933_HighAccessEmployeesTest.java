package leetcode.strings.lc_2933_high_access_employees.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2933_HighAccessEmployees}.
 * Problem: High-Access Employees - https://leetcode.com/problems/high-access-employees/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution2933_HighAccessEmployeesTest {

    private final Solution2933_HighAccessEmployees solution = new Solution2933_HighAccessEmployees();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  access_times = [["a","0549"],["b","0457"],["a","0532"],["a","0621"],["b","0540"]]
        // Output: ["a"]
        List<List<String>> access_times = new ArrayList<>(List.of(List.of("a", "0549"), List.of("b", "0457"), List.of("a", "0532"), List.of("a", "0621"), List.of("b", "0540")));
        List<String> expected = List.of("a");

        List<String> actual = solution.findHighAccessEmployees(access_times);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  access_times = [["d","0002"],["c","0808"],["c","0829"],["e","0215"],["d","1508"],["d","1444"],["d","1410"],["c","0809"]]
        // Output: ["c","d"]
        List<List<String>> access_times = new ArrayList<>(List.of(List.of("d", "0002"), List.of("c", "0808"), List.of("c", "0829"), List.of("e", "0215"), List.of("d", "1508"), List.of("d", "1444"), List.of("d", "1410"), List.of("c", "0809")));
        List<String> expected = List.of("c", "d");

        List<String> actual = solution.findHighAccessEmployees(access_times);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  access_times = [["cd","1025"],["ab","1025"],["cd","1046"],["cd","1055"],["ab","1124"],["ab","1120"]]
        // Output: ["ab","cd"]
        List<List<String>> access_times = new ArrayList<>(List.of(List.of("cd", "1025"), List.of("ab", "1025"), List.of("cd", "1046"), List.of("cd", "1055"), List.of("ab", "1124"), List.of("ab", "1120")));
        List<String> expected = List.of("ab", "cd");

        List<String> actual = solution.findHighAccessEmployees(access_times);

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
