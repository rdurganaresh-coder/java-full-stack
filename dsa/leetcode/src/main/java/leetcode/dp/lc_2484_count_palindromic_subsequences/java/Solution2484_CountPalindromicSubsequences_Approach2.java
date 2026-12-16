package leetcode.dp.lc_2484_count_palindromic_subsequences.java;

// Problem: Count Palindromic Subsequences
// Approach 2/2: full prefix sweeps -> streaming (rolling) -> layered dp | 100%
// Source: https://leetcode.com/problems/count-palindromic-subsequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2484 - Count Palindromic Subsequences (Hard)
 *
 * Given a string of digits s, return the number of palindromic subsequences of s having length 5. Since the
 * answer may be very large, return it modulo 10^9 + 7.
 *
 * Note:
 *
 * - A string is palindromic if it reads the same forward and backward.
 *
 * - A subsequence is a string that can be derived from another string by deleting some or no characters
 * without changing the order of the remaining characters.
 *
 * Example 1:
 *
 * Input: s = "103301"
 * Output: 2
 * Explanation:
 * There are 6 possible subsequences of length 5: "10330","10331","10301","10301","13301","03301".
 * Two of them (both equal to "10301") are palindromic.
 *
 * Example 2:
 *
 * Input: s = "0000000"
 * Output: 21
 * Explanation: All 21 subsequences are "00000", which is palindromic.
 *
 * Example 3:
 *
 * Input: s = "9999900000"
 * Output: 2
 * Explanation: The only two palindromic subsequences are "99999" and "00000".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^4
 *
 * - s consists of digits.
 */
public class Solution2484_CountPalindromicSubsequences_Approach2 {
    private static final int MOD = (int) 1e9 + 7;

    private char[] digits;
    private int length;

    public int countPalindromes(String s) {
        length = s.length();

        if (length < 5) {
            return 0;
        }

        digits = s.toCharArray();

        return layered();
    }

    private int layered() {
        // singles[d]: how many times digit 'd' has occurred so far
        long[] singles = new long[10];

        // pairs[d][j]: number of 2-digit subsequences 'j d' seen so far
        long[][] pairs = new long[10][10];

        // triplets[j][k]: number of 3-digit subsequences 'j k _'
        long[][] triplets = new long[10][10];

        // palindromeCandidates[j]: number of 4-length subsequences 'j k _ k' waiting to be completed with j
        long[] palindromeCandidates = new long[10];

        long result = 0;

        for (char c : digits) {
            int digit = c - '0';

            // accumulate complete palindromes of the form 'd _ _ _ d'
            result += palindromeCandidates[digit];

            //promote all the 3-lengths sequences into almost ready palindrome candidate in the form of 'j d _ d'
            for (int j = 0; j < 10; j++) {
                palindromeCandidates[j] += triplets[j][digit];
            }

            result = result;

            // promote all 2-digit subsequences 'j k' into 3-length subsequences of form 'j k d' where d is a middle digit 
                //for the futurepalindrome
            for (int j = 0; j < 10; j++) {
                for (int k = 0; k < 10; k++) {
                    triplets[j][k] += pairs[j][k];
                }
            }

            result = result;

            // build 2-digit subsequences by appending current digit to earlier single digits
            for (int j = 0; j < 10; j++) {
                pairs[j][digit] += singles[j];
            }

            result = result;

            // record the occurrence of current digit
            singles[digit]++;
        }

        return (int) (result % MOD);
    }

    private int streaming() {
        int result = 0;

        // build suffix pair counts (right side)
        int[] freqRight = new int[10];
        int[][] rightPairs = new int[10][10];

        for (int i = length - 1; i >= 0; i--) {
            int curr = digits[i] - '0';
            for (int a = 0; a < 10; a++) {
                rightPairs[curr][a] += freqRight[a];
            }
            freqRight[curr]++;
        }

        int[] freqLeft = new int[10];
        int[][] leftPairs = new int[10][10];

        // sweep through middle candidates and compute result
        for (int i = 0; i < length; i++) {
            int curr = digits[i] - '0';

            freqRight[curr]--;

            // remove s[i] from right frequencies (we are now at center)
            for (int a = 0; a < 10; a++) {
                rightPairs[curr][a] -= freqRight[a];
            }

            //accumulate the result
            for (int a = 0; a < 10; a++) {
                for (int b = 0; b < 10; b++) {
                    result = (int) ((result + (long) leftPairs[a][b] * rightPairs[b][a]) % MOD);
                }
            }

            // add s[i] to the left frequencies as we're moving past it next
            for (int a = 0; a < 10; a++) {
                leftPairs[a][curr] += freqLeft[a];
            }

            freqLeft[curr]++;
        }

        return result;
    }

    private int fullSweeps() {
        int[][][] left = new int[length][10][10]; // left[i][a][b] = number of a,b digits pairs to the left of index i
        int[][][] right = new int[length][10][10]; // right[i][a][b] = number of a,b digits pairs to the right of index i (backwards), so a after b in the source sequence
        preprocess(left, right);

        int result = 0;

        for (int middle = 2; middle < length - 2; middle++) {
            for (int a = 0; a < 10; a++) {
                for (int b = 0; b < 10; b++) {
                    result = (int) ((result + (long) left[middle - 1][a][b] * right[middle + 1][b][a]) % MOD);
                }
            }
        }

        return result;
    }

    private void preprocess(int[][][] left, int[][][] right) {
        int[] freq = new int[10];

        for (int i = 0; i < length; i++) {
            int digit = digits[i] - '0';

            if (i > 0) {
                for (int a = 0; a < 10; a++) {
                    for (int b = 0; b < 10; b++) {
                        left[i][a][b] = left[i - 1][a][b];

                        if (digit == b) {
                            left[i][a][b] += freq[a];
                        }
                    }
                }
            }
            freq[digit]++;
        }

        freq = new int[10];

        for (int i = length - 1; i >= 0; i--) {
            int digit = digits[i] - '0';

            if (i < length - 1) {
                for (int a = 0; a < 10; a++) {
                    for (int b = 0; b < 10; b++) {
                        right[i][b][a] = right[i + 1][b][a];

                        if (digit == b) {
                            right[i][b][a] += freq[a];
                        }
                    }
                }
            }
            freq[digit]++;
        }
    }
}
