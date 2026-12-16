package leetcode.binary_search.lc_0981_time_based_key_value_store.java;

// Problem: Time Based Key-Value Store
// Approach 2/3: 🔥🔥🔥SLOWEST PASSING SOLUTION🔥🔥🔥 **LOSES TO 95%** **EXCESSIVE MEMORY USAGE**
// Source: https://leetcode.com/problems/time-based-key-value-store/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #981 - Time Based Key-Value Store (Medium)
 *
 * Design a time-based key-value data structure that can store multiple values for the same key at different
 * time stamps and retrieve the key's value at a certain timestamp.
 *
 * Implement the TimeMap class:
 *
 * - TimeMap() Initializes the object of the data structure.
 *
 * - void set(String key, String value, int timestamp) Stores the key key with the value value at the given
 * time timestamp.
 *
 * - String get(String key, int timestamp) Returns a value such that set was called previously, with
 * timestamp_prev <= timestamp. If there are multiple such values, it returns the value associated with the
 * largest timestamp_prev. If there are no values, it returns "".
 *
 * Example 1:
 *
 * Input
 * ["TimeMap", "set", "get", "get", "set", "get", "get"]
 * [[], ["foo", "bar", 1], ["foo", 1], ["foo", 3], ["foo", "bar2", 4], ["foo", 4], ["foo", 5]]
 * Output
 * [null, null, "bar", "bar", null, "bar2", "bar2"]
 *
 * Explanation
 * TimeMap timeMap = new TimeMap();
 * timeMap.set("foo", "bar", 1);  // store the key "foo" and value "bar" along with timestamp = 1.
 * timeMap.get("foo", 1);         // return "bar"
 * timeMap.get("foo", 3);         // return "bar", since there is no value corresponding to foo at timestamp
 * 3 and timestamp 2, then the only value is at timestamp 1 is "bar".
 * timeMap.set("foo", "bar2", 4); // store the key "foo" and value "bar2" along with timestamp = 4.
 * timeMap.get("foo", 4);         // return "bar2"
 * timeMap.get("foo", 5);         // return "bar2"
 *
 * Constraints:
 *
 * - 1 <= key.length, value.length <= 100
 *
 * - key and value consist of lowercase English letters and digits.
 *
 * - 1 <= timestamp <= 10^7
 *
 * - All the timestamps timestamp of set are strictly increasing.
 *
 * - At most 2 * 10^5 calls will be made to set and get.
 */
public class Solution0981_TimeBasedKeyValueStore_Approach2 {
    class TimeMap {
        private Map<String, String> storage;
        private Map<String, TreeSet<Integer>> timestamps;
        private static final String SENTINEL = "\U0001f407";
        private static final String EMPTY = "";
    
        public TimeMap() {
            this.storage = new HashMap<String, String>();
            this.timestamps = new HashMap<String, TreeSet<Integer>>();
        }
    
        public void set(String key, String value, int timestamp) {
            /* symbols */
            TreeSet<Integer> retrievedTimestamps = null;
            String constructedKey = this.constructKey(key, timestamp);
    
            /* put the fries in the bag broo \U0001f62d */
            this.storage.put(constructedKey, value);
    
            /* store this timestamp */
            retrievedTimestamps = this.timestamps.get(key);
            if (retrievedTimestamps == null) {
                retrievedTimestamps = new TreeSet<Integer>();
            }
            retrievedTimestamps.add(timestamp);
            this.timestamps.put(key, retrievedTimestamps);
            return;
        }
    
        public String get(String key, int timestamp) {
            /* symbols */
            TreeSet<Integer> retrievedTimestamps = null;
            String retrievedValue = null;
            String constructedKey = null;
            Integer maxTimestamp = null;
    
            /* retrieve the timestamps */
            retrievedTimestamps = this.timestamps.get(key);
            if (retrievedTimestamps == null) {
                return EMPTY;
            }
    
            /* find the closest one to timestamp */
            maxTimestamp = retrievedTimestamps.floor(timestamp);
            if (maxTimestamp == null) {
                return EMPTY;
            }
    
            /* return that one in the storage */
            constructedKey = this.constructKey(key, maxTimestamp);
            retrievedValue = this.storage.get(constructedKey);
            return (retrievedValue == null) ? EMPTY : retrievedValue;
        }
    
        private String constructKey(String key, int timestamp) {
            return key + SENTINEL + Integer.toString(timestamp);
        }
    }
    
    /**
     * Your TimeMap object will be instantiated and called as such:
     * TimeMap obj = new TimeMap();
     * obj.set(key,value,timestamp);
     * String param_2 = obj.get(key,timestamp);
     */
}
