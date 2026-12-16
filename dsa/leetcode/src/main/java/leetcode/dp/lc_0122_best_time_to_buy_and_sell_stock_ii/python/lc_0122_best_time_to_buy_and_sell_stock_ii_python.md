[← Back to Dynamic Programming](../../README.md)

# 🧩 #122 — Best Time to Buy and Sell Stock II (Python)

## 📖 Problem Statement

You are given an integer array `prices` where `prices[i]` is the price of a given stock on the `i^th` day.

On each day, you may decide to buy and/or sell the stock. You can only hold **at most one** share of the stock at any time. However, you can sell and buy the stock multiple times on the **same day** , ensuring you never hold more than one share of the stock.

Find and return _the**maximum** profit you can achieve_.

**Example 1:**
    
    
    **Input:** prices = [7,1,5,3,6,4]
    **Output:** 7
    **Explanation:** Buy on day 2 (price = 1) and sell on day 3 (price = 5), profit = 5-1 = 4.
    Then buy on day 4 (price = 3) and sell on day 5 (price = 6), profit = 6-3 = 3.
    Total profit is 4 + 3 = 7.
    

**Example 2:**
    
    
    **Input:** prices = [1,2,3,4,5]
    **Output:** 4
    **Explanation:** Buy on day 1 (price = 1) and sell on day 5 (price = 5), profit = 5-1 = 4.
    Total profit is 4.
    

**Example 3:**
    
    
    **Input:** prices = [7,6,4,3,1]
    **Output:** 0
    **Explanation:** There is no way to make a positive profit, so we never buy the stock to achieve the maximum profit of 0.
    

**Constraints:**

  * `1 <= prices.length <= 3 * 10^4`
  * `0 <= prices[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0122_BestTimeToBuyAndSellStockIi_Approach1_test.py`](../../../../../../test/python/dp/lc_0122_best_time_to_buy_and_sell_stock_ii/Solution0122_BestTimeToBuyAndSellStockIi_Approach1_test.py) · [`Solution0122_BestTimeToBuyAndSellStockIi_Approach2_test.py`](../../../../../../test/python/dp/lc_0122_best_time_to_buy_and_sell_stock_ii/Solution0122_BestTimeToBuyAndSellStockIi_Approach2_test.py)

### 🐍 Python 1: Greedy Wins Here - Easy Initutive Solution⚡ — [`Solution0122_BestTimeToBuyAndSellStockIi_Approach1.py`](./Solution0122_BestTimeToBuyAndSellStockIi_Approach1.py)

#### 📝 Explanation

**Intuition**

In this problem, you can buy and sell multiple times, so you do not need to wait for one global minimum and maximum. Any time price goes up from one day to the next, that increase can be safely taken as profit. If we collect all such positive increases, we effectively capture every profitable part of every upward trend. This greedy idea gives the same result as buying at local minima and selling at local maxima, but with much simpler code.

**Approach**

1. Initialize `profit = 0`.
2. Iterate from day `1` to `n - 1`.
3. If `prices[i] > prices[i - 1]`, add `prices[i] - prices[i - 1]` to `profit`.
4. Return `profit`.

Why this works:
- Suppose prices go `1 -> 3 -> 5`.
- Taking `(3 - 1) + (5 - 3)` equals `(5 - 1)`.
- So summing small gains is equivalent to one big optimal trade on each rising segment.

**Complexity**

- **Time complexity**: `O(n)` — single pass through prices.
- **Space complexity**: `O(1)` — only one accumulator variable.

**Additional notes (optional)**

- Edge cases handled:
- Empty or single-day list returns `0` naturally.
- Strictly decreasing prices return `0`.
- Flat prices (`same value`) add nothing, as expected.
- This is cleaner than explicitly finding all local minima/maxima, while producing the same result.

_Explanation source: [original post](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/solutions/7692876/)_

```python
class Solution0122_BestTimeToBuyAndSellStockIi_Approach1:
    def maxProfit(self, prices: List[int]) -> int:
        profit = 0

        # Every upward step can be taken as a separate transaction.
        # Adding all positive day-to-day gains equals the optimal total profit.
        for i in range(1, len(prices)):
            if prices[i] > prices[i - 1]:
                profit += prices[i] - prices[i - 1]

        return profit
```

### 🐍 Python 2: NeetCode Python — [`Solution0122_BestTimeToBuyAndSellStockIi_Approach2.py`](./Solution0122_BestTimeToBuyAndSellStockIi_Approach2.py)

```python
class Solution0122_BestTimeToBuyAndSellStockIi_Approach2:
    def maxProfit(self, prices: List[int]) -> int:
        max_profit = 0
        for i in range(1, len(prices)):
            if prices[i] > prices[i-1]:
                max_profit += prices[i] - prices[i-1]
        return max_profit
```
