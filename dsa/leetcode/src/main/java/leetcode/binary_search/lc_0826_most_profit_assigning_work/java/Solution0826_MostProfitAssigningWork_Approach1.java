package leetcode.binary_search.lc_0826_most_profit_assigning_work.java;

// Problem: Most Profit Assigning Work
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/most-profit-assigning-work/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #826 - Most Profit Assigning Work (Medium)
 *
 * You have n jobs and m workers. You are given three arrays: difficulty, profit, and worker where:
 *
 * - difficulty[i] and profit[i] are the difficulty and the profit of the i^th job, and
 *
 * - worker[j] is the ability of j^th worker (i.e., the j^th worker can only complete a job with difficulty
 * at most worker[j]).
 *
 * Every worker can be assigned at most one job, but one job can be completed multiple times.
 *
 * - For example, if three workers attempt the same job that pays $1, then the total profit will be $3. If a
 * worker cannot complete any job, their profit is $0.
 *
 * Return the maximum profit we can achieve after assigning the workers to the jobs.
 *
 * Example 1:
 *
 * Input: difficulty = [2,4,6,8,10], profit = [10,20,30,40,50], worker = [4,5,6,7]
 * Output: 100
 * Explanation: Workers are assigned jobs of difficulty [4,4,6,6] and they get a profit of [20,20,30,30]
 * separately.
 *
 * Example 2:
 *
 * Input: difficulty = [85,47,57], profit = [24,66,99], worker = [40,25,25]
 * Output: 0
 *
 * Constraints:
 *
 * - n == difficulty.length
 *
 * - n == profit.length
 *
 * - m == worker.length
 *
 * - 1 <= n, m <= 10^4
 *
 * - 1 <= difficulty[i], profit[i], worker[i] <= 10^5
 */
public class Solution0826_MostProfitAssigningWork_Approach1 {

    public int maxProfitAssignment(
        int[] difficulty,
        int[] profit,
        int[] worker
    ) {
        List<int[]> jobProfile = new ArrayList<>();
        jobProfile.add(new int[] { 0, 0 });
        for (int i = 0; i < difficulty.length; i++) {
            jobProfile.add(new int[] { difficulty[i], profit[i] });
        }

        // Sort by difficulty values in increasing order.
        Collections.sort(jobProfile, (a, b) -> Integer.compare(a[0], b[0]));
        for (int i = 0; i < jobProfile.size() - 1; i++) {
            jobProfile.get(i + 1)[1] = Math.max(
                jobProfile.get(i)[1],
                jobProfile.get(i + 1)[1]
            );
        }

        int netProfit = 0;
        for (int i = 0; i < worker.length; i++) {
            int ability = worker[i];

            // Find the job with just smaller or equal difficulty than ability.
            int l = 0, r = jobProfile.size() - 1, jobProfit = 0;
            while (l <= r) {
                int mid = (l + r) / 2;
                if (jobProfile.get(mid)[0] <= ability) {
                    jobProfit = Math.max(jobProfit, jobProfile.get(mid)[1]);
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }

            // Increment profit of current worker to total profit.
            netProfit += jobProfit;
        }
        return netProfit;
    }
}
