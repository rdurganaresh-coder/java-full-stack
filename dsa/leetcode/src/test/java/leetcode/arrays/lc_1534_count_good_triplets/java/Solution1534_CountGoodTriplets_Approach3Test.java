package leetcode.arrays.lc_1534_count_good_triplets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1534_CountGoodTriplets_Approach3}.
 * Problem: Count Good Triplets - https://leetcode.com/problems/count-good-triplets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1534_CountGoodTriplets_Approach3Test {

    private final Solution1534_CountGoodTriplets_Approach3 solution = new Solution1534_CountGoodTriplets_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [3,0,1,1,9,7], a = 7, b = 2, c = 3
        // Output: 4
        int[] arr = new int[]{3, 0, 1, 1, 9, 7};
        int a = 7;
        int b = 2;
        int c = 3;
        int expected = 4;

        int actual = solution.countGoodTriplets(arr, a, b, c);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,1,2,2,3], a = 0, b = 0, c = 1
        // Output: 0
        int[] arr = new int[]{1, 1, 2, 2, 3};
        int a = 0;
        int b = 0;
        int c = 1;
        int expected = 0;

        int actual = solution.countGoodTriplets(arr, a, b, c);

        assertEquals(expected, actual);
    }
}
