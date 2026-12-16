package leetcode.heaps.lc_1851_minimum_interval_to_include_each_query.java;

// Problem: Minimum Interval to Include Each Query
// Approach 3/3: Easy Approach and Easy to Understand 😊😊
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
public class Solution1851_MinimumIntervalToIncludeEachQuery_Approach3 {
    HashMap<Integer, List<Integer>> map;
    public int[] minInterval(int[][] intervals, int[] queries) {
        int lenInt = intervals.length;
        int lenQue = queries.length;

        Arrays.sort(intervals, (a, b) -> {
            return Integer.compare(
                    (a[1] - a[0]),
                    (b[1] - b[0])
            );
        });

        map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for(int i = 0;i < lenQue;i++){
            if(!map.containsKey(queries[i])){
                list.add(queries[i]);
                map.put(queries[i], new ArrayList<>());
            }
            map.get(queries[i]).add(i);
        }

        int[] ans = new int[lenQue];
        Arrays.fill(ans,-1);
        Collections.sort(list);
        for(int[] prd: intervals){
            int st = binaryS1(list, prd[0], 0, list.size()-1);
            int ed = binaryS2(list, prd[1], 0, list.size()-1);

            if(st+1 == ed) continue;
            int gp = prd[1] - prd[0]+1;
            makeCng(ans, list, gp, st, ed);
            if(list.isEmpty()) break;
        }

        return ans;
    }

    public void makeCng(int[] ans, List<Integer> lst, int gp, int st, int ed){

        int tmpSt = st+1;
        while(tmpSt < ed){
            int val = lst.get(tmpSt);
            for(int ele: map.get(val)){
                ans[ele] = gp;
            }
            tmpSt++;
        }

        ed--;
        while(ed > st){
            lst.remove(ed);
            ed--;
        }
    }

    public int binaryS1(List<Integer> list, int tar, int st, int ed){
        while(st <= ed){
            int mid = (st+ed)/2;

            if(list.get(mid) < tar) st = mid+1;
            else ed = mid-1;
        }

        return st-1;
    }

    public int binaryS2(List<Integer> list, int tar, int st, int ed){
        while(st <= ed){
            int mid = (st+ed)/2;
            if(list.get(mid) <= tar) st = mid+1;
            else ed = mid-1;
        }

        return st;
    }
}
