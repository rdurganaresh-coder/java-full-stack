package leetcode.strings.lc_2418_sort_the_people.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2418_SortThePeople_Approach1}.
 * Problem: Sort the People - https://leetcode.com/problems/sort-the-people/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2418_SortThePeople_Approach1Test {

    private final Solution2418_SortThePeople_Approach1 solution = new Solution2418_SortThePeople_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  names = ["Mary","John","Emma"], heights = [180,165,170]
        // Output: ["Mary","Emma","John"]
        String[] names = new String[]{"Mary", "John", "Emma"};
        int[] heights = new int[]{180, 165, 170};
        String[] expected = new String[]{"Mary", "Emma", "John"};

        String[] actual = solution.sortPeople(names, heights);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  names = ["Alice","Bob","Bob"], heights = [155,185,150]
        // Output: ["Bob","Alice","Bob"]
        String[] names = new String[]{"Alice", "Bob", "Bob"};
        int[] heights = new int[]{155, 185, 150};
        String[] expected = new String[]{"Bob", "Alice", "Bob"};

        String[] actual = solution.sortPeople(names, heights);

        assertArrayEquals(expected, actual);
    }
}
