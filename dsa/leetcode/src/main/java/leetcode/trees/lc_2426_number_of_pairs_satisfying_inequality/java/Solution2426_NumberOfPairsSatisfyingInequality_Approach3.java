package leetcode.trees.lc_2426_number_of_pairs_satisfying_inequality.java;

// Problem: Number of Pairs Satisfying Inequality
// Approach 3/3: Fenwick Tree | Coordinate Compression
// Source: https://leetcode.com/problems/number-of-pairs-satisfying-inequality/

import java.util.*;

//After solving Q 327 it is easy
/**
 * [PROBLEM STATEMENT]
 * #2426 - Number of Pairs Satisfying Inequality (Hard)
 *
 * You are given two 0-indexed integer arrays nums1 and nums2, each of size n, and an integer diff. Find the
 * number of pairs (i, j) such that:
 *
 * - 0 <= i < j <= n - 1 and
 *
 * - nums1[i] - nums1[j] <= nums2[i] - nums2[j] + diff.
 *
 * Return the number of pairs that satisfy the conditions.
 *
 * Example 1:
 *
 * Input: nums1 = [3,2,5], nums2 = [2,2,1], diff = 1
 * Output: 3
 * Explanation:
 * There are 3 pairs that satisfy the conditions:
 * 1. i = 0, j = 1: 3 - 2 <= 2 - 2 + 1. Since i < j and 1 <= 1, this pair satisfies the conditions.
 * 2. i = 0, j = 2: 3 - 5 <= 2 - 1 + 1. Since i < j and -2 <= 2, this pair satisfies the conditions.
 * 3. i = 1, j = 2: 2 - 5 <= 2 - 1 + 1. Since i < j and -3 <= 2, this pair satisfies the conditions.
 * Therefore, we return 3.
 *
 * Example 2:
 *
 * Input: nums1 = [3,-1], nums2 = [-2,2], diff = -1
 * Output: 0
 * Explanation:
 * Since there does not exist any pair that satisfies the conditions, we return 0.
 *
 * Constraints:
 *
 * - n == nums1.length == nums2.length
 *
 * - 2 <= n <= 10^5
 *
 * - -10^4 <= nums1[i], nums2[i] <= 10^4
 *
 * - -10^4 <= diff <= 10^4
 */
public class Solution2426_NumberOfPairsSatisfyingInequality_Approach3 {
    int[] bit;
    int len;

    public int query(int idx){
        int sum = 0;
        while(idx > 0){
            sum += bit[idx];
            idx -= (idx & -idx);
        }
        return sum;
    }
    public void update(int idx,int value){
        while(idx <= len){
            bit[idx] += value;
            idx += (idx & -idx);
        }
    }

    public long numberOfPairs(int[] nums1, int[] nums2, int diff) {
        int n = nums1.length;
        int[] difference = new int[n];
        for(int i = 0; i < n; i++){
            difference[i] = nums1[i] - nums2[i];
        }
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i < n; i++){
            set.add(difference[i]);
            set.add(difference[i] + diff);
        }
        List<Integer> unique = new ArrayList<>(set);
        this.len = unique.size();
        bit = new int[len+1];
        Collections.sort(unique);

        long ans = 0;
        for(int i = 0; i < n; i++){
            int compressIdx = getCompressedIdx(difference[i] + diff, unique);
            ans += query(compressIdx);
            int idxForUpdation = getCompressedIdx(difference[i],unique);
            update(idxForUpdation, 1);
        }
        return ans;
    }
    private int getCompressedIdx(int value,List<Integer> unique){
        int l = 0;
        int r = unique.size()-1;

        while(l <= r){
            int mid = l + (r - l)/2;

            if(unique.get(mid) == value)return mid+1;
            if(unique.get(mid) < value){
                l = mid + 1;
            }else{
                r = mid - 1;
            }
        }
        return -1;
    }
}
