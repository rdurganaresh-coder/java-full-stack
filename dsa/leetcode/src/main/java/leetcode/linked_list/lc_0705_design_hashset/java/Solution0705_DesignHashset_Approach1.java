package leetcode.linked_list.lc_0705_design_hashset.java;

// Problem: Design HashSet
// Approach 1/2: CPP/JAVA ||🫅Design ||👍100% beats ||😊easy to understand
// Source: https://leetcode.com/problems/design-hashset/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #705 - Design HashSet (Easy)
 *
 * Design a HashSet without using any built-in hash table libraries.
 *
 * Implement MyHashSet class:
 *
 * - void add(key) Inserts the value key into the HashSet.
 *
 * - bool contains(key) Returns whether the value key exists in the HashSet or not.
 *
 * - void remove(key) Removes the value key in the HashSet. If key does not exist in the HashSet, do nothing.
 *
 * Example 1:
 *
 * Input
 * ["MyHashSet", "add", "add", "contains", "contains", "add", "contains", "remove", "contains"]
 * [[], [1], [2], [1], [3], [2], [2], [2], [2]]
 * Output
 * [null, null, null, true, false, null, true, null, false]
 *
 * Explanation
 * MyHashSet myHashSet = new MyHashSet();
 * myHashSet.add(1);      // set = [1]
 * myHashSet.add(2);      // set = [1, 2]
 * myHashSet.contains(1); // return True
 * myHashSet.contains(3); // return False, (not found)
 * myHashSet.add(2);      // set = [1, 2]
 * myHashSet.contains(2); // return True
 * myHashSet.remove(2);   // set = [1]
 * myHashSet.contains(2); // return False, (already removed)
 *
 * Constraints:
 *
 * - 0 <= key <= 10^6
 *
 * - At most 10^4 calls will be made to add, remove, and contains.
 */
public class Solution0705_DesignHashset_Approach1 {
    class MyHashSet {
    
        private boolean[] storage;
    
        public MyHashSet() {
            storage = new boolean[1_000_001]; // Initialize array for keys in range [0, 1000000]
        }
    
        public void add(int key) {
            storage[key] = true; // Mark key as present
        }
    
        public void remove(int key) {
            storage[key] = false; // Mark key as absent
        }
    
        public boolean contains(int key) {
            return storage[key]; // Check if key is present
        }
    }
}
