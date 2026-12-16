package leetcode.arrays.lc_0605_can_place_flowers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0605_CanPlaceFlowers_Approach3}.
 * Problem: Can Place Flowers - https://leetcode.com/problems/can-place-flowers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0605_CanPlaceFlowers_Approach3Test {

    private final Solution0605_CanPlaceFlowers_Approach3 solution = new Solution0605_CanPlaceFlowers_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  flowerbed = [1,0,0,0,1], n = 1
        // Output: true
        int[] flowerbed = new int[]{1, 0, 0, 0, 1};
        int n = 1;
        boolean expected = true;

        boolean actual = solution.canPlaceFlowers(flowerbed, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  flowerbed = [1,0,0,0,1], n = 2
        // Output: false
        int[] flowerbed = new int[]{1, 0, 0, 0, 1};
        int n = 2;
        boolean expected = false;

        boolean actual = solution.canPlaceFlowers(flowerbed, n);

        assertEquals(expected, actual);
    }
}
