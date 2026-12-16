package leetcode.dp.lc_1335_minimum_difficulty_of_a_job_schedule.java;

// Problem: Minimum Difficulty of a Job Schedule
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/minimum-difficulty-of-a-job-schedule/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1335 - Minimum Difficulty of a Job Schedule (Hard)
 *
 * You want to schedule a list of jobs in d days. Jobs are dependent (i.e To work on the i^th job, you have
 * to finish all the jobs j where 0 <= j < i).
 *
 * You have to finish at least one task every day. The difficulty of a job schedule is the sum of
 * difficulties of each day of the d days. The difficulty of a day is the maximum difficulty of a job done
 * on that day.
 *
 * You are given an integer array jobDifficulty and an integer d. The difficulty of the i^th job is
 * jobDifficulty[i].
 *
 * Return the minimum difficulty of a job schedule. If you cannot find a schedule for the jobs return -1.
 *
 * Example 1:
 *
 * Input: jobDifficulty = [6,5,4,3,2,1], d = 2
 * Output: 7
 * Explanation: First day you can finish the first 5 jobs, total difficulty = 6.
 * Second day you can finish the last job, total difficulty = 1.
 * The difficulty of the schedule = 6 + 1 = 7
 *
 * Example 2:
 *
 * Input: jobDifficulty = [9,9,9], d = 4
 * Output: -1
 * Explanation: If you finish a job per day you will still have a free day. you cannot find a schedule for
 * the given jobs.
 *
 * Example 3:
 *
 * Input: jobDifficulty = [1,1,1], d = 3
 * Output: 3
 * Explanation: The schedule is one job per day. total difficulty will be 3.
 *
 * Constraints:
 *
 * - 1 <= jobDifficulty.length <= 300
 *
 * - 0 <= jobDifficulty[i] <= 1000
 *
 * - 1 <= d <= 10
 */
public class Solution1335_MinimumDifficultyOfAJobSchedule {
    Map<String, Integer> cache;

    public int minDifficulty(int[] jobDifficulty, int d) {
        if(d > jobDifficulty.length)
            return -1;
        cache = new HashMap<>();
        return dfs(0, d, -1, jobDifficulty);        
    }
  
    private int dfs(int i, int d, int cur_max, int[] jobDiff){
        if(i == jobDiff.length)
            return (d == 0)? 0: (int)1e9;
        if(d == 0)
            return (int)1e9;
        String cur_state = i + "," + d + "," + cur_max;
        if(cache.containsKey(cur_state))
            return cache.get(cur_state);
        
        cur_max = Math.max(cur_max, jobDiff[i]);
        int res = Math.min(
                dfs(i + 1, d, cur_max, jobDiff),
                cur_max + dfs(i + 1, d - 1, -1, jobDiff)
        );
        cache.put(cur_state, res);
        return res;            
    }
}
