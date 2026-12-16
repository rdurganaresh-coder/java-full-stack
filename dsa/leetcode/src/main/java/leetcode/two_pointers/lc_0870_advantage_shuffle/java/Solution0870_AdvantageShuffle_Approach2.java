package leetcode.two_pointers.lc_0870_advantage_shuffle.java;

// Problem: Advantage Shuffle
// Approach 2/3: simple binary search approach(beats 98.37%)
// Source: https://leetcode.com/problems/advantage-shuffle/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #870 - Advantage Shuffle (Medium)
 *
 * You are given two integer arrays nums1 and nums2 both of the same length. The advantage of nums1 with
 * respect to nums2 is the number of indices i for which nums1[i] > nums2[i].
 *
 * Return any permutation of nums1 that maximizes its advantage with respect to nums2.
 *
 * Example 1:
 *
 * Input: nums1 = [2,7,11,15], nums2 = [1,10,4,11]
 * Output: [2,11,7,15]
 *
 * Example 2:
 *
 * Input: nums1 = [12,24,8,32], nums2 = [13,25,32,11]
 * Output: [24,32,8,12]
 *
 * Constraints:
 *
 * - 1 <= nums1.length <= 10^5
 *
 * - nums2.length == nums1.length
 *
 * - 0 <= nums1[i], nums2[i] <= 10^9
 */
public class Solution0870_AdvantageShuffle_Approach2 {
    public int[] advantageCount(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int[] ans = new int[n];
        boolean[] check = new boolean[n];
        Arrays.sort(nums1);
        for(int i=0;i<n;i++){
            int ind = ceil(nums2[i],nums1,n);
            while(ind<n && check[ind]){
                ind++;
            }
            if(ind==n){
                int k=0;
                while(check[k]==true){
                    k++;
                }
                check[k]=true;
                ans[i]=nums1[k];
            }
            else{
                check[ind]=true;
                ans[i]=nums1[ind];
            }
        }
        return ans;
    }
    int ceil(int x,int[] nums,int n){
        int l=0,r=n-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(x<nums[mid]){
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return r+1;
    }
}
