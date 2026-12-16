package leetcode.dp.lc_0464_can_i_win.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0464_CanIWin}.
 * Problem: Can I Win - https://leetcode.com/problems/can-i-win/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0464_CanIWinTest {

    private final Solution0464_CanIWin solution = new Solution0464_CanIWin();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  maxChoosableInteger = 10, desiredTotal = 11
        // Output: false
        int maxChoosableInteger = 10;
        int desiredTotal = 11;
        boolean expected = false;

        boolean actual = solution.canIWin(maxChoosableInteger, desiredTotal);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  maxChoosableInteger = 10, desiredTotal = 0
        // Output: true
        int maxChoosableInteger = 10;
        int desiredTotal = 0;
        boolean expected = true;

        boolean actual = solution.canIWin(maxChoosableInteger, desiredTotal);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  maxChoosableInteger = 10, desiredTotal = 1
        // Output: true
        int maxChoosableInteger = 10;
        int desiredTotal = 1;
        boolean expected = true;

        boolean actual = solution.canIWin(maxChoosableInteger, desiredTotal);

        assertEquals(expected, actual);
    }
}
