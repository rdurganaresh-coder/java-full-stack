package leetcode.math_bits.lc_3588_find_maximum_area_of_a_triangle.java;

// Problem: Find Maximum Area of a Triangle
// Approach 2/3: Sorting + Greedy  : O(N*LogN),O(1)
// Source: https://leetcode.com/problems/find-maximum-area-of-a-triangle/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3588 - Find Maximum Area of a Triangle (Medium)
 *
 * You are given a 2D array coords of size n x 2, representing the coordinates of n points in an infinite
 * Cartesian plane.
 *
 * Find twice the maximum area of a triangle with its corners at any three elements from coords, such that
 * at least one side of this triangle is parallel to the x-axis or y-axis. Formally, if the maximum area of
 * such a triangle is A, return 2 * A.
 *
 * If no such triangle exists, return -1.
 *
 * Note that a triangle cannot have zero area.
 *
 * Example 1:
 *
 * Input: coords = [[1,1],[1,2],[3,2],[3,3]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The triangle shown in the image has a base 1 and height 2. Hence its area is 1/2 * base * height = 1.
 *
 * Example 2:
 *
 * Input: coords = [[1,1],[2,2],[3,3]]
 *
 * Output: -1
 *
 * Explanation:
 *
 * The only possible triangle has corners (1, 1), (2, 2), and (3, 3). None of its sides are parallel to the
 * x-axis or the y-axis.
 *
 * Constraints:
 *
 * - 1 <= n == coords.length <= 10^5
 *
 * - 1 <= coords[i][0], coords[i][1] <= 10^6
 *
 * - All coords[i] are unique.
 */
public class Solution3588_FindMaximumAreaOfATriangle_Approach2 {
   
    long solve(int[][] points,int x){
        Arrays.sort(points,(a,b)->a[x]-b[x]);
        int n = points.length;
        long ans = 0;
        for(int i = 0;i<n;i++){
            long min = points[i][1-x],max= points[i][1-x];
            int j = i+1;
            //greedily select the min and max points such that base is maximized
            while(j<n && points[j][x]==points[i][x]){
                min = Math.min(min,points[j][1-x]);
                max = Math.max(max,points[j][1-x]);
                j++;
            }

            long base = max-min;
            //select the third point as far as possible to increase the area
            //select left far point
            long leftArea = base * Math.abs(points[i][x]-points[0][x]);
            //select the right far point
            long rightArea = base * Math.abs(points[n-1][x]-points[i][x]);
            //update answer with max
            ans = Math.max(ans,Math.max(leftArea,rightArea));
            i = j-1;
        }
        return ans;
    }

    public long maxArea(int[][] coords) {
        //get maxArea base  parallel to Y-axis
        long ans1 = solve(coords,0);
        //get maxArea base parallel to X-axis
        long ans2 = solve(coords,1);
        long maxArea = Math.max(ans1,ans2);
        //return -1 if triangle cannot be formed
        return maxArea==0?-1:maxArea;
    }
}
