package leetcode.heaps.lc_2611_mice_and_cheese.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2611_MiceAndCheese}.
 * Problem: Mice and Cheese - https://leetcode.com/problems/mice-and-cheese/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2611_MiceAndCheeseTest {

    private final Solution2611_MiceAndCheese solution = new Solution2611_MiceAndCheese();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  reward1 = [1,1,3,4], reward2 = [4,4,1,1], k = 2
        // Output: 15
        int[] reward1 = new int[]{1, 1, 3, 4};
        int[] reward2 = new int[]{4, 4, 1, 1};
        int k = 2;
        int expected = 15;

        int actual = solution.miceAndCheese(reward1, reward2, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  reward1 = [1,1], reward2 = [1,1], k = 2
        // Output: 2
        int[] reward1 = new int[]{1, 1};
        int[] reward2 = new int[]{1, 1};
        int k = 2;
        int expected = 2;

        int actual = solution.miceAndCheese(reward1, reward2, k);

        assertEquals(expected, actual);
    }
}
