<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2239 — Find Closest Number to Zero

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2239** | 🟢 Easy | Array | [`Solution2239_FindClosestNumberToZero.java`](./Solution2239_FindClosestNumberToZero.java) | [Open Problem](https://leetcode.com/problems/find-closest-number-to-zero/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` of size `n`, return _the number with the value**closest** to _`0` _in_`nums`. If there are multiple answers, return _the number with the**largest** value_.

**Example 1:**
    
    
    **Input:** nums = [-4,-2,1,4,8]
    **Output:** 1
    **Explanation:**
    The distance from -4 to 0 is |-4| = 4.
    The distance from -2 to 0 is |-2| = 2.
    The distance from 1 to 0 is |1| = 1.
    The distance from 4 to 0 is |4| = 4.
    The distance from 8 to 0 is |8| = 8.
    Thus, the closest number to 0 in the array is 1.
    

**Example 2:**
    
    
    **Input:** nums = [2,-1,1]
    **Output:** 1
    **Explanation:** 1 and -1 are both the closest numbers to 0, so 1 being larger is returned.
    

**Constraints:**

  * `1 <= n <= 1000`
  * `-10^5 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100%✅| JAVA/C++/Python/JS | Optimized Approach🚀| O(n) Time & O(1) Space | — [`Solution2239_FindClosestNumberToZero.java`](./Solution2239_FindClosestNumberToZero.java)

#### 📝 Explanation

**🚀 Intuition**

To solve Find Closest Number to Zero, the key idea is to minimize the **distance of each number from zero**, which is simply its absolute value.

We need to find the number whose absolute value is smallest. If two numbers are equally close to zero, we choose the **positive number**.

---

**🛠️ Approach**

1. Initialize `closest` with the first element of the array.
2. Maintain `minDist` as the absolute value of `closest`.
3. Traverse the array:

   * Compute absolute value of current number.
   * If it has a smaller absolute value → update `closest`.
   * If equal absolute value → choose the larger number (positive one).
4. Return `closest`.

---

**⏱️ Complexity**

* **Time complexity:** ⏳ $$O(n)$$
  We scan the array once.

* **Space complexity:** 📦 $$O(1)$$
  Only a few variables are used, no extra space required.

_Explanation source: [original post](https://leetcode.com/problems/find-closest-number-to-zero/solutions/7928001/)_

```java
import java.util.*;

public class Solution2239_FindClosestNumberToZero {
    public int findClosestNumber(int[] nums) {
        int closest = nums[0];
        int minDist = Math.abs(nums[0]);

        for (int num : nums) {
            int abs = Math.abs(num);

            if (abs < minDist || (abs == minDist && num > closest)) {
                closest = num;
                minDist = abs;
            }
        }

        return closest;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2239_FindClosestNumberToZeroTest.java`](../../../../../../test/java/leetcode/arrays/lc_2239_find_closest_number_to_zero/java/Solution2239_FindClosestNumberToZeroTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
