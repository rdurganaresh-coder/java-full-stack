<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2303 — Calculate Amount Paid in Taxes

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2303** | 🟢 Easy | Array, Simulation | [`Solution2303_CalculateAmountPaidInTaxes.java`](./Solution2303_CalculateAmountPaidInTaxes.java) | [Open Problem](https://leetcode.com/problems/calculate-amount-paid-in-taxes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `brackets` where `brackets[i] = [upper_i, percent_i]` means that the `i^th` tax bracket has an upper bound of `upper_i` and is taxed at a rate of `percent_i`. The brackets are **sorted** by upper bound (i.e. `upper_i-1 < upper_i` for `0 < i < brackets.length`).

Tax is calculated as follows:

  * The first `upper_0` dollars earned are taxed at a rate of `percent_0`.
  * The next `upper_1 - upper_0` dollars earned are taxed at a rate of `percent_1`.
  * The next `upper_2 - upper_1` dollars earned are taxed at a rate of `percent_2`.
  * And so on.



You are given an integer `income` representing the amount of money you earned. Return _the amount of money that you have to pay in taxes._ Answers within `10^-5` of the actual answer will be accepted.

**Example 1:**
    
    
    **Input:** brackets = [[3,50],[7,10],[12,25]], income = 10
    **Output:** 2.65000
    **Explanation:**
    Based on your income, you have 3 dollars in the 1^st tax bracket, 4 dollars in the 2^nd tax bracket, and 3 dollars in the 3^rd tax bracket.
    The tax rate for the three tax brackets is 50%, 10%, and 25%, respectively.
    In total, you pay $3 * 50% + $4 * 10% + $3 * 25% = $2.65 in taxes.
    

**Example 2:**
    
    
    **Input:** brackets = [[1,0],[4,25],[5,50]], income = 2
    **Output:** 0.25000
    **Explanation:**
    Based on your income, you have 1 dollar in the 1^st tax bracket and 1 dollar in the 2^nd tax bracket.
    The tax rate for the two tax brackets is 0% and 25%, respectively.
    In total, you pay $1 * 0% + $1 * 25% = $0.25 in taxes.
    

**Example 3:**
    
    
    **Input:** brackets = [[2,50]], income = 0
    **Output:** 0.00000
    **Explanation:**
    You have no income to tax, so you have to pay a total of $0 in taxes.
    

**Constraints:**

  * `1 <= brackets.length <= 100`
  * `1 <= upper_i <= 1000`
  * `0 <= percent_i <= 100`
  * `0 <= income <= 1000`
  * `upper_i` is sorted in ascending order.
  * All the values of `upper_i` are **unique**.
  * The upper bound of the last tax bracket is greater than or equal to `income`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2303_CalculateAmountPaidInTaxes.java`](./Solution2303_CalculateAmountPaidInTaxes.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
Saving prevIncome.
If diff between the prevIncome and the current upper limit is greater than income then add the value to result which is multiple of income cause income is lesser make income zero cause we have no income left.

else do the same thing just add value with diff multiple update income by reducing diff
Now update prevIncome to new income of this index;
if(income is zero) return result;

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
            O(N)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
            O(1)

_Explanation source: [original post](https://leetcode.com/problems/calculate-amount-paid-in-taxes/solutions/2855909/)_

```java
import java.util.*;

public class Solution2303_CalculateAmountPaidInTaxes {
    public double calculateTax(int[][] brackets, int income) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2303_CalculateAmountPaidInTaxesTest.java`](../../../../../../test/java/leetcode/arrays/lc_2303_calculate_amount_paid_in_taxes/java/Solution2303_CalculateAmountPaidInTaxesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
