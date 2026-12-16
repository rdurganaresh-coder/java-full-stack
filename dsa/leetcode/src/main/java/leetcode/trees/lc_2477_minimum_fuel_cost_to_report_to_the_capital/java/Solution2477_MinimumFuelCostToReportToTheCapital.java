package leetcode.trees.lc_2477_minimum_fuel_cost_to_report_to_the_capital.java;

// Problem: Minimum Fuel Cost to Report to the Capital
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/minimum-fuel-cost-to-report-to-the-capital/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2477 - Minimum Fuel Cost to Report to the Capital (Medium)
 *
 * There is a tree (i.e., a connected, undirected graph with no cycles) structure country network consisting
 * of n cities numbered from 0 to n - 1 and exactly n - 1 roads. The capital city is city 0. You are given a
 * 2D integer array roads where roads[i] = [a_i, b_i] denotes that there exists a bidirectional road
 * connecting cities a_i and b_i.
 *
 * There is a meeting for the representatives of each city. The meeting is in the capital city.
 *
 * There is a car in each city. You are given an integer seats that indicates the number of seats in each car.
 *
 * A representative can use the car in their city to travel or change the car and ride with another
 * representative. The cost of traveling between two cities is one liter of fuel.
 *
 * Return the minimum number of liters of fuel to reach the capital city.
 *
 * Example 1:
 *
 * Input: roads = [[0,1],[0,2],[0,3]], seats = 5
 * Output: 3
 * Explanation:
 * - Representative_1 goes directly to the capital with 1 liter of fuel.
 * - Representative_2 goes directly to the capital with 1 liter of fuel.
 * - Representative_3 goes directly to the capital with 1 liter of fuel.
 * It costs 3 liters of fuel at minimum.
 * It can be proven that 3 is the minimum number of liters of fuel needed.
 *
 * Example 2:
 *
 * Input: roads = [[3,1],[3,2],[1,0],[0,4],[0,5],[4,6]], seats = 2
 * Output: 7
 * Explanation:
 * - Representative_2 goes directly to city 3 with 1 liter of fuel.
 * - Representative_2 and representative_3 go together to city 1 with 1 liter of fuel.
 * - Representative_2 and representative_3 go together to the capital with 1 liter of fuel.
 * - Representative_1 goes directly to the capital with 1 liter of fuel.
 * - Representative_5 goes directly to the capital with 1 liter of fuel.
 * - Representative_6 goes directly to city 4 with 1 liter of fuel.
 * - Representative_4 and representative_6 go together to the capital with 1 liter of fuel.
 * It costs 7 liters of fuel at minimum.
 * It can be proven that 7 is the minimum number of liters of fuel needed.
 *
 * Example 3:
 *
 * Input: roads = [], seats = 1
 * Output: 0
 * Explanation: No representatives need to travel to the capital city.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^5
 *
 * - roads.length == n - 1
 *
 * - roads[i].length == 2
 *
 * - 0 <= a_i, b_i < n
 *
 * - a_i != b_i
 *
 * - roads represents a valid tree.
 *
 * - 1 <= seats <= 10^5
 */
public class Solution2477_MinimumFuelCostToReportToTheCapital {
    long res = 0;
    HashMap<Integer, List<Integer>> g = new HashMap<>();
    public long minimumFuelCost(int[][] roads, int seats) {
        for(int[] e : roads){
            int a = e[0], b = e[1];
            g.computeIfAbsent(a, val -> new ArrayList<>()).add(b);
            g.computeIfAbsent(b, val -> new ArrayList<>()).add(a);
        }
        if (g.size() == 0)
            return 0;

        dfs(0, -1, seats);
        return res;
    }
    
    private int dfs(int node, int parent, int seats){
        int passengers = 0;
        
        for(int child : g.get(node)){
            if(child != parent){
                int p = dfs(child, node, seats);
                passengers += p;
                res += (int) Math.ceil((double)p/seats);
            }
        }
        return passengers + 1;
    }
}
