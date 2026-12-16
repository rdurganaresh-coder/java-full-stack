package leetcode.math_bits.lc_3289_the_two_sneaky_numbers_of_digitville.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3}.
 * Problem: The Two Sneaky Numbers of Digitville - https://leetcode.com/problems/the-two-sneaky-numbers-of-digitville/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3Test {

    private final Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3 solution = new Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,1,0]
        // Output: [0,1]
        int[] nums = new int[]{0, 1, 1, 0};
        int[] expected = new int[]{0, 1};

        int[] actual = solution.getSneakyNumbers(nums);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,3,2,1,3,2]
        // Output: [2,3]
        int[] nums = new int[]{0, 3, 2, 1, 3, 2};
        int[] expected = new int[]{2, 3};

        int[] actual = solution.getSneakyNumbers(nums);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [7,1,5,4,3,4,6,0,9,5,8,2]
        // Output: [4,5]
        int[] nums = new int[]{7, 1, 5, 4, 3, 4, 6, 0, 9, 5, 8, 2};
        int[] expected = new int[]{4, 5};

        int[] actual = solution.getSneakyNumbers(nums);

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
