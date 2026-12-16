<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #123 — Best Time to Buy and Sell Stock III

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#123** | 🔴 Hard | Array, Dynamic Programming | [`Solution0123_BestTimeToBuyAndSellStockIii_Approach1.java`](./Solution0123_BestTimeToBuyAndSellStockIii_Approach1.java) · [`Solution0123_BestTimeToBuyAndSellStockIii_Approach2.java`](./Solution0123_BestTimeToBuyAndSellStockIii_Approach2.java) | [Open Problem](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `prices` where `prices[i]` is the price of a given stock on the `i^th` day.

Find the maximum profit you can achieve. You may complete **at most two transactions**.

**Note:** You may not engage in multiple transactions simultaneously (i.e., you must sell the stock before you buy again).

**Example 1:**
    
    
    **Input:** prices = [3,3,5,0,0,3,1,4]
    **Output:** 6
    **Explanation:** Buy on day 4 (price = 0) and sell on day 6 (price = 3), profit = 3-0 = 3.
    Then buy on day 7 (price = 1) and sell on day 8 (price = 4), profit = 4-1 = 3.

**Example 2:**
    
    
    **Input:** prices = [1,2,3,4,5]
    **Output:** 4
    **Explanation:** Buy on day 1 (price = 1) and sell on day 5 (price = 5), profit = 5-1 = 4.
    Note that you cannot buy on day 1, buy on day 2 and sell them later, as you are engaging multiple transactions at the same time. You must sell before buying again.
    

**Example 3:**
    
    
    **Input:** prices = [7,6,4,3,1]
    **Output:** 0
    **Explanation:** In this case, no transaction is done, i.e. max profit = 0.
    

**Constraints:**

  * `1 <= prices.length <= 10^5`
  * `0 <= prices[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Check 4 events in a single loop! — [`Solution0123_BestTimeToBuyAndSellStockIii_Approach1.java`](./Solution0123_BestTimeToBuyAndSellStockIii_Approach1.java)

#### 📝 Explanation

**Intuition**

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

**Understanding the Problem**

This problem asks for the **maximum profit from at most 2 transactions**. One transaction = one buy + one sell.

Let's say

**Why Use Four Variables: buy1, sell1, buy2, sell2?**

**Thought Process**

1. **Single transaction is simple**
   - Buy at minimum price, sell at maximum price
   - Need 2 variables: `min_price` and `max_profit`

2. **Two transactions become complex**
   - When to complete the first transaction?
   - When to start the second transaction?
   - These decisions must be made daily

3. **Think in terms of states**
   - Optimal decisions depend on current "state"
   - 4 states: "after 1st buy", "after 1st sell", "after 2nd buy", "after 2nd sell"

**Meaning of Four Variables**

| Variable | State | Meaning |
|----------|-------|---------|
| `buy1` | After 1st buy | Maximum profit while holding first stock |
| `sell1` | After 1st sell | Maximum profit after completing first transaction |
| `buy2` | After 2nd buy | Maximum profit while holding second stock |
| `sell2` | After 2nd sell | Maximum profit after completing both transactions |

**Key Point**: Each variable maintains the "maximum profit in that state"

**Why Check Daily?**

Every day, we have choices:
- **Do nothing**: Maintain current state
- **Take action**: Buy or sell

To find the optimal solution, we must decide daily whether to "act or not act."

**How it works**

**Initialization (day1: price = 1)**

We initialize 4 variables. buy actions will be initialized with price on day 1. But these are buy action, so we initialize `-price`.

We can't sell stocks on the first day, sell action will be initialized with 0.

We start iteration from day2(= index 1).

---

**Day2: price = 5**

**Consider choices for each state:**

1. **Update buy1**
buy1 is the first buy, so we comapre current buy1 with minus today's price. If today is day5, we compare

   - Already bought at price 1, no benefit buying at price 5

2. **Update sell1**
We use buy1 becuase buy1 is the maximum profit for buy action when we bought a stock between day1 and today. There is a possiblity that we will get maximum profit if we add today's price to buy1.

   - Selling stock bought at price 1 for price 5 gives profit 4!

3. **Update buy2**
buy2 will happen after sell1, so we use sell1 to get maximum profit when we do buy2, so buy2 is maximum profit after completing one buy-sell transaction + second buy action

   - Using first transaction profit (4) to buy at price 5 is worse than keeping -1

4. **Update sell2**
sell2 will happen after buy1 which means sell2 is the final maximum profit and return value. We add today's price to buy2.

   - Selling second stock also gives profit 4

**End of Day 1:**

---

I'll speed up.

**Day3: price = 2**

1. **Update buy1**

   - Still better to have bought at price 1

2. **Update sell1**

   - Better to keep previous profit of 4 than sell at price 2

3. **Update buy2**

   - **Critical insight!** Use first transaction profit (4) to buy at price 2, net profit = 2

4. **Update sell2**

   - Both strategies give same profit

**End of Day 2:**

We finally update buy2. That means we may start the second transaction!

---

**Day4: price = 4**

1. **Update buy1**

2. **Update sell1**

3. **Update buy2**

4. **Update sell2**

   - **Final answer!** Sell second stock (bought at effective price 2) at price 4 for total profit 6

**Final Result:**

**In the video above, I explain a lot of cases, so please check it out!**

---

⭐️ Related Videos

I have the same series of I and Ⅱ. Please check them out!

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/solutions/7035385/)_

```java
import java.util.*;

