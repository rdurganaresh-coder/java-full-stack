package leetcode.strings.lc_1629_slowest_key.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1629_SlowestKey_Approach2}.
 * Problem: Slowest Key - https://leetcode.com/problems/slowest-key/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1629_SlowestKey_Approach2Test {

    private final Solution1629_SlowestKey_Approach2 solution = new Solution1629_SlowestKey_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  releaseTimes = [9,29,49,50], keysPressed = "cbcd"
        // Output: "c"
        int[] releaseTimes = new int[]{9, 29, 49, 50};
        String keysPressed = "cbcd";
        char expected = 'c';

        char actual = solution.slowestKey(releaseTimes, keysPressed);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  releaseTimes = [12,23,36,46,62], keysPressed = "spuda"
        // Output: "a"
        int[] releaseTimes = new int[]{12, 23, 36, 46, 62};
        String keysPressed = "spuda";
        char expected = 'a';

        char actual = solution.slowestKey(releaseTimes, keysPressed);

        assertEquals(expected, actual);
    }
}
