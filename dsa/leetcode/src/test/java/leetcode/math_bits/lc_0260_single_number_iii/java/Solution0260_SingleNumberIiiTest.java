package leetcode.math_bits.lc_0260_single_number_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0260_SingleNumberIii}.
 * Problem: Single Number III - https://leetcode.com/problems/single-number-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0260_SingleNumberIiiTest {

    private final Solution0260_SingleNumberIii solution = new Solution0260_SingleNumberIii();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1,3,2,5]
        // Output: [3,5]
        int[] nums = new int[]{1, 2, 1, 3, 2, 5};
        int[] expected = new int[]{3, 5};

        int[] actual = solution.singleNumber(nums);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1,0]
        // Output: [-1,0]
        int[] nums = new int[]{-1, 0};
        int[] expected = new int[]{-1, 0};

        int[] actual = solution.singleNumber(nums);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [0,1]
        // Output: [1,0]
        int[] nums = new int[]{0, 1};
        int[] expected = new int[]{1, 0};

        int[] actual = solution.singleNumber(nums);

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
