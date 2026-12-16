package leetcode.arrays.lc_1313_decompress_run_length_encoded_list.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1313_DecompressRunLengthEncodedList_Approach1}.
 * Problem: Decompress Run-Length Encoded List - https://leetcode.com/problems/decompress-run-length-encoded-list/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1313_DecompressRunLengthEncodedList_Approach1Test {

    private final Solution1313_DecompressRunLengthEncodedList_Approach1 solution = new Solution1313_DecompressRunLengthEncodedList_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4]
        // Output: [2,4,4,4]
        int[] nums = new int[]{1, 2, 3, 4};
        int[] expected = new int[]{2, 4, 4, 4};

        int[] actual = solution.decompressRLElist(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,2,3]
        // Output: [1,3,3]
        int[] nums = new int[]{1, 1, 2, 3};
        int[] expected = new int[]{1, 3, 3};

        int[] actual = solution.decompressRLElist(nums);

        assertArrayEquals(expected, actual);
    }
}
