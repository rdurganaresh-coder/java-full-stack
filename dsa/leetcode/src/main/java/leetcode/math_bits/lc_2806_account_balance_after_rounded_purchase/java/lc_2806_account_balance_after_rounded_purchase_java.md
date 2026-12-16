<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2806 — Account Balance After Rounded Purchase

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2806** | 🟢 Easy | Math | [`Solution2806_AccountBalanceAfterRoundedPurchase.java`](./Solution2806_AccountBalanceAfterRoundedPurchase.java) | [Open Problem](https://leetcode.com/problems/account-balance-after-rounded-purchase/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Initially, you have a bank account balance of **100** dollars.

You are given an integer `purchaseAmount` representing the amount you will spend on a purchase in dollars, in other words, its price.

When making the purchase, first the `purchaseAmount` **is rounded to the nearest multiple of 10**. Let us call this value `roundedAmount`. Then, `roundedAmount` dollars are removed from your bank account.

Return an integer denoting your final bank account balance after this purchase.

**Notes:**

  * 0 is considered to be a multiple of 10 in this problem.
  * When rounding, 5 is rounded upward (5 is rounded to 10, 15 is rounded to 20, 25 to 30, and so on).



**Example 1:**

**Input:** purchaseAmount = 9

**Output:** 90

**Explanation:**

The nearest multiple of 10 to 9 is 10. So your account balance becomes 100 - 10 = 90.

**Example 2:**

**Input:** purchaseAmount = 15

**Output:** 80

**Explanation:**

The nearest multiple of 10 to 15 is 20. So your account balance becomes 100 - 20 = 80.

**Example 3:**

**Input:** purchaseAmount = 10

**Output:** 90

**Explanation:**

10 is a multiple of 10 itself. So your account balance becomes 100 - 10 = 90.

**Constraints:**

  * `0 <= purchaseAmount <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: TRY THIS  - SIMPLE ONE LINE - JAVA — [`Solution2806_AccountBalanceAfterRoundedPurchase.java`](./Solution2806_AccountBalanceAfterRoundedPurchase.java)

#### 📝 Explanation

**Intuition**

We start with a fixed balance of 100. The task is to subtract the purchase amount, but rounded to the nearest multiple of 10. Since rounding is required, we can use the built-in `Math.round` to simplify the process.

---

**Approach**

1. Divide the purchase amount by 10.0 (float) so we can round to the nearest integer.
2. Use `Math.round` to round this value.
3. Multiply the result back by 10 to get the nearest multiple of 10 (`cut`).
4. Subtract this `cut` value from 100 to get the final balance.
5. Return the result.

---

**Complexity**

- Time complexity: **O(1)**, since the calculation is just a few arithmetic operations.
- Space complexity: **O(1)**, since no extra data structures are used.

---

_Explanation source: [original post](https://leetcode.com/problems/account-balance-after-rounded-purchase/solutions/7153948/)_

```java
import java.util.*;

public class Solution2806_AccountBalanceAfterRoundedPurchase {
    public static int accountBalanceAfterPurchase(int purchaseAmount) {
        int cut = Math.round(purchaseAmount / 10.0f) * 10; // round to nearest multiple of 10
        return 100 - cut; // subtract from initial balance
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2806_AccountBalanceAfterRoundedPurchaseTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2806_account_balance_after_rounded_purchase/java/Solution2806_AccountBalanceAfterRoundedPurchaseTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
