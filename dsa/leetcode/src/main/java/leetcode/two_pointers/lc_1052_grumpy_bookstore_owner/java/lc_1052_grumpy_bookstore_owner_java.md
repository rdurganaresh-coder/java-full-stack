<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1052 — Grumpy Bookstore Owner

### *Sliding Window & Two Pointers · Array, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1052** | 🟡 Medium | Array, Sliding Window | [`Solution1052_GrumpyBookstoreOwner.java`](./Solution1052_GrumpyBookstoreOwner.java) | [Open Problem](https://leetcode.com/problems/grumpy-bookstore-owner/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a bookstore owner that has a store open for `n` minutes. You are given an integer array `customers` of length `n` where `customers[i]` is the number of the customers that enter the store at the start of the `i^th` minute and all those customers leave after the end of that minute.

During certain minutes, the bookstore owner is grumpy. You are given a binary array grumpy where `grumpy[i]` is `1` if the bookstore owner is grumpy during the `i^th` minute, and is `0` otherwise.

When the bookstore owner is grumpy, the customers entering during that minute are not **satisfied**. Otherwise, they are satisfied.

The bookstore owner knows a secret technique to remain **not grumpy** for `minutes` consecutive minutes, but this technique can only be used **once**.

Return the **maximum** number of customers that can be _satisfied_ throughout the day.

**Example 1:**

**Input:** customers = [1,0,1,2,1,1,7,5], grumpy = [0,1,0,1,0,1,0,1], minutes = 3

**Output:** 16

**Explanation:**

The bookstore owner keeps themselves not grumpy for the last 3 minutes.

The maximum number of customers that can be satisfied = 1 + 1 + 1 + 1 + 7 + 5 = 16.

**Example 2:**

**Input:** customers = [1], grumpy = [0], minutes = 1

**Output:** 1

**Constraints:**

  * `n == customers.length == grumpy.length`
  * `1 <= minutes <= n <= 2 * 10^4`
  * `0 <= customers[i] <= 1000`
  * `grumpy[i]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1052_GrumpyBookstoreOwner.java`](./Solution1052_GrumpyBookstoreOwner.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Q & A:**
Q1: Struggling to understand `winOfMakeSatisfied -= grumpy[i - X] * customers[i - X];`. How does it work in the array to delete?
A1:
1. For any consecutive `X` minutes and any integer i (>= X), there are:
grumpy[i - X] * cumtomers[i - X] unsatisfied customers at (i - X)th minutes;
grumpy[i - X + 1] * cumtomers[i - X + 1] unsatisfied customers at (i - X + 1)th minutes;
...
grumpy[i - 1] * cumtomers[i - 1] unsatisfied customers at (i - 1)th minutes;
We use a window of width `X` to record the number of unsatisfied customers for the above `X` minutes:
`grumpy[i - X] * cumtomers[i - X] + grumpy[i - X + 1] * cumtomers[i - X + 1] + ... + grumpy[i - 1] * cumtomers[i - 1]` ... (a)

2. In order to find maximum unsatisfied customers in any consecutive `X` minutes, we slide the window of width `X` from left to right, one minute one iteration:
`grumpy[i - X + 1] * cumtomers[i - X + 1] + grumpy[i - X + 2] * cumtomers[i - X + 2] + ... + grumpy[i - 1] * cumtomers[i - 1] + grumpy[i] * cumtomers[i]`  ................................. (b)
`grumpy[i - X + 2] * cumtomers[i - X + 2] + grumpy[i - X + 3] * cumtomers[i - X + 3] + ... + grumpy[i] * cumtomers[i] + grumpy[i + 1] * cumtomers[i + 1]`
`grumpy[i - X + 3] * cumtomers[i - X + 3] + grumpy[i - X + 4] * cumtomers[i - X + 4] + ... + grumpy[i + 1] * cumtomers[i + 1] + grumpy[i + 2] * cumtomers[i + 2]`
...
(a) and (b) are `winOfMakeSatisfied` at `(i - 1)th` and `ith` minute, respectively; If you compare (a) and (b), you will find that (b) is short of a term `grumpy[i - X] * cumtomers[i - X]` but has a new term `grumpy[i] * cumtomers[i]`. That is why

after

we have

**End of Q & A**

----

1. Use a sliding window `winOfMakeSatisfied` to record the number of unsatisfied customers for `X` minutes. Deduct the unsatisfied customers from left end of the sliding window when it is wider than `X`:
 `winOfMakeSatisfied -= grumpy[i - X] * customers[i - X];`.
2. Use `satisfied` to record the number of satistified customers without grumpy technique.
3. by the end of iterations, `satisfied` + `max(winOfMakeSatisfied)` is the answer.

**Analysis:**

Time: O(n), space: O(1), where n = grumpy.length;

_Explanation source: [original post](https://leetcode.com/problems/grumpy-bookstore-owner/solutions/299230/)_

```java
import java.util.*;

public class Solution1052_GrumpyBookstoreOwner {

    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int n = customers.length;
        int unrealizedCustomers = 0;

        // Calculate initial number of unrealized customers in first 'minutes' window
        for (int i = 0; i < minutes; i++) {
            unrealizedCustomers += customers[i] * grumpy[i];
        }

        int maxUnrealizedCustomers = unrealizedCustomers;

        // Slide the 'minutes' window across the rest of the customers array
        for (int i = minutes; i < n; i++) {
            // Add the current minute's unsatisfied customers if the owner is grumpy
            // and remove the customers that are out of the current window
            unrealizedCustomers += customers[i] * grumpy[i];
            unrealizedCustomers -= customers[i - minutes] * grumpy[i - minutes];

            // Update the maximum unrealized customers
            maxUnrealizedCustomers = Math.max(
                maxUnrealizedCustomers,
                unrealizedCustomers
            );
        }

        // Start with maximum possible satisfied customers due to secret technique
        int totalCustomers = maxUnrealizedCustomers;

        // Add the satisfied customers during non-grumpy minutes
        for (int i = 0; i < customers.length; i++) {
            totalCustomers += customers[i] * (1 - grumpy[i]);
        }

        // Return the maximum number of satisfied customers
        return totalCustomers;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1052_GrumpyBookstoreOwnerTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1052_grumpy_bookstore_owner/java/Solution1052_GrumpyBookstoreOwnerTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
