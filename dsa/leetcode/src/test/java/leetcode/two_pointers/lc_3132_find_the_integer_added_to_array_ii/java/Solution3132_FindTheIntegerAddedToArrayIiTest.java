package leetcode.two_pointers.lc_3132_find_the_integer_added_to_array_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3132_FindTheIntegerAddedToArrayIi}.
 * Problem: Find the Integer Added to Array II - https://leetcode.com/problems/find-the-integer-added-to-array-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3132_FindTheIntegerAddedToArrayIiTest {

    private final Solution3132_FindTheIntegerAddedToArrayIi solution = new Solution3132_FindTheIntegerAddedToArrayIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [4,20,16,12,8], nums2 = [14,18,10]
        // Output: -2
        int[] nums1 = new int[]{4, 20, 16, 12, 8};
        int[] nums2 = new int[]{14, 18, 10};
        int expected = -2;

        int actual = solution.minimumAddedInteger(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [3,5,5,3], nums2 = [7,7]
        // Output: 2
        int[] nums1 = new int[]{3, 5, 5, 3};
        int[] nums2 = new int[]{7, 7};
        int expected = 2;

        int actual = solution.minimumAddedInteger(nums1, nums2);

        assertEquals(expected, actual);
    }
}
