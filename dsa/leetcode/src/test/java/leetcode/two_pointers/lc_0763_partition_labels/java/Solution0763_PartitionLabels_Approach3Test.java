package leetcode.two_pointers.lc_0763_partition_labels.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0763_PartitionLabels_Approach3}.
 * Problem: Partition Labels - https://leetcode.com/problems/partition-labels/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0763_PartitionLabels_Approach3Test {

    private final Solution0763_PartitionLabels_Approach3 solution = new Solution0763_PartitionLabels_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "ababcbacadefegdehijhklij"
        // Output: [9,7,8]
        String s = "ababcbacadefegdehijhklij";
        List<Integer> expected = List.of(9, 7, 8);

        List<Integer> actual = solution.partitionLabels(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "eccbbbbdec"
        // Output: [10]
        String s = "eccbbbbdec";
        List<Integer> expected = List.of(10);

        List<Integer> actual = solution.partitionLabels(s);

        assertEquals(expected, actual);
    }
}