public class Solution0123_BestTimeToBuyAndSellStockIii_Approach1 {
    public int maxProfit(int[] prices) {
        int buy1 = -prices[0];
        int sell1 = 0;
        int buy2 = -prices[0];
        int sell2 = 0;

        for (int i = 1; i < prices.length; i++) {
            int price = prices[i];
            buy1 = Math.max(buy1, -price);
            sell1 = Math.max(sell1, buy1 + price);
            buy2 = Math.max(buy2, sell1 - price);
            sell2 = Math.max(sell2, buy2 + price);
        }

        return sell2;        
    }
}
```

### 💡 Approach 2: 🏆 100% Beat | Two O(n) Solutions: Prefix-Suffix & State Machine DP | O(1) Space — [`Solution0123_BestTimeToBuyAndSellStockIii_Approach2.java`](./Solution0123_BestTimeToBuyAndSellStockIii_Approach2.java)

#### 📝 Explanation

**Approach 1: Prefix + Suffix Profits**

**Intuition**

We can split the two transactions at every possible day.

For every index:

- Calculate the maximum profit obtainable **from that day to the end** (second transaction).
- Calculate the maximum profit obtainable **from the beginning to that day** (first transaction).

The answer is the maximum sum of these two profits.

---

**Approach**

**Step 1: Compute the best profit after each day**

Traverse from right to left.

Maintain:

- `maxPrice` → maximum stock price seen so far.

For every index,

This represents the maximum profit if the second transaction starts on or after day `i`.

---

**Step 2: Compute the best profit before each day**

Traverse from left to right.

Maintain:

- `minPrice` → minimum stock price seen so far.
- `prefixProfit` → best profit until the current day.

At every index,

This combines the best first transaction and the best second transaction.

---

**Why does this work?**

Every valid pair of transactions has a split point.

The first transaction finishes on or before that point, while the second starts on or after it.

By checking every split, we guarantee that the optimal combination is considered.

---

**Complexity**

- **Time complexity:** `O(n)`

- **Space complexity:** `O(n)`

---

**Approach 2: State Machine DP (Constant Space)**

**Intuition**

Instead of storing profits for every day, we can directly maintain the best possible state after each action.

There are only four states:

- `buy1` → Maximum balance after buying the first stock.
- `sell1` → Maximum profit after selling the first stock.
- `buy2` → Maximum balance after buying the second stock.
- `sell2` → Maximum profit after selling the second stock.

Each state is updated using the previous one.

---

**Approach**

For every stock price:

Finally,

contains the maximum profit after completing at most two transactions.

---

**Why does this work?**

Each variable represents the best possible outcome after performing a specific action.

Every day we either:

- keep the previous state, or
- perform the current transaction if it improves the profit.

Since every transition is considered exactly once, the final value of `sell2` is the optimal answer.

---

**Complexity**

- **Time complexity:** `O(n)`

- **Space complexity:** `O(1)`

---

_Explanation source: [original post](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/solutions/8398359/)_

```java
import java.util.*;

public class Solution0123_BestTimeToBuyAndSellStockIii_Approach2 {
    public int maxProfit(int[] prices) {
        int n = prices.length;

        int[] suffixProfit = new int[n];

        int maxPrice = prices[n - 1];

        for (int i = n - 1; i >= 0; i--) {
            maxPrice = Math.max(maxPrice, prices[i]);
            suffixProfit[i] = maxPrice - prices[i];
        }

        int minPrice = prices[0];
        int prefixProfit = 0;
        int answer = suffixProfit[0];

        for (int i = 1; i < n; i++) {
            prefixProfit = Math.max(prefixProfit, prices[i] - minPrice);
            minPrice = Math.min(minPrice, prices[i]);
            answer = Math.max(answer, prefixProfit + suffixProfit[i]);
        }

        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0123_BestTimeToBuyAndSellStockIii_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0123_best_time_to_buy_and_sell_stock_iii/java/Solution0123_BestTimeToBuyAndSellStockIii_Approach1Test.java)
- [`Solution0123_BestTimeToBuyAndSellStockIii_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0123_best_time_to_buy_and_sell_stock_iii/java/Solution0123_BestTimeToBuyAndSellStockIii_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
