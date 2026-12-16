package leetcode.arrays.lc_0841_keys_and_rooms.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0841_KeysAndRooms_Approach2}.
 * Problem: Keys and Rooms - https://leetcode.com/problems/keys-and-rooms/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0841_KeysAndRooms_Approach2Test {

    private final Solution0841_KeysAndRooms_Approach2 solution = new Solution0841_KeysAndRooms_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rooms = [[1],[2],[3],[]]
        // Output: true
        List<List<Integer>> rooms = new ArrayList<>(List.of(List.of(1), List.of(2), List.of(3), List.of()));
        boolean expected = true;

        boolean actual = solution.canVisitAllRooms(rooms);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rooms = [[1,3],[3,0,1],[2],[0]]
        // Output: false
        List<List<Integer>> rooms = new ArrayList<>(List.of(List.of(1, 3), List.of(3, 0, 1), List.of(2), List.of(0)));
        boolean expected = false;

        boolean actual = solution.canVisitAllRooms(rooms);

        assertEquals(expected, actual);
    }
}
