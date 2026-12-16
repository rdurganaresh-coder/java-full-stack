package leetcode.dp.lc_0975_odd_even_jump.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0975_OddEvenJump}.
 * Problem: Odd Even Jump - https://leetcode.com/problems/odd-even-jump/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0975_OddEvenJumpTest {

    private final Solution0975_OddEvenJump solution = new Solution0975_OddEvenJump();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [10,13,12,14,15]
        // Output: 2
        int[] arr = new int[]{10, 13, 12, 14, 15};
        int expected = 2;

        int actual = solution.oddEvenJumps(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [2,3,1,1,4]
        // Output: 3
        int[] arr = new int[]{2, 3, 1, 1, 4};
        int expected = 3;

        int actual = solution.oddEvenJumps(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [5,1,3,4,2]
        // Output: 3
        int[] arr = new int[]{5, 1, 3, 4, 2};
        int expected = 3;

        int actual = solution.oddEvenJumps(arr);

        assertEquals(expected, actual);
    }
}
