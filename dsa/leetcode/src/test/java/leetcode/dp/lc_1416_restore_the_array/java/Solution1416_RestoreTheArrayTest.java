package leetcode.dp.lc_1416_restore_the_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1416_RestoreTheArray}.
 * Problem: Restore The Array - https://leetcode.com/problems/restore-the-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1416_RestoreTheArrayTest {

    private final Solution1416_RestoreTheArray solution = new Solution1416_RestoreTheArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "1000", k = 10000
        // Output: 1
        String s = "1000";
        int k = 10000;
        int expected = 1;

        int actual = solution.numberOfArrays(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "1000", k = 10
        // Output: 0
        String s = "1000";
        int k = 10;
        int expected = 0;

        int actual = solution.numberOfArrays(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "1317", k = 2000
        // Output: 8
        String s = "1317";
        int k = 2000;
        int expected = 8;

        int actual = solution.numberOfArrays(s, k);

        assertEquals(expected, actual);
    }
}
