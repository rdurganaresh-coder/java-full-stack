package leetcode.heaps.lc_0857_minimum_cost_to_hire_k_workers.java;

// Problem: Minimum Cost to Hire K Workers
// Approach 1/1: Official Editorial #1
// Source: https://leetcode.com/problems/minimum-cost-to-hire-k-workers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #857 - Minimum Cost to Hire K Workers (Hard)
 *
 * There are n workers. You are given two integer arrays quality and wage where quality[i] is the quality of
 * the i^th worker and wage[i] is the minimum wage expectation for the i^th worker.
 *
 * We want to hire exactly k workers to form a paid group. To hire a group of k workers, we must pay them
 * according to the following rules:
 *
 * - Every worker in the paid group must be paid at least their minimum wage expectation.
 *
 * - In the group, each worker's pay must be directly proportional to their quality. This means if a
 * worker's quality is double that of another worker in the group, then they must be paid twice as much as
 * the other worker.
 *
 * Given the integer k, return the least amount of money needed to form a paid group satisfying the above
 * conditions. Answers within 10^-5 of the actual answer will be accepted.
 *
 * Example 1:
 *
 * Input: quality = [10,20,5], wage = [70,50,30], k = 2
 * Output: 105.00000
 * Explanation: We pay 70 to 0^th worker and 35 to 2^nd worker.
 *
 * Example 2:
 *
 * Input: quality = [3,1,10,10,1], wage = [4,8,2,2,7], k = 3
 * Output: 30.66667
 * Explanation: We pay 4 to 0^th worker, 13.33333 to 2^nd and 3^rd workers separately.
 *
 * Constraints:
 *
 * - n == quality.length == wage.length
 *
 * - 1 <= k <= n <= 10^4
 *
 * - 1 <= quality[i], wage[i] <= 10^4
 */
public class Solution0857_MinimumCostToHireKWorkers {

    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;
        double totalCost = Double.MAX_VALUE;
        double currentTotalQuality = 0;
        List<Pair<Double, Integer>> wageToQualityRatio = new ArrayList<>();

        // Calculate wage-to-quality ratio for each worker
        for (int i = 0; i < n; i++) {
            wageToQualityRatio.add(
                new Pair<>((double) wage[i] / quality[i], quality[i])
            );
        }

        // Sort workers based on their wage-to-quality ratio
        Collections.sort(
            wageToQualityRatio,
            Comparator.comparingDouble(Pair::getKey)
        );

        // Use a priority queue to keep track of the highest quality workers
        PriorityQueue<Integer> workers = new PriorityQueue<>(
            Collections.reverseOrder()
        );

        // Iterate through workers
        for (int i = 0; i < n; i++) {
            workers.add(wageToQualityRatio.get(i).getValue());
            currentTotalQuality += wageToQualityRatio.get(i).getValue();

            // If we have more than k workers,
            // remove the one with the highest quality
            if (workers.size() > k) {
                currentTotalQuality -= workers.poll();
            }

            // If we have exactly k workers,
            // calculate the total cost and update if it's the minimum
            if (workers.size() == k) {
                totalCost = Math.min(
                    totalCost,
                    currentTotalQuality * wageToQualityRatio.get(i).getKey()
                );
            }
        }
        return totalCost;
    }
}
