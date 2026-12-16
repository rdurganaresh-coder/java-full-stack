package leetcode.heaps.lc_1705_maximum_number_of_eaten_apples.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1705_MaximumNumberOfEatenApples}.
 * Problem: Maximum Number of Eaten Apples - https://leetcode.com/problems/maximum-number-of-eaten-apples/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1705_MaximumNumberOfEatenApplesTest {

    private final Solution1705_MaximumNumberOfEatenApples solution = new Solution1705_MaximumNumberOfEatenApples();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  apples = [1,2,3,5,2], days = [3,2,1,4,2]
        // Output: 7
        int[] apples = new int[]{1, 2, 3, 5, 2};
        int[] days = new int[]{3, 2, 1, 4, 2};
        int expected = 7;

        int actual = solution.eatenApples(apples, days);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  apples = [3,0,0,0,0,2], days = [3,0,0,0,0,2]
        // Output: 5
        int[] apples = new int[]{3, 0, 0, 0, 0, 2};
        int[] days = new int[]{3, 0, 0, 0, 0, 2};
        int expected = 5;

        int actual = solution.eatenApples(apples, days);

        assertEquals(expected, actual);
    }
}
