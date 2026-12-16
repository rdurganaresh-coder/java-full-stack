package leetcode.math_bits.lc_2575_find_the_divisibility_array_of_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2575_FindTheDivisibilityArrayOfAString}.
 * Problem: Find the Divisibility Array of a String - https://leetcode.com/problems/find-the-divisibility-array-of-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2575_FindTheDivisibilityArrayOfAStringTest {

    private final Solution2575_FindTheDivisibilityArrayOfAString solution = new Solution2575_FindTheDivisibilityArrayOfAString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "998244353", m = 3
        // Output: [1,1,0,0,0,1,1,0,0]
        String word = "998244353";
        int m = 3;
        int[] expected = new int[]{1, 1, 0, 0, 0, 1, 1, 0, 0};

        int[] actual = solution.divisibilityArray(word, m);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "1010", m = 10
        // Output: [0,1,0,1]
        String word = "1010";
        int m = 10;
        int[] expected = new int[]{0, 1, 0, 1};

        int[] actual = solution.divisibilityArray(word, m);

        assertArrayEquals(expected, actual);
    }
}
