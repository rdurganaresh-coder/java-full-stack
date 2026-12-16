package leetcode.two_pointers.lc_0948_bag_of_tokens.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0948_BagOfTokens_Approach2}.
 * Problem: Bag of Tokens - https://leetcode.com/problems/bag-of-tokens/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0948_BagOfTokens_Approach2Test {

    private final Solution0948_BagOfTokens_Approach2 solution = new Solution0948_BagOfTokens_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tokens = [100], power = 50
        // Output: 0
        int[] tokens = new int[]{100};
        int power = 50;
        int expected = 0;

        int actual = solution.bagOfTokensScore(tokens, power);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tokens = [200,100], power = 150
        // Output: 1
        int[] tokens = new int[]{200, 100};
        int power = 150;
        int expected = 1;

        int actual = solution.bagOfTokensScore(tokens, power);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  tokens = [100,200,300,400], power = 200
        // Output: 2
        int[] tokens = new int[]{100, 200, 300, 400};
        int power = 200;
        int expected = 2;

        int actual = solution.bagOfTokensScore(tokens, power);

        assertEquals(expected, actual);
    }
}
