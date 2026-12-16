package leetcode.dp.lc_0805_split_array_with_same_average.java;

// Problem: Split Array With Same Average
// Approach 1/1: I’m Offering You a Choice: Meet-in-the-Middle or Walk Away
// Source: https://leetcode.com/problems/split-array-with-same-average/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #805 - Split Array With Same Average (Hard)
 *
 * You are given an integer array nums.
 *
 * You should move each element of nums into one of the two arrays A and B such that A and B are non-empty,
 * and average(A) == average(B).
 *
 * Return true if it is possible to achieve that and false otherwise.
 *
 * Note that for an array arr, average(arr) is the sum of all the elements of arr over the length of arr.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,5,6,7,8]
 * Output: true
 * Explanation: We can split the array into [1,4,5,8] and [2,3,6,7], and both of them have an average of 4.5.
 *
 * Example 2:
 *
 * Input: nums = [3,1]
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 30
 *
 * - 0 <= nums[i] <= 10^4
 */
public class Solution0805_SplitArrayWithSameAverage {

    private Map<Integer, TreeSet<Integer>> generator(int[] nums, int start, int end) {
        Map<Integer,TreeSet<Integer>> result = new HashMap<>();
        int n=end-start+1;
        int total=1<<n; // total subsets = 2^n

        for(int mask=0;mask<total;mask++){
            int sum=0;
            int count=0;
            for(int j=0;j<n;j++){
                if((mask & (1<<j))!=0){
                    sum+=nums[start+j];
                    count++;
                }
            }
            if(!result.containsKey(count)){
                result.put(count,new TreeSet<>());
            }
            result.get(count).add(sum);
        }
        return result;
    }

    public boolean splitArraySameAverage(int[] nums) {
        int n=nums.length;
        if(n==1){
            return false;
        }
        if(n==2){
            return nums[0]==nums[1];
        }

        int sum=Arrays.stream(nums).sum();

        Map<Integer,TreeSet<Integer>> subset1=new HashMap<>();
        Map<Integer,TreeSet<Integer>> subset2=new HashMap<>();

        subset1=generator(nums,0,n/2);
        subset2=generator(nums,n/2+1,n-1);


        for(int count=1;count<=n-1;count++){
            if((sum*count)%n!=0){
                continue;
            }       
            int T=(sum*count)/n;
            for(Integer key : subset1.keySet()) {
                if(key>count){
                    break;
                }
                int remainingEle=count-key;
                Set<Integer> s1=subset1.get(key);
                Set<Integer> s2=subset2.get(remainingEle);
                if(s2==null){
                    continue;
                }
                for(Integer x: s1){
                    int compl=T-x;
                    if(s2.contains(compl)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
