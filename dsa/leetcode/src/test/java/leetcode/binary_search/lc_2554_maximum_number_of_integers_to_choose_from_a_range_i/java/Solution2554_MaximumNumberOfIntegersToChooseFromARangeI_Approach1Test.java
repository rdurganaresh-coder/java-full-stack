package leetcode.binary_search.lc_2554_maximum_number_of_integers_to_choose_from_a_range_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1}.
 * Problem: Maximum Number of Integers to Choose From a Range I - https://leetcode.com/problems/maximum-number-of-integers-to-choose-from-a-range-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1Test {

    private final Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1 solution = new Solution2554_MaximumNumberOfIntegersToChooseFromARangeI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  banned = [1,6,5], n = 5, maxSum = 6
        // Output: 2
        int[] banned = new int[]{1, 6, 5};
        int n = 5;
        int maxSum = 6;
        int expected = 2;

        int actual = solution.maxCount(banned, n, maxSum);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  banned = [1,2,3,4,5,6,7], n = 8, maxSum = 1
        // Output: 0
        int[] banned = new int[]{1, 2, 3, 4, 5, 6, 7};
        int n = 8;
        int maxSum = 1;
        int expected = 0;

        int actual = solution.maxCount(banned, n, maxSum);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  banned = [11], n = 7, maxSum = 50
        // Output: 7
        int[] banned = new int[]{11};
        int n = 7;
        int maxSum = 50;
        int expected = 7;

        int actual = solution.maxCount(banned, n, maxSum);

        assertEquals(expected, actual);
    }
}
