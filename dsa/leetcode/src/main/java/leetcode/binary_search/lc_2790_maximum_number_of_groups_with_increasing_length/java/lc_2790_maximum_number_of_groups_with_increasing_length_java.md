<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2790 — Maximum Number of Groups With Increasing Length

### *Binary Search · Array, Math, Binary Search, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2790** | 🔴 Hard | Array, Math, Binary Search, Greedy, Sorting | [`Solution2790_MaximumNumberOfGroupsWithIncreasingLength.java`](./Solution2790_MaximumNumberOfGroupsWithIncreasingLength.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-groups-with-increasing-length/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `usageLimits` of length `n`.

Your task is to create **groups** using numbers from `0` to `n - 1`, ensuring that each number, `i`, is used no more than `usageLimits[i]` times in total **across all groups**. You must also satisfy the following conditions:

  * Each group must consist of **distinct** numbers, meaning that no duplicate numbers are allowed within a single group.
  * Each group (except the first one) must have a length **strictly greater** than the previous group.



Return _an integer denoting the**maximum** number of groups you can create while satisfying these conditions._

**Example 1:**
    
    
    **Input:** usageLimits = [1,2,5]
    **Output:** 3
    **Explanation:** In this example, we can use 0 at most once, 1 at most twice, and 2 at most five times.
    One way of creating the maximum number of groups while satisfying the conditions is: 
    Group 1 contains the number [2].
    Group 2 contains the numbers [1,2].
    Group 3 contains the numbers [0,1,2]. 
    It can be shown that the maximum number of groups is 3. 
    So, the output is 3. 

**Example 2:**
    
    
    **Input:** usageLimits = [2,1,2]
    **Output:** 2
    **Explanation:** In this example, we can use 0 at most twice, 1 at most once, and 2 at most twice.
    One way of creating the maximum number of groups while satisfying the conditions is:
    Group 1 contains the number [0].
    Group 2 contains the numbers [1,2].
    It can be shown that the maximum number of groups is 2.
    So, the output is 2. 
    

**Example 3:**
    
    
    **Input:** usageLimits = [1,1]
    **Output:** 1
    **Explanation:** In this example, we can use both 0 and 1 at most once.
    One way of creating the maximum number of groups while satisfying the conditions is:
    Group 1 contains the number [0].
    It can be shown that the maximum number of groups is 1.
    So, the output is 1. 
    

**Constraints:**

  * `1 <= usageLimits.length <= 10^5`
  * `1 <= usageLimits[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 [Java/C++/Python] Clean O(N log N) Greedy Staircase Invariant | 10-Line Solution 📈 — [`Solution2790_MaximumNumberOfGroupsWithIncreasingLength.java`](./Solution2790_MaximumNumberOfGroupsWithIncreasingLength.java)

#### 📝 Explanation

**💡 Intuition**

To form $k$ groups of sizes $1, 2, \dots, k$, we need a total of $1 + 2 + \dots + k = \frac{k(k + 1)}{2}$ items such that no item appears twice in the same group.
By sorting `usageLimits` in **ascending order** and introducing one new distinct element at a time:
- `groups` can increase by at most $1$ per step, guaranteeing we always have enough distinct elements to fill a group of size `groups + 1`.
- Whenever our accumulated `available` supply is $\ge \text{groups} + 1$, we greedily fund the next group of size `groups + 1` and subtract its cost from `available`!

**🛠️ Approach**

1. Copy `usageLimits` to a primitive `int[]` and sort in ascending order.
2. Maintain `available = 0` and `groups = 0`.
3. For each `limit`, add it to `available`. If `available >= groups + 1`, increment `groups` and subtract `groups` from `available`.
4. Return `groups`.

**📊 Complexity Analysis**

- ⏱️ **Time Complexity**: $\mathcal{O}(N \log N)$ — Sorting plus a single linear scan ($\approx 16\text{ms}$ in Java, 100%).
- 💾 **Space Complexity**: $\mathcal{O}(N)$ for primitive array sorting.

**💻 Code (Java)**

**🌟 Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-groups-with-increasing-length/solutions/8541654/)_

```java
import java.util.*;

public class Solution2790_MaximumNumberOfGroupsWithIncreasingLength {
    public int maxIncreasingGroups(List<Integer> usageLimits) {
        int n = usageLimits.size();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = usageLimits.get(i);
        Arrays.sort(arr);

        long available = 0;
        int groups = 0;
        for (int limit : arr) {
            available += limit;
            if (available >= groups + 1) {
                groups++;
                available -= groups;
            }
        }
        return groups;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2790_MaximumNumberOfGroupsWithIncreasingLengthTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2790_maximum_number_of_groups_with_increasing_length/java/Solution2790_MaximumNumberOfGroupsWithIncreasingLengthTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
