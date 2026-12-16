package leetcode.trees.lc_3485_longest_common_prefix_of_k_strings_after_removal.java;

// Problem: Longest Common Prefix of K Strings After Removal
// Approach 3/3: Sorting + Segment Tree (to find max in range) || O(n.logn) || Must check || No BS No Tries 
// Source: https://leetcode.com/problems/longest-common-prefix-of-k-strings-after-removal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3485 - Longest Common Prefix of K Strings After Removal (Hard)
 *
 * You are given an array of strings words and an integer k.
 *
 * For each index i in the range [0, words.length - 1], find the length of the longest common prefix among
 * any k strings (selected at distinct indices) from the remaining array after removing the i^th element.
 *
 * Return an array answer, where answer[i] is the answer for i^th element. If removing the i^th element
 * leaves the array with fewer than k strings, answer[i] is 0.
 *
 * Example 1:
 *
 * Input: words = ["jump","run","run","jump","run"], k = 2
 *
 * Output: [3,4,4,3,4]
 *
 * Explanation:
 *
 * - Removing index 0 ("jump"):
 *
 * - words becomes: ["run", "run", "jump", "run"]. "run" occurs 3 times. Choosing any two gives the longest
 * common prefix "run" (length 3).
 *
 * - Removing index 1 ("run"):
 *
 * - words becomes: ["jump", "run", "jump", "run"]. "jump" occurs twice. Choosing these two gives the
 * longest common prefix "jump" (length 4).
 *
 * - Removing index 2 ("run"):
 *
 * - words becomes: ["jump", "run", "jump", "run"]. "jump" occurs twice. Choosing these two gives the
 * longest common prefix "jump" (length 4).
 *
 * - Removing index 3 ("jump"):
 *
 * - words becomes: ["jump", "run", "run", "run"]. "run" occurs 3 times. Choosing any two gives the longest
 * common prefix "run" (length 3).
 *
 * - Removing index 4 ("run"):
 *
 * - words becomes: ["jump", "run", "run", "jump"]. "jump" occurs twice. Choosing these two gives the
 * longest common prefix "jump" (length 4).
 *
 * Example 2:
 *
 * Input: words = ["dog","racer","car"], k = 2
 *
 * Output: [0,0,0]
 *
 * Explanation:
 *
 * - Removing any index results in an answer of 0.
 *
 * Constraints:
 *
 * - 1 <= k <= words.length <= 10^5
 *
 * - 1 <= words[i].length <= 10^4
 *
 * - words[i] consists of lowercase English letters.
 *
 * - The sum of words[i].length is smaller than or equal 10^5.
 */
public class Solution3485_LongestCommonPrefixOfKStringsAfterRemoval_Approach3 {
       static public int[] longestCommonPrefix(String[] words, int k) {
        int n = words.length;
        String[][] temp = new String[n][2];

        for (int i = 0; i < n; i++) {
            temp[i][0] = words[i];
            temp[i][1] = String.valueOf(i);
        }

        Arrays.sort(temp, (a, b) -> a[0].compareTo(b[0]));

        int[] indices = new int[n];
        for (int i = 0; i < n; i++)
            indices[i] = Integer.parseInt(temp[i][1]);

        int[] fullK = new int[n];
        int[] moreThanK = new int[n];

        for (int i = 0; i < n; i++) {
            int j = i + k - 1;
            if(j >= n) fullK[i] = 0;
            else fullK[i] = LCP(temp[i][0], temp[j][0]);
        }

        for (int i = 0; i < n; i++) {
            int j = i + k;
            if(j >= n) moreThanK[i] = 0;
            else moreThanK[i] = LCP(temp[i][0], temp[j][0]);
        }
        int[] index = new int[n];
        for (int i = 0; i < n; i++) index[indices[i]] = i; 

        SegmentTree segTree = new SegmentTree(fullK);
        SegmentTree segTree2 = new SegmentTree(moreThanK);

        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            int fetched = index[i];
            int m1 = 0, m2 = 0, m3 = 0;
            if(fetched - k >= 0)
                m1 = segTree.rangeMaxQuery(0, fetched - k);

            if(fetched + 1 <= n - 1)
                m2 = segTree.rangeMaxQuery(fetched + 1, n - 1);

            if(fetched - k + 1 <= fetched - 1 && fetched >= 1){
                int from = Math.max(0, fetched - k + 1);
                m3 = segTree2.rangeMaxQuery(from, fetched - 1);
            }

            ans[i] = Math.max(m1, Math.max(m2, m3));
        }
        return ans;
    }


    public static int LCP(String s1, String s2) {
        int i = 0;
        int minLen = Math.min(s1.length(), s2.length());
        while (i < minLen && s1.charAt(i) == s2.charAt(i)) i++; 
        return i;
    }
}

class SegmentTree {
    int[] tree;
    int n;
    public SegmentTree(int[] arr) {
        this.n = arr.length;
        tree = new int[4 * n];
        buildTree(arr, 0, 0, n - 1);
    }

    public void buildTree(int[] arr, int node, int start, int end) {
        if (start == end) {
            tree[node] = arr[start];
            return;
        }
        int mid = (start + end) / 2;
        buildTree(arr, 2 * node + 1, start, mid);
        buildTree(arr, 2 * node + 2, mid + 1, end);
        tree[node] = Math.max(tree[2 * node + 1], tree[2 * node + 2]);
    }

    public int rangeMaxQuery(int l, int r) {
        return query(0, 0, n - 1, l, r);
    }

    public int query(int node, int start, int end, int l, int r) {
        if (start > r || end < l)
            return Integer.MIN_VALUE;
        if (start >= l && end <= r)
            return tree[node];

        int mid = (start + end) / 2;
        int leftMax = query(2 * node + 1, start, mid, l, r);
        int rightMax = query(2 * node + 2, mid + 1, end, l, r);
        return Math.max(leftMax, rightMax);
    }
}
