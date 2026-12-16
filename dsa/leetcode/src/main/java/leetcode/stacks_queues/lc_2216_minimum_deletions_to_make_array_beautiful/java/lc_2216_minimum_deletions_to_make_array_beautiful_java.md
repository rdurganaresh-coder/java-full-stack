<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2216 — Minimum Deletions to Make Array Beautiful

### *Stacks & Queues · Array, Stack, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2216** | 🟡 Medium | Array, Stack, Greedy | [`Solution2216_MinimumDeletionsToMakeArrayBeautiful.java`](./Solution2216_MinimumDeletionsToMakeArrayBeautiful.java) | [Open Problem](https://leetcode.com/problems/minimum-deletions-to-make-array-beautiful/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. The array `nums` is **beautiful** if:

  * `nums.length` is even.
  * `nums[i] != nums[i + 1]` for all `i % 2 == 0`.



Note that an empty array is considered beautiful.

You can delete any number of elements from `nums`. When you delete an element, all the elements to the right of the deleted element will be **shifted one unit to the left** to fill the gap created and all the elements to the left of the deleted element will remain **unchanged**.

Return _the**minimum** number of elements to delete from _`nums` _to make it_ _beautiful._

**Example 1:**
    
    
    **Input:** nums = [1,1,2,3,5]
    **Output:** 1
    **Explanation:** You can delete either nums[0] or nums[1] to make nums = [1,2,3,5] which is beautiful. It can be proven you need at least 1 deletion to make nums beautiful.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,2,2,3,3]
    **Output:** 2
    **Explanation:** You can delete nums[0] and nums[5] to make nums = [1,2,2,3] which is beautiful. It can be proven you need at least 2 deletions to make nums beautiful.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2216_MinimumDeletionsToMakeArrayBeautiful.java`](./Solution2216_MinimumDeletionsToMakeArrayBeautiful.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Solution 1**

Greedily add all element to a result array.

Anyway, greedy solution is not obvious to be right.
To handle every continuous elements pair, we actually only care if the number of deleted numbers is even or single.

We never need to delete a number when not necessary to optimize the deleting in future, because the benefit is at most 1.
It doesn\'t worth an early deletion.

Time `O(n)`
Space `O(n)`
<br>

**Python**

<br>

**Solution 2: Space O(1)**

Using a variable `pre` to record the last element with even index.

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimum-deletions-to-make-array-beautiful/solutions/1887031/)_

```java
import java.util.*;

public class Solution2216_MinimumDeletionsToMakeArrayBeautiful {
    public int minDeletion(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2216_MinimumDeletionsToMakeArrayBeautifulTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2216_minimum_deletions_to_make_array_beautiful/java/Solution2216_MinimumDeletionsToMakeArrayBeautifulTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
