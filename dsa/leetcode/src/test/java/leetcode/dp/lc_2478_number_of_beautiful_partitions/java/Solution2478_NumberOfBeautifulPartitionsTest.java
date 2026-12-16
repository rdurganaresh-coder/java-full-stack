package leetcode.dp.lc_2478_number_of_beautiful_partitions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2478_NumberOfBeautifulPartitions}.
 * Problem: Number of Beautiful Partitions - https://leetcode.com/problems/number-of-beautiful-partitions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2478_NumberOfBeautifulPartitionsTest {

    private final Solution2478_NumberOfBeautifulPartitions solution = new Solution2478_NumberOfBeautifulPartitions();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "23542185131", k = 3, minLength = 2
        // Output: 3
        String s = "23542185131";
        int k = 3;
        int minLength = 2;
        int expected = 3;

        int actual = solution.beautifulPartitions(s, k, minLength);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "23542185131", k = 3, minLength = 3
        // Output: 1
        String s = "23542185131";
        int k = 3;
        int minLength = 3;
        int expected = 1;

        int actual = solution.beautifulPartitions(s, k, minLength);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "3312958", k = 3, minLength = 1
        // Output: 1
        String s = "3312958";
        int k = 3;
        int minLength = 1;
        int expected = 1;

        int actual = solution.beautifulPartitions(s, k, minLength);

        assertEquals(expected, actual);
    }
}
