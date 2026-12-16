package leetcode.binary_search.lc_1562_find_latest_group_of_size_m.java;

// Problem: Find Latest Group of Size M
// Approach 1/1: 🔥Easy VISUALIZATION for Beginners 🔥Comment🔥Binary Search🔥
// Source: https://leetcode.com/problems/find-latest-group-of-size-m/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1562 - Find Latest Group of Size M (Medium)
 *
 * Given an array arr that represents a permutation of numbers from 1 to n.
 *
 * You have a binary string of size n that initially has all its bits set to zero. At each step i (assuming
 * both the binary string and arr are 1-indexed) from 1 to n, the bit at position arr[i] is set to 1.
 *
 * You are also given an integer m. Find the latest step at which there exists a group of ones of length m.
 * A group of ones is a contiguous substring of 1's such that it cannot be extended in either direction.
 *
 * Return the latest step at which there exists a group of ones of length exactly m. If no such group
 * exists, return -1.
 *
 * Example 1:
 *
 * Input: arr = [3,5,1,2,4], m = 1
 * Output: 4
 * Explanation:
 * Step 1: "00100", groups: ["1"]
 * Step 2: "00101", groups: ["1", "1"]
 * Step 3: "10101", groups: ["1", "1", "1"]
 * Step 4: "11101", groups: ["111", "1"]
 * Step 5: "11111", groups: ["11111"]
 * The latest step at which there exists a group of size 1 is step 4.
 *
 * Example 2:
 *
 * Input: arr = [3,1,5,4,2], m = 2
 * Output: -1
 * Explanation:
 * Step 1: "00100", groups: ["1"]
 * Step 2: "10100", groups: ["1", "1"]
 * Step 3: "10101", groups: ["1", "1", "1"]
 * Step 4: "10111", groups: ["1", "111"]
 * Step 5: "11111", groups: ["11111"]
 * No group of size 2 exists during any step.
 *
 * Constraints:
 *
 * - n == arr.length
 *
 * - 1 <= m <= n <= 10^5
 *
 * - 1 <= arr[i] <= n
 *
 * - All integers in arr are distinct.
 */
public class Solution1562_FindLatestGroupOfSizeM {
    public int findLatestStep(int[] arr, int m) {
        int n = arr.length;
        int ans = -1;
        
        // Arrays to keep track of lengths of segments ending at each position and counts of these lengths
        int[] lenAtIndex = new int[n + 2];
        int[] countLen = new int[n + 2];

        for (int i = 0; i < n; ++i) {
            int leftLen = lenAtIndex[arr[i] - 1]; // Length of segment ending just before arr[i]
            int rightLen = lenAtIndex[arr[i] + 1]; // Length of segment starting just after arr[i]

            int newLen = leftLen + rightLen + 1; // New length of the segment that includes arr[i]

            // Update the lengths at arr[i], arr[i] - leftLen, and arr[i] + rightLen
            lenAtIndex[arr[i]] = newLen;
            lenAtIndex[arr[i] - leftLen] = newLen;
            lenAtIndex[arr[i] + rightLen] = newLen;

            // Update countLen array to reflect the change in segment lengths
            countLen[leftLen]--;
            countLen[rightLen]--;
            countLen[newLen]++;

            // Check if there is any segment of length m after this step
            if (countLen[m] > 0) {
                ans = i + 1; // Update ans to the current step (1-based index)
            }
        }

        return ans;
    }
}
