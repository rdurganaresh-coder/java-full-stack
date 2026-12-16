package leetcode.math_bits.lc_2802_find_the_k_th_lucky_number.java;

// Problem: Find The K-th Lucky Number
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/find-the-k-th-lucky-number/

import java.util.*;

public class Solution2802_FindTheKThLuckyNumber_Approach2 {

    public String kthLuckyNumber(int k) {
        // Increment k to account for 1-based indexing
        k = k + 1;

        // For each digit in the binary representation of k except the most significant
        // Prepend 4 to the result if the digit is 0 and 7 otherwise
        StringBuilder kthLuckyNumBuilder = new StringBuilder();
        while (k > 1) {
            kthLuckyNumBuilder.insert(0, ((k & 1) == 1 ? "7" : "4"));
            k >>= 1;
        }
        return kthLuckyNumBuilder.toString();
    }
}
