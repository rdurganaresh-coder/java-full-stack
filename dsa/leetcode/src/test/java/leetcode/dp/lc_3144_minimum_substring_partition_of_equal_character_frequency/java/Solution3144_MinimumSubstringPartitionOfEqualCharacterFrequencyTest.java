package leetcode.dp.lc_3144_minimum_substring_partition_of_equal_character_frequency.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3144_MinimumSubstringPartitionOfEqualCharacterFrequency}.
 * Problem: Minimum Substring Partition of Equal Character Frequency - https://leetcode.com/problems/minimum-substring-partition-of-equal-character-frequency/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3144_MinimumSubstringPartitionOfEqualCharacterFrequencyTest {

    private final Solution3144_MinimumSubstringPartitionOfEqualCharacterFrequency solution = new Solution3144_MinimumSubstringPartitionOfEqualCharacterFrequency();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "fabccddg"
        // Output: 3
        String s = "fabccddg";
        int expected = 3;

        int actual = solution.minimumSubstringsInPartition(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abababaccddb"
        // Output: 2
        String s = "abababaccddb";
        int expected = 2;

        int actual = solution.minimumSubstringsInPartition(s);

        assertEquals(expected, actual);
    }
}
