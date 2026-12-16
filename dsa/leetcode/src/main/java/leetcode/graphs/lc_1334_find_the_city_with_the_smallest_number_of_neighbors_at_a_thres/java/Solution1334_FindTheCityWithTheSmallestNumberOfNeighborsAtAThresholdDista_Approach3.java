package leetcode.graphs.lc_1334_find_the_city_with_the_smallest_number_of_neighbors_at_a_thres.java;

// Problem: Find the City With the Smallest Number of Neighbors at a Threshold Distance
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1334 - Find the City With the Smallest Number of Neighbors at a Threshold Distance (Medium)
 *
 * There are n cities numbered from 0 to n-1. Given the array edges where edges[i] = [from_i, to_i,
 * weight_i] represents a bidirectional and weighted edge between cities from_i and to_i, and given the
 * integer distanceThreshold.
 *
 * Return the city with the smallest number of cities that are reachable through some path and whose
 * distance is at most distanceThreshold, If there are multiple such cities, return the city with the
 * greatest number.
 *
 * Notice that the distance of a path connecting cities i and j is equal to the sum of the edges' weights
 * along that path.
 *
 * Example 1:
 *
 * Input: n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], distanceThreshold = 4
 * Output: 3
 * Explanation: The figure above describes the graph.
 * The neighboring cities at a distanceThreshold = 4 for each city are:
 * City 0 -> [City 1, City 2]
 * City 1 -> [City 0, City 2, City 3]
 * City 2 -> [City 0, City 1, City 3]
 * City 3 -> [City 1, City 2]
 * Cities 0 and 3 have 2 neighboring cities at a distanceThreshold = 4, but we have to return city 3 since
 * it has the greatest number.
 *
 * Example 2:
 *
 * Input: n = 5, edges = [[0,1,2],[0,4,8],[1,2,3],[1,4,2],[2,3,1],[3,4,1]], distanceThreshold = 2
 * Output: 0
 * Explanation: The figure above describes the graph.
 * The neighboring cities at a distanceThreshold = 2 for each city are:
 * City 0 -> [City 1]
 * City 1 -> [City 0, City 4]
 * City 2 -> [City 3, City 4]
 * City 3 -> [City 2, City 4]
 * City 4 -> [City 1, City 2, City 3]
 * The city 0 has 1 neighboring city at a distanceThreshold = 2.
 *
 * Constraints:
 *
 * - 2 <= n <= 100
 *
 * - 1 <= edges.length <= n * (n - 1) / 2
 *
 * - edges[i].length == 3
 *
 * - 0 <= from_i < to_i < n
 *
 * - 1 <= weight_i, distanceThreshold <= 10^4
 *
 * - All pairs (from_i, to_i) are distinct.
 */
public class Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach3 {

    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        // Adjacency list to store the graph
        List<int[]>[] adjacencyList = new List[n];
        // Matrix to store shortest path distances from each city
        int[][] shortestPathMatrix = new int[n][n];

        // Initialize adjacency list and shortest path matrix
        for (int i = 0; i < n; i++) {
            adjacencyList[i] = new ArrayList<>();
        }

        // Populate the adjacency list with edges
        for (int[] edge : edges) {
            int start = edge[0];
            int end = edge[1];
            int weight = edge[2];
            adjacencyList[start].add(new int[] { end, weight });
            adjacencyList[end].add(new int[] { start, weight }); // For undirected graph
        }

        // Compute shortest paths from each city using SPFA algorithm
        for (int i = 0; i < n; i++) {
            spfa(n, adjacencyList, shortestPathMatrix[i], i);
        }

        // Find the city with the fewest number of reachable cities within the distance threshold
        return getCityWithFewestReachable(
            n,
            shortestPathMatrix,
            distanceThreshold
        );
    }

    // SPFA algorithm to find shortest paths from a source city
    void spfa(
        int n,
        List<int[]>[] adjacencyList,
        int[] shortestPathDistances,
        int source
    ) {
        // Queue to process nodes with updated shortest path distances
        Deque<Integer> queue = new ArrayDeque<>();
        // Array to track the number of updates for each node
        int[] updateCount = new int[n];
        queue.add(source);
        Arrays.fill(shortestPathDistances, Integer.MAX_VALUE); // Set all distances to infinity
        shortestPathDistances[source] = 0; // Distance to source itself is zero

        // Process nodes in queue
        while (!queue.isEmpty()) {
            int currentCity = queue.removeFirst();
            for (int[] neighbor : adjacencyList[currentCity]) {
                int neighborCity = neighbor[0];
                int edgeWeight = neighbor[1];

                // Update shortest path distance if a shorter path is found
                if (
                    shortestPathDistances[neighborCity] >
                    shortestPathDistances[currentCity] + edgeWeight
                ) {
                    shortestPathDistances[neighborCity] =
                        shortestPathDistances[currentCity] + edgeWeight;
                    updateCount[neighborCity]++;
                    queue.add(neighborCity);

                    // Detect negative weight cycles (not expected in this problem)
                    if (updateCount[neighborCity] > n) {
                        System.out.println("Negative weight cycle detected");
                    }
                }
            }
        }
    }

    // Determine the city with the fewest number of reachable cities within the distance threshold
    int getCityWithFewestReachable(
        int n,
        int[][] shortestPathMatrix,
        int distanceThreshold
    ) {
        int cityWithFewestReachable = -1;
        int fewestReachableCount = n;

        // Count number of cities reachable within the distance threshold for each city
        for (int i = 0; i < n; i++) {
            int reachableCount = 0;
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    continue;
                } // Skip self
                if (shortestPathMatrix[i][j] <= distanceThreshold) {
                    reachableCount++;
                }
            }
            // Update the city with the fewest reachable cities
            if (reachableCount <= fewestReachableCount) {
                fewestReachableCount = reachableCount;
                cityWithFewestReachable = i;
            }
        }
        return cityWithFewestReachable;
    }
}
