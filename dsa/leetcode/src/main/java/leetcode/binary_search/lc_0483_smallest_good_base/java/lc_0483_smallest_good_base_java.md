<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #483 — Smallest Good Base

### *Binary Search · Math, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#483** | 🔴 Hard | Math, Binary Search | [`Solution0483_SmallestGoodBase.java`](./Solution0483_SmallestGoodBase.java) | [Open Problem](https://leetcode.com/problems/smallest-good-base/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n` represented as a string, return _the smallest**good base** of_ `n`.

We call `k >= 2` a **good base** of `n`, if all digits of `n` base `k` are `1`'s.

**Example 1:**
    
    
    **Input:** n = "13"
    **Output:** "3"
    **Explanation:** 13 base 3 is 111.
    

**Example 2:**
    
    
    **Input:** n = "4681"
    **Output:** "8"
    **Explanation:** 4681 base 8 is 11111.
    

**Example 3:**
    
    
    **Input:** n = "1000000000000000000"
    **Output:** "999999999999999999"
    **Explanation:** 1000000000000000000 base 999999999999999999 is 11.
    

**Constraints:**

  * `n` is an integer in the range `[3, 10^18]`.
  * `n` does not contain any leading zeros.

---

## ☕ Java Solutions

### 💡 Approach 1: Java [Searching - 7] - Interview Prep[Bootcamp] || Explained in Detail  — [`Solution0483_SmallestGoodBase.java`](./Solution0483_SmallestGoodBase.java)

#### 📝 Explanation

**Intuition**

A **good base** `k` is one in which the number `n` is represented using **only digit `1`**.

For example,

This means:

More generally, if the representation contains `m` digits (all `1`s), then

Our goal is to find the **smallest possible base**.

Notice an important observation:

- More digits (`111111...`) mean a **smaller base**.
- Fewer digits (`11`) mean a **larger base**.

Therefore, instead of searching for the base directly, we search for the **number of digits**.

For every possible number of digits, we use **Binary Search** to determine whether there exists a base `k` that satisfies the above geometric series.

The **first valid base** we find is guaranteed to be the smallest one.

---

**Approach**

**1. Data Structure Used**

No additional data structure is required.

Only a few variables are used to perform Binary Search and compute the geometric series.

---

**2. Determine the Maximum Possible Number of Digits**

The smallest possible base is `2`.

So the maximum number of digits occurs when the representation is

The maximum possible length is therefore

In Java, this is efficiently computed using

---

**3. Iterate Over Every Possible Length**

We iterate from

Why?

Because a larger number of digits always corresponds to a smaller base.

As soon as we find a valid base, we can immediately return it.

---

**4. Binary Search the Base**

For a fixed length `m`, we need to find a base `k` satisfying

The search space is

Since the geometric sum increases as the base increases, Binary Search works perfectly.

For every middle value:

- Compute the geometric sum.
- Compare it with `n`.
- Move left or right accordingly.

---

**5. Computing the Geometric Sum**

Instead of computing powers directly, we build them incrementally.

This avoids repeated exponentiation.

To prevent overflow, before multiplication and addition we check whether the next operation would exceed `n`.

If it would, we immediately return a value greater than `n`.

---

> **Note**
>
> We never compute `base^power` directly because it can overflow `long`.
> Instead, each power is built from the previous one while checking for overflow before every multiplication and addition.

---

**6. Edge Case**

If no base is found, the answer is always

because every number satisfies

which is simply

---

**Dry Run**

**Input**

---

**Initially**

---

**Iteration 1**

Current length

Binary Search Range

Only one base is possible.

Current base

Compute

Comparison

No valid base exists for length `4`.

---

**Iteration 2**

Current length

Binary Search Range

---

**Binary Search Step 1**

Current base

Compute

Comparison

Move right.

---

**Binary Search Step 2**

Current base

Compute

Comparison

Valid base found.

Return

---

**Final Output**

---

**Dry Run (Example 2) *(Just for my reference)**

The following illustration shows the complete step-by-step execution for **Example 2**.

<p align="center">

</p>

---

**Complexity**

**Time Complexity**

**O((log n)³)**

Explanation:

- There are at most **O(log n)** possible lengths.
- For each length, we perform **Binary Search**, which takes **O(log n)** iterations.
- During every Binary Search iteration, computing the geometric series takes **O(log n)** time.

Therefore,

Since `log₂(10¹⁸) ≈ 60`, this is extremely fast in practice.

---

**Space Complexity**

**Input Space + Output Space + Auxiliary Space**

**Input Space**

Only the given input string.

**Output Space**

Only the returned string.

**Auxiliary Space**

Only a few variables are used.

No recursion.

No extra arrays.

No additional data structures.

---

---

---

**Java Code**

---

**If you found this solution helpful...**

If this explanation was **clear, well-structured, and easy to follow**, please consider giving it a **Thumbs Up**. Your support motivates me to keep sharing detailed and beginner-friendly solutions with the community.

**Stay Connected**

<p align="center">

</p>

_Explanation source: [original post](https://leetcode.com/problems/smallest-good-base/solutions/8438175/)_

```java
import java.util.*;

public class Solution0483_SmallestGoodBase {

    public String smallestGoodBase(String n) {
        long num = Long.parseLong(n);

        int maxLen = 64 - Long.numberOfLeadingZeros(num);

        for (int m = maxLen; m >= 2; m--) {

            long left = 2;
            long right = (long) Math.pow(num, 1.0 / (m - 1));

            while (left <= right) {
                long mid = left + (right - left) / 2;

                long sum = geometricSum(mid, m, num);

                if (sum == num) {
                    return String.valueOf(mid);
                } else if (sum < num) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return String.valueOf(num - 1);
    }

    private long geometricSum(long base, int len, long limit) {
        long sum = 1;
        long curr = 1;

        for (int i = 1; i < len; i++) {

            if (curr > limit / base) {
                return limit + 1;
            }

            curr *= base;

            if (sum > limit - curr) {
                return limit + 1;
            }

            sum += curr;
        }

        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0483_SmallestGoodBaseTest.java`](../../../../../../test/java/leetcode/binary_search/lc_0483_smallest_good_base/java/Solution0483_SmallestGoodBaseTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
