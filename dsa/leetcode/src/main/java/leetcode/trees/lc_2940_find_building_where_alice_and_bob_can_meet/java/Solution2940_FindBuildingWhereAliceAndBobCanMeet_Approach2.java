package leetcode.trees.lc_2940_find_building_where_alice_and_bob_can_meet.java;

// Problem: Find Building Where Alice and Bob Can Meet
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/find-building-where-alice-and-bob-can-meet/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2940 - Find Building Where Alice and Bob Can Meet (Hard)
 *
 * You are given a 0-indexed array heights of positive integers, where heights[i] represents the height of
 * the i^th building.
 *
 * If a person is in building i, they can move to any other building j if and only if i < j and heights[i] <
 * heights[j].
 *
 * You are also given another array queries where queries[i] = [a_i, b_i]. On the i^th query, Alice is in
 * building a_i while Bob is in building b_i.
 *
 * Return an array ans where ans[i] is the index of the leftmost building where Alice and Bob can meet on
 * the i^th query. If Alice and Bob cannot move to a common building on query i, set ans[i] to -1.
 *
 * Example 1:
 *
 * Input: heights = [6,4,8,5,2,7], queries = [[0,1],[0,3],[2,4],[3,4],[2,2]]
 * Output: [2,5,-1,5,2]
 * Explanation: In the first query, Alice and Bob can move to building 2 since heights[0] < heights[2] and
 * heights[1] < heights[2].
 * In the second query, Alice and Bob can move to building 5 since heights[0] < heights[5] and heights[3] <
 * heights[5].
 * In the third query, Alice cannot meet Bob since Alice cannot move to any other building.
 * In the fourth query, Alice and Bob can move to building 5 since heights[3] < heights[5] and heights[4] <
 * heights[5].
 * In the fifth query, Alice and Bob are already in the same building.
 * For ans[i] != -1, It can be shown that ans[i] is the leftmost building where Alice and Bob can meet.
 * For ans[i] == -1, It can be shown that there is no building where Alice and Bob can meet.
 *
 * Example 2:
 *
 * Input: heights = [5,3,8,2,6,1,4,6], queries = [[0,7],[3,5],[5,2],[3,0],[1,6]]
 * Output: [7,6,-1,4,6]
 * Explanation: In the first query, Alice can directly move to Bob's building since heights[0] < heights[7].
 * In the second query, Alice and Bob can move to building 6 since heights[3] < heights[6] and heights[5] <
 * heights[6].
 * In the third query, Alice cannot meet Bob since Bob cannot move to any other building.
 * In the fourth query, Alice and Bob can move to building 4 since heights[3] < heights[4] and heights[0] <
 * heights[4].
 * In the fifth query, Alice can directly move to Bob's building since heights[1] < heights[6].
 * For ans[i] != -1, It can be shown that ans[i] is the leftmost building where Alice and Bob can meet.
 * For ans[i] == -1, It can be shown that there is no building where Alice and Bob can meet.
 *
 * Constraints:
 *
 * - 1 <= heights.length <= 5 * 10^4
 *
 * - 1 <= heights[i] <= 10^9
 *
 * - 1 <= queries.length <= 5 * 10^4
 *
 * - queries[i] = [a_i, b_i]
 *
 * - 0 <= a_i, b_i <= heights.length - 1
 */
public class Solution2940_FindBuildingWhereAliceAndBobCanMeet_Approach2 {

    public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
        List<List<List<Integer>>> storeQueries = new ArrayList<>(
            heights.length
        );
        for (int i = 0; i < heights.length; i++) storeQueries.add(
            new ArrayList<>()
        );
        PriorityQueue<List<Integer>> maxIndex = new PriorityQueue<>(
            (a, b) -> a.get(0) - b.get(0)
        );
        int[] result = new int[queries.length];
        Arrays.fill(result, -1);

        //Store the mappings for all queries in storeQueries.
        for (int currQuery = 0; currQuery < queries.length; currQuery++) {
            int a = queries[currQuery][0], b = queries[currQuery][1];
            if (a < b && heights[a] < heights[b]) {
                result[currQuery] = b;
            } else if (a > b && heights[a] > heights[b]) {
                result[currQuery] = a;
            } else if (a == b) {
                result[currQuery] = a;
            } else {
                storeQueries
                    .get(Math.max(a, b))
                    .add(
                        Arrays.asList(
                            Math.max(heights[a], heights[b]),
                            currQuery
                        )
                    );
            }
        }

        //If the priority queue's minimum pair value is less than the current index of height, it is an answer to the query.
        for (int index = 0; index < heights.length; index++) {
            while (
                !maxIndex.isEmpty() && maxIndex.peek().get(0) < heights[index]
            ) {
                result[maxIndex.peek().get(1)] = index;
                maxIndex.poll();
            }
            // Push the with their maximum index as the current index in the priority queue.
            for (List<Integer> element : storeQueries.get(index)) {
                maxIndex.offer(element);
            }
        }
        return result;
    }
}
