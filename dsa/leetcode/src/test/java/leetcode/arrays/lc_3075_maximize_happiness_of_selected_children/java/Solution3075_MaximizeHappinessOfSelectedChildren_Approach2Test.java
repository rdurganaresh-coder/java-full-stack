package leetcode.arrays.lc_3075_maximize_happiness_of_selected_children.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3075_MaximizeHappinessOfSelectedChildren_Approach2}.
 * Problem: Maximize Happiness of Selected Children - https://leetcode.com/problems/maximize-happiness-of-selected-children/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3075_MaximizeHappinessOfSelectedChildren_Approach2Test {

    private final Solution3075_MaximizeHappinessOfSelectedChildren_Approach2 solution = new Solution3075_MaximizeHappinessOfSelectedChildren_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  happiness = [1,2,3], k = 2
        // Output: 4
        int[] happiness = new int[]{1, 2, 3};
        int k = 2;
        long expected = 4L;

        long actual = solution.maximumHappinessSum(happiness, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  happiness = [1,1,1,1], k = 2
        // Output: 1
        int[] happiness = new int[]{1, 1, 1, 1};
        int k = 2;
        long expected = 1L;

        long actual = solution.maximumHappinessSum(happiness, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  happiness = [2,3,4,5], k = 1
        // Output: 5
        int[] happiness = new int[]{2, 3, 4, 5};
        int k = 1;
        long expected = 5L;

        long actual = solution.maximumHappinessSum(happiness, k);

        assertEquals(expected, actual);
    }
}
