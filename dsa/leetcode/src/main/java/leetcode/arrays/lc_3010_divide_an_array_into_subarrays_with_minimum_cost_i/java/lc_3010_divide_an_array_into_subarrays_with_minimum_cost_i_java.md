<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3010 — Divide an Array Into Subarrays With Minimum Cost I

### *Arrays, Hashing & Greedy · Array, Sorting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3010** | 🟢 Easy | Array, Sorting, Enumeration | [`Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1.java`](./Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1.java) · [`Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach2.java`](./Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach2.java) · [`Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3.java`](./Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3.java) | [Open Problem](https://leetcode.com/problems/divide-an-array-into-subarrays-with-minimum-cost-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums` of length `n`.

The **cost** of an array is the value of its **first** element. For example, the cost of `[1,2,3]` is `1` while the cost of `[3,4,1]` is `3`.

You need to divide `nums` into `3` **disjoint contiguous** subarrays.

Return _the**minimum** possible **sum** of the cost of these subarrays_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,12]
    **Output:** 6
    **Explanation:** The best possible way to form 3 subarrays is: [1], [2], and [3,12] at a total cost of 1 + 2 + 3 = 6.
    The other possible ways to form 3 subarrays are:
    - [1], [2,3], and [12] at a total cost of 1 + 2 + 12 = 15.
    - [1,2], [3], and [12] at a total cost of 1 + 3 + 12 = 16.
    

**Example 2:**
    
    
    **Input:** nums = [5,4,3]
    **Output:** 12
    **Explanation:** The best possible way to form 3 subarrays is: [5], [4], and [3] at a total cost of 5 + 4 + 3 = 12.
    It can be shown that 12 is the minimum cost achievable.
    

**Example 3:**
    
    
    **Input:** nums = [10,3,1,1]
    **Output:** 12
    **Explanation:** The best possible way to form 3 subarrays is: [10,3], [1], and [1] at a total cost of 10 + 1 + 1 = 12.
    It can be shown that 12 is the minimum cost achievable.
    

**Constraints:**

  * `3 <= n <= 50`
  * `1 <= nums[i] <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1.java`](./Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1.java)

```java
import java.util.*;

public class Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1 {

    public int minimumCost(int[] nums) {
        Arrays.sort(nums, 1, nums.length);
        return nums[0] + nums[1] + nums[2];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach2.java`](./Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach2.java)

```java
import java.util.*;

public class Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach2 {

    public int minimumCost(int[] nums) {
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];
            if (x < first) {
                second = first;
                first = x;
            } else if (x < second) {
                second = x;
            }
        }
        return nums[0] + first + second;
    }
}
```

### 💡 Approach 3: 🌟 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3.java`](./Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3.java)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. I always include `nums[0]` in the answer.
2. I look at the rest of the array from index `1` to `n-1`.
3. I find the **two smallest values** from that remaining part.
4. I add those two values with `nums[0]`.
5. That sum is my final answer.

No need for dynamic programming.
No need for complex logic.
Just simple thinking and sorting or scanning.

---

_Explanation source: [original post](https://leetcode.com/problems/divide-an-array-into-subarrays-with-minimum-cost-i/solutions/7540958/)_

```java
import java.util.*;

public class Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3 {
    public int minimumCost(int[] nums) {
        int first = nums[0];

        Arrays.sort(nums, 1, nums.length);

        return first + nums[1] + nums[2];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3010_divide_an_array_into_subarrays_with_minimum_cost_i/java/Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach1Test.java)
- [`Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3010_divide_an_array_into_subarrays_with_minimum_cost_i/java/Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach2Test.java)
- [`Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3010_divide_an_array_into_subarrays_with_minimum_cost_i/java/Solution3010_DivideAnArrayIntoSubarraysWithMinimumCostI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
