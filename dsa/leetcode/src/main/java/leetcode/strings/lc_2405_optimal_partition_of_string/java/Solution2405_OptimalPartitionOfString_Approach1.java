package leetcode.strings.lc_2405_optimal_partition_of_string.java;

// Problem: Optimal Partition of String
// Approach 1/2: Image Explanation - Set is all you need || Including Hints 🚀
// Source: https://leetcode.com/problems/optimal-partition-of-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2405 - Optimal Partition of String (Medium)
 *
 * Given a string s, partition the string into one or more substrings such that the characters in each
 * substring are unique. That is, no letter appears in a single substring more than once.
 *
 * Return the minimum number of substrings in such a partition.
 *
 * Note that each character should belong to exactly one substring in a partition.
 *
 * Example 1:
 *
 * Input: s = "abacaba"
 * Output: 4
 * Explanation:
 * Two possible partitions are ("a","ba","cab","a") and ("ab","a","ca","ba").
 * It can be shown that 4 is the minimum number of substrings needed.
 *
 * Example 2:
 *
 * Input: s = "ssssss"
 * Output: 6
 * Explanation:
 * The only valid partition is ("s","s","s","s","s","s").
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of only English lowercase letters.
 */
public class Solution2405_OptimalPartitionOfString_Approach1 {
    /**
     * Time Complexity: O(n) where n is the length of string s
     * - We iterate through the string once, performing constant time operations (HashSet operations) at each step
     * 
     * Space Complexity: O(k) where k is the size of the character set
     * - In the worst case, our HashSet could contain all unique characters from the input alphabet
     * - For ASCII, this is bounded by O(128), which is effectively O(1)
     * - For Unicode, this could be larger but still bounded by the alphabet size
     */
    public int partitionString(String s) {
        int subs = 1;                      // Start with 1 substring
        Set<Character> charSet = new HashSet<>();  // Track characters in current substring
        
        for(char ch: s.toCharArray()){
            if(!charSet.contains(ch)){     // If character not seen in current substring
                charSet.add(ch);           // Add to current substring
                continue;
            }
            
            // If character already in set, we need to start a new substring
            subs++;                        // Increment substring count
            charSet.clear();               // Clear the set for new substring
            charSet.add(ch);               // Add current character to new substring
        }
        
        return subs;  // Return the total number of substrings
    }
}
