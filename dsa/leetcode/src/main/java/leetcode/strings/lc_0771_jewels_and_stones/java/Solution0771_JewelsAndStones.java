package leetcode.strings.lc_0771_jewels_and_stones.java;

// Problem: Jewels and Stones
// Approach 1/1: Clean ✅ | Simple & Easy 🧠 | 100% Beats 🔥 | Super Efficient ⚡
// Source: https://leetcode.com/problems/jewels-and-stones/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #771 - Jewels and Stones (Easy)
 *
 * You're given strings jewels representing the types of stones that are jewels, and stones representing the
 * stones you have. Each character in stones is a type of stone you have. You want to know how many of the
 * stones you have are also jewels.
 *
 * Letters are case sensitive, so "a" is considered a different type of stone from "A".
 *
 * Example 1:
 *
 * Input: jewels = "aA", stones = "aAAbbbb"
 * Output: 3
 *
 * Example 2:
 *
 * Input: jewels = "z", stones = "ZZ"
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= jewels.length, stones.length <= 50
 *
 * - jewels and stones consist of only English letters.
 *
 * - All the characters of jewels are unique.
 */
public class Solution0771_JewelsAndStones {
    public int numJewelsInStones(String jewels, String stones) {
        int count = 0;
        for (char j : jewels.toCharArray()) {
            for (char s : stones.toCharArray()) {
                if (j == s) {
                    count++;
                }
            }
        }
        return count;
    }
}
