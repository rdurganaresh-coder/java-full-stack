package leetcode.matrix.lc_2614_prime_in_diagonal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2614_PrimeInDiagonal_Approach1}.
 * Problem: Prime In Diagonal - https://leetcode.com/problems/prime-in-diagonal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2614_PrimeInDiagonal_Approach1Test {

    private final Solution2614_PrimeInDiagonal_Approach1 solution = new Solution2614_PrimeInDiagonal_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [[1,2,3],[5,6,7],[9,10,11]]
        // Output: 11
        int[][] nums = new int[][]{{1, 2, 3}, {5, 6, 7}, {9, 10, 11}};
        int expected = 11;

        int actual = solution.diagonalPrime(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [[1,2,3],[5,17,7],[9,11,10]]
        // Output: 17
        int[][] nums = new int[][]{{1, 2, 3}, {5, 17, 7}, {9, 11, 10}};
        int expected = 17;

        int actual = solution.diagonalPrime(nums);

        assertEquals(expected, actual);
    }
}
