package leetcode.design.lc_3244_shortest_distance_after_road_addition_queries_ii.java;

// Problem: Shortest Distance After Road Addition Queries II
// Approach 1/2: java simple 100% beats solution 
// Source: https://leetcode.com/problems/shortest-distance-after-road-addition-queries-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3244 - Shortest Distance After Road Addition Queries II (Hard)
 *
 * You are given an integer n and a 2D integer array queries.
 *
 * There are n cities numbered from 0 to n - 1. Initially, there is a unidirectional road from city i to
 * city i + 1 for all 0 <= i < n - 1.
 *
 * queries[i] = [u_i, v_i] represents the addition of a new unidirectional road from city u_i to city v_i.
 * After each query, you need to find the length of the shortest path from city 0 to city n - 1.
 *
 * There are no two queries such that queries[i][0] < queries[j][0] < queries[i][1] < queries[j][1].
 *
 * Return an array answer where for each i in the range [0, queries.length - 1], answer[i] is the length of
 * the shortest path from city 0 to city n - 1 after processing the first i + 1 queries.
 *
 * Example 1:
 *
 * Input: n = 5, queries = [[2,4],[0,2],[0,4]]
 *
 * Output: [3,2,1]
 *
 * Explanation:
 *
 * After the addition of the road from 2 to 4, the length of the shortest path from 0 to 4 is 3.
 *
 * After the addition of the road from 0 to 2, the length of the shortest path from 0 to 4 is 2.
 *
 * After the addition of the road from 0 to 4, the length of the shortest path from 0 to 4 is 1.
 *
 * Example 2:
 *
 * Input: n = 4, queries = [[0,3],[0,2]]
 *
 * Output: [1,1]
 *
 * Explanation:
 *
 * After the addition of the road from 0 to 3, the length of the shortest path from 0 to 3 is 1.
 *
 * After the addition of the road from 0 to 2, the length of the shortest path remains 1.
 *
 * Constraints:
 *
 * - 3 <= n <= 10^5
 *
 * - 1 <= queries.length <= 10^5
 *
 * - queries[i].length == 2
 *
 * - 0 <= queries[i][0] < queries[i][1] < n
 *
 * - 1 < queries[i][1] - queries[i][0]
 *
 * - There are no repeated roads among the queries.
 *
 * - There are no two queries such that i != j and queries[i][0] < queries[j][0] < queries[i][1] < queries[j][1].
 */
public class Solution3244_ShortestDistanceAfterRoadAdditionQueriesIi_Approach1 {

    int[] map;
    int size = 0;

    void put(int key, int val) {
      if (map[key] == -1)
        size++;
      map[key] = val;
    }

    boolean containsKey(int key) {
      return map[key] != -1;
    }

    int get(int key) {
      return map[key];
    }

    int remove(int key) {
      var val = map[key];
      map[key] = -1;
      size--;
      return val;
    }

    int size() {
      return size;
    }

    public int[] shortestDistanceAfterQueries(int n, int[][] queries) {
      map = new int[n];
      Arrays.fill(map, -1);

      for (int i = 0; i < n - 1; ++i) {
        put(i, i + 1);
      }
      int res[] = new int[queries.length], qi = 0;
      for (int[] q : queries) {
        int i = q[0], j = q[1];
        if (containsKey(i) && get(i) < j) {
          int v = i;
          while (v < j && containsKey(v)) {
            v = remove(v);
          }
          put(i, j);
        }
        res[qi++] = size();
      }
      return res;
    }
  }
