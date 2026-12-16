package leetcode.backtracking.lc_1718_construct_the_lexicographically_largest_valid_sequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2}.
 * Problem: Construct the Lexicographically Largest Valid Sequence - https://leetcode.com/problems/construct-the-lexicographically-largest-valid-sequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2Test {

    private final Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2 solution = new Solution1718_ConstructTheLexicographicallyLargestValidSequence_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3
        // Output: [3,1,2,3,2]
        int n = 3;
        int[] expected = new int[]{3, 1, 2, 3, 2};

        int[] actual = solution.constructDistancedSequence(n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5
        // Output: [5,3,1,4,3,5,2,4,2]
        int n = 5;
        int[] expected = new int[]{5, 3, 1, 4, 3, 5, 2, 4, 2};

        int[] actual = solution.constructDistancedSequence(n);

        assertArrayEquals(expected, actual);
    }
}
