package leetcode.trees.lc_1521_find_a_value_of_a_mysterious_function_closest_to_target.java;

// Problem: Find a Value of a Mysterious Function Closest to Target
// Approach 1/3: Java n*log(max(arr)) solution, beats 83%
// Source: https://leetcode.com/problems/find-a-value-of-a-mysterious-function-closest-to-target/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1521 - Find a Value of a Mysterious Function Closest to Target (Hard)
 *
 * Winston was given the above mysterious function func. He has an integer array arr and an integer target
 * and he wants to find the values l and r that make the value |func(arr, l, r) - target| minimum possible.
 *
 * Return the minimum possible value of |func(arr, l, r) - target|.
 *
 * Notice that func should be called with the values l and r where 0 <= l, r < arr.length.
 *
 * Example 1:
 *
 * Input: arr = [9,12,3,7,15], target = 5
 * Output: 2
 * Explanation: Calling func with all the pairs of [l,r] =
 * [[0,0],[1,1],[2,2],[3,3],[4,4],[0,1],[1,2],[2,3],[3,4],[0,2],[1,3],[2,4],[0,3],[1,4],[0,4]], Winston got
 * the following results [9,12,3,7,15,8,0,3,7,0,0,3,0,0,0]. The value closest to 5 is 7 and 3, thus the
 * minimum difference is 2.
 *
 * Example 2:
 *
 * Input: arr = [1000000,1000000,1000000], target = 1
 * Output: 999999
 * Explanation: Winston called the func with all possible values of [l,r] and he always got 1000000, thus
 * the min difference is 999999.
 *
 * Example 3:
 *
 * Input: arr = [1,2,4,8,16], target = 0
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 10^5
 *
 * - 1 <= arr[i] <= 10^6
 *
 * - 0 <= target <= 10^7
 */
public class Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach1 {
    
    public int closestToTarget(int[] arr, int target) {
        int left = 0;
        int right = 0;
        int[] bitCount = new int[21];
        int ans = Integer.MAX_VALUE;
        addToBitCount(bitCount, arr[0]);
        while (left < arr.length) {
            int val = bitwiseAndFromCount(bitCount);
            ans = Math.min(ans, Math.abs(target - val));
            if (val >= target && right < arr.length - 1) {
                right++;
                addToBitCount(bitCount, arr[right]);
            } else {
                removeFromBitCount(bitCount, arr[left]);
                if (left == right && left == arr.length - 1) {
                    break;
                } else if (left == right) {
                    left++;
                    right++;
                    addToBitCount(bitCount, arr[right]);
                } else {
                    left++;
                }
            }
        }
        return ans;
    }


    void addToBitCount(int[] arr, int val) {
        arr[20]++;
        for (int i = 0; i < 20; i++) {
            arr[i] += (val & (1 << i)) > 0 ? 1 : 0;
        }
    }

    void removeFromBitCount(int[] arr, int val) {
        arr[20]--;
        for (int i = 0; i < 20; i++) {
            arr[i] -= (val & (1 << i)) > 0 ? 1 : 0;
        }
    }

    int bitwiseAndFromCount(int[] arr) {
        int all = arr[20];
        int result = 0;
        for (int i = 0; i < 20; i++) {
            result |= arr[i] == all ? 1 << i : 0;
        }
        return result;
    }
}
