<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3095 — Shortest Subarray With OR at Least K I

### *Sliding Window & Two Pointers · Array, Bit Manipulation, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3095** | 🟢 Easy | Array, Bit Manipulation, Sliding Window | [`Solution3095_ShortestSubarrayWithOrAtLeastKI.java`](./Solution3095_ShortestSubarrayWithOrAtLeastKI.java) | [Open Problem](https://leetcode.com/problems/shortest-subarray-with-or-at-least-k-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of **non-negative** integers and an integer `k`.

An array is called **special** if the bitwise `OR` of all of its elements is **at least** `k`.

Return _the length of the**shortest** **special** **non-empty** subarray of_ `nums`, _or return_ `-1` _if no special subarray exists_.

**Example 1:**

**Input:** nums = [1,2,3], k = 2

**Output:** 1

**Explanation:**

The subarray `[3]` has `OR` value of `3`. Hence, we return `1`.

Note that `[2]` is also a special subarray.

**Example 2:**

**Input:** nums = [2,1,8], k = 10

**Output:** 3

**Explanation:**

The subarray `[2,1,8]` has `OR` value of `11`. Hence, we return `3`.

**Example 3:**

**Input:** nums = [1,2], k = 0

**Output:** 1

**Explanation:**

The subarray `[1]` has `OR` value of `1`. Hence, we return `1`.

**Constraints:**

  * `1 <= nums.length <= 50`
  * `0 <= nums[i] <= 50`
  * `0 <= k < 64`

---

## ☕ Java Solutions

### 💡 Approach 1: optimal — [`Solution3095_ShortestSubarrayWithOrAtLeastKI.java`](./Solution3095_ShortestSubarrayWithOrAtLeastKI.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/shortest-subarray-with-or-at-least-k-i/solutions/7524640/)_

```java
import java.util.*;

public class Solution3095_ShortestSubarrayWithOrAtLeastKI {
    public int minimumSubarrayLength(int[] nums, int k) {
        int n = nums.length;
        int ans = Integer.MAX_VALUE;

        for(int i =0;i<n;i++){   
            int or = 0;
            for(int j =i;j<n;j++){
                    or = or | nums[j];
                if(or >= k){
                     ans = Math.min(ans,(j-i+1)); break;
                }
            }
        }

        return (ans == Integer.MAX_VALUE) ? -1 : ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3095_ShortestSubarrayWithOrAtLeastKITest.java`](../../../../../../test/java/leetcode/two_pointers/lc_3095_shortest_subarray_with_or_at_least_k_i/java/Solution3095_ShortestSubarrayWithOrAtLeastKITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
