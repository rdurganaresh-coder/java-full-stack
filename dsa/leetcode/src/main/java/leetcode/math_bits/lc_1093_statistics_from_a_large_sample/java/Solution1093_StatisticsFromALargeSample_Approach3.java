package leetcode.math_bits.lc_1093_statistics_from_a_large_sample.java;

// Problem: Statistics from a Large Sample
// Approach 3/3: Simple Java Solution || Beat 98%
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
public class Solution1093_StatisticsFromALargeSample_Approach3 {
    public double[] sampleStats(int[] count) {
        double[] res = new double[5];
        res[0] = -1;res[4] = -1;
        double sum=0;
        double quan = 0;
        
        for(int i=0;i<count.length;i++){
            if(count[i] > 0 ){
                if(res[0] == -1) res[0] = i;
                res[1] = i;
                sum+=((long)count[i]*i);
                quan+=count[i];
                if(res[4] == -1 || count[(int)res[4]] < count[i]) res[4] = i;
            }
        }
        res[2] = sum/quan;

        double r1=0,r2=0;

        int x=0;
        for(int i=0;i<count.length;i++){
            if(x+count[i] >= quan/2){
                r1=i;
                if(x+count[i] != quan/2) r2=i;
                else {
                    i++;
                    while(i<256 && count[i] == 0) i++;
                    r2 =i;
                }
                break;
            }

            if(i>255) break;
            x+=count[i];
            if(x>quan/2) break;
        }

        if(quan %2 ==0) res[3] = (r1+r2)/2;
        else res[3] = r1;
        return res;
    }
}
