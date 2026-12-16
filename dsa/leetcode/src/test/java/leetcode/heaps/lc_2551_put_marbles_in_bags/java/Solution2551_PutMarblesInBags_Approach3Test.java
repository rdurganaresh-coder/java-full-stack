package leetcode.heaps.lc_2551_put_marbles_in_bags.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2551_PutMarblesInBags_Approach3}.
 * Problem: Put Marbles in Bags - https://leetcode.com/problems/put-marbles-in-bags/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2551_PutMarblesInBags_Approach3Test {

    private final Solution2551_PutMarblesInBags_Approach3 solution = new Solution2551_PutMarblesInBags_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  weights = [1,3,5,1], k = 2
        // Output: 4
        int[] weights = new int[]{1, 3, 5, 1};
        int k = 2;
        long expected = 4L;

        long actual = solution.putMarbles(weights, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  weights = [1, 3], k = 2
        // Output: 0
        int[] weights = new int[]{1, 3};
        int k = 2;
        long expected = 0L;

        long actual = solution.putMarbles(weights, k);

        assertEquals(expected, actual);
    }
}
