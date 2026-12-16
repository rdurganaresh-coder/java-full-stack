package leetcode.math_bits.lc_2802_find_the_k_th_lucky_number.java;

// Problem: Find The K-th Lucky Number
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/find-the-k-th-lucky-number/

import java.util.*;

public class Solution2802_FindTheKThLuckyNumber_Approach1 {

    public String kthLuckyNumber(int k) {
        int c = 0; // The number of digits in the kth lucky number
        int numCount = 0; // The number of lucky numbers with c or fewer digits
        while (numCount < k) {
            c++;
            numCount += Math.pow(2, c);
        }

        // Calculate the number of lucky numbers with c digits before the kth
        // lucky number
        int x = k - 1 - (int) (numCount - Math.pow(2, c));

        // Build result using x by prepending 4 for 0 and 1 for 7
        StringBuilder kthLuckyNum = new StringBuilder();
        for (int i = 0; i < c; i++) {
            char digit;
            if (x % 2 == 1) {
                digit = '7';
            } else {
                digit = '4';
            }
            kthLuckyNum.insert(0, digit);
            x /= 2;
        }

        return kthLuckyNum.toString();
    }
}
