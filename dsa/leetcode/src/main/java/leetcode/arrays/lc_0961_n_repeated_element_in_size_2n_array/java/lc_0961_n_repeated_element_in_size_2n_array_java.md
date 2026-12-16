<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #961 — N-Repeated Element in Size 2N Array

### *Arrays, Hashing & Greedy · Array, Hash Table, Pigeonhole Principle*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#961** | 🟢 Easy | Array, Hash Table, Pigeonhole Principle | [`Solution0961_NRepeatedElementInSize2nArray_Approach1.java`](./Solution0961_NRepeatedElementInSize2nArray_Approach1.java) · [`Solution0961_NRepeatedElementInSize2nArray_Approach2.java`](./Solution0961_NRepeatedElementInSize2nArray_Approach2.java) · [`Solution0961_NRepeatedElementInSize2nArray_Approach3.java`](./Solution0961_NRepeatedElementInSize2nArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/n-repeated-element-in-size-2n-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` with the following properties:

  * `nums.length == 2 * n`.
  * `nums` contains `n + 1` **unique** values, `n` of which occur **exactly once** in the array.
  * Exactly one element of `nums` is repeated `n` times.



Return _the element that is repeated_`n` _times_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,3]
    **Output:** 3
    

**Example 2:**
    
    
    **Input:** nums = [2,1,2,5,3,2]
    **Output:** 2
    

**Example 3:**
    
    
    **Input:** nums = [5,1,5,2,5,3,5,4]
    **Output:** 5
    

**Constraints:**

  * `2 <= n <= 5000`
  * `nums.length == 2 * n`
  * `0 <= nums[i] <= 10^4`
  * `nums` contains `n + 1` **unique** elements and one of them is repeated exactly `n` times.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0961_NRepeatedElementInSize2nArray_Approach1.java`](./Solution0961_NRepeatedElementInSize2nArray_Approach1.java)

```java
import java.util.*;

public class Solution0961_NRepeatedElementInSize2nArray_Approach1 {
    public int repeatedNTimes(int[] A) {
        Map<Integer, Integer> count = new HashMap();
        for (int x: A) {
            count.put(x, count.getOrDefault(x, 0) + 1);
        }

        for (int k: count.keySet())
            if (count.get(k) > 1)
                return k;

        throw null;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0961_NRepeatedElementInSize2nArray_Approach2.java`](./Solution0961_NRepeatedElementInSize2nArray_Approach2.java)

```java
import java.util.*;

public class Solution0961_NRepeatedElementInSize2nArray_Approach2 {
    public int repeatedNTimes(int[] A) {
        for (int k = 1; k <= 3; ++k)
            for (int i = 0; i < A.length - k; ++i)
                if (A[i] == A[i+k])
                    return A[i];

        throw null;
    }
}
```

### 💡 Approach 3: B K's Solution (100% Beats🚀|| 0ms💢|| Majority Wins🎯) — [`Solution0961_NRepeatedElementInSize2nArray_Approach3.java`](./Solution0961_NRepeatedElementInSize2nArray_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
**O(n)**

- Space complexity:
**O(1)**

**Edited Version**

_Explanation source: [original post](https://leetcode.com/problems/n-repeated-element-in-size-2n-array/solutions/7457356/)_

```java
import java.util.*;

public class Solution0961_NRepeatedElementInSize2nArray_Approach3 {
    public int repeatedNTimes(int[] nums) {
        int n = nums.length - 1;
        if(nums[0] == nums[n]) return nums[0];
        for(int i = 0; i < n; i++) {
            if(nums[i] == nums[i + 1] || nums[i] == nums[i + 2]) return nums[i];
        }
        return nums[0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0961_NRepeatedElementInSize2nArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0961_n_repeated_element_in_size_2n_array/java/Solution0961_NRepeatedElementInSize2nArray_Approach1Test.java)
- [`Solution0961_NRepeatedElementInSize2nArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0961_n_repeated_element_in_size_2n_array/java/Solution0961_NRepeatedElementInSize2nArray_Approach2Test.java)
- [`Solution0961_NRepeatedElementInSize2nArray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0961_n_repeated_element_in_size_2n_array/java/Solution0961_NRepeatedElementInSize2nArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
