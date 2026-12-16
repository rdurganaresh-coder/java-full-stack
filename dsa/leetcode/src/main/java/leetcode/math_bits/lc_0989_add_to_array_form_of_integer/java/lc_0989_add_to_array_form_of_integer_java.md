<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #989 — Add to Array-Form of Integer

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#989** | 🟢 Easy | Array, Math | [`Solution0989_AddToArrayFormOfInteger.java`](./Solution0989_AddToArrayFormOfInteger.java) | [Open Problem](https://leetcode.com/problems/add-to-array-form-of-integer/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **array-form** of an integer `num` is an array representing its digits in left to right order.

  * For example, for `num = 1321`, the array form is `[1,3,2,1]`.



Given `num`, the **array-form** of an integer, and an integer `k`, return _the**array-form** of the integer_ `num + k`.

**Example 1:**
    
    
    **Input:** num = [1,2,0,0], k = 34
    **Output:** [1,2,3,4]
    **Explanation:** 1200 + 34 = 1234
    

**Example 2:**
    
    
    **Input:** num = [2,7,4], k = 181
    **Output:** [4,5,5]
    **Explanation:** 274 + 181 = 455
    

**Example 3:**
    
    
    **Input:** num = [2,1,5], k = 806
    **Output:** [1,0,2,1]
    **Explanation:** 215 + 806 = 1021
    

**Constraints:**

  * `1 <= num.length <= 10^4`
  * `0 <= num[i] <= 9`
  * `num` does not contain any leading zeros except for the zero itself.
  * `1 <= k <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0989_AddToArrayFormOfInteger.java`](./Solution0989_AddToArrayFormOfInteger.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Consider\uD83D\uDC4D**

**Intuition**

We are taking `k` as carry.
We start from the last or lowest digit in array `num` add `k`.
Then **update** `k` and move untill the highest digit.
After traversing array if carry is  **>** `0` then we add it to begining of `num`.
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

    Example: `num` = [2,1,5], `k` = 806
    At index 2 num = [2, 1, 811]
    So, `k` = 81 and `num` = [2, 1, 1]

    At index 1 num = [2, 82, 1]
    So, `k` = 8 and `num` = [2, 2, 1]

    At index 0 num = [10, 2, 1]
    So, `k` = 1 and `num` = [0, 2, 1]

    Now `k` > 0
    So, we add at the beginning of num
    `num` = [1, 0, 2, 1]

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/add-to-array-form-of-integer/solutions/3187080/)_

```java
import java.util.*;

public class Solution0989_AddToArrayFormOfInteger {
    public List<Integer> addToArrayForm(int[] A, int K) {
        int N = A.length;
        int cur = K;
        List<Integer> ans = new ArrayList();

        int i = N;
        while (--i >= 0 || cur > 0) {
            if (i >= 0)
                cur += A[i];
            ans.add(cur % 10);
            cur /= 10;
        }

        Collections.reverse(ans);
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0989_AddToArrayFormOfIntegerTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0989_add_to_array_form_of_integer/java/Solution0989_AddToArrayFormOfIntegerTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
