package leetcode.two_pointers.lc_1850_minimum_adjacent_swaps_to_reach_the_kth_smallest_number.java;

// Problem: Minimum Adjacent Swaps to Reach the Kth Smallest Number
// Approach 2/2: Minimum Adjacent Swaps to Reach the Kth Smallest Number | Greedy | Two pointers
// Source: https://leetcode.com/problems/minimum-adjacent-swaps-to-reach-the-kth-smallest-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1850 - Minimum Adjacent Swaps to Reach the Kth Smallest Number (Medium)
 *
 * You are given a string num, representing a large integer, and an integer k.
 *
 * We call some integer wonderful if it is a permutation of the digits in num and is greater in value than
 * num. There can be many wonderful integers. However, we only care about the smallest-valued ones.
 *
 * - For example, when num = "5489355142":
 *
 * - The 1^st smallest wonderful integer is "5489355214".
 *
 * - The 2^nd smallest wonderful integer is "5489355241".
 *
 * - The 3^rd smallest wonderful integer is "5489355412".
 *
 * - The 4^th smallest wonderful integer is "5489355421".
 *
 * Return the minimum number of adjacent digit swaps that needs to be applied to num to reach the k^th
 * smallest wonderful integer.
 *
 * The tests are generated in such a way that k^th smallest wonderful integer exists.
 *
 * Example 1:
 *
 * Input: num = "5489355142", k = 4
 * Output: 2
 * Explanation: The 4^th smallest wonderful number is "5489355421". To get this number:
 * - Swap index 7 with index 8: "5489355142" -> "5489355412"
 * - Swap index 8 with index 9: "5489355412" -> "5489355421"
 *
 * Example 2:
 *
 * Input: num = "11112", k = 4
 * Output: 4
 * Explanation: The 4^th smallest wonderful number is "21111". To get this number:
 * - Swap index 3 with index 4: "11112" -> "11121"
 * - Swap index 2 with index 3: "11121" -> "11211"
 * - Swap index 1 with index 2: "11211" -> "12111"
 * - Swap index 0 with index 1: "12111" -> "21111"
 *
 * Example 3:
 *
 * Input: num = "00123", k = 1
 * Output: 1
 * Explanation: The 1^st smallest wonderful number is "00132". To get this number:
 * - Swap index 3 with index 4: "00123" -> "00132"
 *
 * Constraints:
 *
 * - 2 <= num.length <= 1000
 *
 * - 1 <= k <= 1000
 *
 * - num only consists of digits.
 */
public class Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach2 {
    private char[] arr;
    private int m;

    public int getMinSwaps(String num, int k) {
        this.m = num.length();
        this.arr = num.toCharArray();

        while (--k > -1) {
            char prev = arr[m - 1];
            int x = -1, y = -1;

            for (int i = m - 2; i >= 0; i--) {
                char cur = arr[i];

                if (cur < prev) {
                    int mnIndx = i + 1;
                    char mn = arr[mnIndx];

                    for (int j = i + 1; j < m; j++) {
                        char d = arr[j];

                        if ((d > cur) && (d <= mn)) {
                            mn = d; mnIndx = j;
                        }
                    }

                    x = i; y = mnIndx; 
                    swap(x, y);
                    break;
                } 

                prev = cur;
            } 
        } 

        char[] str = num.toCharArray();

        int cnt = 0;

        for (int i = 0; i < m; i++) {
            char a = str[i], b = arr[i];

            if (a != b) {
                int indx = i + 1; 

                for (int j = i + 1; j < m; j++) {
                    if (str[j] == b) {
                        cnt += j - i;

                        for (int u = j - 1; u >= i; u--) {
                            char help = str[u + 1];
                            str[u + 1] = str[u];
                            str[u] = help;
                        }

                        break;
                    } 
                }
            }
        }

        return cnt;
    } 

    public void swap(int x, int y) {
        char temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;

        int left = x + 1, right = m - 1;
        while (left < right) {
            char t = arr[left];
            arr[left] = arr[right];
            arr[right] = t;

            left++; right--;
        }
    }
}
