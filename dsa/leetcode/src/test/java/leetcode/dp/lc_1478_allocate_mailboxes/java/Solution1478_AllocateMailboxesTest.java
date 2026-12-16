package leetcode.dp.lc_1478_allocate_mailboxes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1478_AllocateMailboxes}.
 * Problem: Allocate Mailboxes - https://leetcode.com/problems/allocate-mailboxes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1478_AllocateMailboxesTest {

    private final Solution1478_AllocateMailboxes solution = new Solution1478_AllocateMailboxes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  houses = [1,4,8,10,20], k = 3
        // Output: 5
        int[] houses = new int[]{1, 4, 8, 10, 20};
        int k = 3;
        int expected = 5;

        int actual = solution.minDistance(houses, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  houses = [2,3,5,12,18], k = 2
        // Output: 9
        int[] houses = new int[]{2, 3, 5, 12, 18};
        int k = 2;
        int expected = 9;

        int actual = solution.minDistance(houses, k);

        assertEquals(expected, actual);
    }
}
