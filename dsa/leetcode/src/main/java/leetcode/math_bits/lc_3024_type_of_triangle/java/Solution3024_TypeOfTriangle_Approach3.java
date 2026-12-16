package leetcode.math_bits.lc_3024_type_of_triangle.java;

// Problem: Type of Triangle
// Approach 3/3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART
// Source: https://leetcode.com/problems/type-of-triangle/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3024 - Type of Triangle (Easy)
 *
 * You are given a 0-indexed integer array nums of size 3 which can form the sides of a triangle.
 *
 * - A triangle is called equilateral if it has all sides of equal length.
 *
 * - A triangle is called isosceles if it has exactly two sides of equal length.
 *
 * - A triangle is called scalene if all its sides are of different lengths.
 *
 * Return a string representing the type of triangle that can be formed or "none" if it cannot form a triangle.
 *
 * Example 1:
 *
 * Input: nums = [3,3,3]
 * Output: "equilateral"
 * Explanation: Since all the sides are of equal length, therefore, it will form an equilateral triangle.
 *
 * Example 2:
 *
 * Input: nums = [3,4,5]
 * Output: "scalene"
 * Explanation:
 * nums[0] + nums[1] = 3 + 4 = 7, which is greater than nums[2] = 5.
 * nums[0] + nums[2] = 3 + 5 = 8, which is greater than nums[1] = 4.
 * nums[1] + nums[2] = 4 + 5 = 9, which is greater than nums[0] = 3.
 * Since the sum of the two sides is greater than the third side for all three cases, therefore, it can form
 * a triangle.
 * As all the sides are of different lengths, it will form a scalene triangle.
 *
 * Constraints:
 *
 * - nums.length == 3
 *
 * - 1 <= nums[i] <= 100
 */
public class Solution3024_TypeOfTriangle_Approach3 {
    public String triangleType(int[] nums) {
        if (!isTriangle(nums)) return "none";
        if (isEquilateral(nums)) return "equilateral";
        if (isIsosceles(nums)) return "isosceles";
        return "scalene";
    }

    private boolean isTriangle(int[] nums) {
        return nums[0] + nums[1] > nums[2] &&
               nums[0] + nums[2] > nums[1] &&
               nums[1] + nums[2] > nums[0];
    }

    private boolean isEquilateral(int[] nums) {
        return nums[0] == nums[1] && nums[1] == nums[2];
    }

    private boolean isIsosceles(int[] nums) {
        return nums[0] == nums[1] || nums[1] == nums[2] || nums[0] == nums[2];
    }
}
