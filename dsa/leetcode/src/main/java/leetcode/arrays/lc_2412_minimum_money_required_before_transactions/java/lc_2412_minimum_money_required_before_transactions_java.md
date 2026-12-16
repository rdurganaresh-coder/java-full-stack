<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2412 — Minimum Money Required Before Transactions

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2412** | 🔴 Hard | Array, Greedy, Sorting | [`Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1.java`](./Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1.java) · [`Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2.java`](./Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-money-required-before-transactions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `transactions`, where `transactions[i] = [cost_i, cashback_i]`.

The array describes transactions, where each transaction must be completed exactly once in **some order**. At any given moment, you have a certain amount of `money`. In order to complete transaction `i`, `money >= cost_i` must hold true. After performing a transaction, `money` becomes `money - cost_i + cashback_i`.

Return _the minimum amount of_`money` _required before any transaction so that all of the transactions can be completed**regardless of the order** of the transactions._

**Example 1:**
    
    
    **Input:** transactions = [[2,1],[5,0],[4,2]]
    **Output:** 10
    **Explanation:** Starting with money = 10, the transactions can be performed in any order.
    It can be shown that starting with money < 10 will fail to complete all transactions in some order.
    

**Example 2:**
    
    
    **Input:** transactions = [[3,0],[0,3]]
    **Output:** 3
    **Explanation:**
    - If transactions are in the order [[3,0],[0,3]], the minimum money required to complete the transactions is 3.
    - If transactions are in the order [[0,3],[3,0]], the minimum money required to complete the transactions is 0.
    Thus, starting with money = 3, the transactions can be performed in any order.
    

**Constraints:**

  * `1 <= transactions.length <= 10^5`
  * `transactions[i].length == 2`
  * `0 <= cost_i, cashback_i <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 6ms || optimal solution — [`Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1.java`](./Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-money-required-before-transactions/solutions/7320855/)_

```java
import java.util.*;

public class Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1 {
     public long minimumMoney(int[][] A) {
        long res = 0; int v = 0;
        for (int[] a : A) {
            v = Math.max(v, Math.min(a[0], a[1]));
            res += Math.max(a[0] - a[1], 0);
        }
        return res + v;
    }
}
```

### 💡 Approach 2: Easiest Way to Solve!!!!!! — [`Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2.java`](./Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-money-required-before-transactions/solutions/6656871/)_

```java
import java.util.*;

public class Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2 {
    public long minimumMoney(int[][] transactions) { 
        int n=transactions.length; 
        long l = 0, max = 0;
        for (int i = 0; i < n; i++) { 
            if (transactions[i][0] > transactions[i][1]) {
                l += (transactions[i][0] - transactions[i][1]);
            }
        }

        for (int i = 0; i < n; i++) { 
            int cost = transactions[i][0]; 
            int cashback = transactions[i][1]; 

            if (cost > cashback) {
                max = Math.max(max, l - (cost - cashback) + cost);
            } else {
                max = Math.max(max, l + cost);
            }
        }
           return max;
        }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2412_minimum_money_required_before_transactions/java/Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1Test.java)
- [`Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2412_minimum_money_required_before_transactions/java/Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
