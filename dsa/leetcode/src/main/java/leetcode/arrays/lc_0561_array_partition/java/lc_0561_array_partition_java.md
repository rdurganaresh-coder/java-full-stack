<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #561 — Array Partition

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting, Counting Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#561** | 🟢 Easy | Array, Greedy, Sorting, Counting Sort | [`Solution0561_ArrayPartition.java`](./Solution0561_ArrayPartition.java) | [Open Problem](https://leetcode.com/problems/array-partition/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` of `2n` integers, group these integers into `n` pairs `(a_1, b_1), (a_2, b_2), ..., (a_n, b_n)` such that the sum of `min(a_i, b_i)` for all `i` is **maximized**. Return _the maximized sum_.

**Example 1:**
    
    
    **Input:** nums = [1,4,3,2]
    **Output:** 4
    **Explanation:** All possible pairings (ignoring the ordering of elements) are:
    1. (1, 4), (2, 3) -> min(1, 4) + min(2, 3) = 1 + 2 = 3
    2. (1, 3), (2, 4) -> min(1, 3) + min(2, 4) = 1 + 2 = 3
    3. (1, 2), (3, 4) -> min(1, 2) + min(3, 4) = 1 + 3 = 4
    So the maximum possible sum is 4.

**Example 2:**
    
    
    **Input:** nums = [6,2,6,5,1,2]
    **Output:** 9
    **Explanation:** The optimal pairing is (2, 1), (2, 5), (6, 6). min(2, 1) + min(2, 5) + min(6, 6) = 1 + 2 + 6 = 9.
    

**Constraints:**

  * `1 <= n <= 10^4`
  * `nums.length == 2 * n`
  * `-10^4 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: ☕ Java & Kotlin Solution | Well explained logic 🎓 — [`Solution0561_ArrayPartition.java`](./Solution0561_ArrayPartition.java)

#### 📝 Explanation

**Special thanks**

Special thanks to geo1923 (https://leetcode.com/geo1923/) for his/her kind help with improving space complexity from O(n) to O(1). I really appreciate it.

**Intuition**

If you pay attention to the hints you can notice that in the sorted array we do not need to find minimum for two numbers when we iterate over the array with +2 step.

This happens because the first one is already the minimum value which we are looking for.

Let's see this example: [1,4,3,2] -> [1,2,3,4] -> [1,2] and [3,4]. The minimum values of these pairs are 1 and 3. We will use this idea in our approach.

**Approach**

1. Let's sort our array.
2. Initialize a variable for result counting.
3. Loop over initial array (nums) with +2 step and increment the variable. As was mentioned earlier, we do not need to find minimum because our i is already a minimum (we take the left value in each pair [i, i + 1].
4. Return the result.

**Complexity**

- Time complexity: $$O(n\text{ }log \text{ } n)$$ (due to sorting)

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/array-partition/solutions/3215534/)_

```java
import java.util.*;

public class Solution0561_ArrayPartition {
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int result = 0;
        for (int i = 0; i < nums.length; i+=2) {
            result += nums[i];
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0561_ArrayPartitionTest.java`](../../../../../../test/java/leetcode/arrays/lc_0561_array_partition/java/Solution0561_ArrayPartitionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
