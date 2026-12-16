package leetcode.math_bits.lc_1093_statistics_from_a_large_sample.java;

// Problem: Statistics from a Large Sample
// Approach 1/3: Fast Java Solution of 1093. Statistics from a Large Sample
// Source: https://leetcode.com/problems/statistics-from-a-large-sample/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1093 - Statistics from a Large Sample (Medium)
 *
 * You are given a large sample of integers in the range [0, 255]. Since the sample is so large, it is
 * represented by an array count where count[k] is the number of times that k appears in the sample.
 *
 * Calculate the following statistics:
 *
 * - minimum: The minimum element in the sample.
 *
 * - maximum: The maximum element in the sample.
 *
 * - mean: The average of the sample, calculated as the total sum of all elements divided by the total
 * number of elements.
 *
 * - median:
 *
 * - If the sample has an odd number of elements, then the median is the middle element once the sample is
 * sorted.
 *
 * - If the sample has an even number of elements, then the median is the average of the two middle elements
 * once the sample is sorted.
 *
 * - mode: The number that appears the most in the sample. It is guaranteed to be unique.
 *
 * Return the statistics of the sample as an array of floating-point numbers [minimum, maximum, mean,
 * median, mode]. Answers within 10^-5 of the actual answer will be accepted.
 *
 * Example 1:
 *
 * Input: count = [0,1,3,4,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0
 * ,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
 * 0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0
 * ,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
 * 0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0
 * ,0]
 * Output: [1.00000,3.00000,2.37500,2.50000,3.00000]
 * Explanation: The sample represented by count is [1,2,2,2,3,3,3,3].
 * The minimum and maximum are 1 and 3 respectively.
 * The mean is (1+2+2+2+3+3+3+3) / 8 = 19 / 8 = 2.375.
 * Since the size of the sample is even, the median is the average of the two middle elements 2 and 3, which
 * is 2.5.
 * The mode is 3 as it appears the most in the sample.
 *
 * Example 2:
 *
 * Input: count = [0,4,3,2,2,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0
 * ,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
 * 0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0
 * ,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,
 * 0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0
 * ,0]
 * Output: [1.00000,4.00000,2.18182,2.00000,1.00000]
 * Explanation: The sample represented by count is [1,1,1,1,2,2,2,3,3,4,4].
 * The minimum and maximum are 1 and 4 respectively.
 * The mean is (1+1+1+1+2+2+2+3+3+4+4) / 11 = 24 / 11 = 2.18181818... (for display purposes, the output
 * shows the rounded number 2.18182).
 * Since the size of the sample is odd, the median is the middle element 2.
 * The mode is 1 as it appears the most in the sample.
 *
 * Constraints:
 *
 * - count.length == 256
 *
 * - 0 <= count[i] <= 10^9
 *
 * - 1 <= sum(count) <= 10^9
 *
 * - The mode of the sample that count represents is unique.
 */
public class Solution1093_StatisticsFromALargeSample_Approach1 {
    public double[] sampleStats(int[] count) {
        int min = -1;
        int max = -1;
        long totalSum = 0; // Use long to prevent integer overflow
        int totalCount = 0;
        int mode = 0;

        // Pass 1: Find min, max, totalSum, totalCount, and mode
        for (int i = 0; i < 256; i++) {
            if (count[i] > 0) {
                if (min == -1) {
                    min = i; // First non-zero frequency is the minimum
                }
                max = i; // Last non-zero frequency will be the maximum
                totalSum += (long) i * count[i];
                totalCount += count[i];
                
                if (count[i] > count[mode]) {
                    mode = i;
                }
            }
        }

        double mean = (double) totalSum / totalCount;

        // Pass 2: Find the median using cumulative frequency
        int leftTarget = (totalCount + 1) / 2;
        int rightTarget = (totalCount + 2) / 2;
        int currentCount = 0;
        int leftMedian = -1;
        int rightMedian = -1;

        for (int i = 0; i < 256; i++) {
            if (count[i] > 0) {
                currentCount += count[i];
                if (leftMedian == -1 && currentCount >= leftTarget) {
                    leftMedian = i;
                }
                if (rightMedian == -1 && currentCount >= rightTarget) {
                    rightMedian = i;
                    break; // Both median elements found, exit early
                }
            }
        }

        double median = (leftMedian + rightMedian) / 2.0;

        return new double[]{min, max, mean, median, mode};
    }
}
