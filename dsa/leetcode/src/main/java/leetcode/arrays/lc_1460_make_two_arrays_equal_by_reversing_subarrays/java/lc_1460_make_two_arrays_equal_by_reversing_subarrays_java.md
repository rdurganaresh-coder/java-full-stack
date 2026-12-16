<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1460 — Make Two Arrays Equal by Reversing Subarrays

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1460** | 🟢 Easy | Array, Hash Table, Sorting | [`Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach1.java`](./Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach1.java) · [`Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach2.java`](./Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach2.java) · [`Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach3.java`](./Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/make-two-arrays-equal-by-reversing-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays of equal length `target` and `arr`. In one step, you can select any **non-empty subarray** of `arr` and reverse it. You are allowed to make any number of steps.

Return `true` _if you can make_`arr` _equal to_`target` _or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** target = [1,2,3,4], arr = [2,4,1,3]
    **Output:** true
    **Explanation:** You can follow the next steps to convert arr to target:
    1- Reverse subarray [2,4,1], arr becomes [1,4,2,3]
    2- Reverse subarray [4,2], arr becomes [1,2,4,3]
    3- Reverse subarray [4,3], arr becomes [1,2,3,4]
    There are multiple ways to convert arr to target, this is not the only way to do so.
    

**Example 2:**
    
    
    **Input:** target = [7], arr = [7]
    **Output:** true
    **Explanation:** arr is equal to target without any reverses.
    

**Example 3:**
    
    
    **Input:** target = [3,7,9], arr = [3,7,11]
    **Output:** false
    **Explanation:** arr does not have value 9 and it can never be converted to target.
    

**Constraints:**

  * `target.length == arr.length`
  * `1 <= target.length <= 1000`
  * `1 <= target[i] <= 1000`
  * `1 <= arr[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach1.java`](./Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

You can always swap to make another if the they are the same set of elements.

_Explanation source: [original post](https://leetcode.com/problems/make-two-arrays-equal-by-reversing-subarrays/solutions/661521/)_

```java
import java.util.*;

public class Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach1 {

    public boolean canBeEqual(int[] target, int[] arr) {
        Arrays.sort(arr);
        Arrays.sort(target);
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != target[i]) return false;
        }
        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach2.java`](./Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach2.java)

```java
import java.util.*;

public class Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach2 {

    public boolean canBeEqual(int[] target, int[] arr) {
        // Dictionary to maintain frequency count for arr
        Map<Integer, Integer> arrFreq = new HashMap<>();
        for (int num : arr) {
            arrFreq.put(num, arrFreq.getOrDefault(num, 0) + 1);
        }

        // Dictionary to maintain frequency count for target
        Map<Integer, Integer> targetFreq = new HashMap<>();
        for (int num : target) {
            targetFreq.put(num, targetFreq.getOrDefault(num, 0) + 1);
        }

        // Number of distinct elements of the 2 arrays are not equal
        if (arrFreq.keySet().size() != targetFreq.keySet().size()) {
            return false;
        }

        for (int num : arrFreq.keySet()) {
            // Frequency for num differs
            if (targetFreq.getOrDefault(num, 0) != arrFreq.get(num)) {
                return false;
            }
        }

        return true;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach3.java`](./Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach3.java)

```java
import java.util.*;

public class Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach3 {

    public boolean canBeEqual(int[] target, int[] arr) {
        // Frequency count for arr
        Map<Integer, Integer> arrFreq = new HashMap<>();
        for (int num : arr) {
            arrFreq.put(num, arrFreq.getOrDefault(num, 0) + 1);
        }

        for (int num : target) {
            // If num does not appear in target, then arrays are not equal
            if (!arrFreq.containsKey(num)) return false;

            // Decrement the frequency count for num and
            // remove key if the count goes to 0
            arrFreq.put(num, arrFreq.get(num) - 1);
            if (arrFreq.get(num) == 0) {
                arrFreq.remove(num);
            }
        }
        return arrFreq.size() == 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1460_make_two_arrays_equal_by_reversing_subarrays/java/Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach1Test.java)
- [`Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1460_make_two_arrays_equal_by_reversing_subarrays/java/Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach2Test.java)
- [`Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1460_make_two_arrays_equal_by_reversing_subarrays/java/Solution1460_MakeTwoArraysEqualByReversingSubarrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
