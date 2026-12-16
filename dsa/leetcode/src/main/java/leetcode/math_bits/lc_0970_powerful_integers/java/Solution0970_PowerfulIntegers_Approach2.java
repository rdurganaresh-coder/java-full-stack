package leetcode.math_bits.lc_0970_powerful_integers.java;

// Problem: Powerful Integers
// Approach 2/3: Mohan's Solution🔥|| Generating x^i + y^j Combinations Using HashSet || Edge Cases Handling
// Source: https://leetcode.com/problems/powerful-integers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #970 - Powerful Integers (Medium)
 *
 * Given three integers x, y, and bound, return a list of all the powerful integers that have a value less
 * than or equal to bound.
 *
 * An integer is powerful if it can be represented as x^i + y^j for some integers i >= 0 and j >= 0.
 *
 * You may return the answer in any order. In your answer, each value should occur at most once.
 *
 * Example 1:
 *
 * Input: x = 2, y = 3, bound = 10
 * Output: [2,3,4,5,7,9,10]
 * Explanation:
 * 2 = 2^0 + 3^0
 * 3 = 2^1 + 3^0
 * 4 = 2^0 + 3^1
 * 5 = 2^1 + 3^1
 * 7 = 2^2 + 3^1
 * 9 = 2^3 + 3^0
 * 10 = 2^0 + 3^2
 *
 * Example 2:
 *
 * Input: x = 3, y = 5, bound = 15
 * Output: [2,4,6,8,10,14]
 *
 * Constraints:
 *
 * - 1 <= x, y <= 100
 *
 * - 0 <= bound <= 10^6
 */
public class Solution0970_PowerfulIntegers_Approach2 {
    public List<Integer> powerfulIntegers(int x, int y, int bound) {
        if(bound==0||bound==1)return new ArrayList();
        Set<Integer> al=new HashSet<>();

        if(x==1&&y==1){
            al.add(2);
            return new ArrayList(al);
        }
        for(int i=0;i<bound;i++){
            double val=Math.pow(x,i);
            if(val>bound)break;
            for(int j=0;j<bound;j++){
                double tot=val+Math.pow(y,j);
                if(tot>bound)break;
                al.add((int)tot);
            }
        }
        return new ArrayList(al);
    }
}
