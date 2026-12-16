package leetcode.trees.lc_3569_maximize_count_of_distinct_primes_after_split.java;

// Problem: Maximize Count of Distinct Primes After Split
// Approach 2/3: Lazy segment tree java solution beats 96% time 
// Source: https://leetcode.com/problems/maximize-count-of-distinct-primes-after-split/

import java.util.*;
import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3569 - Maximize Count of Distinct Primes After Split (Hard)
 *
 * You are given an integer array nums having length n and a 2D integer array queries where queries[i] =
 * [idx, val].
 *
 * For each query:
 *
 * - Update nums[idx] = val.
 *
 * - Choose an integer k with 1 <= k < n to split the array into the non-empty prefix nums[0..k-1] and
 * suffix nums[k..n-1] such that the sum of the counts of distinct prime values in each part is maximum.
 *
 * Note: The changes made to the array in one query persist into the next query.
 *
 * Return an array containing the result for each query, in the order they are given.
 *
 * Example 1:
 *
 * Input: nums = [2,1,3,1,2], queries = [[1,2],[3,3]]
 *
 * Output: [3,4]
 *
 * Explanation:
 *
 * - Initially nums = [2, 1, 3, 1, 2].
 *
 * - After 1^st query, nums = [2, 2, 3, 1, 2]. Split nums into [2] and [2, 3, 1, 2]. [2] consists of 1
 * distinct prime and [2, 3, 1, 2] consists of 2 distinct primes. Hence, the answer for this query is 1 + 2
 * = 3.
 *
 * - After 2^nd query, nums = [2, 2, 3, 3, 2]. Split nums into [2, 2, 3] and [3, 2] with an answer of 2 + 2 = 4.
 *
 * - The output is [3, 4].
 *
 * Example 2:
 *
 * Input: nums = [2,1,4], queries = [[0,1]]
 *
 * Output: [0]
 *
 * Explanation:
 *
 * - Initially nums = [2, 1, 4].
 *
 * - After 1^st query, nums = [1, 1, 4]. There are no prime numbers in nums, hence the answer for this query
 * is 0.
 *
 * - The output is [0].
 *
 * Constraints:
 *
 * - 2 <= n == nums.length <= 5 * 10^4
 *
 * - 1 <= queries.length <= 5 * 10^4
 *
 * - 1 <= nums[i] <= 10^5
 *
 * - 0 <= queries[i][0] < nums.length
 *
 * - 1 <= queries[i][1] <= 10^5
 */
public class Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach2 {
    static boolean not_prime[] = new boolean[ 100000 + 1];
    static {
        not_prime[0] = true;
        not_prime[1] = true;
        for (int j = 2; j < not_prime.length; j++) {
            for (int i = 2 * j; i < not_prime.length; i += j) {
                not_prime[i] = true;
            }
        }

    }

    class segmentTree {
        int seg[];
        int lazy[];
        int ini;
        HashMap<Integer, TreeSet<Integer>> map = new HashMap<>();
        HashSet<Integer> h = new HashSet<>();

        segmentTree(int arr[]) {
            int n = arr.length;
            n = (int) Math.ceil(Math.log(n) / Math.log(2));
            n = (int) Math.pow(2, n);
            ini = n;
            n = 2 * n + 1;
            lazy = new int[n];
            seg = new int[n];
            for (int i = 0; i < arr.length; i++) {
                if (!not_prime[arr[i]]) {
                    if (map.get(arr[i]) == null) {
                        map.put(arr[i], new TreeSet<Integer>());
                    }
                    map.get(arr[i]).add(i);
                    h.add(arr[i]);
                }
            }
            for (int i : h) {
                if (map.get(i).size() > 1) {
                    updateUtil(1, 0, arr.length - 1, map.get(i).ceiling(-1), map.get(i).floor(arr.length + 1), 1,0);
                }
            }
        }

        int update(int arr[], int idx, int x) {
            TreeSet<Integer> t = map.get(arr[idx]);
            if (!not_prime[arr[idx]]) {
                if (t.size() == 1) {
//                    t.remove(idx);
                    h.remove(arr[idx]);
                } else if (t.size() == 2) {
                    updateUtil(1, 0, arr.length - 1, t.ceiling(-1), t.floor(arr.length + 1), -1,0);
//                    t.remove(idx);
                } else {
                    if (t.floor(arr.length + 1) == idx) {
                        updateUtil(1, 0, arr.length - 1, t.floor(idx - 1)+1, idx, -1,0);
//                        t.remove(idx);
                    }
                    if (t.ceiling(-1) == idx) {
                        updateUtil(1, 0, arr.length - 1, idx, t.ceiling(idx + 1)-1, -1,0);

                    }

                }
                t.remove(idx);
            }
            arr[idx] = x;
            if (!not_prime[arr[idx]]) {
                if (map.get(arr[idx]) == null) {
                    map.put(arr[idx], new TreeSet<Integer>());
                }
                h.add(arr[idx]);
                t = map.get(arr[idx]);

                if (t.size() == 0) {
                    t.add(idx);

                } else if (t.size() == 1) {
                    t.add(idx);
                    updateUtil(1, 0, arr.length - 1, t.ceiling(-1), t.floor(arr.length), 1,0);
                } else {

                    if (t.floor(arr.length + 1) < idx) {
                        updateUtil(1, 0, arr.length - 1, t.floor(idx - 1)+1, idx, 1,0);
//                        t.add(idx);
                    }
                    if (t.ceiling(-1) > idx) {
                        updateUtil(1, 0, arr.length - 1, idx, t.ceiling(idx + 1)-1, 1,0);

                    }
//                    t.add(idx);
                }
                t.add(idx);

            }

            return seg[1] + h.size()+lazy[1];

        }

        int updateUtil(int idx, int ss, int ee, int s, int e, int x,int la) {
            if (ss > e || s > ee) {
                lazy[idx]+=la;
                return seg[idx]+lazy[idx];
            } else if (ss == ee) {
                seg[idx] += x + lazy[idx]+la;
                lazy[idx] = 0;
            } else if (s<=ss && e>=ee) {
                lazy[idx] +=  x + la;
                return seg[idx] + lazy[idx];
            } else {
                int mid = ss + (ee - ss) / 2;
                seg[idx] = Math.max(updateUtil(2 * idx, ss, mid, s, e, x,la+ lazy[idx]),
                        updateUtil(2 * idx + 1, mid + 1, ee, s, e, x ,la+ lazy[idx]));
                lazy[idx]=0;
            }
            return seg[idx]+lazy[idx];
        }

    }

    public int[] maximumCount(int[] nums, int[][] qs) {
        segmentTree s = new segmentTree(nums);
        int res[] = new int[qs.length];
        for (int i = 0; i < qs.length; i++) {
            res[i] = s.update(nums, qs[i][0], qs[i][1]);
        }
        return res;
    }


}
