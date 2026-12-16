package leetcode.heaps.lc_1054_distant_barcodes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1054_DistantBarcodes_Approach1}.
 * Problem: Distant Barcodes - https://leetcode.com/problems/distant-barcodes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1054_DistantBarcodes_Approach1Test {

    private final Solution1054_DistantBarcodes_Approach1 solution = new Solution1054_DistantBarcodes_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  barcodes = [1,1,1,2,2,2]
        // Output: [2,1,2,1,2,1]
        int[] barcodes = new int[]{1, 1, 1, 2, 2, 2};
        int[] expected = new int[]{2, 1, 2, 1, 2, 1};

        int[] actual = solution.rearrangeBarcodes(barcodes);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  barcodes = [1,1,1,1,2,2,3,3]
        // Output: [1,3,1,3,1,2,1,2]
        int[] barcodes = new int[]{1, 1, 1, 1, 2, 2, 3, 3};
        int[] expected = new int[]{1, 3, 1, 3, 1, 2, 1, 2};

        int[] actual = solution.rearrangeBarcodes(barcodes);

        assertArrayEquals(expected, actual);
    }
}
