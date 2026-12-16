package leetcode.math_bits.lc_1998_gcd_sort_of_an_array.java;

// Problem: GCD Sort of an Array
// Approach 2/2: Java | DSU | SORTING
// Source: https://leetcode.com/problems/gcd-sort-of-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1998 - GCD Sort of an Array (Hard)
 *
 * You are given an integer array nums, and you can perform the following operation any number of times on nums:
 *
 * - Swap the positions of two elements nums[i] and nums[j] if gcd(nums[i], nums[j]) > 1 where gcd(nums[i],
 * nums[j]) is the greatest common divisor of nums[i] and nums[j].
 *
 * Return true if it is possible to sort nums in non-decreasing order using the above swap method, or false
 * otherwise.
 *
 * Example 1:
 *
 * Input: nums = [7,21,3]
 * Output: true
 * Explanation: We can sort [7,21,3] by performing the following operations:
 * - Swap 7 and 21 because gcd(7,21) = 7. nums = [21,7,3]
 * - Swap 21 and 3 because gcd(21,3) = 3. nums = [3,7,21]
 *
 * Example 2:
 *
 * Input: nums = [5,2,6,2]
 * Output: false
 * Explanation: It is impossible to sort the array because 5 cannot be swapped with any other element.
 *
 * Example 3:
 *
 * Input: nums = [10,5,9,3,15]
 * Output: true
 * We can sort [10,5,9,3,15] by performing the following operations:
 * - Swap 10 and 15 because gcd(10,15) = 5. nums = [15,5,9,3,10]
 * - Swap 15 and 3 because gcd(15,3) = 3. nums = [3,5,9,15,10]
 * - Swap 10 and 15 because gcd(10,15) = 5. nums = [3,5,9,10,15]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 3 * 10^4
 *
 * - 2 <= nums[i] <= 10^5
 */
public class Solution1998_GcdSortOfAnArray_Approach2 {
    int parent[];
    int rank[];
    public boolean gcdSort(int[] nums) {
        parent=new int[nums.length];
        rank=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            parent[i]=i;
            rank[i]=1;
        }
        int k=0;
        HashMap<Integer,List<Integer>> adj=new HashMap<>();
        //Map primeFactor with indices
        for(Integer num:nums){
            List<Integer> primeFactor=getPrimeFactor(num);
            for(Integer it:primeFactor){
                List<Integer> cur=adj.getOrDefault(it,new ArrayList<>());
                cur.add(k);
                adj.put(it,cur);
            }
            k++;
        }
        //Union all in same primeFactor
        for(Map.Entry<Integer,List<Integer>> entry:adj.entrySet()){
            List<Integer> al=entry.getValue();
            for(int i=0;i<al.size()-1;i++){
                union(al.get(i),al.get(i+1));
            }
        }
        HashMap<Integer,List<Integer>> hs=new HashMap<>();
        int finalAns[]=new int[nums.length];
        //Create a map of all indices having same parent
        for(int i=0;i<nums.length;i++){
            int parent=find(i);
            List<Integer> cur=hs.getOrDefault(parent,new ArrayList<>());
            cur.add(i);
            hs.put(parent,cur);
        }
        //Sort all by indices and place them there
        for(Map.Entry<Integer,List<Integer>> entry:hs.entrySet()){
            List<Integer> cur=entry.getValue();
            Collections.sort(cur);
            List<Integer> val=new ArrayList<>();
            for(Integer cu:cur){
                val.add(nums[cu]);
            }
            Collections.sort(val);
            for(int i=0;i<cur.size();i++){
                finalAns[cur.get(i)]=val.get(i);
            }
        }

        //Check if array is sorted
        for(int i=0;i<nums.length-1;i++){
            if(finalAns[i]>finalAns[i+1])
                return false;
        }
        return true;
    }
    public List<Integer> getPrimeFactor(int num){
        List<Integer> ans=new ArrayList<>();
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                ans.add(i);
                while (num % i == 0) num /= i;
            }
        }

        if (num > 1) ans.add(num);
        return ans;
    }
    public int find(int x){
        if(x==parent[x])
            return x;
        return parent[x]=find(parent[x]);
    }
    public void union(int x,int y){
        int parent_x=find(x);
        int parent_y=find(y);
        if(parent_x==parent_y)
            return;
        if(rank[parent_x]>rank[parent_y]){
            parent[parent_y]=parent_x;
        }
        else if(rank[parent_x]<rank[parent_y]){
            parent[parent_x]=parent_y;
        }
        else{
            parent[parent_y]=parent_x;
            rank[parent_x]++;
        }
    }
}
