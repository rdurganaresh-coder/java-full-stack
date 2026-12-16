package leetcode.math_bits.lc_0447_number_of_boomerangs.java;

// Problem: Number of Boomerangs
// Approach 1/1: Java Solution 
// Source: https://leetcode.com/problems/number-of-boomerangs/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #447 - Number of Boomerangs (Medium)
 *
 * You are given n points in the plane that are all distinct, where points[i] = [x_i, y_i]. A boomerang is a
 * tuple of points (i, j, k) such that the distance between i and j equals the distance between i and k (the
 * order of the tuple matters).
 *
 * Return the number of boomerangs.
 *
 * Example 1:
 *
 * Input: points = [[0,0],[1,0],[2,0]]
 * Output: 2
 * Explanation: The two boomerangs are [[1,0],[0,0],[2,0]] and [[1,0],[2,0],[0,0]].
 *
 * Example 2:
 *
 * Input: points = [[1,1],[2,2],[3,3]]
 * Output: 2
 *
 * Example 3:
 *
 * Input: points = [[1,1]]
 * Output: 0
 *
 * Constraints:
 *
 * - n == points.length
 *
 * - 1 <= n <= 500
 *
 * - points[i].length == 2
 *
 * - -10^4 <= x_i, y_i <= 10^4
 *
 * - All the points are unique.
 */
public class Solution0447_NumberOfBoomerangs {
    public int numberOfBoomerangs(int[][] points) {
        int n = points.length;
        if(n<3)return 0;
        int count =0;
        for(int i=0;i<n;i++){
            HashMap<Long,Integer> hm= new HashMap<>();
            for(int j=0;j<n;j++){
                if(j==i)continue;
                int y = points[i][1]-points[j][1];
                int x = points[i][0]-points[j][0];
                long key = y*y + x*x;
                hm.put(key,hm.getOrDefault(key,0)+1);
            }
            for(Map.Entry<Long,Integer> u : hm.entrySet()){
                int k = u.getValue();
                if(k>1) count+= k*(k-1);
            }
        }
        return count;
    }
}
