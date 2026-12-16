package leetcode.heaps.lc_1851_minimum_interval_to_include_each_query.java;

// Problem: Minimum Interval to Include Each Query
// Approach 2/3: Minimum Interval to Include Each Query — Sorting + Two Pointers + Min Heap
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
public class Solution1851_MinimumIntervalToIncludeEachQuery_Approach2 {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int n = intervals.length;
        int m = queries.length;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<int[]> pq= new PriorityQueue<>((a,b)-> Integer.compare(a[2],b[2]));
        int[][] qInd= new int[m][2];
        for(int i=0; i<m; i++){
            qInd[i][0]=queries[i];
            qInd[i][1]=i;
        }
        Arrays.sort(qInd, (a, b) -> Integer.compare(a[0], b[0]));
        int[] ans= new int[m];
        Arrays.fill(ans, -1);
        int i=0;
        for(int j=0; j<m; j++){
            int val = qInd[j][0];
            while(i<n && intervals[i][0]<=val){
                pq.offer(new int[]{intervals[i][0], intervals[i][1], intervals[i][1]-intervals[i][0]+1});
                i++;
            }
            while(!pq.isEmpty() && pq.peek()[1]<val){
                pq.poll();
            }
            ans[qInd[j][1]]= pq.isEmpty()? -1: pq.peek()[2];
        }
        return ans;
    }
}
