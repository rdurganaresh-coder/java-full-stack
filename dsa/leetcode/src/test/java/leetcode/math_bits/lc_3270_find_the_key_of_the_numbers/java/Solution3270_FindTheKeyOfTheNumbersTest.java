package leetcode.math_bits.lc_3270_find_the_key_of_the_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3270_FindTheKeyOfTheNumbers}.
 * Problem: Find the Key of the Numbers - https://leetcode.com/problems/find-the-key-of-the-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3270_FindTheKeyOfTheNumbersTest {

    private final Solution3270_FindTheKeyOfTheNumbers solution = new Solution3270_FindTheKeyOfTheNumbers();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num1 = 1, num2 = 10, num3 = 1000
        // Output: 0
        int num1 = 1;
        int num2 = 10;
        int num3 = 1000;
        int expected = 0;

        int actual = solution.generateKey(num1, num2, num3);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num1 = 987, num2 = 879, num3 = 798
        // Output: 777
        int num1 = 987;
        int num2 = 879;
        int num3 = 798;
        int expected = 777;

        int actual = solution.generateKey(num1, num2, num3);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num1 = 1, num2 = 2, num3 = 3
        // Output: 1
        int num1 = 1;
        int num2 = 2;
        int num3 = 3;
        int expected = 1;

        int actual = solution.generateKey(num1, num2, num3);

        assertEquals(expected, actual);
    }
}
