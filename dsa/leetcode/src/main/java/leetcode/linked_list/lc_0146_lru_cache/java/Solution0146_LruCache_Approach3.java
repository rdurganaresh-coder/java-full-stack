package leetcode.linked_list.lc_0146_lru_cache.java;

// Problem: LRU Cache
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/lru-cache/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #146 - LRU Cache (Medium)
 *
 * Design a data structure that follows the constraints of a Least Recently Used (LRU) cache.
 *
 * Implement the LRUCache class:
 *
 * - LRUCache(int capacity) Initialize the LRU cache with positive size capacity.
 *
 * - int get(int key) Return the value of the key if the key exists, otherwise return -1.
 *
 * - void put(int key, int value) Update the value of the key if the key exists. Otherwise, add the key-
 * value pair to the cache. If the number of keys exceeds the capacity from this operation, evict the least
 * recently used key.
 *
 * The functions get and put must each run in O(1) average time complexity.
 *
 * Example 1:
 *
 * Input
 * ["LRUCache", "put", "put", "get", "put", "get", "put", "get", "get", "get"]
 * [[2], [1, 1], [2, 2], [1], [3, 3], [2], [4, 4], [1], [3], [4]]
 * Output
 * [null, null, null, 1, null, -1, null, -1, 3, 4]
 *
 * Explanation
 * LRUCache lRUCache = new LRUCache(2);
 * lRUCache.put(1, 1); // cache is {1=1}
 * lRUCache.put(2, 2); // cache is {1=1, 2=2}
 * lRUCache.get(1);    // return 1
 * lRUCache.put(3, 3); // LRU key was 2, evicts key 2, cache is {1=1, 3=3}
 * lRUCache.get(2);    // returns -1 (not found)
 * lRUCache.put(4, 4); // LRU key was 1, evicts key 1, cache is {4=4, 3=3}
 * lRUCache.get(1);    // return -1 (not found)
 * lRUCache.get(3);    // return 3
 * lRUCache.get(4);    // return 4
 *
 * Constraints:
 *
 * - 1 <= capacity <= 3000
 *
 * - 0 <= key <= 10^4
 *
 * - 0 <= value <= 10^5
 *
 * - At most 2 * 10^5 calls will be made to get and put.
 */
public class Solution0146_LruCache_Approach3 {
    class LRUCache {
    
        private Map<Integer, Node> cache;
        private int capacity;
    
        private Node left;
        private Node right;
    
        public LRUCache(int capacity) {
            this.capacity = capacity;
            cache = new HashMap<>();
    
            //left = LRU , right = most recent
            this.left = new Node(0, 0);
            this.right = new Node(0, 0);
            this.left.next = this.right;
            this.right.prev = this.left;
        }
    
        public int get(int key) {
            if (cache.containsKey(key)) {
                remove(cache.get(key));
                insert(cache.get(key));
                return cache.get(key).val;
            } else {
                return -1;
            }
        }
    
        public void put(int key, int value) {
            if (cache.containsKey(key)) {
                remove(cache.get(key));
            }
            cache.put(key, new Node(key, value));
            insert(cache.get(key));
    
            if (cache.size() > capacity) {
                // remove from the list and delte the LRU from the hashmap
                Node lru = this.left.next;
                remove(lru);
                cache.remove(lru.key);
            }
        }
    
        // remove node from list
        public void remove(Node node) {
            Node prev = node.prev;
            Node next = node.next;
    
            prev.next = next;
            next.prev = prev;
        }
    
        // insert node at right
        public void insert(Node node) {
            Node prev = this.right.prev;
            Node next = this.right;
    
            prev.next = node;
            next.prev = node;
    
            node.next = next;
            node.prev = prev;
        }
    
        private class Node {
    
            private int key;
            private int val;
    
            Node next;
            Node prev;
    
            public Node(int key, int val) {
                this.key = key;
                this.val = val;
            }
        }
    }
}
