package leetcode.dp.lc_3490_count_beautiful_numbers.java;

// Problem: Count Beautiful Numbers
// Approach 2/3: Digit DP || Java || Easy to Understand || Easiest || HashMap || Beats 100%
// Source: https://leetcode.com/problems/count-beautiful-numbers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3490 - Count Beautiful Numbers (Hard)
 *
 * You are given two positive integers, l and r. A positive integer is called beautiful if the product of
 * its digits is divisible by the sum of its digits.
 *
 * Return the count of beautiful numbers between l and r, inclusive.
 *
 * Example 1:
 *
 * Input: l = 10, r = 20
 *
 * Output: 2
 *
 * Explanation:
 *
 * The beautiful numbers in the range are 10 and 20.
 *
 * Example 2:
 *
 * Input: l = 1, r = 15
 *
 * Output: 10
 *
 * Explanation:
 *
 * The beautiful numbers in the range are 1, 2, 3, 4, 5, 6, 7, 8, 9, and 10.
 *
 * Constraints:
 *
 * - 1 <= l <= r < 10^9
 */
public class Solution3490_CountBeautifulNumbers_Approach2 {
    public int beautifulNumbers(int l, int r) {
        // System.out.println(calc(r) +" "+calc(l-1));
        return calc(r) - calc(l-1);
    }

    public int calc(int l){
        String s = String.valueOf(l);
        // System.out.println(s);
        HashMap<String, Integer> dp = new HashMap<>();
        return helper(s, 0, 1, 0, 1, dp);
        // return 0;
    }

    public int helper(String num, int i, int tight, int sum, int prod, HashMap<String, Integer> dp){
        if(i==num.length()) return (sum>0 && prod%sum==0)?1:0;
        String key = i + "." + tight +"."+sum+"."+prod;
        if(dp.containsKey(key)) return dp.get(key);

        int ans=0;
        for(int digi = 0; digi<=(tight==1 ? num.charAt(i)-'0' : 9);digi++){
            int newSum = sum+digi;
            int newProd = newSum>0 ? prod*digi : prod;
            int temp = (digi==num.charAt(i)-'0' ? 1 :0);
            int newTight=tight;
            if(temp==0) newTight = 0;
            ans += helper(num, i+1, newTight, newSum, newProd, dp);
        }

        dp.put(key, ans);
        return ans;


    }
}
