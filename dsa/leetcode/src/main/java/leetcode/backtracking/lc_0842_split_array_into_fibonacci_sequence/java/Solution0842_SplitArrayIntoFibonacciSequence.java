package leetcode.backtracking.lc_0842_split_array_into_fibonacci_sequence.java;

// Problem: Split Array into Fibonacci Sequence
// Approach 1/1: Official Editorial #1
// Source: https://leetcode.com/problems/split-array-into-fibonacci-sequence/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #842 - Split Array into Fibonacci Sequence (Medium)
 *
 * You are given a string of digits num, such as "123456579". We can split it into a Fibonacci-like sequence
 * [123, 456, 579].
 *
 * Formally, a Fibonacci-like sequence is a list f of non-negative integers such that:
 *
 * - 0 <= f[i] < 2^31, (that is, each integer fits in a 32-bit signed integer type),
 *
 * - f.length >= 3, and
 *
 * - f[i] + f[i + 1] == f[i + 2] for all 0 <= i < f.length - 2.
 *
 * Note that when splitting the string into pieces, each piece must not have extra leading zeroes, except if
 * the piece is the number 0 itself.
 *
 * Return any Fibonacci-like sequence split from num, or return [] if it cannot be done.
 *
 * Example 1:
 *
 * Input: num = "1101111"
 * Output: [11,0,11,11]
 * Explanation: The output [110, 1, 111] would also be accepted.
 *
 * Example 2:
 *
 * Input: num = "112358130"
 * Output: []
 * Explanation: The task is impossible.
 *
 * Example 3:
 *
 * Input: num = "0123"
 * Output: []
 * Explanation: Leading zeroes are not allowed, so "01", "2", "3" is not valid.
 *
 * Constraints:
 *
 * - 1 <= num.length <= 200
 *
 * - num contains only digits.
 */
public class Solution0842_SplitArrayIntoFibonacciSequence {
    public List<Integer> splitIntoFibonacci(String S) {
        int N = S.length();
        for (int i = 0; i < Math.min(10, N); ++i) {
            if (S.charAt(0) == '0' && i > 0) break;
            long a = Long.valueOf(S.substring(0, i+1));
            if (a >= Integer.MAX_VALUE) break;

            search: for (int j = i+1; j < Math.min(i+10, N); ++j) {
                if (S.charAt(i+1) == '0' && j > i+1) break;
                long b = Long.valueOf(S.substring(i+1, j+1));
                if (b >= Integer.MAX_VALUE) break;

                List<Integer> fib = new ArrayList();
                fib.add((int) a);
                fib.add((int) b);

                int k = j + 1;
                while (k < N) {
                    long nxt = fib.get(fib.size() - 2) + fib.get(fib.size() - 1);
                    String nxtS = String.valueOf(nxt);

                    if (nxt <= Integer.MAX_VALUE && S.substring(k).startsWith(nxtS)) {
                        k += nxtS.length();
                        fib.add((int) nxt);
                    }
                    else continue search;
                }
                if (fib.size() >= 3) return fib;
            }
        }

        return new ArrayList<Integer>();
    }
}
