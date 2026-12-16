package leetcode.math_bits.lc_2177_find_three_consecutive_integers_that_sum_to_a_given_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber}.
 * Problem: Find Three Consecutive Integers That Sum to a Given Number - https://leetcode.com/problems/find-three-consecutive-integers-that-sum-to-a-given-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumberTest {

    private final Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber solution = new Solution2177_FindThreeConsecutiveIntegersThatSumToAGivenNumber();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 33
        // Output: [10,11,12]
        long num = 33L;
        long[] expected = new long[]{10L, 11L, 12L};

        long[] actual = solution.sumOfThree(num);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 4
        // Output: []
        long num = 4L;
        long[] expected = new long[]{};

        long[] actual = solution.sumOfThree(num);

        assertArrayEquals(expected, actual);
    }
}
