<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #981 — Time Based Key-Value Store

### *Binary Search · Hash Table, String, Binary Search, Design*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#981** | 🟡 Medium | Hash Table, String, Binary Search, Design | [`Solution0981_TimeBasedKeyValueStore_Approach1.java`](./Solution0981_TimeBasedKeyValueStore_Approach1.java) · [`Solution0981_TimeBasedKeyValueStore_Approach2.java`](./Solution0981_TimeBasedKeyValueStore_Approach2.java) · [`Solution0981_TimeBasedKeyValueStore_Approach3.java`](./Solution0981_TimeBasedKeyValueStore_Approach3.java) | [Open Problem](https://leetcode.com/problems/time-based-key-value-store/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a time-based key-value data structure that can store multiple values for the same key at different time stamps and retrieve the key's value at a certain timestamp.

Implement the `TimeMap` class:

  * `TimeMap()` Initializes the object of the data structure.
  * `void set(String key, String value, int timestamp)` Stores the key `key` with the value `value` at the given time `timestamp`.
  * `String get(String key, int timestamp)` Returns a value such that `set` was called previously, with `timestamp_prev <= timestamp`. If there are multiple such values, it returns the value associated with the largest `timestamp_prev`. If there are no values, it returns `""`.



**Example 1:**
    
    
    **Input**
    ["TimeMap", "set", "get", "get", "set", "get", "get"]
    [[], ["foo", "bar", 1], ["foo", 1], ["foo", 3], ["foo", "bar2", 4], ["foo", 4], ["foo", 5]]
    **Output**
    [null, null, "bar", "bar", null, "bar2", "bar2"]
    
    **Explanation**
    TimeMap timeMap = new TimeMap();
    timeMap.set("foo", "bar", 1);  // store the key "foo" and value "bar" along with timestamp = 1.
    timeMap.get("foo", 1);         // return "bar"
    timeMap.get("foo", 3);         // return "bar", since there is no value corresponding to foo at timestamp 3 and timestamp 2, then the only value is at timestamp 1 is "bar".
    timeMap.set("foo", "bar2", 4); // store the key "foo" and value "bar2" along with timestamp = 4.
    timeMap.get("foo", 4);         // return "bar2"
    timeMap.get("foo", 5);         // return "bar2"
    

**Constraints:**

  * `1 <= key.length, value.length <= 100`
  * `key` and `value` consist of lowercase English letters and digits.
  * `1 <= timestamp <= 10^7`
  * All the timestamps `timestamp` of `set` are strictly increasing.
  * At most `2 * 10^5` calls will be made to `set` and `get`.

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Solution || Binary Search — [`Solution0981_TimeBasedKeyValueStore_Approach1.java`](./Solution0981_TimeBasedKeyValueStore_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This is a Time-based Key-Value Store (LeetCode 981). Each key can have multiple values set at different timestamps.
When we call get(key, timestamp), we must return the value with the largest timestamp ≤ given timestamp.

**Approach**

<!-- Describe your approach to solving the problem. -->
Use a HashMap:
key → List of (value, timestamp) pairs (sorted by time since inserts happen in increasing timestamp order).

For each set, append the (value, timestamp) to the list.

For each get, perform a binary search on the list to find the rightmost timestamp ≤ given time.

**Complexity**

- Time complexity : O(log n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity : O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/time-based-key-value-store/solutions/7286553/)_

```java
import java.util.*;

public class Solution0981_TimeBasedKeyValueStore_Approach1 {
    class Data {
        String val;
        int time;
        Data(String val, int time) {
            this.val = val;
            this.time = time;
        }
    }
    class TimeMap {
    
        Map<String, List<Data>> map;
        public TimeMap() {
            map = new HashMap<String, List<Data>>();
        }
    
        public void set(String key, String value, int timestamp) {
            map.computeIfAbsent(key, k -> new ArrayList<Data>()).add(new Data(value, timestamp));
        }
    
        public String get(String key, int timestamp) {
            if (!map.containsKey(key)) return "";
            return binarySearch(map.get(key), timestamp);
        }
    
        private String binarySearch(List<Data> list, int time) {
            int left = 0, right = list.size() - 1;
            while (left < right) {
                int mid = (left + right + 1) >>> 1;
                if (time < list.get(mid).time)
                    right = mid - 1;
                else
                    left = mid;
            }
            return list.get(left).time <= time ? list.get(left).val : "";  // left == right
        }
    }
}
```

### 💡 Approach 2: 🔥🔥🔥SLOWEST PASSING SOLUTION🔥🔥🔥 **LOSES TO 95%** **EXCESSIVE MEMORY USAGE** — [`Solution0981_TimeBasedKeyValueStore_Approach2.java`](./Solution0981_TimeBasedKeyValueStore_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->Just use a map lol??? Webdev ahh website.

**Approach**

<!-- Describe your approach to solving the problem. -->
After realizing that a CS degree is just a super expensive way to land a job packing fries at Macca's, I decided to show the JVM who's boss and tell it to pack this data just like I how I put the fries in the bag at my minimum wage job.

**Set**

- Construct a new key by concatenating the provided key with the provided timestamp, using a funny sentinel value in between. Store the provided value with this newly constructed key in a storage map.
- Store the original key in a separate map along with all associated timestamps. I used a TreeSet, which is the main performance bottleneck of this solution.

**Get**

- This is the magic that makes this the slowest solution on God's green Earth.
- First, grab the Set of timestamps associated with the provided key.
- Next, use the TreeSet floor() method to implement the exact behavior specified by the question (lmao??). This method returns the greatest element in the Set less than or equal to its provided parameter. We use this to retrieve the necessary timestamp.
- Finally, reconstruct the key that would have been used to store the value in the storage map. Return the value associated with the reconstructed key.

_Explanation source: [original post](https://leetcode.com/problems/time-based-key-value-store/solutions/6677547/)_

```java
import java.util.*;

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
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0981_TimeBasedKeyValueStore_Approach3.java`](./Solution0981_TimeBasedKeyValueStore_Approach3.java)

```java
import java.util.*;

public class Solution0981_TimeBasedKeyValueStore_Approach3 {
    class TimeMap {
    
        HashMap<String, List<Pair<String, Integer>>> map;
    
        public TimeMap() {
            map = new HashMap<>();
        }
    
        public void set(String key, String value, int timestamp) {
            if (!map.containsKey(key)) map.put(key, new ArrayList<>());
            map.get(key).add(new Pair(value, timestamp));
        }
    
        public String get(String key, int timestamp) {
            if (!map.containsKey(key)) return "";
            List<Pair<String, Integer>> list = map.get(key);
            return search(list, timestamp);
        }
    
        public String search(List<Pair<String, Integer>> list, int timestamp) {
            int start = 0;
            int end = list.size() - 1;
            while (start < end) {
                int mid = start + (end - start + 1) / 2;
                if (list.get(mid).getValue() <= timestamp) start = mid; else end =
                    mid - 1;
            }
            return list.get(start).getValue() <= timestamp
                ? list.get(start).getKey()
                : "";
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0981_TimeBasedKeyValueStore_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0981_time_based_key_value_store/java/Solution0981_TimeBasedKeyValueStore_Approach1Test.java)
- [`Solution0981_TimeBasedKeyValueStore_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0981_time_based_key_value_store/java/Solution0981_TimeBasedKeyValueStore_Approach2Test.java)
- [`Solution0981_TimeBasedKeyValueStore_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0981_time_based_key_value_store/java/Solution0981_TimeBasedKeyValueStore_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
