package leetcode.dp.lc_1997_first_day_where_you_have_been_in_all_the_rooms.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms}.
 * Problem: First Day Where You Have Been in All the Rooms - https://leetcode.com/problems/first-day-where-you-have-been-in-all-the-rooms/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1997_FirstDayWhereYouHaveBeenInAllTheRoomsTest {

    private final Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms solution = new Solution1997_FirstDayWhereYouHaveBeenInAllTheRooms();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nextVisit = [0,0]
        // Output: 2
        int[] nextVisit = new int[]{0, 0};
        int expected = 2;

        int actual = solution.firstDayBeenInAllRooms(nextVisit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nextVisit = [0,0,2]
        // Output: 6
        int[] nextVisit = new int[]{0, 0, 2};
        int expected = 6;

        int actual = solution.firstDayBeenInAllRooms(nextVisit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nextVisit = [0,1,2,0]
        // Output: 6
        int[] nextVisit = new int[]{0, 1, 2, 0};
        int expected = 6;

        int actual = solution.firstDayBeenInAllRooms(nextVisit);

        assertEquals(expected, actual);
    }
}
