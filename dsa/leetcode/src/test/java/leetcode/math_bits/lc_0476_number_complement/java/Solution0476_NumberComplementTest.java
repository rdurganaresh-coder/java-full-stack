package leetcode.math_bits.lc_0476_number_complement.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0476_NumberComplement}.
 * Problem: Number Complement - https://leetcode.com/problems/number-complement/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0476_NumberComplementTest {

    private final Solution0476_NumberComplement solution = new Solution0476_NumberComplement();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 5
        // Output: 2
        int num = 5;
        int expected = 2;

        int actual = solution.findComplement(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 1
        // Output: 0
        int num = 1;
        int expected = 0;

        int actual = solution.findComplement(num);

        assertEquals(expected, actual);
    }
}
