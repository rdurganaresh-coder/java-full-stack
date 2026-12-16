package leetcode.dp.lc_0397_integer_replacement.java;

// Problem: Integer Replacement
// Approach 3/3: 100%beats🔥🔥|| if-else condition😎😎|| easy solution👌
// Source: https://leetcode.com/problems/integer-replacement/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #397 - Integer Replacement (Medium)
 *
 * Given a positive integer n, you can apply one of the following operations:
 *
 * - If n is even, replace n with n / 2.
 *
 * - If n is odd, replace n with either n + 1 or n - 1.
 *
 * Return the minimum number of operations needed for n to become 1.
 *
 * Example 1:
 *
 * Input: n = 8
 * Output: 3
 * Explanation: 8 -> 4 -> 2 -> 1
 *
 * Example 2:
 *
 * Input: n = 7
 * Output: 4
 * Explanation: 7 -> 8 -> 4 -> 2 -> 1
 * or 7 -> 6 -> 3 -> 2 -> 1
 *
 * Example 3:
 *
 * Input: n = 4
 * Output: 2
 *
 * Constraints:
 *
 * - 1 <= n <= 2^31 - 1
 */
public class Solution0397_IntegerReplacement_Approach3 {
    public int integerReplacement(int n) {
        long temp = n ;
        int c = 0;
        while(temp !=1){
            if(temp%2==0){
                temp/=2;
            }
            else if(temp==3 || temp%4==1){
                temp -=1;
            }
            else{
                temp+=1;
            }
            c++;
        }
        return c;
    }
}
