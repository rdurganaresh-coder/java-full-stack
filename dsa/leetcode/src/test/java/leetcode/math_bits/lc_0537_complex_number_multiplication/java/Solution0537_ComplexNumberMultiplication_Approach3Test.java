package leetcode.math_bits.lc_0537_complex_number_multiplication.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0537_ComplexNumberMultiplication_Approach3}.
 * Problem: Complex Number Multiplication - https://leetcode.com/problems/complex-number-multiplication/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0537_ComplexNumberMultiplication_Approach3Test {

    private final Solution0537_ComplexNumberMultiplication_Approach3 solution = new Solution0537_ComplexNumberMultiplication_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num1 = "1+1i", num2 = "1+1i"
        // Output: "0+2i"
        String num1 = "1+1i";
        String num2 = "1+1i";
        String expected = "0+2i";

        String actual = solution.complexNumberMultiply(num1, num2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num1 = "1+-1i", num2 = "1+-1i"
        // Output: "0+-2i"
        String num1 = "1+-1i";
        String num2 = "1+-1i";
        String expected = "0+-2i";

        String actual = solution.complexNumberMultiply(num1, num2);

        assertEquals(expected, actual);
    }
}
