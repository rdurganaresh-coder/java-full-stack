package leetcode.heaps.lc_1792_maximum_average_pass_ratio.java;

// Problem: Maximum Average Pass Ratio
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/maximum-average-pass-ratio/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1792 - Maximum Average Pass Ratio (Medium)
 *
 * There is a school that has classes of students and each class will be having a final exam. You are given
 * a 2D integer array classes, where classes[i] = [pass_i, total_i]. You know beforehand that in the i^th
 * class, there are total_i total students, but only pass_i number of students will pass the exam.
 *
 * You are also given an integer extraStudents. There are another extraStudents brilliant students that are
 * guaranteed to pass the exam of any class they are assigned to. You want to assign each of the
 * extraStudents students to a class in a way that maximizes the average pass ratio across all the classes.
 *
 * The pass ratio of a class is equal to the number of students of the class that will pass the exam divided
 * by the total number of students of the class. The average pass ratio is the sum of pass ratios of all the
 * classes divided by the number of the classes.
 *
 * Return the maximum possible average pass ratio after assigning the extraStudents students. Answers within
 * 10^-5 of the actual answer will be accepted.
 *
 * Example 1:
 *
 * Input: classes = [[1,2],[3,5],[2,2]], extraStudents = 2
 * Output: 0.78333
 * Explanation: You can assign the two extra students to the first class. The average pass ratio will be
 * equal to (3/4 + 3/5 + 2/2) / 3 = 0.78333.
 *
 * Example 2:
 *
 * Input: classes = [[2,4],[3,9],[4,5],[2,10]], extraStudents = 4
 * Output: 0.53485
 *
 * Constraints:
 *
 * - 1 <= classes.length <= 10^5
 *
 * - classes[i].length == 2
 *
 * - 1 <= pass_i <= total_i <= 10^5
 *
 * - 1 <= extraStudents <= 10^5
 */
public class Solution1792_MaximumAveragePassRatio_Approach1 {

    public double maxAverageRatio(int[][] classes, int extraStudents) {
        List<Double> passRatios = new ArrayList<>();

        // Calculate initial pass ratios
        for (int classIndex = 0; classIndex < classes.length; classIndex++) {
            double initialRatio =
                (double) classes[classIndex][0] / classes[classIndex][1];
            passRatios.add(initialRatio);
        }

        while (extraStudents > 0) {
            List<Double> updatedRatios = new ArrayList<>();

            // Calculate updated pass ratios if an extra student is added
            for (
                int classIndex = 0;
                classIndex < classes.length;
                classIndex++
            ) {
                double newRatio =
                    (double) (classes[classIndex][0] + 1) /
                    (classes[classIndex][1] + 1);
                updatedRatios.add(newRatio);
            }

            int bestClassIndex = 0;
            double maximumGain = 0;

            // Find the class that gains the most from an extra student
            for (
                int classIndex = 0;
                classIndex < updatedRatios.size();
                classIndex++
            ) {
                double gain =
                    updatedRatios.get(classIndex) - passRatios.get(classIndex);
                if (gain > maximumGain) {
                    bestClassIndex = classIndex;
                    maximumGain = gain;
                }
            }

            // Update the selected class
            passRatios.set(bestClassIndex, updatedRatios.get(bestClassIndex));
            classes[bestClassIndex][0]++;
            classes[bestClassIndex][1]++;

            extraStudents--;
        }

        // Calculate the total average pass ratio
        double totalPassRatio = 0;
        for (double passRatio : passRatios) {
            totalPassRatio += passRatio;
        }

        return totalPassRatio / classes.length;
    }
}
