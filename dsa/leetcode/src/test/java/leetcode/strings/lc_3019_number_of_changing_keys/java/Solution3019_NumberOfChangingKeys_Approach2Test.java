package leetcode.strings.lc_3019_number_of_changing_keys.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3019_NumberOfChangingKeys_Approach2}.
 * Problem: Number of Changing Keys - https://leetcode.com/problems/number-of-changing-keys/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3019_NumberOfChangingKeys_Approach2Test {

    private final Solution3019_NumberOfChangingKeys_Approach2 solution = new Solution3019_NumberOfChangingKeys_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aAbBcC"
        // Output: 2
        String s = "aAbBcC";
        int expected = 2;

        int actual = solution.countKeyChanges(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "AaAaAaaA"
        // Output: 0
        String s = "AaAaAaaA";
        int expected = 0;

        int actual = solution.countKeyChanges(s);

        assertEquals(expected, actual);
    }
}
