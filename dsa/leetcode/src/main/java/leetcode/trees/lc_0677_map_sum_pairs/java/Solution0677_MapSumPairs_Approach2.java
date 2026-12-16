package leetcode.trees.lc_0677_map_sum_pairs.java;

// Problem: Map Sum Pairs
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/map-sum-pairs/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #677 - Map Sum Pairs (Medium)
 *
 * Design a map that allows you to do the following:
 *
 * - Maps a string key to a given value.
 *
 * - Returns the sum of the values that have a key with a prefix equal to a given string.
 *
 * Implement the MapSum class:
 *
 * - MapSum() Initializes the MapSum object.
 *
 * - void insert(String key, int val) Inserts the key-val pair into the map. If the key already existed, the
 * original key-value pair will be overridden to the new one.
 *
 * - int sum(string prefix) Returns the sum of all the pairs' value whose key starts with the prefix.
 *
 * Example 1:
 *
 * Input
 * ["MapSum", "insert", "sum", "insert", "sum"]
 * [[], ["apple", 3], ["ap"], ["app", 2], ["ap"]]
 * Output
 * [null, null, 3, null, 5]
 *
 * Explanation
 * MapSum mapSum = new MapSum();
 * mapSum.insert("apple", 3);
 * mapSum.sum("ap");           // return 3 (apple = 3)
 * mapSum.insert("app", 2);
 * mapSum.sum("ap");           // return 5 (apple + app = 3 + 2 = 5)
 *
 * Constraints:
 *
 * - 1 <= key.length, prefix.length <= 50
 *
 * - key and prefix consist of only lowercase English letters.
 *
 * - 1 <= val <= 1000
 *
 * - At most 50 calls will be made to insert and sum.
 */
public class Solution0677_MapSumPairs_Approach2 {
    class MapSum {
        Map<String, Integer> map;
        Map<String, Integer> score;
        public MapSum() {
            map = new HashMap();
            score = new HashMap();
        }
        public void insert(String key, int val) {
            int delta = val - map.getOrDefault(key, 0);
            map.put(key, val);
            String prefix = "";
            for (char c: key.toCharArray()) {
                prefix += c;
                score.put(prefix, score.getOrDefault(prefix, 0) + delta);
            }
        }
        public int sum(String prefix) {
            return score.getOrDefault(prefix, 0);
        }
    }
}
