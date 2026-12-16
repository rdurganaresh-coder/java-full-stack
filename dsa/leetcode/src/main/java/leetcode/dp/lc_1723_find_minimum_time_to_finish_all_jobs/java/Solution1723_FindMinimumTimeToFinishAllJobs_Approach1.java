package leetcode.dp.lc_1723_find_minimum_time_to_finish_all_jobs.java;

// Problem: Find Minimum Time to Finish All Jobs
// Approach 1/2: Binary Search on Answer Range with Backtracking | Explained
// Source: https://leetcode.com/problems/find-minimum-time-to-finish-all-jobs/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1723 - Find Minimum Time to Finish All Jobs (Hard)
 *
 * You are given an integer array jobs, where jobs[i] is the amount of time it takes to complete the i^th job.
 *
 * There are k workers that you can assign jobs to. Each job should be assigned to exactly one worker. The
 * working time of a worker is the sum of the time it takes to complete all jobs assigned to them. Your goal
 * is to devise an optimal assignment such that the maximum working time of any worker is minimized.
 *
 * Return the minimum possible maximum working time of any assignment.
 *
 * Example 1:
 *
 * Input: jobs = [3,2,3], k = 3
 * Output: 3
 * Explanation: By assigning each person one job, the maximum time is 3.
 *
 * Example 2:
 *
 * Input: jobs = [1,2,4,7,8], k = 2
 * Output: 11
 * Explanation: Assign the jobs the following way:
 * Worker 1: 1, 2, 8 (working time = 1 + 2 + 8 = 11)
 * Worker 2: 4, 7 (working time = 4 + 7 = 11)
 * The maximum working time is 11.
 *
 * Constraints:
 *
 * - 1 <= k <= jobs.length <= 12
 *
 * - 1 <= jobs[i] <= 10^7
 */
public class Solution1723_FindMinimumTimeToFinishAllJobs_Approach1 {
    public int minimumTimeRequired(int[] jobs, int k) {
        Arrays.sort(jobs);
        var n = jobs.length;
    
        if (n == k)
            return jobs[n - 1];
    
        var low = jobs[n - 1];
        var high = Arrays.stream(jobs).sum();
    
        while (low < high) {
    
            var mid = low + (high - low >> 1);
            var workerRemainingTime = new int[k];
            Arrays.fill(workerRemainingTime, mid);
    
            if (isFeasible(jobs, k, workerRemainingTime, n - 1, mid))
                high = mid;
            else
                low = mid + 1;
        }
    
        return low;
    }
    
    private boolean isFeasible(int[] jobs, int k, int[] workerRemainingTime, int i, int maxLoadPerWorker) {
        if (i == -1)
            return true;
    
        for (var j = 0; j < k; j++) {
            // incapable
            if (workerRemainingTime[j] < jobs[i])
                continue;
    
            // choose
            workerRemainingTime[j] -= jobs[i];
    
            // explore
            if (isFeasible(jobs, k, workerRemainingTime, i - 1, maxLoadPerWorker))
                return true;
    
            // unchoose
            workerRemainingTime[j] += jobs[i];
    
            // pruning
            if (workerRemainingTime[j] == maxLoadPerWorker)
                break;
        }
    
        return false;
    }
}
