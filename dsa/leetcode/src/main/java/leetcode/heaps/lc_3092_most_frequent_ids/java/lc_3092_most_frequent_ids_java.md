<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3092 — Most Frequent IDs

### *Heaps & Priority Queues · Array, Hash Table, Heap (Priority Queue), Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3092** | 🟡 Medium | Array, Hash Table, Heap (Priority Queue), Ordered Set | [`Solution3092_MostFrequentIds.java`](./Solution3092_MostFrequentIds.java) | [Open Problem](https://leetcode.com/problems/most-frequent-ids/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The problem involves tracking the frequency of IDs in a collection that changes over time. You have two integer arrays, `nums` and `freq`, of equal length `n`. Each element in `nums` represents an ID, and the corresponding element in `freq` indicates how many times that ID should be added to or removed from the collection at each step.

  * **Addition of IDs:** If `freq[i]` is positive, it means `freq[i]` IDs with the value `nums[i]` are added to the collection at step `i`.
  * **Removal of IDs:** If `freq[i]` is negative, it means `-freq[i]` IDs with the value `nums[i]` are removed from the collection at step `i`.



Return an array `ans` of length `n`, where `ans[i]` represents the **count** of the _most frequent ID_ in the collection after the `i^th` step. If the collection is empty at any step, `ans[i]` should be 0 for that step.

**Example 1:**

**Input:** nums = [2,3,2,1], freq = [3,2,-3,1]

**Output:** [3,3,2,2]

**Explanation:**

After step 0, we have 3 IDs with the value of 2. So `ans[0] = 3`.  
After step 1, we have 3 IDs with the value of 2 and 2 IDs with the value of 3. So `ans[1] = 3`.  
After step 2, we have 2 IDs with the value of 3. So `ans[2] = 2`.  
After step 3, we have 2 IDs with the value of 3 and 1 ID with the value of 1. So `ans[3] = 2`.

**Example 2:**

**Input:** nums = [5,5,3], freq = [2,-2,1]

**Output:** [2,0,1]

**Explanation:**

After step 0, we have 2 IDs with the value of 5. So `ans[0] = 2`.  
After step 1, there are no IDs. So `ans[1] = 0`.  
After step 2, we have 1 ID with the value of 3. So `ans[2] = 1`.

**Constraints:**

  * `1 <= nums.length == freq.length <= 10^5`
  * `1 <= nums[i] <= 10^5`
  * `-10^5 <= freq[i] <= 10^5`
  * `freq[i] != 0`
  * The input is generated such that the occurrences of an ID will not be negative in any step.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3092_MostFrequentIds.java`](./Solution3092_MostFrequentIds.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

- We need to store out current freq and number of ids that have same freq

**Approach 1 ( without max heap)**

- Consider two maps -> one unordered id to freq count map and another ordered map freq to number of ids having same freq
- Then iterate over each item in nums
- At each iteration first remove the occurance of each ids freq from the freq to number of ids map.
- Then update the id to freq map
- Update the freq to id count map as per the latest freq of cuurent id
- freq to ID count map\'s last key is the max count
**Complexity**

- Time complexity: O(N.logN)

- Space complexity: O(N)

**Approach - 2 ( Using maxHeap )**

- This approach is simple, where we just need to push items into the hash map and the max heap.
- The hash map always keep the latest freq of each ids where as the max heap may contain stale entry or the entries those might have been updated later in the hash map. So we need to remove the stale entry from the top of the max heap. This we can do by simply checking the max heap top item with the hash map entry for the top element id. If both are matching then the max heap top item is valid and if not matching then its invalid entry and remove it from the top.

_Explanation source: [original post](https://leetcode.com/problems/most-frequent-ids/solutions/4916730/)_

```java
import java.util.*;

public class Solution3092_MostFrequentIds {
    public long[] mostFrequentIDs(int[] nums, int[] freq) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3092_MostFrequentIdsTest.java`](../../../../../../test/java/leetcode/heaps/lc_3092_most_frequent_ids/java/Solution3092_MostFrequentIdsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
