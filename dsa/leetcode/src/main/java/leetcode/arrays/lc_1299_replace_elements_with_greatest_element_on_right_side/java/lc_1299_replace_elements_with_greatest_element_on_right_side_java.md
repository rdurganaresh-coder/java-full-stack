<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1299 — Replace Elements with Greatest Element on Right Side

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1299** | 🟢 Easy | Array | [`Solution1299_ReplaceElementsWithGreatestElementOnRightSide.java`](./Solution1299_ReplaceElementsWithGreatestElementOnRightSide.java) | [Open Problem](https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `arr`, replace every element in that array with the greatest element among the elements to its right, and replace the last element with `-1`.

After doing so, return the array.

**Example 1:**
    
    
    **Input:** arr = [17,18,5,4,6,1]
    **Output:** [18,6,6,6,1,-1]
    **Explanation:** 
    - index 0 --> the greatest element to the right of index 0 is index 1 (18).
    - index 1 --> the greatest element to the right of index 1 is index 4 (6).
    - index 2 --> the greatest element to the right of index 2 is index 4 (6).
    - index 3 --> the greatest element to the right of index 3 is index 4 (6).
    - index 4 --> the greatest element to the right of index 4 is index 5 (1).
    - index 5 --> there are no elements to the right of index 5, so we put -1.
    

**Example 2:**
    
    
    **Input:** arr = [400]
    **Output:** [-1]
    **Explanation:** There are no elements to the right of index 0.
    

**Constraints:**

  * `1 <= arr.length <= 10^4`
  * `1 <= arr[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1299_ReplaceElementsWithGreatestElementOnRightSide.java`](./Solution1299_ReplaceElementsWithGreatestElementOnRightSide.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

This is the straightforward and simple Java solution to this question

_Explanation source: [original post](https://leetcode.com/problems/replace-elements-with-greatest-element-on-right-side/solutions/482693/)_

```java
import java.util.*;

public class Solution1299_ReplaceElementsWithGreatestElementOnRightSide {
    public int[] replaceElements(int[] arr) {
        int rightMax = -1;
        for (int i = arr.length - 1; i >= 0; i--) {
            int newMax = Math.max(rightMax, arr[i]);
            arr[i] = rightMax;
            rightMax = newMax;
        }
        return arr;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1299_ReplaceElementsWithGreatestElementOnRightSideTest.java`](../../../../../../test/java/leetcode/arrays/lc_1299_replace_elements_with_greatest_element_on_right_side/java/Solution1299_ReplaceElementsWithGreatestElementOnRightSideTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
