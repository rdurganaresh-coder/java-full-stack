package leetcode.math_bits.lc_1362_closest_divisors.java;

// Problem: Closest Divisors
// Approach 3/3: Easiest Solution using brute force in hinglish in java
// Source: https://leetcode.com/problems/closest-divisors/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1362 - Closest Divisors (Medium)
 *
 * Given an integer num, find the closest two integers in absolute difference whose product equals num + 1
 * or num + 2.
 *
 * Return the two integers in any order.
 *
 * Example 1:
 *
 * Input: num = 8
 * Output: [3,3]
 * Explanation: For num + 1 = 9, the closest divisors are 3 & 3, for num + 2 = 10, the closest divisors are
 * 2 & 5, hence 3 & 3 is chosen.
 *
 * Example 2:
 *
 * Input: num = 123
 * Output: [5,25]
 *
 * Example 3:
 *
 * Input: num = 999
 * Output: [40,25]
 *
 * Constraints:
 *
 * - 1 <= num <= 10^9
 */
public class Solution1362_ClosestDivisors_Approach3 {
    public int[] closestDivisors(int num) {
        int ans [] = new int[2]; // jisme apna answer sttore karwayege
        int minDiff = Integer.MAX_VALUE; // To check minimum divisor diffreence

        for(int i = num + 1; i <= num+2; i++){ // two times number bdha kr dekhege jiska diff kam ayega wo hmara answer hoyega
            for(int j =1; j*j <= i; j++){ // jo number aarha usko divide krke uska dic=visor nikalege sbke sath
                if(i % j == 0) { // agar divide horha to --> a , b me store krwa lege
                    int a =j; 
                    int b = i/j;

                    int diff = Math.abs(a -b); // diff dekhege jiska kam hoga usko ans wale array m store krwalege

                    if(diff < minDiff){
                        minDiff = diff;
                        ans[0] =a;
                        ans[1] = b;
                    }
                }
            }
        }
        return ans;
    }
}
