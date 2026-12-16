[← Back to Dynamic Programming](../../README.md)

# 🧩 #121 — Best Time to Buy and Sell Stock (Python)

## 📖 Problem Statement

You are given an array `prices` where `prices[i]` is the price of a given stock on the `i^th` day.

You want to maximize your profit by choosing a **single day** to buy one stock and choosing a **different day in the future** to sell that stock.

Return _the maximum profit you can achieve from this transaction_. If you cannot achieve any profit, return `0`.

**Example 1:**
    
    
    **Input:** prices = [7,1,5,3,6,4]
    **Output:** 5
    **Explanation:** Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
    Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.
    

**Example 2:**
    
    
    **Input:** prices = [7,6,4,3,1]
    **Output:** 0
    **Explanation:** In this case, no transactions are done and the max profit = 0.
    

**Constraints:**

  * `1 <= prices.length <= 10^5`
  * `0 <= prices[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0121_BestTimeToBuyAndSellStock_Approach1_test.py`](../../../../../../test/python/dp/lc_0121_best_time_to_buy_and_sell_stock/Solution0121_BestTimeToBuyAndSellStock_Approach1_test.py) · [`Solution0121_BestTimeToBuyAndSellStock_Approach2_test.py`](../../../../../../test/python/dp/lc_0121_best_time_to_buy_and_sell_stock/Solution0121_BestTimeToBuyAndSellStock_Approach2_test.py)

### 🐍 Python 1: 【Video】Keep minimum price solution — [`Solution0121_BestTimeToBuyAndSellStock_Approach1.py`](./Solution0121_BestTimeToBuyAndSellStock_Approach1.py)

#### 📝 Explanation

**Intuition**

Keep minimum price.

---

**Solution Video Link**

**[⭐️ 121. Best Time To Buy and Sell Stock video is available from here](https://youtu.be/NG4ZDYD4a2o)**

**You can understand my solution with visualization and I have more +450 videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

Simply, when we find low price of stock, we should buy it so that we can get maximum profit in a later day.

Initialize

We start from index `1`.

We find `price 1`. Let's think about whether we should update `buy_price` or not.

As I told you, we should buy the stock when we find low price because there is possiblity that we can get maximum profit in a later day.

Caculation of profit is very simple

At day 1, we find `price 1`, so we should buy it at day 1. Update `buy_price` with `price 1`

Then calclate profit.

Next, I'll speed up.

Update `buy_price`? → No, because previous `buy_price` is lower than current price.

Calculate profit.

Next,

Update `buy_price`? → No
Calculate profit.

Next,

Update `buy_price`? → No
Calculate profit.

Next,

Update `buy_price`? → No
Calculate profit.

Finish iteration.

Easy!😄
Let's see solution codes and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Initialize Variables**:
Initialize `buy_price` to the first price in the list and `profit` to 0.

2. **Iterate Over Prices**
Loop through each price starting from the second price (`prices[1:]`).

3. **Update Buy Price**
If the current price (`p`) is less than the previously set `buy_price`, update `buy_price` to the current price. This ensures that we buy at the lowest price possible.

4. **Calculate Profit**
Calculate the profit by subtracting the `buy_price` from the current price (`p`). Update `profit` to the maximum value between the current profit and the calculated profit. This ensures we keep track of the maximum profit throughout the iteration.

5. **Return Maximum Profit**
After the loop, return the final value of `profit`, which represents the maximum profit achievable from buying and selling stocks.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**⭐️ My previous post and video**

post
https://leetcode.com/problems/is-subsequence/solutions/4934555/video-two-pointer-solution/

**[⭐️ 392. Is Subsequence video is available from here](https://youtu.be/2FYJxatZnxE)**

_Explanation source: [original post](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/solutions/5501275/)_

```python
class Solution0121_BestTimeToBuyAndSellStock_Approach1:
    def maxProfit(self, prices: List[int]) -> int:
        buy_price = prices[0]
        profit = 0

        for p in prices[1:]:
            if buy_price > p:
                buy_price = p

            profit = max(profit, p - buy_price)

        return profit
```

### 🐍 Python 2: NeetCode Python — [`Solution0121_BestTimeToBuyAndSellStock_Approach2.py`](./Solution0121_BestTimeToBuyAndSellStock_Approach2.py)

```python
class Solution0121_BestTimeToBuyAndSellStock_Approach2:
    def maxProfit(self, prices: List[int]) -> int:
        res = 0
        
        lowest = prices[0]
        for price in prices:
            if price < lowest:
                lowest = price
            res = max(res, price - lowest)
        return res
```
