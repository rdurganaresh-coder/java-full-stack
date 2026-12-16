package leetcode.matrix.lc_3044_most_frequent_prime.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3044_MostFrequentPrime}.
 * Problem: Most Frequent Prime - https://leetcode.com/problems/most-frequent-prime/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3044_MostFrequentPrimeTest {

    private final Solution3044_MostFrequentPrime solution = new Solution3044_MostFrequentPrime();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mat = [[1,1],[9,9],[1,1]]
        // Output: 19
        int[][] mat = new int[][]{{1, 1}, {9, 9}, {1, 1}};
        int expected = 19;

        int actual = solution.mostFrequentPrime(mat);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mat = [[7]]
        // Output: -1
        int[][] mat = new int[][]{{7}};
        int expected = -1;

        int actual = solution.mostFrequentPrime(mat);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  mat = [[9,7,8],[4,6,5],[2,8,6]]
        // Output: 97
        int[][] mat = new int[][]{{9, 7, 8}, {4, 6, 5}, {2, 8, 6}};
        int expected = 97;

        int actual = solution.mostFrequentPrime(mat);

        assertEquals(expected, actual);
    }
}
