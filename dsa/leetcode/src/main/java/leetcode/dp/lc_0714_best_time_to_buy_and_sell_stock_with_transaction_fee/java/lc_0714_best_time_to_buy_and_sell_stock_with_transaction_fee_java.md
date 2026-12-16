<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #714 — Best Time to Buy and Sell Stock with Transaction Fee

### *Dynamic Programming · Array, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#714** | 🟡 Medium | Array, Dynamic Programming, Greedy | [`Solution0714_BestTimeToBuyAndSellStockWithTransactionFee.java`](./Solution0714_BestTimeToBuyAndSellStockWithTransactionFee.java) | [Open Problem](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `prices` where `prices[i]` is the price of a given stock on the `i^th` day, and an integer `fee` representing a transaction fee.

Find the maximum profit you can achieve. You may complete as many transactions as you like, but you need to pay the transaction fee for each transaction.

**Note:**

  * You may not engage in multiple transactions simultaneously (i.e., you must sell the stock before you buy again).
  * The transaction fee is only charged once for each stock purchase and sale.



**Example 1:**
    
    
    **Input:** prices = [1,3,2,8,4,9], fee = 2
    **Output:** 8
    **Explanation:** The maximum profit can be achieved by:
    - Buying at prices[0] = 1
    - Selling at prices[3] = 8
    - Buying at prices[4] = 4
    - Selling at prices[5] = 9
    The total profit is ((8 - 1) - 2) + ((9 - 4) - 2) = 8.
    

**Example 2:**
    
    
    **Input:** prices = [1,3,7,5,10,3], fee = 3
    **Output:** 6
    

**Constraints:**

  * `1 <= prices.length <= 5 * 10^4`
  * `1 <= prices[i] < 5 * 10^4`
  * `0 <= fee < 5 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 💯BEATS 100%💯| beginner friendly | C++ | Python | Java🔥🔥 — [`Solution0714_BestTimeToBuyAndSellStockWithTransactionFee.java`](./Solution0714_BestTimeToBuyAndSellStockWithTransactionFee.java)

#### 📝 Explanation

**💡 Problem: Best Time to Buy and Sell Stock with Transaction Fee**

You are given an array `prices` where `prices[i]` is the price of a given stock on the `i`th day, and an integer `fee` representing a transaction fee.

Find the maximum profit you can achieve. You may complete as many transactions as you like, but you need to pay the transaction fee for each transaction.

**Note:**
- You may not engage in multiple transactions simultaneously (i.e., you must sell the stock before you buy again).
- The transaction fee is only charged once for each stock purchase and sale.

---

**🔍 Example 1**

**Explanation:**
- Buy at 1, sell at 8 → profit = 8 - 1 - 2 = 5
- Buy at 4, sell at 9 → profit = 9 - 4 - 2 = 3
- Total = 5 + 3 = 8

---
**⬆️ if you found this helpful, please UPVOTE!**

---

**✅ Solution Code (Optimized DP)**

**🧠 Explanation**

We use two variables:

- `hold`: the max profit **after buying or holding** the stock
- `cash`: the max profit **after selling or doing nothing**

**Transition**

- **Buy stock**: `hold = max(hold, cash - prices[i])`
- **Sell stock**: `cash = max(cash, hold + prices[i] - fee)`

We iterate through the prices, updating `hold` and `cash` to reflect the best decision at each step.

---

**⏱️ Complexity**

- **Time:** O(n) — one pass through the array
- **Space:** O(1) — only two variables used

_Explanation source: [original post](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/solutions/6641140/)_

```java
import java.util.*;

public class Solution0714_BestTimeToBuyAndSellStockWithTransactionFee {
    public int maxProfit(int[] prices, int fee) {
        int hold = -prices[0];
        int cash = 0;

        for (int i = 1; i < prices.length; i++) {
            hold = Math.max(hold, cash - prices[i]);
            cash = Math.max(cash, hold + prices[i] - fee);
        }

        return cash;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0714_BestTimeToBuyAndSellStockWithTransactionFeeTest.java`](../../../../../../test/java/leetcode/dp/lc_0714_best_time_to_buy_and_sell_stock_with_transaction_fee/java/Solution0714_BestTimeToBuyAndSellStockWithTransactionFeeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
