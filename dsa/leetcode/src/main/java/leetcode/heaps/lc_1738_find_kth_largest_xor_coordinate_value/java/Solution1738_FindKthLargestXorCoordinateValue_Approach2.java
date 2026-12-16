package leetcode.heaps.lc_1738_find_kth_largest_xor_coordinate_value.java;

// Problem: Find Kth Largest XOR Coordinate Value
// Approach 2/2: [JAVA] Simple Prefix Sum + Sorting | Easy Code
// Source: https://leetcode.com/problems/find-kth-largest-xor-coordinate-value/

import java.util.*;

/*
Note:
    I always write my solutions in this detailed, story-like style because:
        1. It forces me to understand *why* each step works, not just *how*.
        2. It helps future readers (and myself) recall the reasoning process.
        3. It documents both the dead ends and the final approach,
            showing the evolution of thought.
        4. It’s more than just code—it’s a guided explanation, almost like a tutorial.

        If you find this style useful, please consider giving an upvote ❤️
        so others can benefit from this explanation too!
*/

/**
 * [PROBLEM STATEMENT]
 * #1738 - Find Kth Largest XOR Coordinate Value (Medium)
 *
 * You are given a 2D matrix of size m x n, consisting of non-negative integers. You are also given an integer k.
 *
 * The value of coordinate (a, b) of the matrix is the XOR of all matrix[i][j] where 0 <= i <= a < m and 0
 * <= j <= b < n (0-indexed).
 *
 * Find the k^th largest value (1-indexed) of all the coordinates of matrix.
 *
 * Example 1:
 *
 * Input: matrix = [[5,2],[1,6]], k = 1
 * Output: 7
 * Explanation: The value of coordinate (0,1) is 5 XOR 2 = 7, which is the largest value.
 *
 * Example 2:
 *
 * Input: matrix = [[5,2],[1,6]], k = 2
 * Output: 5
 * Explanation: The value of coordinate (0,0) is 5 = 5, which is the 2nd largest value.
 *
 * Example 3:
 *
 * Input: matrix = [[5,2],[1,6]], k = 3
 * Output: 4
 * Explanation: The value of coordinate (1,0) is 5 XOR 1 = 4, which is the 3rd largest value.
 *
 * Constraints:
 *
 * - m == matrix.length
 *
 * - n == matrix[i].length
 *
 * - 1 <= m, n <= 1000
 *
 * - 0 <= matrix[i][j] <= 10^6
 *
 * - 1 <= k <= m * n
 */
public class Solution1738_FindKthLargestXorCoordinateValue_Approach2 {
    public int kthLargestValue(int[][] M, int k) {

        /*
            We maintain a dp[i][j], which strores the xor value upto (i,j).
            Now for the i+1, row, we maintain a temp variable, which stores the xor upto
            jth element in that row.
            So now dp[i+1][j] = dp[i][j] ^ temp ;

            Then simply store each dp[i][j] value in a array, and return the Kth largest.
        */

        int m = M.length ;
        int n = M[0].length ;

        int[][] dp = new int[m][n] ;

        int len = m * n ;
        int[] res = new int[len] ;
        int idx = 0 ;

        int curr = 0 ;
        for(int c = 0 ; c < n ; c++)
        {
            curr ^= M[0][c] ;
            dp[0][c] = curr ;
            res[idx++] = curr ;
        }

        for(int r = 1 ; r < m ; r++)
        {
            int temp = 0 ;
            for(int c = 0 ; c < n ; c++)
            {
                temp ^= M[r][c] ;
                int val = temp^dp[r-1][c] ;
                dp[r][c] = val ;
                res[idx++] = val ;
            }
        }

        Arrays.sort(res) ;

        return res[len - k] ;
        
    }
}
