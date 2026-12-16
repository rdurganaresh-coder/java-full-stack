package leetcode.math_bits.lc_0537_complex_number_multiplication.java;

// Problem: Complex Number Multiplication
// Approach 2/3: Easy solution | 100% beats using string manipulation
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
public class Solution0537_ComplexNumberMultiplication_Approach2 {
    public String complexNumberMultiply(String num1, String num2) {
        int plusPos1 = num1.indexOf('+');
        int r1 = Integer.parseInt(num1.substring(0, plusPos1));
        int i1 = Integer.parseInt(num1.substring(plusPos1 + 1, num1.length() - 1));

        int plusPos2 = num2.indexOf('+');
        int r2 = Integer.parseInt(num2.substring(0, plusPos2));
        int i2 = Integer.parseInt(num2.substring(plusPos2 + 1, num2.length() - 1));

        int realPart = r1 * r2 - i1 * i2;
        int imagPart = r1 * i2 + r2 * i1;

        return realPart + "+" + imagPart + "i";
    }
}
