package leetcode.linked_list.lc_0460_lfu_cache.java;

// Problem: LFU Cache
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/lfu-cache/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #460 - LFU Cache (Hard)
 *
 * Design and implement a data structure for a Least Frequently Used (LFU) cache.
 *
 * Implement the LFUCache class:
 *
 * - LFUCache(int capacity) Initializes the object with the capacity of the data structure.
 *
 * - int get(int key) Gets the value of the key if the key exists in the cache. Otherwise, returns -1.
 *
 * - void put(int key, int value) Update the value of the key if present, or inserts the key if not already
 * present. When the cache reaches its capacity, it should invalidate and remove the least frequently used
 * key before inserting a new item. For this problem, when there is a tie (i.e., two or more keys with the
 * same frequency), the least recently used key would be invalidated.
 *
 * To determine the least frequently used key, a use counter is maintained for each key in the cache. The
 * key with the smallest use counter is the least frequently used key.
 *
 * When a key is first inserted into the cache, its use counter is set to 1 (due to the put operation). The
 * use counter for a key in the cache is incremented either a get or put operation is called on it.
 *
 * The functions get and put must each run in O(1) average time complexity.
 *
 * Example 1:
 *
 * Input
 * ["LFUCache", "put", "put", "get", "put", "get", "get", "put", "get", "get", "get"]
 * [[2], [1, 1], [2, 2], [1], [3, 3], [2], [3], [4, 4], [1], [3], [4]]
 * Output
 * [null, null, null, 1, null, -1, 3, null, -1, 3, 4]
 *
 * Explanation
 * // cnt(x) = the use counter for key x
 * // cache=[] will show the last used order for tiebreakers (leftmost element is  most recent)
 * LFUCache lfu = new LFUCache(2);
 * lfu.put(1, 1);   // cache=[1,_], cnt(1)=1
 * lfu.put(2, 2);   // cache=[2,1], cnt(2)=1, cnt(1)=1
 * lfu.get(1);      // return 1
 *                  // cache=[1,2], cnt(2)=1, cnt(1)=2
 * lfu.put(3, 3);   // 2 is the LFU key because cnt(2)=1 is the smallest, invalidate 2.
 *                  // cache=[3,1], cnt(3)=1, cnt(1)=2
 * lfu.get(2);      // return -1 (not found)
 * lfu.get(3);      // return 3
 *                  // cache=[3,1], cnt(3)=2, cnt(1)=2
 * lfu.put(4, 4);   // Both 1 and 3 have the same cnt, but 1 is LRU, invalidate 1.
 *                  // cache=[4,3], cnt(4)=1, cnt(3)=2
 * lfu.get(1);      // return -1 (not found)
 * lfu.get(3);      // return 3
 *                  // cache=[3,4], cnt(4)=1, cnt(3)=3
 * lfu.get(4);      // return 4
 *                  // cache=[4,3], cnt(4)=2, cnt(3)=3
 *
 * Constraints:
 *
 * - 1 <= capacity <= 10^4
 *
 * - 0 <= key <= 10^5
 *
 * - 0 <= value <= 10^9
 *
 * - At most 2 * 10^5 calls will be made to get and put.
 */
public class Solution0460_LfuCache_Approach3 {
    class LFUCache {
        private static class Entry {
            int key;
            int value;
            int freq;
    
            public Entry(int key, int value, int freq) {
                this.key = key;
                this.value = value;
                this.freq = freq;
            }
        }
    
        private final int capacity;
        private int minFreq = 0;
        private final Map<Integer, Entry> entries = new HashMap<>();
        private final Map<Integer, LinkedHashSet<Entry>> freqMap = new HashMap<>();
    
        public LFUCache(int capacity) {
            this.capacity = capacity;
        }
    
        public int get(int key) {
            Entry e = entries.get(key);
            if (e == null) return -1;
            updateFrequency(e);
            return e.value;
        }
    
        public void put(int key, int value) {
            if (capacity == 0) return;
            if (entries.containsKey(key)) {
                Entry e = entries.get(key);
                e.value = value;
                updateFrequency(e);
            } else {
                if (entries.size() == capacity) {
                    evictLeastFrequent();
                }
                Entry e = new Entry(key, value, 1);
                entries.put(key, e);
                freqMap.computeIfAbsent(1, k -> new LinkedHashSet<>()).add(e);
                minFreq = 1; // Reset min frequency to 1 for new entry
            }
        }
    
        private void updateFrequency(Entry e) {
            int oldFreq = e.freq;
            int newFreq = oldFreq + 1;
    
            freqMap.get(oldFreq).remove(e);
            if (freqMap.get(oldFreq).isEmpty()) {
                freqMap.remove(oldFreq);
                if (minFreq == oldFreq) minFreq++;
            }
    
            e.freq = newFreq;
            freqMap.computeIfAbsent(newFreq, k -> new LinkedHashSet<>()).add(e);
        }
    
        private void evictLeastFrequent() {
            LinkedHashSet<Entry> minFreqEntries = freqMap.get(minFreq);
            Entry toRemove = minFreqEntries.iterator().next();
            minFreqEntries.remove(toRemove);
            if (minFreqEntries.isEmpty()) {
                freqMap.remove(minFreq);
            }
    
            entries.remove(toRemove.key);
        }
    }
}
