package leetcode.strings.lc_2405_optimal_partition_of_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2405_OptimalPartitionOfString_Approach2}.
 * Problem: Optimal Partition of String - https://leetcode.com/problems/optimal-partition-of-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2405_OptimalPartitionOfString_Approach2Test {

    private final Solution2405_OptimalPartitionOfString_Approach2 solution = new Solution2405_OptimalPartitionOfString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abacaba"
        // Output: 4
        String s = "abacaba";
        int expected = 4;

        int actual = solution.partitionString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "ssssss"
        // Output: 6
        String s = "ssssss";
        int expected = 6;

        int actual = solution.partitionString(s);

        assertEquals(expected, actual);
    }
}
