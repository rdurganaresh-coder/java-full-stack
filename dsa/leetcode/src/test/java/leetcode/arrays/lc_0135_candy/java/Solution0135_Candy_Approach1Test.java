package leetcode.arrays.lc_0135_candy.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0135_Candy_Approach1}.
 * Problem: Candy - https://leetcode.com/problems/candy/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0135_Candy_Approach1Test {

    private final Solution0135_Candy_Approach1 solution = new Solution0135_Candy_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  ratings = [1,0,2]
        // Output: 5
        int[] ratings = new int[]{1, 0, 2};
        int expected = 5;

        int actual = solution.candy(ratings);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  ratings = [1,2,2]
        // Output: 4
        int[] ratings = new int[]{1, 2, 2};
        int expected = 4;

        int actual = solution.candy(ratings);

        assertEquals(expected, actual);
    }
}
