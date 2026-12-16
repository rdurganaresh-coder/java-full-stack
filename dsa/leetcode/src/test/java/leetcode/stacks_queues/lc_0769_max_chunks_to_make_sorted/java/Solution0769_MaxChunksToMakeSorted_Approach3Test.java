package leetcode.stacks_queues.lc_0769_max_chunks_to_make_sorted.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0769_MaxChunksToMakeSorted_Approach3}.
 * Problem: Max Chunks To Make Sorted - https://leetcode.com/problems/max-chunks-to-make-sorted/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0769_MaxChunksToMakeSorted_Approach3Test {

    private final Solution0769_MaxChunksToMakeSorted_Approach3 solution = new Solution0769_MaxChunksToMakeSorted_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [4,3,2,1,0]
        // Output: 1
        int[] arr = new int[]{4, 3, 2, 1, 0};
        int expected = 1;

        int actual = solution.maxChunksToSorted(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,0,2,3,4]
        // Output: 4
        int[] arr = new int[]{1, 0, 2, 3, 4};
        int expected = 4;

        int actual = solution.maxChunksToSorted(arr);

        assertEquals(expected, actual);
    }
}
