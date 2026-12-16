package leetcode.two_pointers.lc_0763_partition_labels.java;

// Problem: Partition Labels
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/partition-labels/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #763 - Partition Labels (Medium)
 *
 * You are given a string s. We want to partition the string into as many parts as possible so that each
 * letter appears in at most one part. For example, the string "ababcc" can be partitioned into ["abab",
 * "cc"], but partitions such as ["aba", "bcc"] or ["ab", "ab", "cc"] are invalid.
 *
 * Note that the partition is done so that after concatenating all the parts in order, the resultant string
 * should be s.
 *
 * Return a list of integers representing the size of these parts.
 *
 * Example 1:
 *
 * Input: s = "ababcbacadefegdehijhklij"
 * Output: [9,7,8]
 * Explanation:
 * The partition is "ababcbaca", "defegde", "hijhklij".
 * This is a partition so that each letter appears in at most one part.
 * A partition like "ababcbacadefegde", "hijhklij" is incorrect, because it splits s into less parts.
 *
 * Example 2:
 *
 * Input: s = "eccbbbbdec"
 * Output: [10]
 *
 * Constraints:
 *
 * - 1 <= s.length <= 500
 *
 * - s consists of lowercase English letters.
 */
public class Solution0763_PartitionLabels_Approach2 {

    public List<Integer> partitionLabels(String s) {
        List<Integer> partitionSizes = new ArrayList<>();
        int[] lastOccurrence = new int[26];
        int[] firstOccurrence = new int[26];
        Arrays.fill(firstOccurrence, -1);

        int partitionStart = 0, partitionEnd = 0;

        // Store the last occurrence index of each character
        for (int i = 0; i < s.length(); i++) {
            lastOccurrence[s.charAt(i) - 'a'] = i;
        }

        for (int i = 0; i < s.length(); i++) {
            // Store the first occurrence index of each character (if not set)
            if (firstOccurrence[s.charAt(i) - 'a'] == -1) {
                firstOccurrence[s.charAt(i) - 'a'] = i;
            }

            // If we find a new partition start
            if (partitionEnd < firstOccurrence[s.charAt(i) - 'a']) {
                partitionSizes.add(partitionEnd - partitionStart + 1);
                partitionStart = i;
                partitionEnd = i;
            }

            // Update partition end boundary
            partitionEnd = Math.max(
                partitionEnd,
                lastOccurrence[s.charAt(i) - 'a']
            );
        }

        // Add the last partition if it exists
        if (partitionEnd - partitionStart + 1 > 0) {
            partitionSizes.add(partitionEnd - partitionStart + 1);
        }

        return partitionSizes;
    }
}
