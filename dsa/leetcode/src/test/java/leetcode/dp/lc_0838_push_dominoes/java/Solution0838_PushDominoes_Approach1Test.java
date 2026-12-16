package leetcode.dp.lc_0838_push_dominoes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0838_PushDominoes_Approach1}.
 * Problem: Push Dominoes - https://leetcode.com/problems/push-dominoes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0838_PushDominoes_Approach1Test {

    private final Solution0838_PushDominoes_Approach1 solution = new Solution0838_PushDominoes_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  dominoes = "RR.L"
        // Output: "RR.L"
        String dominoes = "RR.L";
        String expected = "RR.L";

        String actual = solution.pushDominoes(dominoes);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  dominoes = ".L.R...LR..L.."
        // Output: "LL.RR.LLRRLL.."
        String dominoes = ".L.R...LR..L..";
        String expected = "LL.RR.LLRRLL..";

        String actual = solution.pushDominoes(dominoes);

        assertEquals(expected, actual);
    }
}
