package leetcode.math_bits.lc_3556_sum_of_largest_prime_substrings.java;

// Problem: Sum of Largest Prime Substrings
// Approach 3/3: HashSet + Heap
// Source: https://leetcode.com/problems/sum-of-largest-prime-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3556 - Sum of Largest Prime Substrings (Medium)
 *
 * Given a string s, find the sum of the 3 largest unique prime numbers that can be formed using any of its
 * substrings.
 *
 * Return the sum of the three largest unique prime numbers that can be formed. If fewer than three exist,
 * return the sum of all available primes. If no prime numbers can be formed, return 0.
 *
 * Note: Each prime number should be counted only once, even if it appears in multiple substrings.
 * Additionally, when converting a substring to an integer, any leading zeros are ignored.
 *
 * Example 1:
 *
 * Input: s = "12234"
 *
 * Output: 1469
 *
 * Explanation:
 *
 * - The unique prime numbers formed from the substrings of "12234" are 2, 3, 23, 223, and 1223.
 *
 * - The 3 largest primes are 1223, 223, and 23. Their sum is 1469.
 *
 * Example 2:
 *
 * Input: s = "111"
 *
 * Output: 11
 *
 * Explanation:
 *
 * - The unique prime number formed from the substrings of "111" is 11.
 *
 * - Since there is only one prime number, the sum is 11.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10
 *
 * - s consists of only digits.
 */
public class Solution3556_SumOfLargestPrimeSubstrings_Approach3 {
    //to keep track of unique primes
    HashSet<Long> set = new HashSet<Long>();
    //to get max three primes
    PriorityQueue<Long> heap = new PriorityQueue<Long>();
    //check if given num is prime
    boolean isPrime(String num){
        long prime = Long.parseLong(num);
        if(prime <=1) return false;
        
        for(long i = 2;i*i<=prime;i++){
            if(prime%i == 0) return false;
        }
        //if the prime is unique then add in heap and set
        if(!set.contains(prime)){
            heap.offer(prime);
            //we need only largest three primes
            if(heap.size()>3) heap.poll();
            set.add(prime);
        }
        return true;

    }
    public long sumOfLargestPrimes(String s) {
        int n = s.length();
        for(int i = 0;i<n;i++){
            for(int j = i+1;j<=n;j++){
                //generate all the substrings
                isPrime(s.substring(i,j));
            }
        }
        long ans = 0;
        //poll all the elements from heap
        while(!heap.isEmpty()){
            ans += heap.poll();
        }
        return ans;
    }
}
