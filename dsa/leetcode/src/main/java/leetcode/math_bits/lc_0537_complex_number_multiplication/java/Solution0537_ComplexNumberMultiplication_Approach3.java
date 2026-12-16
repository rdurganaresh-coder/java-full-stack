package leetcode.math_bits.lc_0537_complex_number_multiplication.java;

// Problem: Complex Number Multiplication
// Approach 3/3: Easy JAVA Solution || Beats as well || Easy Approach ,Beginner Friendly.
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
public class Solution0537_ComplexNumberMultiplication_Approach3 {
    public String complexNumberMultiply(String num1, String num2) {
        int[] complex1 = parseComplex(num1);
        int real1 = complex1[0];    // Real part of first number
        int img1 = complex1[1];     // Imaginary part of first number

        int[] complex2 = parseComplex(num2);
        int real2 = complex2[0];    // Real part of second number
        int img2 = complex2[1];     // Imaginary part of second number

        int realPart = (real1 * real2) - (img1 * img2);
        int imgPart = (real1 * img2) + (real2 * img1);

        return realPart + "+" + imgPart + "i";
        
    }
    private static int[] parseComplex(String complex) {
        // Remove the 'i' at the end
        complex = complex.replace("i", "");
        String[] parts = complex.split("\\+"); // Split by '+'
        int real = Integer.parseInt(parts[0]); // Real part
        int imaginary = Integer.parseInt(parts[1]); // Imaginary part
        return new int[]{real, imaginary};
    }
}
