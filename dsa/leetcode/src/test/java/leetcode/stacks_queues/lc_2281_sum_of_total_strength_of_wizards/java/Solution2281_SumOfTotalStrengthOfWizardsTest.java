package leetcode.stacks_queues.lc_2281_sum_of_total_strength_of_wizards.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2281_SumOfTotalStrengthOfWizards}.
 * Problem: Sum of Total Strength of Wizards - https://leetcode.com/problems/sum-of-total-strength-of-wizards/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2281_SumOfTotalStrengthOfWizardsTest {

    private final Solution2281_SumOfTotalStrengthOfWizards solution = new Solution2281_SumOfTotalStrengthOfWizards();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  strength = [1,3,1,2]
        // Output: 44
        int[] strength = new int[]{1, 3, 1, 2};
        int expected = 44;

        int actual = solution.totalStrength(strength);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  strength = [5,4,6]
        // Output: 213
        int[] strength = new int[]{5, 4, 6};
        int expected = 213;

        int actual = solution.totalStrength(strength);

        assertEquals(expected, actual);
    }
}
