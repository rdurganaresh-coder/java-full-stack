package leetcode.heaps.lc_1851_minimum_interval_to_include_each_query.java;

// Problem: Minimum Interval to Include Each Query
// Approach 1/3: Easy Approach and Easy to Understand (Beginner Friendly) 😊😊
// Source: https://leetcode.com/problems/minimum-interval-to-include-each-query/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1851 - Minimum Interval to Include Each Query (Hard)
 *
 * You are given a 2D integer array intervals, where intervals[i] = [left_i, right_i] describes the i^th
 * interval starting at left_i and ending at right_i (inclusive). The size of an interval is defined as the
 * number of integers it contains, or more formally right_i - left_i + 1.
 *
 * You are also given an integer array queries. The answer to the j^th query is the size of the smallest
 * interval i such that left_i <= queries[j] <= right_i. If no such interval exists, the answer is -1.
 *
 * Return an array containing the answers to the queries.
 *
 * Example 1:
 *
 * Input: intervals = [[1,4],[2,4],[3,6],[4,4]], queries = [2,3,4,5]
 * Output: [3,3,1,4]
 * Explanation: The queries are processed as follows:
 * - Query = 2: The interval [2,4] is the smallest interval containing 2. The answer is 4 - 2 + 1 = 3.
 * - Query = 3: The interval [2,4] is the smallest interval containing 3. The answer is 4 - 2 + 1 = 3.
 * - Query = 4: The interval [4,4] is the smallest interval containing 4. The answer is 4 - 4 + 1 = 1.
 * - Query = 5: The interval [3,6] is the smallest interval containing 5. The answer is 6 - 3 + 1 = 4.
 *
 * Example 2:
 *
 * Input: intervals = [[2,3],[2,5],[1,8],[20,25]], queries = [2,19,5,22]
 * Output: [2,-1,4,6]
 * Explanation: The queries are processed as follows:
 * - Query = 2: The interval [2,3] is the smallest interval containing 2. The answer is 3 - 2 + 1 = 2.
 * - Query = 19: None of the intervals contain 19. The answer is -1.
 * - Query = 5: The interval [2,5] is the smallest interval containing 5. The answer is 5 - 2 + 1 = 4.
 * - Query = 22: The interval [20,25] is the smallest interval containing 22. The answer is 25 - 20 + 1 = 6.
 *
 * Constraints:
 *
 * - 1 <= intervals.length <= 10^5
 *
 * - 1 <= queries.length <= 10^5
 *
 * - intervals[i].length == 2
 *
 * - 1 <= left_i <= right_i <= 10^7
 *
 * - 1 <= queries[j] <= 10^7
 */
public class Solution1851_MinimumIntervalToIncludeEachQuery_Approach1 {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int lenInt = intervals.length;
        int lenQue = queries.length;

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        int ind = 0;
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        
        int[][] queInd = new int[lenQue][2];
        for(int i = 0; i < lenQue; i++){
            queInd[i][0] = queries[i];
            queInd[i][1] = i;
        }
        
        int[] ans = new int[lenQue];
        Arrays.sort(queInd, (a, b) -> a[0] - b[0]);
        for(int i = 0;i < lenQue;i++){
            
            int val = queInd[i][0];
            while(ind < lenInt && intervals[ind][0] <= val){
                pq.offer(new int[]{intervals[ind][0], intervals[ind][1], 
                    intervals[ind][1]-intervals[ind][0]+1 });
                ind++;
            }
            
            while(!pq.isEmpty() && pq.peek()[1] < val) pq.poll();
            
            ans[queInd[i][1]] = pq.isEmpty() ? -1 : pq.peek()[2];
        }
        
        return ans;
    }
}
