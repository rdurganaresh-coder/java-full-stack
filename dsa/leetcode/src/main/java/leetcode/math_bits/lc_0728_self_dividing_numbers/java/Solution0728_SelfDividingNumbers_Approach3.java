package leetcode.math_bits.lc_0728_self_dividing_numbers.java;

// Problem: Self Dividing Numbers
// Approach 3/3: Super Easy Solution✅
// Source: https://leetcode.com/problems/self-dividing-numbers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #728 - Self Dividing Numbers (Easy)
 *
 * A self-dividing number is a number that is divisible by every digit it contains.
 *
 * - For example, 128 is a self-dividing number because 128 % 1 == 0, 128 % 2 == 0, and 128 % 8 == 0.
 *
 * A self-dividing number is not allowed to contain the digit zero.
 *
 * Given two integers left and right, return a list of all the self-dividing numbers in the range [left,
 * right] (both inclusive).
 *
 * Example 1:
 *
 * Input: left = 1, right = 22
 * Output: [1,2,3,4,5,6,7,8,9,11,12,15,22]
 *
 * Example 2:
 *
 * Input: left = 47, right = 85
 * Output: [48,55,66,77]
 *
 * Constraints:
 *
 * - 1 <= left <= right <= 10^4
 */
public class Solution0728_SelfDividingNumbers_Approach3 {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> res = new ArrayList<>();
        for(int i = left ; i<=right ; i++){
            if(self(i)){
                res.add(i);
            }
        }
        return res;
    }
    private boolean self(int num){
        int copy = num;
        while(num!=0){
            int rem = num%10;
            if(rem == 0){
                return false;
            }
            if(copy%rem!=0){
                return false;
            }
            num = num/10;
        }
        return true;
    }
}
