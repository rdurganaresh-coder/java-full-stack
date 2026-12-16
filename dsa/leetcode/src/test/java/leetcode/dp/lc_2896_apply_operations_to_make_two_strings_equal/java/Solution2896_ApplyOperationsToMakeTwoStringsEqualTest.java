package leetcode.dp.lc_2896_apply_operations_to_make_two_strings_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2896_ApplyOperationsToMakeTwoStringsEqual}.
 * Problem: Apply Operations to Make Two Strings Equal - https://leetcode.com/problems/apply-operations-to-make-two-strings-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2896_ApplyOperationsToMakeTwoStringsEqualTest {

    private final Solution2896_ApplyOperationsToMakeTwoStringsEqual solution = new Solution2896_ApplyOperationsToMakeTwoStringsEqual();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "1100011000", s2 = "0101001010", x = 2
        // Output: 4
        String s1 = "1100011000";
        String s2 = "0101001010";
        int x = 2;
        int expected = 4;

        int actual = solution.minOperations(s1, s2, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "10110", s2 = "00011", x = 4
        // Output: -1
        String s1 = "10110";
        String s2 = "00011";
        int x = 4;
        int expected = -1;

        int actual = solution.minOperations(s1, s2, x);

        assertEquals(expected, actual);
    }
}
