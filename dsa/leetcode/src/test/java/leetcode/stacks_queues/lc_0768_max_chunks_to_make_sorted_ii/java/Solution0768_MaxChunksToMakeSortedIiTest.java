package leetcode.stacks_queues.lc_0768_max_chunks_to_make_sorted_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0768_MaxChunksToMakeSortedIi}.
 * Problem: Max Chunks To Make Sorted II - https://leetcode.com/problems/max-chunks-to-make-sorted-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0768_MaxChunksToMakeSortedIiTest {

    private final Solution0768_MaxChunksToMakeSortedIi solution = new Solution0768_MaxChunksToMakeSortedIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [5,4,3,2,1]
        // Output: 1
        int[] arr = new int[]{5, 4, 3, 2, 1};
        int expected = 1;

        int actual = solution.maxChunksToSorted(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [2,1,3,4,4]
        // Output: 4
        int[] arr = new int[]{2, 1, 3, 4, 4};
        int expected = 4;

        int actual = solution.maxChunksToSorted(arr);

        assertEquals(expected, actual);
    }
}
