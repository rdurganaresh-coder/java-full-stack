[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #1648 — Sell Diminishing-Valued Colored Balls (Python)

## 📖 Problem Statement

You have an `inventory` of different colored balls, and there is a customer that wants `orders` balls of **any** color.

The customer weirdly values the colored balls. Each colored ball's value is the number of balls **of that color** you currently have in your `inventory`. For example, if you own `6` yellow balls, the customer would pay `6` for the first yellow ball. After the transaction, there are only `5` yellow balls left, so the next yellow ball is then valued at `5` (i.e., the value of the balls decreases as you sell more to the customer).

You are given an integer array, `inventory`, where `inventory[i]` represents the number of balls of the `i^th` color that you initially own. You are also given an integer `orders`, which represents the total number of balls that the customer wants. You can sell the balls **in any order**.

Return _the**maximum** total value that you can attain after selling _`orders` _colored balls_. As the answer may be too large, return it **modulo**`10^9 + 7`.

**Example 1:**

![](../java/images/lc_1648_sell_diminishing_valued_colored_balls_img1.gif)
    
    
    **Input:** inventory = [2,5], orders = 4
    **Output:** 14
    **Explanation:** Sell the 1st color 1 time (2) and the 2nd color 3 times (5 + 4 + 3).
    The maximum total value is 2 + 5 + 4 + 3 = 14.
    

**Example 2:**
    
    
    **Input:** inventory = [3,5], orders = 6
    **Output:** 19
    **Explanation:** Sell the 1st color 2 times (3 + 2) and the 2nd color 4 times (5 + 4 + 3 + 2).
    The maximum total value is 3 + 2 + 5 + 4 + 3 + 2 = 19.
    

**Constraints:**

  * `1 <= inventory.length <= 10^5`
  * `1 <= inventory[i] <= 10^9`
  * `1 <= orders <= min(sum(inventory[i]), 10^9)`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1648_SellDiminishingValuedColoredBalls_test.py`](../../../../../../test/python/heaps/lc_1648_sell_diminishing_valued_colored_balls/Solution1648_SellDiminishingValuedColoredBalls_test.py)

### 🐍 Python 1: Python3 | Optimal Greedy + Binary Search Solution🔥🔥🔥 — [`Solution1648_SellDiminishingValuedColoredBalls.py`](./Solution1648_SellDiminishingValuedColoredBalls.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
We start by creating our binary search function to find our threshold. The main idea of the solution is we find the largest threshold where we can sell at least `orders` balls. Any values that are equal or less than the threshold will be discarded.

Our binary search have a few littles switches from before. First we want the upper bound so our `mid` value calculation is `(left + right + 1) // 2`. The `count` variable is used to track how many balls we can sell at the current `mid` value. In the end, we return `left`, so as while we're in the binary search loop, we adjust the `left` and `right` boundaires accordingly.

After finding the threshold, we would iterate through `inventory`. If that ball is greater than our threshold, we would take the amount of that ball we are using by doing `ball - threshold` and store it into `cnt`. Then our `total` is increased using the arithmetic sequence formula `(start + end) * count // 2`, here the start is `ball`, the end is `threshold + 1`, and the count is `cnt`. Then we increase `sold` by the amount we sell this round which is `cnt`.

Our threshold is created so there may be extras as we calculate, so we need to remove them to get our actual answer.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(NlogM)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/sell-diminishing-valued-colored-balls/solutions/8126559/)_

```python
class Solution1648_SellDiminishingValuedColoredBalls:
    def maxProfit(self, inventory: List[int], orders: int) -> int:
        t = self.binary_search(inventory,0, max(inventory), orders)
        total = 0
        sold = 0
        for ball in inventory:
            if ball > t:
                cnt = ball - t
                total += (ball + t + 1) * cnt // 2
                sold += cnt

        extra = sold - orders
        res = total - extra * (t + 1)
        return res % (10**9 + 7)

    def binary_search(self, arr, left, right, target):
        while left < right:
            mid = (left + right + 1) // 2
            count = 0
            for x in arr:
                if x > mid:
                    count += x - mid

            if count >= target:
                left = mid
            else:
                right = mid - 1
        return left
```
