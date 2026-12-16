package leetcode.dp.lc_2522_partition_string_into_substrings_with_values_at_most_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2522_PartitionStringIntoSubstringsWithValuesAtMostK}.
 * Problem: Partition String Into Substrings With Values at Most K - https://leetcode.com/problems/partition-string-into-substrings-with-values-at-most-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2522_PartitionStringIntoSubstringsWithValuesAtMostKTest {

    private final Solution2522_PartitionStringIntoSubstringsWithValuesAtMostK solution = new Solution2522_PartitionStringIntoSubstringsWithValuesAtMostK();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "165462", k = 60
        // Output: 4
        String s = "165462";
        int k = 60;
        int expected = 4;

        int actual = solution.minimumPartition(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "238182", k = 5
        // Output: -1
        String s = "238182";
        int k = 5;
        int expected = -1;

        int actual = solution.minimumPartition(s, k);

        assertEquals(expected, actual);
    }
}
