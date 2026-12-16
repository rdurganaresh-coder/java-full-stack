package leetcode.strings.lc_1689_partitioning_into_minimum_number_of_deci_binary_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2}.
 * Problem: Partitioning Into Minimum Number Of Deci-Binary Numbers - https://leetcode.com/problems/partitioning-into-minimum-number-of-deci-binary-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2Test {

    private final Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2 solution = new Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = "32"
        // Output: 3
        String n = "32";
        int expected = 3;

        int actual = solution.minPartitions(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = "82734"
        // Output: 8
        String n = "82734";
        int expected = 8;

        int actual = solution.minPartitions(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = "27346209830709182346"
        // Output: 9
        String n = "27346209830709182346";
        int expected = 9;

        int actual = solution.minPartitions(n);

        assertEquals(expected, actual);
    }
}
