package leetcode.math_bits.lc_1742_maximum_number_of_balls_in_a_box.java;

// Problem: Maximum Number of Balls in a Box
// Approach 1/1: ✔️ Easiest Solution ✔️ | 🔥 HashMap 🔥 | 🌟 O(N * Log(M)) 🌟 | 2 Solutions
// Source: https://leetcode.com/problems/maximum-number-of-balls-in-a-box/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1742 - Maximum Number of Balls in a Box (Easy)
 *
 * You are working in a ball factory where you have n balls numbered from lowLimit up to highLimit inclusive
 * (i.e., n == highLimit - lowLimit + 1), and an infinite number of boxes numbered from 1 to infinity.
 *
 * Your job at this factory is to put each ball in the box with a number equal to the sum of digits of the
 * ball's number. For example, the ball number 321 will be put in the box number 3 + 2 + 1 = 6 and the ball
 * number 10 will be put in the box number 1 + 0 = 1.
 *
 * Given two integers lowLimit and highLimit, return the number of balls in the box with the most balls.
 *
 * Example 1:
 *
 * Input: lowLimit = 1, highLimit = 10
 * Output: 2
 * Explanation:
 * Box Number:  1 2 3 4 5 6 7 8 9 10 11 ...
 * Ball Count:  2 1 1 1 1 1 1 1 1 0  0  ...
 * Box 1 has the most number of balls with 2 balls.
 *
 * Example 2:
 *
 * Input: lowLimit = 5, highLimit = 15
 * Output: 2
 * Explanation:
 * Box Number:  1 2 3 4 5 6 7 8 9 10 11 ...
 * Ball Count:  1 1 1 1 2 2 1 1 1 0  0  ...
 * Boxes 5 and 6 have the most number of balls with 2 balls in each.
 *
 * Example 3:
 *
 * Input: lowLimit = 19, highLimit = 28
 * Output: 2
 * Explanation:
 * Box Number:  1 2 3 4 5 6 7 8 9 10 11 12 ...
 * Ball Count:  0 1 1 1 1 1 1 1 1 2  0  0  ...
 * Box 10 has the most number of balls with 2 balls.
 *
 * Constraints:
 *
 * - 1 <= lowLimit <= highLimit <= 10^5
 */
public class Solution1742_MaximumNumberOfBallsInABox
{
    public int countBalls(int lowLimit, int highLimit)
    {
        // Step 1: Create a HashMap to store the count of balls in each box
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxBalls = 0;

        // Step 2: Iterate over each ball from lowLimit to highLimit
        for(int i = lowLimit; i <= highLimit; i++)
        {
            // Step 3: Find the box number for the current ball
            int boxNumber = getBoxNumber(i);

            // Step 4: Update the count of balls in this box
            map.put(boxNumber, map.getOrDefault(boxNumber, 0) + 1);

            // Step 5: Update the maximum number of balls in any box
            maxBalls = Math.max(maxBalls, map.get(boxNumber));
        }       

        // Step 6: Return the maximum count found
        return maxBalls;
    }

    // Helper function to calculate the sum of digits of a number
    public int getBoxNumber(int n)
    {
        int sum = 0;

        // Step 1: Compute the sum of digits of n
        while(n > 0)
        {
            sum += (n % 10); 
            n /= 10;         
        }

        // Step 2: Return the computed sum (which is the box number)
        return sum;
    }
}
