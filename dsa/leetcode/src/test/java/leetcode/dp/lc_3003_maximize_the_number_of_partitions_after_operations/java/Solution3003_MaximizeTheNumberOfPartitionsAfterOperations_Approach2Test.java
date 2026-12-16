package leetcode.dp.lc_3003_maximize_the_number_of_partitions_after_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2}.
 * Problem: Maximize the Number of Partitions After Operations - https://leetcode.com/problems/maximize-the-number-of-partitions-after-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2Test {

    private final Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2 solution = new Solution3003_MaximizeTheNumberOfPartitionsAfterOperations_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "accca", k = 2
        // Output: 3
        String s = "accca";
        int k = 2;
        int expected = 3;

        int actual = solution.maxPartitionsAfterOperations(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aabaab", k = 3
        // Output: 1
        String s = "aabaab";
        int k = 3;
        int expected = 1;

        int actual = solution.maxPartitionsAfterOperations(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "xxyz", k = 1
        // Output: 4
        String s = "xxyz";
        int k = 1;
        int expected = 4;

        int actual = solution.maxPartitionsAfterOperations(s, k);

        assertEquals(expected, actual);
    }
}
