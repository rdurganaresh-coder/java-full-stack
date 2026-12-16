package leetcode.dp.lc_1220_count_vowels_permutation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1220_CountVowelsPermutation}.
 * Problem: Count Vowels Permutation - https://leetcode.com/problems/count-vowels-permutation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1220_CountVowelsPermutationTest {

    private final Solution1220_CountVowelsPermutation solution = new Solution1220_CountVowelsPermutation();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1
        // Output: 5
        int n = 1;
        int expected = 5;

        int actual = solution.countVowelPermutation(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: 10
        int n = 2;
        int expected = 10;

        int actual = solution.countVowelPermutation(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5
        // Output: 68
        int n = 5;
        int expected = 68;

        int actual = solution.countVowelPermutation(n);

        assertEquals(expected, actual);
    }
}
