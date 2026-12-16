package leetcode.math_bits.lc_2217_find_palindrome_with_fixed_length.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2217_FindPalindromeWithFixedLength}.
 * Problem: Find Palindrome With Fixed Length - https://leetcode.com/problems/find-palindrome-with-fixed-length/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2217_FindPalindromeWithFixedLengthTest {

    private final Solution2217_FindPalindromeWithFixedLength solution = new Solution2217_FindPalindromeWithFixedLength();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  queries = [1,2,3,4,5,90], intLength = 3
        // Output: [101,111,121,131,141,999]
        int[] queries = new int[]{1, 2, 3, 4, 5, 90};
        int intLength = 3;
        long[] expected = new long[]{101L, 111L, 121L, 131L, 141L, 999L};

        long[] actual = solution.kthPalindrome(queries, intLength);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  queries = [2,4,6], intLength = 4
        // Output: [1111,1331,1551]
        int[] queries = new int[]{2, 4, 6};
        int intLength = 4;
        long[] expected = new long[]{1111L, 1331L, 1551L};

        long[] actual = solution.kthPalindrome(queries, intLength);

        assertArrayEquals(expected, actual);
    }
}
