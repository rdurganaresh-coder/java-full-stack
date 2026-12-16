package leetcode.math_bits.lc_0537_complex_number_multiplication.java;

// Problem: Complex Number Multiplication
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/complex-number-multiplication/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #537 - Complex Number Multiplication (Medium)
 *
 * A complex number can be represented as a string on the form "real+imaginaryi" where:
 *
 * - real is the real part and is an integer in the range [-100, 100].
 *
 * - imaginary is the imaginary part and is an integer in the range [-100, 100].
 *
 * - i^2 == -1.
 *
 * Given two complex numbers num1 and num2 as strings, return a string of the complex number that represents
 * their multiplications.
 *
 * Example 1:
 *
 * Input: num1 = "1+1i", num2 = "1+1i"
 * Output: "0+2i"
 * Explanation: (1 + i) * (1 + i) = 1 + i2 + 2 * i = 2i, and you need convert it to the form of 0+2i.
 *
 * Example 2:
 *
 * Input: num1 = "1+-1i", num2 = "1+-1i"
 * Output: "0+-2i"
 * Explanation: (1 - i) * (1 - i) = 1 + i2 - 2 * i = -2i, and you need convert it to the form of 0+-2i.
 *
 * Constraints:
 *
 * - num1 and num2 are valid complex numbers.
 */
public class Solution0537_ComplexNumberMultiplication_Approach1 {

    public String complexNumberMultiply(String a, String b) {
        String x[] = a.split("\\+|i");
        String y[] = b.split("\\+|i");
        int a_real = Integer.parseInt(x[0]);
        int a_img = Integer.parseInt(x[1]);
        int b_real = Integer.parseInt(y[0]);
        int b_img = Integer.parseInt(y[1]);
        return (a_real * b_real - a_img * b_img) + "+" + (a_real * b_img + a_img * b_real) + "i";

    }
}
