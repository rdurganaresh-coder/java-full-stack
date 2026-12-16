package leetcode.trees.lc_2426_number_of_pairs_satisfying_inequality.java;

// Problem: Number of Pairs Satisfying Inequality
// Approach 2/3: Easy Approach and Easy to Understand (Beginner Friendly) 😊😊
// Source: https://leetcode.com/problems/number-of-pairs-satisfying-inequality/

import java.util.*;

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
public class Solution2426_NumberOfPairsSatisfyingInequality_Approach2 {
    public long numberOfPairs(int[] nums1, int[] nums2, int diff) {
        int len = nums1.length;
        
        ArrayList<Integer> lst = new ArrayList<>();
        for(int i = 0; i < len; i++){
            lst.add(nums1[i]-nums2[i]);
        }
        Collections.sort(lst);
        
        long ans = 0;
        for(int i = 0; i < len-1; i++){
            int gap = nums1[i]-nums2[i];
            int sz = lst.size();
            int indOri = binaryExact(lst, gap, 0, sz-1);
            
            int indInc = binaryInc(lst, gap-diff, 0, sz-1);
            lst.remove(indOri);
            ans += (sz-indInc);
            if(gap-diff <= gap) ans--;
        }
        
        return ans;
    }
    
    public int binaryExact(ArrayList<Integer> lst, int tar, int st, int ed){
        while(st<=ed){
            int mid = st+(ed-st)/2;
            if(lst.get(mid) == tar) return mid;
            else if(lst.get(mid) < tar) st = mid+1;
            else ed = mid-1;
        }
        
        return -1;
    }
    
    public int binaryInc(ArrayList<Integer> lst, int tar, int st, int ed){
        while(st<=ed){
            int mid = st+(ed-st)/2;
            if(lst.get(mid) < tar) st = mid+1;
            else ed = mid-1;
        }
        
        return st;
    }
}
