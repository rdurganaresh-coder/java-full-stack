package leetcode.heaps.lc_3092_most_frequent_ids.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3092_MostFrequentIds}.
 * Problem: Most Frequent IDs - https://leetcode.com/problems/most-frequent-ids/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3092_MostFrequentIdsTest {

    private final Solution3092_MostFrequentIds solution = new Solution3092_MostFrequentIds();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,2,1], freq = [3,2,-3,1]
        // Output: [3,3,2,2]
        int[] nums = new int[]{2, 3, 2, 1};
        int[] freq = new int[]{3, 2, -3, 1};
        long[] expected = new long[]{3L, 3L, 2L, 2L};

        long[] actual = solution.mostFrequentIDs(nums, freq);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,5,3], freq = [2,-2,1]
        // Output: [2,0,1]
        int[] nums = new int[]{5, 5, 3};
        int[] freq = new int[]{2, -2, 1};
        long[] expected = new long[]{2L, 0L, 1L};

        long[] actual = solution.mostFrequentIDs(nums, freq);

        assertArrayEquals(expected, actual);
    }
}
