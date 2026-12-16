package leetcode.dp.lc_2327_number_of_people_aware_of_a_secret.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2327_NumberOfPeopleAwareOfASecret_Approach3}.
 * Problem: Number of People Aware of a Secret - https://leetcode.com/problems/number-of-people-aware-of-a-secret/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2327_NumberOfPeopleAwareOfASecret_Approach3Test {

    private final Solution2327_NumberOfPeopleAwareOfASecret_Approach3 solution = new Solution2327_NumberOfPeopleAwareOfASecret_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6, delay = 2, forget = 4
        // Output: 5
        int n = 6;
        int delay = 2;
        int forget = 4;
        int expected = 5;

        int actual = solution.peopleAwareOfSecret(n, delay, forget);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, delay = 1, forget = 3
        // Output: 6
        int n = 4;
        int delay = 1;
        int forget = 3;
        int expected = 6;

        int actual = solution.peopleAwareOfSecret(n, delay, forget);

        assertEquals(expected, actual);
    }
}
