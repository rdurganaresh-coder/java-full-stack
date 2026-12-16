package leetcode.math_bits.lc_2081_sum_of_k_mirror_numbers.java;

// Problem: Sum of k-Mirror Numbers
// Approach 3/3: Mirror half-digits, form palindromes, validate base-k, fast mathematics, elegant O(10⁵). 🚀✨🔢😊
// Source: https://leetcode.com/problems/sum-of-k-mirror-numbers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2081 - Sum of k-Mirror Numbers (Hard)
 *
 * A k-mirror number is a positive integer without leading zeros that reads the same both forward and
 * backward in base-10 as well as in base-k.
 *
 * - For example, 9 is a 2-mirror number. The representation of 9 in base-10 and base-2 are 9 and 1001
 * respectively, which read the same both forward and backward.
 *
 * - On the contrary, 4 is not a 2-mirror number. The representation of 4 in base-2 is 100, which does not
 * read the same both forward and backward.
 *
 * Given the base k and the number n, return the sum of the n smallest k-mirror numbers.
 *
 * Example 1:
 *
 * Input: k = 2, n = 5
 * Output: 25
 * Explanation:
 * The 5 smallest 2-mirror numbers and their representations in base-2 are listed as follows:
 *   base-10    base-2
 *     1          1
 *     3          11
 *     5          101
 *     7          111
 *     9          1001
 * Their sum = 1 + 3 + 5 + 7 + 9 = 25.
 *
 * Example 2:
 *
 * Input: k = 3, n = 7
 * Output: 499
 * Explanation:
 * The 7 smallest 3-mirror numbers are and their representations in base-3 are listed as follows:
 *   base-10    base-3
 *     1          1
 *     2          2
 *     4          11
 *     8          22
 *     121        11111
 *     151        12121
 *     212        21212
 * Their sum = 1 + 2 + 4 + 8 + 121 + 151 + 212 = 499.
 *
 * Example 3:
 *
 * Input: k = 7, n = 17
 * Output: 20379000
 * Explanation: The 17 smallest 7-mirror numbers are:
 * 1, 2, 3, 4, 5, 6, 8, 121, 171, 242, 292, 16561, 65656, 2137312, 4602064, 6597956, 6958596
 *
 * Constraints:
 *
 * - 2 <= k <= 9
 *
 * - 1 <= n <= 30
 */
public class Solution2081_SumOfKMirrorNumbers_Approach3 {
     static int req;
    static long ans;

    static public long kMirror(int k, int n) {
        ans = 0;
        req = n;
        int[] numArr = new int[1000000];
        int[] sizeArr = new int[1000000];
        numArr[0] = 1;
        sizeArr[0] = 1;
        int idx = 1;
        while (req > 0) {
            int num = numArr[--idx], size = sizeArr[idx];

            int[] arr = new int[size];
            int temp = num;
            int len = 0;
            while(temp > 0){
                len++;
                temp /= 10;
            }
            temp = num;
            int i = len - 1, kIdx = i, j = size - 1;
            boolean isAllNine = true;

            while (i >= 0) {
                arr[i] = temp % 10;
                if (arr[i] != 9)
                    isAllNine = false;
                temp /= 10;
                i--;
            }
            i = 0;
            while (j > kIdx) {
                arr[j--] = arr[i++];
            }

            long number = getLong(arr);
            if (isBaseKPalindrome(number, k)) {
                ans += number;
                req--;
                if (req == 0) break;
            }

            if (isAllNine) {
                int nextSize = size + 1;
                int nextNum = (size % 2 == 1) ? ((num + 1) / 10) : (num + 1);
                numArr[idx] = nextNum;
                sizeArr[idx] = nextSize;
            } else {
                numArr[idx] = num + 1;
                sizeArr[idx] = size ;
            }
            idx++;
        }

        return ans;
    }

    private static boolean isBaseKPalindrome(long num, int k) {
        long[] buf = new long[64];
        int idx = 0;
        while (num > 0) {
            buf[idx++] = num % k;
            num /= k;
        }
        return isPalindrome(buf, idx);
    }

    private static boolean isPalindrome(long[] array, int len) {
        int i = 0, j = len - 1;
        while (i < j) {
            if (array[i] != array[j])
                return false;
            i++;
            j--;
        }
        return true;
    }

    private static long getLong(int[] arr) {
        long num = 0;
        for (int d : arr) {
            num = num * 10l + (long) d;
        }
        return num;
    }
}
