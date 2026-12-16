package leetcode.dp.lc_0486_predict_the_winner.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0486_PredictTheWinner_Approach1}.
 * Problem: Predict the Winner - https://leetcode.com/problems/predict-the-winner/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0486_PredictTheWinner_Approach1Test {

    private final Solution0486_PredictTheWinner_Approach1 solution = new Solution0486_PredictTheWinner_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,5,2]
        // Output: false
        int[] A = new int[]{1, 5, 2};
        boolean expected = false;

        boolean actual = solution.predictTheWinner(A);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,5,233,7]
        // Output: true
        int[] A = new int[]{1, 5, 233, 7};
        boolean expected = true;

        boolean actual = solution.predictTheWinner(A);

        assertEquals(expected, actual);
    }
}
