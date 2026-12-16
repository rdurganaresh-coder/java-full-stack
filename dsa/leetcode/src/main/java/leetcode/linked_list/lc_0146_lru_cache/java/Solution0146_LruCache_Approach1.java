package leetcode.linked_list.lc_0146_lru_cache.java;

// Problem: LRU Cache
// Approach 1/3: Simple C++ and Java Solution with Detailed Explanation :-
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
public class Solution0146_LruCache_Approach1 {
    class LRUCache {
        class DLL {
            int key;
            int val;
            DLL prev;
            DLL next;
    
            public DLL(int key, int val) {
                this.key = key;
                this.val = val;
                this.prev = null;
                this.next = null;
            }
        }
        
        private Map<Integer, DLL> posMp;
        private int maxCap;
        private DLL firstElement, lastElement;
    
        public LRUCache(int capacity) {
            posMp = new HashMap<>();
            maxCap = capacity;
            firstElement = null;
            lastElement = null;
        }
    
        private void moveForward(DLL node) {
            if (firstElement == node) {
                return;
            } else {
                DLL prev = node.prev;
                DLL next = node.next;
                if (next != null) {
                    prev.next = next;
                    next.prev = prev;
                } else {
                    prev.next = null;
                    lastElement = prev;
                }
                // change current node's pointing...
                node.prev = null;
                node.next = firstElement;
                firstElement.prev = node;
                firstElement = node;
            }
        }
        
        public int get(int key) {
            if (posMp.containsKey(key)) {
                moveForward(posMp.get(key));
                return posMp.get(key).val;
            }
            return -1;
        }
        
        public void put(int key, int value) {
            if (posMp.containsKey(key)) {
                DLL node = posMp.get(key);
                node.val = value;
                posMp.put(key, node);
                moveForward(posMp.get(key));
            } else {
                if (posMp.size() >= maxCap) {
                    if (firstElement == lastElement) {
                        posMp.remove(firstElement.key);
                        firstElement = null;
                        lastElement = null;
                    } else {
                        posMp.remove(lastElement.key);
                        DLL prev = lastElement.prev;
                        prev.next = null;
                        lastElement.prev = null;
                        lastElement = prev;
                    }
                }
                DLL dll = new DLL(key, value);
                if (firstElement == null && firstElement == lastElement) {
                    firstElement = dll;
                    lastElement = dll;
                } else {
                    dll.next = firstElement;
                    firstElement.prev = dll;
                    firstElement = dll;
                }
                posMp.put(key, dll);
            }
        }
    }
}
