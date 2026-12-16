package leetcode.math_bits.lc_0470_implement_rand10_using_rand7.java;

// Problem: Implement Rand10() Using Rand7()
// Approach 2/2: Java Solution 100% Beats
// Source: https://leetcode.com/problems/implement-rand10-using-rand7/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #470 - Implement Rand10() Using Rand7() (Medium)
 *
 * Given the API rand7() that generates a uniform random integer in the range [1, 7], write a function
 * rand10() that generates a uniform random integer in the range [1, 10]. You can only call the API rand7(),
 * and you shouldn't call any other API. Please do not use a language's built-in random API.
 *
 * Each test case will have one internal argument n, the number of times that your implemented function
 * rand10() will be called while testing. Note that this is not an argument passed to rand10().
 *
 * Example 1:
 *
 * Input: n = 1
 * Output: [2]
 *
 * Example 2:
 *
 * Input: n = 2
 * Output: [2,8]
 *
 * Example 3:
 *
 * Input: n = 3
 * Output: [3,8,10]
 *
 * Constraints:
 *
 * - 1 <= n <= 10^5
 *
 * Follow up:
 *
 * - What is the expected value for the number of calls to rand7() function?
 *
 * - Could you minimize the number of calls to rand7()?
 */
public class Solution0470_ImplementRand10UsingRand7_Approach2 extends SolBase {
    
    public int rand10() {
      
        int column = rand7();
        int row = rand7();

        int val = (column) + (row - 1) * 7; 
        
        if (val <= 40) {
            return (val - 1) % 10 + 1; 
        } else {
            return rand10();  
        }
        
    }
}
