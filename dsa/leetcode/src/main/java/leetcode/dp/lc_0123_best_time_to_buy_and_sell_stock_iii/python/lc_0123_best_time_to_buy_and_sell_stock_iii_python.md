[← Back to Dynamic Programming](../../README.md)

# 🧩 #123 — Best Time to Buy and Sell Stock III (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0123_BestTimeToBuyAndSellStockIii_Approach1_test.py`](../../../../../../test/python/dp/lc_0123_best_time_to_buy_and_sell_stock_iii/Solution0123_BestTimeToBuyAndSellStockIii_Approach1_test.py) · [`Solution0123_BestTimeToBuyAndSellStockIii_Approach2_test.py`](../../../../../../test/python/dp/lc_0123_best_time_to_buy_and_sell_stock_iii/Solution0123_BestTimeToBuyAndSellStockIii_Approach2_test.py)

### 🐍 Python 1: 【Video】Check 4 events in a single loop! — [`Solution0123_BestTimeToBuyAndSellStockIii_Approach1.py`](./Solution0123_BestTimeToBuyAndSellStockIii_Approach1.py)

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

```python
class Solution0123_BestTimeToBuyAndSellStockIii_Approach1:
    def maxProfit(self, prices: List[int]) -> int:        
        buy1 = -prices[0]
        sell1 = 0
        buy2 = -prices[0]
        sell2 = 0

        for i in range(1, len(prices)):
            price = prices[i]

            buy1 = max(buy1, -price)
            sell1 = max(sell1, buy1 + price)
            buy2 = max(buy2, sell1 - price)
            sell2 = max(sell2, buy2 + price)

        return sell2
```

### 🐍 Python 2: ❤ Easy, Fast & Understandable Python Solution — [`Solution0123_BestTimeToBuyAndSellStockIii_Approach2.py`](./Solution0123_BestTimeToBuyAndSellStockIii_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem is asking us to find the maximum profit possible with 2 transactions. Instead of trying to find two seperate profitble periods we can trac two transactions happening sequentually where the first transaction buy at the lowest price and sell at some point. For the second transaction buy again after the first profit and sell later.

**Approach**

``transaction1`` is the minimum price seen so far so it's the firsst buy, ``profit1`` is the maximum profit possible after the first transaction. ``transaction2`` is the minimum effective price for the second purchase. ``profit2`` is the maximum profit possible for both transactions.

By continuously updating these variables at every price we're testing every possible way to split the trades.

After going through all the prices ``profit2`` will hold the maximum amount of profit we can make with the two transactions.

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/solutions/6532159/)_

```python
class Solution0123_BestTimeToBuyAndSellStockIii_Approach2:
    def maxProfit(self, prices: List[int]) -> int:
        transaction1, transaction2 = float('inf'), float('inf')
        profit1, profit2 = 0, 0

        for i in prices:
            transaction1 = min(transaction1, i)
            profit1 = max(profit1, i - transaction1)

            transaction2 = min(transaction2, i-profit1)
            profit2 = max(profit2, i - transaction2)
        return profit2
```
