package leetcode.math_bits.lc_0976_largest_perimeter_triangle.java;

// Problem: Largest Perimeter Triangle
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/largest-perimeter-triangle/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #976 - Largest Perimeter Triangle (Easy)
 *
 * Given an integer array nums, return the largest perimeter of a triangle with a non-zero area, formed from
 * three of these lengths. If it is impossible to form any triangle of a non-zero area, return 0.
 *
 * Example 1:
 *
 * Input: nums = [2,1,2]
 * Output: 5
 * Explanation: You can form a triangle with three side lengths: 1, 2, and 2.
 *
 * Example 2:
 *
 * Input: nums = [1,2,1,10]
 * Output: 0
 * Explanation:
 * You cannot use the side lengths 1, 1, and 2 to form a triangle.
 * You cannot use the side lengths 1, 1, and 10 to form a triangle.
 * You cannot use the side lengths 1, 2, and 10 to form a triangle.
 * As we cannot use any three side lengths to form a triangle of non-zero area, we return 0.
 *
 * Constraints:
 *
 * - 3 <= nums.length <= 10^4
 *
 * - 1 <= nums[i] <= 10^6
 */
public class Solution0976_LargestPerimeterTriangle_Approach1 {
    public int largestPerimeter(int[] A) {
        Arrays.sort(A);
        for (int i = A.length - 3; i >= 0; --i)
            if (A[i] + A[i+1] > A[i+2])
                return A[i] + A[i+1] + A[i+2];
        return 0;
    }
}
