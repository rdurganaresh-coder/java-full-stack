package leetcode.math_bits.lc_0478_generate_random_point_in_a_circle.java;

// Problem: Generate Random Point in a Circle
// Approach 2/2: Easy Rejection Sampling
// Source: https://leetcode.com/problems/generate-random-point-in-a-circle/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #478 - Generate Random Point in a Circle (Medium)
 *
 * Given the radius and the position of the center of a circle, implement the function randPoint which
 * generates a uniform random point inside the circle.
 *
 * Implement the Solution class:
 *
 * - Solution(double radius, double x_center, double y_center) initializes the object with the radius of the
 * circle radius and the position of the center (x_center, y_center).
 *
 * - randPoint() returns a random point inside the circle. A point on the circumference of the circle is
 * considered to be in the circle. The answer is returned as an array [x, y].
 *
 * Example 1:
 *
 * Input
 * ["Solution", "randPoint", "randPoint", "randPoint"]
 * [[1.0, 0.0, 0.0], [], [], []]
 * Output
 * [null, [-0.02493, -0.38077], [0.82314, 0.38945], [0.36572, 0.17248]]
 *
 * Explanation
 * Solution solution = new Solution(1.0, 0.0, 0.0);
 * solution.randPoint(); // return [-0.02493, -0.38077]
 * solution.randPoint(); // return [0.82314, 0.38945]
 * solution.randPoint(); // return [0.36572, 0.17248]
 *
 * Constraints:
 *
 * - 0 < radius <= 10^8
 *
 * - -10^7 <= x_center, y_center <= 10^7
 *
 * - At most 3 * 10^4 calls will be made to randPoint.
 */
public class Solution0478_GenerateRandomPointInACircle_Approach2 {

    Random ran;
    double cenx,ceny,r;

    public Solution0478_GenerateRandomPointInACircle_Approach2(double radius, double x_center, double y_center) {
        ran = new Random();
        cenx = x_center;
        ceny = y_center;
        r = radius;
    }
    
    public double[] randPoint() {

        double nx = -r+Math.random()*2*r;
        double ny = -r+Math.random()*2*r;

        if(nx*nx + ny*ny <=r*r){
            return new double[]{cenx+nx,ceny+ny};
        }
        return randPoint();
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution0478_GenerateRandomPointInACircle_Approach2(radius, x_center, y_center);
 * double[] param_1 = obj.randPoint();
 */
