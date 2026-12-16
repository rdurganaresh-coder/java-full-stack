package leetcode.dp.lc_0354_russian_doll_envelopes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0354_RussianDollEnvelopes}.
 * Problem: Russian Doll Envelopes - https://leetcode.com/problems/russian-doll-envelopes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0354_RussianDollEnvelopesTest {

    private final Solution0354_RussianDollEnvelopes solution = new Solution0354_RussianDollEnvelopes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  envelopes = [[5,4],[6,4],[6,7],[2,3]]
        // Output: 3
        int[][] envelopes = new int[][]{{5, 4}, {6, 4}, {6, 7}, {2, 3}};
        int expected = 3;

        int actual = solution.maxEnvelopes(envelopes);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  envelopes = [[1,1],[1,1],[1,1]]
        // Output: 1
        int[][] envelopes = new int[][]{{1, 1}, {1, 1}, {1, 1}};
        int expected = 1;

        int actual = solution.maxEnvelopes(envelopes);

        assertEquals(expected, actual);
    }
}
