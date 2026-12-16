package leetcode.dp.lc_0629_k_inverse_pairs_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0629_KInversePairsArray}.
 * Problem: K Inverse Pairs Array - https://leetcode.com/problems/k-inverse-pairs-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0629_KInversePairsArrayTest {

    private final Solution0629_KInversePairsArray solution = new Solution0629_KInversePairsArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, k = 0
        // Output: 1
        int n = 3;
        int k = 0;
        int expected = 1;

        int actual = solution.kInversePairs(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, k = 1
        // Output: 2
        int n = 3;
        int k = 1;
        int expected = 2;

        int actual = solution.kInversePairs(n, k);

        assertEquals(expected, actual);
    }
}
