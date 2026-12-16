package leetcode.two_pointers.lc_0881_boats_to_save_people.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0881_BoatsToSavePeople}.
 * Problem: Boats to Save People - https://leetcode.com/problems/boats-to-save-people/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0881_BoatsToSavePeopleTest {

    private final Solution0881_BoatsToSavePeople solution = new Solution0881_BoatsToSavePeople();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  people = [1,2], limit = 3
        // Output: 1
        int[] people = new int[]{1, 2};
        int limit = 3;
        int expected = 1;

        int actual = solution.numRescueBoats(people, limit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  people = [3,2,2,1], limit = 3
        // Output: 3
        int[] people = new int[]{3, 2, 2, 1};
        int limit = 3;
        int expected = 3;

        int actual = solution.numRescueBoats(people, limit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  people = [3,5,3,4], limit = 5
        // Output: 4
        int[] people = new int[]{3, 5, 3, 4};
        int limit = 5;
        int expected = 4;

        int actual = solution.numRescueBoats(people, limit);

        assertEquals(expected, actual);
    }
}
