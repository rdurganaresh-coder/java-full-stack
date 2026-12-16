package leetcode.arrays.lc_1288_remove_covered_intervals.java;

// Problem: Remove Covered Intervals
// Approach 2/3: Super Easy Solution ✅ - Beats 90% Using Sorting 🔥
// Source: https://leetcode.com/problems/remove-covered-intervals/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1288 - Remove Covered Intervals (Medium)
 *
 * Given an array intervals where intervals[i] = [l_i, r_i] represent the interval [l_i, r_i), remove all
 * intervals that are covered by another interval in the list.
 *
 * The interval [a, b) is covered by the interval [c, d) if and only if c <= a and b <= d.
 *
 * Return the number of remaining intervals.
 *
 * Example 1:
 *
 * Input: intervals = [[1,4],[3,6],[2,8]]
 * Output: 2
 * Explanation: Interval [3,6] is covered by [2,8], therefore it is removed.
 *
 * Example 2:
 *
 * Input: intervals = [[1,4],[2,3]]
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= intervals.length <= 1000
 *
 * - intervals[i].length == 2
 *
 * - 0 <= l_i < r_i <= 10^5
 *
 * - All the given intervals are unique.
 */
public class Solution1288_RemoveCoveredIntervals_Approach2 {
    public int removeCoveredIntervals(int[][] intervals) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->{
            if(a[0] == b[0]){
              return  Integer.compare(b[1],a[1]);
            }
            return Integer.compare(a[0],b[0]);
        });
        for(int[] interval : intervals){
            pq.offer(interval);
        }
        int cnt = 1;
        int[] node = pq.poll();
        while(!pq.isEmpty()){
            if(pq.peek()[0] >= node[0] && pq.peek()[1] <= node[1]){
                pq.poll();
            }
            else{
                cnt++;
                node = pq.poll();
            }
        }
        return cnt;
    }
}
