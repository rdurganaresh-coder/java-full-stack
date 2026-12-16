package leetcode.trees.lc_1521_find_a_value_of_a_mysterious_function_closest_to_target.java;

// Problem: Find a Value of a Mysterious Function Closest to Target
// Approach 3/3: java segment Tree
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
public class Solution1521_FindAValueOfAMysteriousFunctionClosestToTarget_Approach3 {
    public int closestToTarget(int[] arr, int target) {
        SegTree sg = new SegTree(arr.length, arr);
        int ans = Integer.MAX_VALUE, n = arr.length;
        for (int i = 0; i < n; i++) {
            int l = i, r = n - 1;
            while (l <= r) {
                int mid = l + (r - l) / 2;
                int x = sg.find(0, 0, n - 1, i, mid, arr[i]);
                ans = Math.min(Math.abs(x - target), ans);
                if (x <= target) {
                    r = mid - 1;
                } else
                    l = mid + 1;
            }
        }

        return ans;
    }

    class SegTree {
        int[] seg;
        int[] arr;

        public SegTree(int n, int[] arr) {
            seg = new int[4 * n];
            this.arr = arr;
            build(0, 0, n - 1);
        }

        public void build(int i, int l, int r) {
            if (l == r) {
                seg[i] = arr[l];
                return;
            }
            int mid = l + (r - l) / 2;
            build(2 * i + 1, l, mid);
            build(2 * i + 2, mid + 1, r);
            seg[i] = seg[2 * i + 1] & seg[2 * i + 2];
        }

        public int find(int i, int tl, int tr, int l, int r, int ans) {
            // no overlap
            if (r < tl || l > tr) {
                return ans;
            }

            // full overlap
            if (l <= tl && tr <= r) {
                return seg[i] & ans;
            }
            // partial overlap
            int mid = tl + (tr - tl) / 2;
            if (r <= mid) {
                return find(2 * i + 1, tl, mid, l, r, ans);
            } else if (l > mid) {
                return find(2 * i + 2, mid + 1, tr, l, r, ans);
            }
            return find(2 * i + 1, tl, mid, l, r, ans) & find(2 * i + 2, mid + 1, tr, l, r, ans);
        }
    }
}
