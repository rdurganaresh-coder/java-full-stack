package leetcode.dp.lc_1723_find_minimum_time_to_finish_all_jobs.java;

// Problem: Find Minimum Time to Finish All Jobs
// Approach 2/2: Minimize Maximum Working Time for Job Assignment Using Binary Search and Backtracking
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
public class Solution1723_FindMinimumTimeToFinishAllJobs_Approach2 {
    public int minimumTimeRequired(int[] jobs, int k) {
        int lo=jobs[0];
        int hi=jobs[0];
        int ans=0;
        for(int i=1;i<jobs.length;i++){
            if(jobs[i]>lo){
                lo=jobs[i];
            }
            hi+=jobs[i];
        }
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int workers[]=new int[k];
            if(is(jobs,0,workers,mid)) {
                ans=mid;
                hi=mid-1;
            }
            else{
                lo=mid+1;
            }
        }
        return ans;
    }
    public boolean is(int[] jobs, int idx, int[] workers, int maxTime) {
        if(idx==jobs.length){
            return true;
        }
        for(int i=0;i<workers.length;i++) {
            if (workers[i]+jobs[idx]<=maxTime){
                workers[i]+=jobs[idx];
                if(is(jobs,idx+1,workers,maxTime)){
                    return true;
                }
                workers[i]-=jobs[idx];
            }
            if(workers[i]==0){
                break;
            }
        }
        return false;
    }
}
