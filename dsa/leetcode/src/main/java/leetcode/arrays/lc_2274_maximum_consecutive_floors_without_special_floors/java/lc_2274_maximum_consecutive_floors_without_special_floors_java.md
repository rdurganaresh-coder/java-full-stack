<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2274 — Maximum Consecutive Floors Without Special Floors

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2274** | 🟡 Medium | Array, Sorting | [`Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors.java`](./Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors.java) | [Open Problem](https://leetcode.com/problems/maximum-consecutive-floors-without-special-floors/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice manages a company and has rented some floors of a building as office space. Alice has decided some of these floors should be **special floors** , used for relaxation only.

You are given two integers `bottom` and `top`, which denote that Alice has rented all the floors from `bottom` to `top` (**inclusive**). You are also given the integer array `special`, where `special[i]` denotes a special floor that Alice has designated for relaxation.

Return _the**maximum** number of consecutive floors without a special floor_.

**Example 1:**
    
    
    **Input:** bottom = 2, top = 9, special = [4,6]
    **Output:** 3
    **Explanation:** The following are the ranges (inclusive) of consecutive floors without a special floor:
    - (2, 3) with a total amount of 2 floors.
    - (5, 5) with a total amount of 1 floor.
    - (7, 9) with a total amount of 3 floors.
    Therefore, we return the maximum number which is 3 floors.
    

**Example 2:**
    
    
    **Input:** bottom = 6, top = 8, special = [7,6,8]
    **Output:** 0
    **Explanation:** Every floor rented is a special floor, so we return 0.
    

**Constraints:**

  * `1 <= special.length <= 10^5`
  * `1 <= bottom <= special[i] <= top <= 10^9`
  * All the values of `special` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Maximum Consecutive Floors Without Special Floors | Runtime Beats 95.45% & Memory 98.18% — [`Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors.java`](./Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors.java)

#### 📝 Explanation

**Intuition**

We need the longest run of consecutive integers in the range `[bottom, top]` that contains no "special" numbers. Sorting `special` lets us measure gaps between consecutive special numbers — the largest gap (minus the special endpoints themselves) is the answer. We also need to check the gap before the first special and after the last special.

**Approach**

1. Sort `special` in ascending order.
2. If every number in `[bottom, top]` is special, return 0 (no room for consecutive non-special numbers).
3. If `special` is empty, the whole range is consecutive → return `top - bottom + 1`.
4. Initialize `maxf = Integer.MIN_VALUE`.
5. Iterate from `i = 1` to `special.length - 1`, computing the gap `special[i] - special[i-1] - 1` (excludes both special endpoints). Track the maximum.
6. Also check the prefix gap `special[0] - bottom` (from `bottom` up to, but not including, the first special).
7. And the suffix gap `top - special[special.length - 1]` (from just after the last special up to `top`).
8. Return `maxf`.

**Complexity**

- Time complexity: $$O(n \log n)$$ where n is the length of `special` — dominated by sorting. The single pass afterward is O(n).

- Space complexity: $$O(1)$$ extra (ignoring the O(log n) recursion stack used internally by `Arrays.sort` for primitives).

_Explanation source: [original post](https://leetcode.com/problems/maximum-consecutive-floors-without-special-floors/solutions/8574075/)_

```java
import java.util.*;

public class Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors {
    public int maxConsecutive(int bottom, int top, int[] special) {
        Arrays.sort(special);
        if(top - bottom + 1 == special.length) return 0;
        if(special.length == 0) return top - bottom + 1;

        int maxf = Integer.MIN_VALUE;

        for(int i=1; i<special.length; i++) {
            maxf = Math.max(maxf, special[i] - special[i-1] - 1);
        }

        maxf = Math.max(maxf, special[0] - bottom);
        maxf = Math.max(maxf, top - special[special.length - 1]);

        return maxf;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloorsTest.java`](../../../../../../test/java/leetcode/arrays/lc_2274_maximum_consecutive_floors_without_special_floors/java/Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloorsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
