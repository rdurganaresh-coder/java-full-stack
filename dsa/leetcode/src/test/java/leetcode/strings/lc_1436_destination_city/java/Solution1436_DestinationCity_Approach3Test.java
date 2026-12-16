package leetcode.strings.lc_1436_destination_city.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1436_DestinationCity_Approach3}.
 * Problem: Destination City - https://leetcode.com/problems/destination-city/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1436_DestinationCity_Approach3Test {

    private final Solution1436_DestinationCity_Approach3 solution = new Solution1436_DestinationCity_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  paths = [["London","New York"],["New York","Lima"],["Lima","Sao Paulo"]]
        // Output: "Sao Paulo"
        List<List<String>> paths = new ArrayList<>(List.of(List.of("London", "New York"), List.of("New York", "Lima"), List.of("Lima", "Sao Paulo")));
        String expected = "Sao Paulo";

        String actual = solution.destCity(paths);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  paths = [["B","C"],["D","B"],["C","A"]]
        // Output: "A"
        List<List<String>> paths = new ArrayList<>(List.of(List.of("B", "C"), List.of("D", "B"), List.of("C", "A")));
        String expected = "A";

        String actual = solution.destCity(paths);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  paths = [["A","Z"]]
        // Output: "Z"
        List<List<String>> paths = new ArrayList<>(List.of(List.of("A", "Z")));
        String expected = "Z";

        String actual = solution.destCity(paths);

        assertEquals(expected, actual);
    }
}
