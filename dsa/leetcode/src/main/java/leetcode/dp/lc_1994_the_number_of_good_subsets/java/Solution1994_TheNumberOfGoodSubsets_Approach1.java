package leetcode.dp.lc_1994_the_number_of_good_subsets.java;

// Problem: The Number of Good Subsets
// Approach 1/2: Well Implemented Solution || BitMask DP || knapsack-Like Pb 
// Source: https://leetcode.com/problems/the-number-of-good-subsets/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1994 - The Number of Good Subsets (Hard)
 *
 * You are given an integer array nums. We call a subset of nums good if its product can be represented as a
 * product of one or more distinct prime numbers.
 *
 * - For example, if nums = [1, 2, 3, 4]:
 *
 * - [2, 3], [1, 2, 3], and [1, 3] are good subsets with products 6 = 2*3, 6 = 2*3, and 3 = 3 respectively.
 *
 * - [1, 4] and [4] are not good subsets with products 4 = 2*2 and 4 = 2*2 respectively.
 *
 * Return the number of different good subsets in nums modulo 10^9 + 7.
 *
 * A subset of nums is any array that can be obtained by deleting some (possibly none or all) elements from
 * nums. Two subsets are different if and only if the chosen indices to delete are different.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4]
 * Output: 6
 * Explanation: The good subsets are:
 * - [1,2]: product is 2, which is the product of distinct prime 2.
 * - [1,2,3]: product is 6, which is the product of distinct primes 2 and 3.
 * - [1,3]: product is 3, which is the product of distinct prime 3.
 * - [2]: product is 2, which is the product of distinct prime 2.
 * - [2,3]: product is 6, which is the product of distinct primes 2 and 3.
 * - [3]: product is 3, which is the product of distinct prime 3.
 *
 * Example 2:
 *
 * Input: nums = [4,2,3,15]
 * Output: 5
 * Explanation: The good subsets are:
 * - [2]: product is 2, which is the product of distinct prime 2.
 * - [2,3]: product is 6, which is the product of distinct primes 2 and 3.
 * - [2,15]: product is 30, which is the product of distinct primes 2, 3, and 5.
 * - [3]: product is 3, which is the product of distinct prime 3.
 * - [15]: product is 15, which is the product of distinct primes 3 and 5.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 30
 */
public class Solution1994_TheNumberOfGoodSubsets_Approach1 {
    int[] primes = new int[]{ 2 , 3 , 5 , 7 , 11 , 13 , 17 , 19 , 23, 29 } ; 
    int mod = 1_000_000_007 ;
    long modE( int n ){
        if( n == 0 ) return 1 ; 
        if( n <= 30 ) return 1 << n ; 
        long rs = modE( n/2 ) ; 
        rs = ( rs * rs ) % mod ; 
        if( n % 2 == 1 ){
            rs = ( rs * 2 ) % mod ; 
        }
        return rs ;
    }
    int getMask( int n ){
        int mask = 0 ; 
        for( int i=0 ; i<10 ; ++i ){
            if( n % primes[i] == 0 ){
                if( (n/primes[i]) % primes[i] == 0 ) return -1; 
                mask |= ( 1 << i ) ; 
            }       
        }
        return mask ; 
    }
    public int numberOfGoodSubsets(int[] nums) {
        int n = nums.length ; 
        int mask = 1 << 10 ; 
        long[] dp = new long[mask] ; 
        dp[0] = 1 ; 
        int[] count= new int[31] ; 
        for( int num : nums ){
            count[num]++ ; 
        }
        for( int i=2 ; i<=30 ; ++i ){
            if( count[i] == 0 ) continue ; 
            int m = getMask(i) ;
            if( m != -1 ){
                for( int j=mask-1 ;j>=0 ; --j ){
                    if( ( j & m ) == 0 ){
                        dp[j|m] = ( dp[j|m] + dp[j] * count[i] ) % mod ; 
                    }
                }
            }  
        }
        long rs = 0 ; 
        for( int i=1 ; i<mask ; ++i ){
            rs = ( rs + dp[i] ) % mod ; 
        }
        rs = ( rs * modE(count[1])) % mod ; 
        return (int) rs ; 
    }
}
