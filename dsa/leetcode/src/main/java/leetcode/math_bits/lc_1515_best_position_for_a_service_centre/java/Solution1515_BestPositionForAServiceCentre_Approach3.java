package leetcode.math_bits.lc_1515_best_position_for_a_service_centre.java;

// Problem: Best Position for a Service Centre
// Approach 3/3: 4-Direction Greedy Approach + Simulation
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
public class Solution1515_BestPositionForAServiceCentre_Approach3 {
    public double distance ( double  x , double y , double x1 , double y1 )  
    {
        double xdif = Math.abs( x-x1 )  ;
        double ydif = Math.abs( y- y1 ) ; 
        return Math.sqrt( xdif* xdif + ydif* ydif )  ; 
    }
    public double getMinDistSum(int[][] positions) {
        double   x  =0 , y  = 0 ; 
        double ans  = 100000 ; 
        double  diff = 1  ; 
        int n = positions.length ; 
        for ( int i = 0 ; i < 1000 ; i++ )  
        {
            double up  = 0  , down =  0 , left = 0 , right = 0 , cur = 0   ; 
            for ( int j = 0 ; j < n ; j++  ) 
            {
                double x1 = positions[j][0]  , y1 = positions[j][1] ; 
                cur += distance ( x , y , x1 , y1 ) ; 
                //  up 
                up += distance ( x , y+diff , x1  , y1 ) ;

                //  down 
                down += distance( x , y-diff , x1 , y1 )  ; 
                
                //  left 
                left += distance ( x-diff , y , x1 , y1 )  ; 

                //  right 
                right += distance ( x+diff , y , x1 , y1 )  ; 

            }
            ans = Math.min ( ans , Math.min ( up , Math.min ( down , Math.min ( left , right ))))  ;
            // System.out.println ( cur + " " + ans ) ; 
            // System.out.println ( x + " " + y + " " + diff ) ;
            if ( cur <= ans   ) 
            {
                diff = diff/10 ; 
                
                // if (  cur-ans  > 0.0000001 ) break ; 
            }
            else if( up <= down && up <= left && up <= right )  
            {
                y = y+diff ; 
            }
            else if ( down <= up && down <= left && down <= right )
                y = y-diff; 
            else if ( left <= right && left <= up && left <= down ) 
                x = x-diff  ; 
            else if ( right <= left && right <= down && right <= up )
                x = x +diff ; 
        }
        // System.out.println ( x + " " + y + " " + diff ) ;
        return ans ; 

    }
}
