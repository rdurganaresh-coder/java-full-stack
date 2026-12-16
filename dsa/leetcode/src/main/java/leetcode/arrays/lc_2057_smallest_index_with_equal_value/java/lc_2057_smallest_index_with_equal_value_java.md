<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2057 — Smallest Index With Equal Value

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2057** | 🟢 Easy | Array | [`Solution2057_SmallestIndexWithEqualValue.java`](./Solution2057_SmallestIndexWithEqualValue.java) | [Open Problem](https://leetcode.com/problems/smallest-index-with-equal-value/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** integer array `nums`, return _the**smallest** index _`i` _of_`nums` _such that_`i mod 10 == nums[i]`_, or_`-1` _if such index does not exist_.

`x mod y` denotes the **remainder** when `x` is divided by `y`.

**Example 1:**
    
    
    **Input:** nums = [0,1,2]
    **Output:** 0
    **Explanation:** 
    i=0: 0 mod 10 = 0 == nums[0].
    i=1: 1 mod 10 = 1 == nums[1].
    i=2: 2 mod 10 = 2 == nums[2].
    All indices have i mod 10 == nums[i], so we return the smallest index 0.
    

**Example 2:**
    
    
    **Input:** nums = [4,3,2,1]
    **Output:** 2
    **Explanation:** 
    i=0: 0 mod 10 = 0 != nums[0].
    i=1: 1 mod 10 = 1 != nums[1].
    i=2: 2 mod 10 = 2 == nums[2].
    i=3: 3 mod 10 = 3 != nums[3].
    2 is the only index which has i mod 10 == nums[i].
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4,5,6,7,8,9,0]
    **Output:** -1
    **Explanation:** No index satisfies i mod 10 == nums[i].
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple and Better UnderStanding — [`Solution2057_SmallestIndexWithEqualValue.java`](./Solution2057_SmallestIndexWithEqualValue.java)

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

_Explanation source: [original post](https://leetcode.com/problems/smallest-index-with-equal-value/solutions/7343840/)_

```java
import java.util.*;

public class Solution2057_SmallestIndexWithEqualValue {
    public int smallestEqual(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (i % 10 == nums[i]) {
                return i;
            }
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2057_SmallestIndexWithEqualValueTest.java`](../../../../../../test/java/leetcode/arrays/lc_2057_smallest_index_with_equal_value/java/Solution2057_SmallestIndexWithEqualValueTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
