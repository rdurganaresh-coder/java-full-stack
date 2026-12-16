package gfg.branch_and_bound.gfg_2152_job_assignment_problem_using_branch_and_bound.java;

// Problem: Job Assignment Problem Using Branch And Bound
// Source: https://www.geeksforgeeks.org/job-assignment-problem-using-branch-and-bound/

import java.util.*;
import java.util.Arrays;

/**
 * There are n persons and n jobs that need to be completed, one job per person. Given an n x n cost
 * matrix mat[][], where mat[i][j] represents the time taken by person i to complete job j.
 * Assign exactly one distinct job to each person such that every person gets exactly one job, and
 * every job is assigned to exactly one person so that the total time taken across all assignments is
 * minimized.
 * Return this minimum total time.
 * Examples:
 * Input: n = 2, mat = [[3, 5], [10, 1]]Output: 4Explanation: Person 0 takes time 3 for job 0 and 5 for
 * job 1, person 1 takes time 10 for job 0 and 1 for job 1.The optimal assignment is job 0 to person 0
 * and job 1 to person 1: 3 + 1 = 4.
 * Input: n = 3, mat = [[2, 1, 2], [9, 8, 1], [1, 1, 1]]Output: 3Explanation: The optimal assignment
 * is:job 1 to person 0, job 2 to person 1,job 0 to person 2, giving a total cost of 1 + 1 + 1 = 3.
 * Table of Content
 * [Naive Approach] Generate All Assignments - O(n! x n) Time and O(n) Space
 * [Expected Approach] Hungarian (or Kuhn-Munkres) Algorithm - O(n ^ 3) Time and O(n ^ 2) Space
 */
public class Solution2152_JobAssignmentProblemUsingBranchAndBound_Approach1 {
    static int ans;

    // Recursive function to assign jobs to persons
    static void assignJobs(int person, int[][] mat,
                           boolean[] vis, int cost)
    {
        int n = mat.length;

        // If all persons are assigned jobs
        if (person == n) {
            ans = Math.min(ans, cost);
            return;
        }

        // Try assigning every unassigned job
        for (int job = 0; job < n; job++) {
            if (!vis[job]) {
                vis[job] = true;

                // Assign current job to current person
                assignJobs(person + 1, mat, vis,
                           cost + mat[person][job]);

                // Backtrack
                vis[job] = false;
            }
        }
    }

    // Function to find the minimum assignment cost
    static int assignmentProb(int[][] mat)
    {
        int n = mat.length;

        ans = Integer.MAX_VALUE;
        boolean[] vis = new boolean[n];
        Arrays.fill(vis, false);

        assignJobs(0, mat, vis, 0);

        return ans;
    }

    // Driver code
    public static void main(String[] args)
    {
        int[][] mat = { { 3, 5 }, { 10, 1 } };

        System.out.println(assignmentProb(mat));
    }
}
