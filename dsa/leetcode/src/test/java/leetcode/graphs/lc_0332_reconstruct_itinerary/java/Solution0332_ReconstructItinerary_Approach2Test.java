package leetcode.graphs.lc_0332_reconstruct_itinerary.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0332_ReconstructItinerary_Approach2}.
 * Problem: Reconstruct Itinerary - https://leetcode.com/problems/reconstruct-itinerary/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0332_ReconstructItinerary_Approach2Test {

    private final Solution0332_ReconstructItinerary_Approach2 solution = new Solution0332_ReconstructItinerary_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tickets = [["MUC","LHR"],["JFK","MUC"],["SFO","SJC"],["LHR","SFO"]]
        // Output: ["JFK","MUC","LHR","SFO","SJC"]
        List<List<String>> tickets = new ArrayList<>(List.of(List.of("MUC", "LHR"), List.of("JFK", "MUC"), List.of("SFO", "SJC"), List.of("LHR", "SFO")));
        List<String> expected = List.of("JFK", "MUC", "LHR", "SFO", "SJC");

        List<String> actual = solution.findItinerary(tickets);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tickets = [["JFK","SFO"],["JFK","ATL"],["SFO","ATL"],["ATL","JFK"],["ATL","SFO"]]
        // Output: ["JFK","ATL","JFK","SFO","ATL","SFO"]
        List<List<String>> tickets = new ArrayList<>(List.of(List.of("JFK", "SFO"), List.of("JFK", "ATL"), List.of("SFO", "ATL"), List.of("ATL", "JFK"), List.of("ATL", "SFO")));
        List<String> expected = List.of("JFK", "ATL", "JFK", "SFO", "ATL", "SFO");

        List<String> actual = solution.findItinerary(tickets);

        assertEquals(expected, actual);
    }
}
