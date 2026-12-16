package leetcode.binary_search.lc_0825_friends_of_appropriate_ages.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0825_FriendsOfAppropriateAges}.
 * Problem: Friends Of Appropriate Ages - https://leetcode.com/problems/friends-of-appropriate-ages/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0825_FriendsOfAppropriateAgesTest {

    private final Solution0825_FriendsOfAppropriateAges solution = new Solution0825_FriendsOfAppropriateAges();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  ages = [16,16]
        // Output: 2
        int[] ages = new int[]{16, 16};
        int expected = 2;

        int actual = solution.numFriendRequests(ages);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  ages = [16,17,18]
        // Output: 2
        int[] ages = new int[]{16, 17, 18};
        int expected = 2;

        int actual = solution.numFriendRequests(ages);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  ages = [20,30,100,110,120]
        // Output: 3
        int[] ages = new int[]{20, 30, 100, 110, 120};
        int expected = 3;

        int actual = solution.numFriendRequests(ages);

        assertEquals(expected, actual);
    }
}
