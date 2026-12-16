<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1636 — Sort Array by Increasing Frequency

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1636** | 🟢 Easy | Array, Hash Table, Sorting | [`Solution1636_SortArrayByIncreasingFrequency.java`](./Solution1636_SortArrayByIncreasingFrequency.java) | [Open Problem](https://leetcode.com/problems/sort-array-by-increasing-frequency/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums`, sort the array in **increasing** order based on the frequency of the values. If multiple values have the same frequency, sort them in **decreasing** order.

Return the _sorted array_.

**Example 1:**
    
    
    **Input:** nums = [1,1,2,2,2,3]
    **Output:** [3,1,1,2,2,2]
    **Explanation:** '3' has a frequency of 1, '1' has a frequency of 2, and '2' has a frequency of 3.
    

**Example 2:**
    
    
    **Input:** nums = [2,3,1,3,2]
    **Output:** [1,3,3,2,2]
    **Explanation:** '2' and '3' both have a frequency of 2, so they are sorted in decreasing order.
    

**Example 3:**
    
    
    **Input:** nums = [-1,1,-6,4,5,-6,1,4,1]
    **Output:** [5,-1,4,4,-6,-6,1,1,1]

**Constraints:**

  * `1 <= nums.length <= 100`
  * `-100 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1636_SortArrayByIncreasingFrequency.java`](./Solution1636_SortArrayByIncreasingFrequency.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

custom sort explanation:
**.stream(nums)**
iterates through the nums array

**.boxed()**
converts each int to Integer object, this is because .sorted() can only operate on objects

**.sorted((a,b) -> map.get(a) != map.get(b) ? map.get(a) - map.get(b) : b - a)**
if frequency of two numbers are not the same, sort by ascending frequency. If frequencies are the same, sort by decending numeric value

**.mapToInt(n -> n)**
converts Integer to int

**.toArray()**
returns array

_Explanation source: [original post](https://leetcode.com/problems/sort-array-by-increasing-frequency/solutions/917993/)_

```java
import java.util.*;

public class Solution1636_SortArrayByIncreasingFrequency {

    public int[] frequencySort(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // Java's Arrays.sort method doesn't directly support
        // sorting primitive arrays (int[]) with a lambda comparator.
        // We can convert the primitive int into Integer objects
        // to get around this limitation.
        Integer[] numsObj = new Integer[nums.length];
        for (int i = 0; i < nums.length; i++) {
            numsObj[i] = nums[i];
        }

        Arrays.sort(numsObj, (a, b) -> {
            if (freq.get(a).equals(freq.get(b))) {
                return Integer.compare(b, a);
            }
            return Integer.compare(freq.get(a), freq.get(b));
        });

        // Convert numsObj back to a primitive array to match
        // return type.
        for (int i = 0; i < nums.length; i++) {
            nums[i] = numsObj[i];
        }

        return nums;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1636_SortArrayByIncreasingFrequencyTest.java`](../../../../../../test/java/leetcode/arrays/lc_1636_sort_array_by_increasing_frequency/java/Solution1636_SortArrayByIncreasingFrequencyTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
