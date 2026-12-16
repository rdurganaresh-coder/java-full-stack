package leetcode.graphs.lc_0332_reconstruct_itinerary.java;

// Problem: Reconstruct Itinerary
// Approach 1/2: 【Video】Visualized Solution - Python, JavaScript, Java, C++
// Source: https://leetcode.com/problems/reconstruct-itinerary/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #332 - Reconstruct Itinerary (Hard)
 *
 * You are given a list of airline tickets where tickets[i] = [from_i, to_i] represent the departure and the
 * arrival airports of one flight. Reconstruct the itinerary in order and return it.
 *
 * All of the tickets belong to a man who departs from "JFK", thus, the itinerary must begin with "JFK". If
 * there are multiple valid itineraries, you should return the itinerary that has the smallest lexical order
 * when read as a single string.
 *
 * - For example, the itinerary ["JFK", "LGA"] has a smaller lexical order than ["JFK", "LGB"].
 *
 * You may assume all tickets form at least one valid itinerary. You must use all the tickets once and only once.
 *
 * Example 1:
 *
 * Input: tickets = [["MUC","LHR"],["JFK","MUC"],["SFO","SJC"],["LHR","SFO"]]
 * Output: ["JFK","MUC","LHR","SFO","SJC"]
 *
 * Example 2:
 *
 * Input: tickets = [["JFK","SFO"],["JFK","ATL"],["SFO","ATL"],["ATL","JFK"],["ATL","SFO"]]
 * Output: ["JFK","ATL","JFK","SFO","ATL","SFO"]
 * Explanation: Another possible reconstruction is ["JFK","SFO","ATL","JFK","ATL","SFO"] but it is larger in
 * lexical order.
 *
 * Constraints:
 *
 * - 1 <= tickets.length <= 300
 *
 * - tickets[i].length == 2
 *
 * - from_i.length == 3
 *
 * - to_i.length == 3
 *
 * - from_i and to_i consist of uppercase English letters.
 *
 * - from_i != to_i
 */
public class Solution0332_ReconstructItinerary_Approach1 {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, List<String>> graph = new HashMap<>();

        for (List<String> ticket : tickets) {
            String departure = ticket.get(0);
            String arrival = ticket.get(1);

            graph.computeIfAbsent(departure, k -> new ArrayList<>()).add(arrival);
        }

        for (List<String> destinations : graph.values()) {
            destinations.sort(Collections.reverseOrder());
        }

        List<String> newItinerary = new ArrayList<>();
        Deque<String> stack = new ArrayDeque<>();
        stack.push("JFK");

        while (!stack.isEmpty()) {
            String currentAirport = stack.peek();

            if (graph.containsKey(currentAirport) && !graph.get(currentAirport).isEmpty()) {
                stack.push(graph.get(currentAirport).remove(graph.get(currentAirport).size() - 1));
            } else {
                newItinerary.add(stack.pop());
            }
        }

        Collections.reverse(newItinerary);
        return newItinerary;        
    }
}
