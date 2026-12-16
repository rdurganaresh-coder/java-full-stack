package leetcode.math_bits.lc_0412_fizz_buzz.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0412_FizzBuzz_Approach1}.
 * Problem: Fizz Buzz - https://leetcode.com/problems/fizz-buzz/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0412_FizzBuzz_Approach1Test {

    private final Solution0412_FizzBuzz_Approach1 solution = new Solution0412_FizzBuzz_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3
        // Output: ["1","2","Fizz"]
        int n = 3;
        List<String> expected = List.of("1", "2", "Fizz");

        List<String> actual = solution.fizzBuzz(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5
        // Output: ["1","2","Fizz","4","Buzz"]
        int n = 5;
        List<String> expected = List.of("1", "2", "Fizz", "4", "Buzz");

        List<String> actual = solution.fizzBuzz(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 15
        // Output: ["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]
        int n = 15;
        List<String> expected = List.of("1", "2", "Fizz", "4", "Buzz", "Fizz", "7", "8", "Fizz", "Buzz", "11", "Fizz", "13", "14", "FizzBuzz");

        List<String> actual = solution.fizzBuzz(n);

        assertEquals(expected, actual);
    }
}
