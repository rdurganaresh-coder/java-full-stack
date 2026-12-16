package leetcode.dp.lc_2999_count_the_number_of_powerful_integers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2999_CountTheNumberOfPowerfulIntegers_Approach3}.
 * Problem: Count the Number of Powerful Integers - https://leetcode.com/problems/count-the-number-of-powerful-integers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2999_CountTheNumberOfPowerfulIntegers_Approach3Test {

    private final Solution2999_CountTheNumberOfPowerfulIntegers_Approach3 solution = new Solution2999_CountTheNumberOfPowerfulIntegers_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  start = 1, finish = 6000, limit = 4, s = "124"
        // Output: 5
        long rangeStart = 1L;
        long rangeEnd = 6000L;
        int chakraLimit = 4;
        String clanSymbolSuffix = "124";
        long expected = 5L;

        long actual = solution.numberOfPowerfulInt(rangeStart, rangeEnd, chakraLimit, clanSymbolSuffix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  start = 15, finish = 215, limit = 6, s = "10"
        // Output: 2
        long rangeStart = 15L;
        long rangeEnd = 215L;
        int chakraLimit = 6;
        String clanSymbolSuffix = "10";
        long expected = 2L;

        long actual = solution.numberOfPowerfulInt(rangeStart, rangeEnd, chakraLimit, clanSymbolSuffix);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  start = 1000, finish = 2000, limit = 4, s = "3000"
        // Output: 0
        long rangeStart = 1000L;
        long rangeEnd = 2000L;
        int chakraLimit = 4;
        String clanSymbolSuffix = "3000";
        long expected = 0L;

        long actual = solution.numberOfPowerfulInt(rangeStart, rangeEnd, chakraLimit, clanSymbolSuffix);

        assertEquals(expected, actual);
    }
}
