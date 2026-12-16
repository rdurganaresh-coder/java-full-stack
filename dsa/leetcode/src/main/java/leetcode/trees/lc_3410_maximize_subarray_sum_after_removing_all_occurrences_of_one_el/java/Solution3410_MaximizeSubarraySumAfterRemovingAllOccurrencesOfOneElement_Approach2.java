package leetcode.trees.lc_3410_maximize_subarray_sum_after_removing_all_occurrences_of_one_el.java;

// Problem: Maximize Subarray Sum After Removing All Occurrences of One Element
// Approach 2/3: Good Question Segment Tree 
// Source: https://leetcode.com/problems/maximize-subarray-sum-after-removing-all-occurrences-of-one-element/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3410 - Maximize Subarray Sum After Removing All Occurrences of One Element (Hard)
 *
 * You are given an integer array nums.
 *
 * You can do the following operation on the array at most once:
 *
 * - Choose any integer x such that nums remains non-empty on removing all occurrences of x.
 *
 * - Remove all occurrences of x from the array.
 *
 * Return the maximum subarray sum across all possible resulting arrays.
 *
 * Example 1:
 *
 * Input: nums = [-3,2,-2,-1,3,-2,3]
 *
 * Output: 7
 *
 * Explanation:
 *
 * We can have the following arrays after at most one operation:
 *
 * - The original array is nums = [-3, 2, -2, -1, 3, -2, 3]. The maximum subarray sum is 3 + (-2) + 3 = 4.
 *
 * - Deleting all occurences of x = -3 results in nums = [2, -2, -1, 3, -2, 3]. The maximum subarray sum is
 * 3 + (-2) + 3 = 4.
 *
 * - Deleting all occurences of x = -2 results in nums = [-3, 2, -1, 3, 3]. The maximum subarray sum is 2 +
 * (-1) + 3 + 3 = 7.
 *
 * - Deleting all occurences of x = -1 results in nums = [-3, 2, -2, 3, -2, 3]. The maximum subarray sum is
 * 3 + (-2) + 3 = 4.
 *
 * - Deleting all occurences of x = 3 results in nums = [-3, 2, -2, -1, -2]. The maximum subarray sum is 2.
 *
 * The output is max(4, 4, 7, 4, 2) = 7.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4]
 *
 * Output: 10
 *
 * Explanation:
 *
 * It is optimal to not perform any operations.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^6 <= nums[i] <= 10^6
 */
public class Solution3410_MaximizeSubarraySumAfterRemovingAllOccurrencesOfOneElement_Approach2 {
    public long maxSubarraySum(int[] nums) {
        int n=nums.length;
        long maxEle=Integer.MIN_VALUE;
        HashMap<Integer,List<Integer>>map=new HashMap<>();
        for(int i=0;i<n;i++){
            maxEle=Math.max(maxEle,nums[i]);
            if(nums[i]<0){
                map.computeIfAbsent(nums[i],k->new ArrayList<>()).add(i);
            }
        }
        if(maxEle<=0){
            return maxEle;
        }
        Segment sg=new Segment(nums);
        long ans=sg.getmax();
        for(int a:map.keySet()){
            List<Integer>ll=map.get(a);
            for(int idx:ll){
                sg.update(1,0,n-1,idx,0);
            }
            ans=Math.max(ans,sg.getmax());
            for(int idx:ll){
                sg.update(1,0,n-1,idx,a);
            }
        }
        return ans;
    }
    public static class Segment{
         public class Node{
            long totalSum;
            long Prefmax;
            long Suffmax;
            long maxSub;
            Node(long val){
                this.totalSum=val;
                this.Prefmax=val;
                this.Suffmax=val;
                this.maxSub=val;
            }
         }
            Node[]tree;
            int n;
            Segment(int[]nums){
                this.n=nums.length;
                this.tree=new Node[4*n];
                build(1,0,n-1,nums);
            }
            public void build(int node,int start,int end,int []nums){
                if(start==end){
                    tree[node]=new Node(nums[start]);
                    return;
                }
                int mid=start+(end-start)/2;
                build(2*node,start,mid,nums);
                build(2*node+1,mid+1,end,nums);
                tree[node]=merge(tree[2*node],tree[2*node+1]);
            }
            public void update(int idx,int val){
                update(1,0,n-1,idx,val);
            }
            private void update(int node,int start,int end,int idx,int val){
                if(start==end){
                    tree[node]=new Node(val);
                    return;
                }
                int mid=start+(end-start)/2;
                if(idx<=mid){
                    update(2*node,start,mid,idx,val);
                }
                else{
                    update(2*node+1,mid+1,end,idx,val);
                }
                tree[node]=merge(tree[2*node],tree[2*node+1]);
            }
            public long getmax(){
                return tree[1].maxSub;
            }
            public Node merge(Node left,Node right){
                Node parent=new Node(0);
                parent.totalSum=left.totalSum+right.totalSum;
                parent.Prefmax=Math.max(left.Prefmax,left.totalSum+right.Prefmax);
                parent.Suffmax=Math.max(left.Suffmax+right.totalSum,right.Suffmax);
                parent.maxSub=Math.max(Math.max(left.maxSub,right.maxSub),left.Suffmax+right.Prefmax);
                return parent;
            }
         }
    }
