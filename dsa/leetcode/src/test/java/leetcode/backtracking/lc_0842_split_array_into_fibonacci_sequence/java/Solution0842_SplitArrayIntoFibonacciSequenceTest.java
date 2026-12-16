package leetcode.backtracking.lc_0842_split_array_into_fibonacci_sequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0842_SplitArrayIntoFibonacciSequence}.
 * Problem: Split Array into Fibonacci Sequence - https://leetcode.com/problems/split-array-into-fibonacci-sequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0842_SplitArrayIntoFibonacciSequenceTest {

    private final Solution0842_SplitArrayIntoFibonacciSequence solution = new Solution0842_SplitArrayIntoFibonacciSequence();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "1101111"
        // Output: [11,0,11,11]
        String S = "1101111";
        List<Integer> expected = List.of(11, 0, 11, 11);

        List<Integer> actual = solution.splitIntoFibonacci(S);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "112358130"
        // Output: []
        String S = "112358130";
        List<Integer> expected = List.of();

        List<Integer> actual = solution.splitIntoFibonacci(S);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = "0123"
        // Output: []
        String S = "0123";
        List<Integer> expected = List.of();

        List<Integer> actual = solution.splitIntoFibonacci(S);

        assertEquals(expected, actual);
    }
}
