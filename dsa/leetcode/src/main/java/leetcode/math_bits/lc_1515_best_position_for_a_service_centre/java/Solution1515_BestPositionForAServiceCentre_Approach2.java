package leetcode.math_bits.lc_1515_best_position_for_a_service_centre.java;

// Problem: Best Position for a Service Centre
// Approach 2/3: 🚀🚀🚀Easy and Optimal Solution!!!
// Source: https://leetcode.com/problems/best-position-for-a-service-centre/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1515 - Best Position for a Service Centre (Hard)
 *
 * A delivery company wants to build a new service center in a new city. The company knows the positions of
 * all the customers in this city on a 2D-Map and wants to build the new center in a position such that the
 * sum of the euclidean distances to all customers is minimum.
 *
 * Given an array positions where positions[i] = [x_i, y_i] is the position of the ith customer on the map,
 * return the minimum sum of the euclidean distances to all customers.
 *
 * In other words, you need to choose the position of the service center [x_centre, y_centre] such that the
 * following formula is minimized:
 *
 * Answers within 10^-5 of the actual value will be accepted.
 *
 * Example 1:
 *
 * Input: positions = [[0,1],[1,0],[1,2],[2,1]]
 * Output: 4.00000
 * Explanation: As shown, you can see that choosing [x_centre, y_centre] = [1, 1] will make the distance to
 * each customer = 1, the sum of all distances is 4 which is the minimum possible we can achieve.
 *
 * Example 2:
 *
 * Input: positions = [[1,1],[3,3]]
 * Output: 2.82843
 * Explanation: The minimum possible sum of distances = sqrt(2) + sqrt(2) = 2.82843
 *
 * Constraints:
 *
 * - 1 <= positions.length <= 50
 *
 * - positions[i].length == 2
 *
 * - 0 <= x_i, y_i <= 100
 */
public class Solution1515_BestPositionForAServiceCentre_Approach2 
{
    public double getTotDistSum(int[][] positions, double x, double y) 
    {
        int i, n = positions.length;
        double d = 0.0, dx, dy;
        for(i = 0; i < n; i++)
        {
            dx = Math.abs(x - positions[i][0]);
            dy = Math.abs(y - positions[i][1]);
            d += Math.hypot(dx, dy);
        }
        return d;
    }
    public double getMinDistSum(int[][] positions) 
    {
        int i, n = positions.length;
        double x = 0.0, y = 0.0;

        for(i = 0; i < n; i++)
        {
            x += positions[i][0];
            y += positions[i][1];
        }

        x = x/n;
        y = y/n;

        double d = getTotDistSum(positions, x, y);

        double step = 1.0;
        double diff = 1e-7;

        int[][] directions = 
        {{1,0}, {-1,0}, {0,1}, {0,-1}, {1,1}, {1,-1}, {-1,1}, {-1,-1}};

        while(step > diff)
        {
            double bestd = d;
            double bestx = x;
            double besty = y;

            for(i = 0; i < 8; i++)
            {
                double d1 = getTotDistSum(positions, x + directions[i][0]*step, y + directions[i][1]*step);

                if(d1 < bestd)
                {
                    bestd = d1;
                    bestx = x + directions[i][0]*step;
                    besty = y + directions[i][1]*step;
                }
            }
            if(bestd < d)
            {
                d = bestd;
                x = bestx;
                y = besty;
            }
            else
            {
                step = step/2;
            }
        }
        return d;
    }
}
