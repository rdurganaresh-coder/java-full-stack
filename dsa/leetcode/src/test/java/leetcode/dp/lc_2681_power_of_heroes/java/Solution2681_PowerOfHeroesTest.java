package leetcode.dp.lc_2681_power_of_heroes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2681_PowerOfHeroes}.
 * Problem: Power of Heroes - https://leetcode.com/problems/power-of-heroes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2681_PowerOfHeroesTest {

    private final Solution2681_PowerOfHeroes solution = new Solution2681_PowerOfHeroes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,4]
        // Output: 141
        int[] nums = new int[]{2, 1, 4};
        int expected = 141;

        int actual = solution.sumOfPower(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1]
        // Output: 7
        int[] nums = new int[]{1, 1, 1};
        int expected = 7;

        int actual = solution.sumOfPower(nums);

        assertEquals(expected, actual);
    }
}
