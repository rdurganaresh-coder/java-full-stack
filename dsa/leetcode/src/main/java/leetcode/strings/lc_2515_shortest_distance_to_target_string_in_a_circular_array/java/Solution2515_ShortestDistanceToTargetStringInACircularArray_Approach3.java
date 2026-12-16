package leetcode.strings.lc_2515_shortest_distance_to_target_string_in_a_circular_array.java;

// Problem: Shortest Distance to Target String in a Circular Array
// Approach 3/3: ✔️ You don't understand? You'll understand NOW! ✔️
// Source: https://leetcode.com/problems/shortest-distance-to-target-string-in-a-circular-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2515 - Shortest Distance to Target String in a Circular Array (Easy)
 *
 * You are given a 0-indexed circular string array words and a string target. A circular array means that
 * the array's end connects to the array's beginning.
 *
 * - Formally, the next element of words[i] is words[(i + 1) % n] and the previous element of words[i] is
 * words[(i - 1 + n) % n], where n is the length of words.
 *
 * Starting from startIndex, you can move to either the next word or the previous word with 1 step at a time.
 *
 * Return the shortest distance needed to reach the string target. If the string target does not exist in
 * words, return -1.
 *
 * Example 1:
 *
 * Input: words = ["hello","i","am","leetcode","hello"], target = "hello", startIndex = 1
 * Output: 1
 * Explanation: We start from index 1 and can reach "hello" by
 * - moving 3 units to the right to reach index 4.
 * - moving 2 units to the left to reach index 4.
 * - moving 4 units to the right to reach index 0.
 * - moving 1 unit to the left to reach index 0.
 * The shortest distance to reach "hello" is 1.
 *
 * Example 2:
 *
 * Input: words = ["a","b","leetcode"], target = "leetcode", startIndex = 0
 * Output: 1
 * Explanation: We start from index 0 and can reach "leetcode" by
 * - moving 2 units to the right to reach index 2.
 * - moving 1 unit to the left to reach index 2.
 * The shortest distance to reach "leetcode" is 1.
 *
 * Example 3:
 *
 * Input: words = ["i","eat","leetcode"], target = "ate", startIndex = 0
 * Output: -1
 * Explanation: Since "ate" does not exist in words, we return -1.
 *
 * Constraints:
 *
 * - 1 <= words.length <= 100
 *
 * - 1 <= words[i].length <= 100
 *
 * - words[i] and target consist of only lowercase English letters.
 *
 * - 0 <= startIndex < words.length
 */
public class Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach3 {
    public int closestTarget(String[] words, String target, int startIndex) {
        // Get the length of the circular array
        int n = words.length;
    
        // Start with the largest possible distance.
        // Any real distance will be smaller, so the first update will work.
        int minDist = Integer.MAX_VALUE;
        
        // Scan every index in the array
        for (int i = 0; i < n; i++) {
            // Check if the current word matches the target
            if (words[i].equals(target)) {  
                // Direct linear distance (no wrap)
                int direct = Math.abs(startIndex - i);
                // Distance going the other way around the circle
                int wrapAround = n - direct;
                // The true circular distance is the shorter of the two
                int res = Math.min(direct, wrapAround);
                // Keep the smallest distance found so far
                minDist = Math.min(minDist, res);
           }
        }
        
        // If minDist was never updated, target is not in words → return -1
        // Otherwise return the shortest distance
        return minDist == Integer.MAX_VALUE ? -1 : minDist;
    }
}
