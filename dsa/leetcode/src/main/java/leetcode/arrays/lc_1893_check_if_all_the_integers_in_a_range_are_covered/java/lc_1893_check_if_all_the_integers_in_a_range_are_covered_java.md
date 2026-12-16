<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1893 — Check if All the Integers in a Range Are Covered

### *Arrays, Hashing & Greedy · Array, Hash Table, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1893** | 🟢 Easy | Array, Hash Table, Prefix Sum | [`Solution1893_CheckIfAllTheIntegersInARangeAreCovered.java`](./Solution1893_CheckIfAllTheIntegersInARangeAreCovered.java) | [Open Problem](https://leetcode.com/problems/check-if-all-the-integers-in-a-range-are-covered/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `ranges` and two integers `left` and `right`. Each `ranges[i] = [start_i, end_i]` represents an **inclusive** interval between `start_i` and `end_i`.

Return `true` _if each integer in the inclusive range_ `[left, right]` _is covered by**at least one** interval in_ `ranges`. Return `false` _otherwise_.

An integer `x` is covered by an interval `ranges[i] = [start_i, end_i]` if `start_i <= x <= end_i`.

**Example 1:**
    
    
    **Input:** ranges = [[1,2],[3,4],[5,6]], left = 2, right = 5
    **Output:** true
    **Explanation:** Every integer between 2 and 5 is covered:
    - 2 is covered by the first range.
    - 3 and 4 are covered by the second range.
    - 5 is covered by the third range.
    

**Example 2:**
    
    
    **Input:** ranges = [[1,10],[10,20]], left = 21, right = 21
    **Output:** false
    **Explanation:** 21 is not covered by any range.
    

**Constraints:**

  * `1 <= ranges.length <= 50`
  * `1 <= start_i <= end_i <= 50`
  * `1 <= left <= right <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100% 🚀 | O(51) prefix‑sum sweep (diff array) — [`Solution1893_CheckIfAllTheIntegersInARangeAreCovered.java`](./Solution1893_CheckIfAllTheIntegersInARangeAreCovered.java)

#### 📝 Explanation

We have ranges `[l, r]` (inclusive) and a fixed universe `1..50`. A number `x` is covered if **at least one** range includes it. Instead of marking every `x` inside each range (which is nested work), we use a **difference array**:

* Create `diff[0..51]` (52 length).
  When a range starts at `l`, we do `diff[l] += 1`.
  When it ends at `r`, we do `diff[r+1] -= 1` to cancel coverage **after** `r`.
* A single left‑to‑right **prefix sum** `cover += diff[x]` tells how many active ranges cover `x` at that point.
  If `cover > 0`, `x` is covered; if `cover == 0`, `x` is not.
* While scanning, if any `x` in `[left, right]` has `cover == 0`, we can return `false`. If we finish checking `right`, return `true`.

**Why `r+1`?** Ranges are inclusive. We want coverage to stop immediately **after** `r`, so subtracting at `r+1` turns coverage off starting from that index.

**Why O(51)?** The domain size is fixed: we perform two updates per range and a single pass over `1..50`.

---

---

**Correctness sketch**

For each range `[l, r]`, we increment coverage starting at `l` and cancel it at `r+1`. The running sum `cover[x] = sum_{i<=x} diff[i]` equals the number of ranges with `l <= x <= r`. Thus `cover[x] > 0` iff `x` is covered. We check every `x` in `[left, right]` during the scan, so if none has `cover == 0`, all are covered.

**Complexity**

* **Time:** `O(#ranges + 50)` → effectively constant **O(51)** for the domain.
* **Space:** `O(52)` for the difference array.

_Explanation source: [original post](https://leetcode.com/problems/check-if-all-the-integers-in-a-range-are-covered/solutions/7109522/)_

```java
import java.util.*;

public class Solution1893_CheckIfAllTheIntegersInARangeAreCovered {
    public boolean isCovered(int[][] ranges, int left, int right) {
        int[] diff = new int[52];              // 1..50 plus r+1
        for (int[] seg : ranges) {
            diff[seg[0]]++;
            diff[seg[1] + 1]--;
        }
        int cover = 0;
        for (int x = 1; x <= 50; x++) {
            cover += diff[x];
            if (x >= left && x <= right && cover == 0) return false;
            if (x == right) return true;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1893_CheckIfAllTheIntegersInARangeAreCoveredTest.java`](../../../../../../test/java/leetcode/arrays/lc_1893_check_if_all_the_integers_in_a_range_are_covered/java/Solution1893_CheckIfAllTheIntegersInARangeAreCoveredTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
