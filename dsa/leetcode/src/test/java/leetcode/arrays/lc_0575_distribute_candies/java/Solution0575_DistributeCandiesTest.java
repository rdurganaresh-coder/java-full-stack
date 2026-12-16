package leetcode.arrays.lc_0575_distribute_candies.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0575_DistributeCandies}.
 * Problem: Distribute Candies - https://leetcode.com/problems/distribute-candies/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0575_DistributeCandiesTest {

    private final Solution0575_DistributeCandies solution = new Solution0575_DistributeCandies();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  candyType = [1,1,2,2,3,3]
        // Output: 3
        int[] candyType = new int[]{1, 1, 2, 2, 3, 3};
        int expected = 3;

        int actual = solution.distributeCandies(candyType);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  candyType = [1,1,2,3]
        // Output: 2
        int[] candyType = new int[]{1, 1, 2, 3};
        int expected = 2;

        int actual = solution.distributeCandies(candyType);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  candyType = [6,6,6,6]
        // Output: 1
        int[] candyType = new int[]{6, 6, 6, 6};
        int expected = 1;

        int actual = solution.distributeCandies(candyType);

        assertEquals(expected, actual);
    }
}
