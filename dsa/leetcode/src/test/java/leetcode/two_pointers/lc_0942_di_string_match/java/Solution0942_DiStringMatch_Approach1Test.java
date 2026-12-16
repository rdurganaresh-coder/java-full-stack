package leetcode.two_pointers.lc_0942_di_string_match.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0942_DiStringMatch_Approach1}.
 * Problem: DI String Match - https://leetcode.com/problems/di-string-match/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0942_DiStringMatch_Approach1Test {

    private final Solution0942_DiStringMatch_Approach1 solution = new Solution0942_DiStringMatch_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "IDID"
        // Output: [0,4,1,3,2]
        String S = "IDID";
        int[] expected = new int[]{0, 4, 1, 3, 2};

        int[] actual = solution.diStringMatch(S);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "III"
        // Output: [0,1,2,3]
        String S = "III";
        int[] expected = new int[]{0, 1, 2, 3};

        int[] actual = solution.diStringMatch(S);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "DDI"
        // Output: [3,2,0,1]
        String S = "DDI";
        int[] expected = new int[]{3, 2, 0, 1};

        int[] actual = solution.diStringMatch(S);

        assertArrayEquals(expected, actual);
    }
}
