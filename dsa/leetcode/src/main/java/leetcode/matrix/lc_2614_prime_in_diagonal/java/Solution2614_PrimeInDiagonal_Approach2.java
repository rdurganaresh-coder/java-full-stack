package leetcode.matrix.lc_2614_prime_in_diagonal.java;

// Problem: Prime In Diagonal
// Approach 2/2: Easy 100% 1 ms ✅ for Beginners (In Java) ✅
// Source: https://leetcode.com/problems/prime-in-diagonal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2614 - Prime In Diagonal (Easy)
 *
 * You are given a 0-indexed two-dimensional integer array nums.
 *
 * Return the largest prime number that lies on at least one of the diagonals of nums. In case, no prime is
 * present on any of the diagonals, return 0.
 *
 * Note that:
 *
 * - An integer is prime if it is greater than 1 and has no positive integer divisors other than 1 and itself.
 *
 * - An integer val is on one of the diagonals of nums if there exists an integer i for which nums[i][i] =
 * val or an i for which nums[i][nums.length - i - 1] = val.
 *
 * In the above diagram, one diagonal is [1,5,9] and another diagonal is [3,5,7].
 *
 * Example 1:
 *
 * Input: nums = [[1,2,3],[5,6,7],[9,10,11]]
 * Output: 11
 * Explanation: The numbers 1, 3, 6, 9, and 11 are the only numbers present on at least one of the
 * diagonals. Since 11 is the largest prime, we return 11.
 *
 * Example 2:
 *
 * Input: nums = [[1,2,3],[5,17,7],[9,11,10]]
 * Output: 17
 * Explanation: The numbers 1, 3, 9, 10, and 17 are all present on at least one of the diagonals. 17 is the
 * largest prime, so we return 17.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 300
 *
 * - nums.length == nums_i.length
 *
 * - 1 <= nums[i][j] <= 4*10^6
 */
public class Solution2614_PrimeInDiagonal_Approach2 {
    static ArrayList<Integer> list = new ArrayList<>();
    public int diagonalPrime(int[][] nums) {
        list.add(2);
        int j= nums.length-1; int max =0; int k=0;
        for(int i =0; i<nums.length; i++){
            boolean rtoLeft = check_prime(nums[i][j]);            
            boolean ltoRight = check_prime(nums[i][i]);
            if(ltoRight) {
                if(nums[i][i]>max) max = nums[i][i];
            }
            if(rtoLeft) {
                if(nums[i][j]>max) max = nums[i][j];
            }
            j--;
        }
        return max;        
    }
    boolean check_prime(int n ){
        if(n<2) return false;
        if(list.get(list.size()-1)>=n){
            int start = 0; int end = list.size()-1;
            while(start<=end){
                int mid = start +(end - start)/2;
                if(list.get(mid)==n) return true;
                else if(list.get(mid)>n) end = mid-1;
                else start = mid+1;
            }
            return false;
        }else{
            for(int i=2; i<=Math.sqrt(n);i++){
                if(n%i==0) return false;
            }
            list.add(n);
        }
        return true;
    }
}
