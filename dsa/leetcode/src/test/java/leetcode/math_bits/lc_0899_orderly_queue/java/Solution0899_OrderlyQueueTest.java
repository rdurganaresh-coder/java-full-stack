package leetcode.math_bits.lc_0899_orderly_queue.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0899_OrderlyQueue}.
 * Problem: Orderly Queue - https://leetcode.com/problems/orderly-queue/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0899_OrderlyQueueTest {

    private final Solution0899_OrderlyQueue solution = new Solution0899_OrderlyQueue();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "cba", k = 1
        // Output: "acb"
        String s = "cba";
        int k = 1;
        String expected = "acb";

        String actual = solution.orderlyQueue(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "baaca", k = 3
        // Output: "aaabc"
        String s = "baaca";
        int k = 3;
        String expected = "aaabc";

        String actual = solution.orderlyQueue(s, k);

        assertEquals(expected, actual);
    }
}
