<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1146 — Snapshot Array

### *Binary Search · Array, Hash Table, Binary Search, Design, Persistent Data Structure*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1146** | 🟡 Medium | Array, Hash Table, Binary Search, Design, Persistent Data Structure | [`Solution1146_SnapshotArray.java`](./Solution1146_SnapshotArray.java) | [Open Problem](https://leetcode.com/problems/snapshot-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Implement a SnapshotArray that supports the following interface:

  * `SnapshotArray(int length)` initializes an array-like data structure with the given length. **Initially, each element equals 0**.
  * `void set(index, val)` sets the element at the given `index` to be equal to `val`.
  * `int snap()` takes a snapshot of the array and returns the `snap_id`: the total number of times we called `snap()` minus `1`.
  * `int get(index, snap_id)` returns the value at the given `index`, at the time we took the snapshot with the given `snap_id`



**Example 1:**
    
    
    **Input:** ["SnapshotArray","set","snap","set","get"]
    [[3],[0,5],[],[0,6],[0,0]]
    **Output:** [null,null,0,null,5]
    **Explanation:**
    SnapshotArray snapshotArr = new SnapshotArray(3); // set the length to be 3
    snapshotArr.set(0,5);  // Set array[0] = 5
    snapshotArr.snap();  // Take a snapshot, return snap_id = 0
    snapshotArr.set(0,6);
    snapshotArr.get(0,0);  // Get the value of array[0] with snap_id = 0, return 5

**Constraints:**

  * `1 <= length <= 5 * 10^4`
  * `0 <= index < length`
  * `0 <= val <= 10^9`
  * `0 <= snap_id < `(the total number of times we call `snap()`)
  * At most `5 * 10^4` calls will be made to `set`, `snap`, and `get`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1146_SnapshotArray.java`](./Solution1146_SnapshotArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please Vote up :))**

**For this problem we need to optimize on space so we can\'t tradeoff memory for time. If you save the whole array for every snapshot there will be "Memory limit exceeded" error.

Essentially we are interested only in history of changes for the index, and it could be only few changes of one index. This means we need to lookup effectively value by index and save only those that changed. We can use Map for this, use index as key, value as a value.

We keep such map for every snapshot, each consequence change will override previous value but this is perfectly fine - we care only about last value. We keep maps in a list, index of the element is a snapshot index.

On value lookup we start scanning list elements starting from the passed snapshot_id back to 0. Return first value for the index that we found - this means the most recent change up to this snapshot_id. If we haven\'t found anything it means there were no changes and we can return initial value which is 0 for all elements.

O(1) for set - lookup for the map is O(1), put to the map is O(1) (average).
O(snap_id) for get() - we can potentially search up to snap_id snapshots (maps in our list), then O(1) for the lookup by index.
O(length^2) for space - we can save every element in map, then change every element for every snapshot**

**Approach**

Here\'s a brief explanation of the approach:

    The array variable is initialized as a list of lists, where each element represents the history of a specific index. Each history entry is a tuple (snap_id, value) that records the value at that index and the snapshot ID when it was set.

    The set method appends a new history entry to the corresponding index in the array, using the current snap_id and the provided value.

    The snap method increments the snap_id and returns the previous snap_id, which represents the total number of snapshots taken minus 1.

    The get method searches for the closest snapshot index in the history of the specified index using binary search. It then returns the value recorded at that snapshot index.

This implementation provides efficient snapshots by only storing the changed values at each index and using binary search for retrieval, resulting in O(log N) time complexity for the get method, where N is the number of snapshots taken.

**JAVA Code**

**C++ Code**

**Python Code**

_Explanation source: [original post](https://leetcode.com/problems/snapshot-array/solutions/3623538/)_

```java
import java.util.*;

public class Solution1146_SnapshotArray {
    class SnapshotArray {
        int snapId = 0;
        TreeMap<Integer, Integer>[] historyRecords;
        
        public SnapshotArray(int length) {
            historyRecords = new TreeMap[length];
            for (int i = 0; i < length; i++) {
                historyRecords[i] = new TreeMap<Integer, Integer>();
                historyRecords[i].put(0, 0);
            }
        }
    
        public void set(int index, int val) {
            historyRecords[index].put(snapId, val);
        }
    
        public int snap() {
            return snapId++;
        }
    
        public int get(int index, int snapId) {
            return historyRecords[index].floorEntry(snapId).getValue();
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1146_SnapshotArrayTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1146_snapshot_array/java/Solution1146_SnapshotArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
