package leetcode.strings.lc_0752_open_the_lock.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0752_OpenTheLock_Approach1}.
 * Problem: Open the Lock - https://leetcode.com/problems/open-the-lock/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0752_OpenTheLock_Approach1Test {

    private final Solution0752_OpenTheLock_Approach1 solution = new Solution0752_OpenTheLock_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  deadends = ["0201","0101","0102","1212","2002"], target = "0202"
        // Output: 6
        String[] deadends = new String[]{"0201", "0101", "0102", "1212", "2002"};
        String target = "0202";
        int expected = 6;

        int actual = solution.openLock(deadends, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  deadends = ["8888"], target = "0009"
        // Output: 1
        String[] deadends = new String[]{"8888"};
        String target = "0009";
        int expected = 1;

        int actual = solution.openLock(deadends, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  deadends = ["8887","8889","8878","8898","8788","8988","7888","9888"], target = "8888"
        // Output: -1
        String[] deadends = new String[]{"8887", "8889", "8878", "8898", "8788", "8988", "7888", "9888"};
        String target = "8888";
        int expected = -1;

        int actual = solution.openLock(deadends, target);

        assertEquals(expected, actual);
    }
}
