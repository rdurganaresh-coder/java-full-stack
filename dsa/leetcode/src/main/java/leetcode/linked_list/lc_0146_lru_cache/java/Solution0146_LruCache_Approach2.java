package leetcode.linked_list.lc_0146_lru_cache.java;

// Problem: LRU Cache
// Approach 2/3: [Easiest Imlementation🔥] | Doubly Linked List Explanation🚀 | Java, C++, Python, JavaScript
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
public class Solution0146_LruCache_Approach2 {
    class Node {
        int key, value;
        Node prev, next;
        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }
    
    class LRUCache {
        private final int capacity;
        private final Map<Integer, Node> map;
        private final Node head, tail;
    
        public LRUCache(int capacity) {
            this.capacity = capacity;
            this.map = new HashMap<>();
            head = new Node(0, 0);
            tail = new Node(0, 0);
            head.next = tail;
            tail.prev = head;
        }
        
        public int get(int key) {
            if (!map.containsKey(key)) return -1;
            Node node = map.get(key);
            remove(node);
            insertAtFront(node);
            return node.value;
        }
        
        public void put(int key, int value) {
            if (map.containsKey(key)) {
                Node node = map.get(key);
                node.value = value;
                remove(node);
                insertAtFront(node);
            } else {
                if (map.size() == capacity) {
                    Node lru = tail.prev;
                    remove(lru);
                    map.remove(lru.key);
                }
                Node newNode = new Node(key, value);
                insertAtFront(newNode);
                map.put(key, newNode);
            }
        }
    
        private void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
    
        private void insertAtFront(Node node) {
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
        }
    }
}
