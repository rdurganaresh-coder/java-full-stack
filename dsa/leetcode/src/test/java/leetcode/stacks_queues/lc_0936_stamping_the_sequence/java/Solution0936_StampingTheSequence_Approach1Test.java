package leetcode.stacks_queues.lc_0936_stamping_the_sequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0936_StampingTheSequence_Approach1}.
 * Problem: Stamping The Sequence - https://leetcode.com/problems/stamping-the-sequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0936_StampingTheSequence_Approach1Test {

    private final Solution0936_StampingTheSequence_Approach1 solution = new Solution0936_StampingTheSequence_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stamp = "abc", target = "ababc"
        // Output: [0,2]
        String stamp = "abc";
        String target = "ababc";
        int[] expected = new int[]{0, 2};

        int[] actual = solution.movesToStamp(stamp, target);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stamp = "abca", target = "aabcaca"
        // Output: [3,0,1]
        String stamp = "abca";
        String target = "aabcaca";
        int[] expected = new int[]{3, 0, 1};

        int[] actual = solution.movesToStamp(stamp, target);

        assertArrayEquals(expected, actual);
    }
}
