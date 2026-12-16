package leetcode.dp.lc_3041_maximize_consecutive_elements_in_an_array_after_modification.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2}.
 * Problem: Maximize Consecutive Elements in an Array After Modification - https://leetcode.com/problems/maximize-consecutive-elements-in-an-array-after-modification/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2Test {

    private final Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2 solution = new Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,5,1,1]
        // Output: 3
        int[] nums = new int[]{2, 1, 5, 1, 1};
        int expected = 3;

        int actual = solution.maxSelectedElements(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,4,7,10]
        // Output: 1
        int[] nums = new int[]{1, 4, 7, 10};
        int expected = 1;

        int actual = solution.maxSelectedElements(nums);

        assertEquals(expected, actual);
    }
}
