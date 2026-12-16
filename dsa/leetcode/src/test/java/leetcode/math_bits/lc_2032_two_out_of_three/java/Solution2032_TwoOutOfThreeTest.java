package leetcode.math_bits.lc_2032_two_out_of_three.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.lang.reflect.Array;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2032_TwoOutOfThree}.
 * Problem: Two Out of Three - https://leetcode.com/problems/two-out-of-three/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2032_TwoOutOfThreeTest {

    private final Solution2032_TwoOutOfThree solution = new Solution2032_TwoOutOfThree();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,1,3,2], nums2 = [2,3], nums3 = [3]
        // Output: [3,2]
        int[] nums1 = new int[]{1, 1, 3, 2};
        int[] nums2 = new int[]{2, 3};
        int[] nums3 = new int[]{3};
        List<Integer> expected = List.of(3, 2);

        List<Integer> actual = solution.twoOutOfThree(nums1, nums2, nums3);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [3,1], nums2 = [2,3], nums3 = [1,2]
        // Output: [2,3,1]
        int[] nums1 = new int[]{3, 1};
        int[] nums2 = new int[]{2, 3};
        int[] nums3 = new int[]{1, 2};
        List<Integer> expected = List.of(2, 3, 1);

        List<Integer> actual = solution.twoOutOfThree(nums1, nums2, nums3);

        assertSameElements(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [1,2,2], nums2 = [4,3,3], nums3 = [5]
        // Output: []
        int[] nums1 = new int[]{1, 2, 2};
        int[] nums2 = new int[]{4, 3, 3};
        int[] nums3 = new int[]{5};
        List<Integer> expected = List.of();

        List<Integer> actual = solution.twoOutOfThree(nums1, nums2, nums3);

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
