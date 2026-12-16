[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #2931 — Maximum Spending After Buying Items (Python)

## 📖 Problem Statement

You are given a **0-indexed** `m * n` integer matrix `values`, representing the values of `m * n` different items in `m` different shops. Each shop has `n` items where the `j^th` item in the `i^th` shop has a value of `values[i][j]`. Additionally, the items in the `i^th` shop are sorted in non-increasing order of value. That is, `values[i][j] >= values[i][j + 1]` for all `0 <= j < n - 1`.

On each day, you would like to buy a single item from one of the shops. Specifically, On the `d^th` day you can:

  * Pick any shop `i`.
  * Buy the rightmost available item `j` for the price of `values[i][j] * d`. That is, find the greatest index `j` such that item `j` was never bought before, and buy it for the price of `values[i][j] * d`.



**Note** that all items are pairwise different. For example, if you have bought item `0` from shop `1`, you can still buy item `0` from any other shop.

Return _the**maximum amount of money that can be spent** on buying all _ `m * n` _products_.

**Example 1:**
    
    
    **Input:** values = [[8,5,2],[6,4,1],[9,7,3]]
    **Output:** 285
    **Explanation:** On the first day, we buy product 2 from shop 1 for a price of values[1][2] * 1 = 1.
    On the second day, we buy product 2 from shop 0 for a price of values[0][2] * 2 = 4.
    On the third day, we buy product 2 from shop 2 for a price of values[2][2] * 3 = 9.
    On the fourth day, we buy product 1 from shop 1 for a price of values[1][1] * 4 = 16.
    On the fifth day, we buy product 1 from shop 0 for a price of values[0][1] * 5 = 25.
    On the sixth day, we buy product 0 from shop 1 for a price of values[1][0] * 6 = 36.
    On the seventh day, we buy product 1 from shop 2 for a price of values[2][1] * 7 = 49.
    On the eighth day, we buy product 0 from shop 0 for a price of values[0][0] * 8 = 64.
    On the ninth day, we buy product 0 from shop 2 for a price of values[2][0] * 9 = 81.
    Hence, our total spending is equal to 285.
    It can be shown that 285 is the maximum amount of money that can be spent buying all m * n products. 
    

**Example 2:**
    
    
    **Input:** values = [[10,8,6,4,2],[9,7,5,3,2]]
    **Output:** 386
    **Explanation:** On the first day, we buy product 4 from shop 0 for a price of values[0][4] * 1 = 2.
    On the second day, we buy product 4 from shop 1 for a price of values[1][4] * 2 = 4.
    On the third day, we buy product 3 from shop 1 for a price of values[1][3] * 3 = 9.
    On the fourth day, we buy product 3 from shop 0 for a price of values[0][3] * 4 = 16.
    On the fifth day, we buy product 2 from shop 1 for a price of values[1][2] * 5 = 25.
    On the sixth day, we buy product 2 from shop 0 for a price of values[0][2] * 6 = 36.
    On the seventh day, we buy product 1 from shop 1 for a price of values[1][1] * 7 = 49.
    On the eighth day, we buy product 1 from shop 0 for a price of values[0][1] * 8 = 64
    On the ninth day, we buy product 0 from shop 1 for a price of values[1][0] * 9 = 81.
    On the tenth day, we buy product 0 from shop 0 for a price of values[0][0] * 10 = 100.
    Hence, our total spending is equal to 386.
    It can be shown that 386 is the maximum amount of money that can be spent buying all m * n products.
    

**Constraints:**

  * `1 <= m == values.length <= 10`
  * `1 <= n == values[i].length <= 10^4`
  * `1 <= values[i][j] <= 10^6`
  * `values[i]` are sorted in non-increasing order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2931_MaximumSpendingAfterBuyingItems_Approach1_test.py`](../../../../../../test/python/heaps/lc_2931_maximum_spending_after_buying_items/Solution2931_MaximumSpendingAfterBuyingItems_Approach1_test.py) · [`Solution2931_MaximumSpendingAfterBuyingItems_Approach2_test.py`](../../../../../../test/python/heaps/lc_2931_maximum_spending_after_buying_items/Solution2931_MaximumSpendingAfterBuyingItems_Approach2_test.py) · [`Solution2931_MaximumSpendingAfterBuyingItems_Approach3_test.py`](../../../../../../test/python/heaps/lc_2931_maximum_spending_after_buying_items/Solution2931_MaximumSpendingAfterBuyingItems_Approach3_test.py)

### 🐍 Python 1: Matrix + Simulation [EXPLAINED] — [`Solution2931_MaximumSpendingAfterBuyingItems_Approach1.py`](./Solution2931_MaximumSpendingAfterBuyingItems_Approach1.py)

#### 📝 Explanation

**Intuition**

To maximize the spending, we need to buy items from the shops in such a way that we always choose the lowest remaining priced item from the shops on each day, multiplied by the day number. This ensures that we minimize the multiplier effect on the more expensive items, thus maximizing the total spending.

**Approach**

We use a greedy approach, where for each day, we pick the shop with the lowest available item (based on the current indexes of each shop) and multiply its value by the day number, then decrease the index for that shop to mark that item as bought.

**Complexity**

- Time complexity:
O(n * m) because for each of the n * m items, we find the minimum item across n shops (which takes O(n) time).

- Space complexity:
O(n) because we store the indexes for each shop, which requires O(n) space.

_Explanation source: [original post](https://leetcode.com/problems/maximum-spending-after-buying-items/solutions/6286170/)_

```python
class Solution2931_MaximumSpendingAfterBuyingItems_Approach1:
    def maxSpending(self, values):
        n, m = len(values), len(values[0])
        ans = 0
        indexes = [m - 1] * n

        for i in range(n * m):
            min_value, min_index = min((values[k][indexes[k]], k) for k in range(n) if indexes[k] >= 0)
            ans += (i + 1) * min_value
            indexes[min_index] -= 1

        return ans
```

### 🐍 Python 2: Python Heap + Greedy — [`Solution2931_MaximumSpendingAfterBuyingItems_Approach2.py`](./Solution2931_MaximumSpendingAfterBuyingItems_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-spending-after-buying-items/solutions/6958850/)_

```python
class Solution2931_MaximumSpendingAfterBuyingItems_Approach2:
    def maxSpending(self, values: List[List[int]]) -> int:
        m, n = len(values), len(values[0])
        heap = [(values[i].pop(), i) for i in range(m)]
        heapify(heap)

        res = 0
        for d in range(1, m * n + 1):
            value, idx = heappop(heap)
            res += value * d
            if len(values[idx]) > 0:
                heappush(heap, (values[idx].pop(), idx))
        return res
```

### 🐍 Python 3: Simple Python Solution - Beats 100% — [`Solution2931_MaximumSpendingAfterBuyingItems_Approach3.py`](./Solution2931_MaximumSpendingAfterBuyingItems_Approach3.py)

```python
import heapq

class Solution2931_MaximumSpendingAfterBuyingItems_Approach3:
    def maxSpending(self, values: list[list[int]]) -> int:
        m, n = len(values), len(values[0])
        rAvail = [n - 1] * m #rightmost availability
        heap = []
        for i in range(m):
            heapq.heappush(heap, (values[i][rAvail[i]], i))
        money = 0
        for day in range(1, m * n + 1):
            val, i = heapq.heappop(heap)
            money += val * day
            rAvail[i] -= 1
            if rAvail[i] >= 0:
                heapq.heappush(heap, (values[i][rAvail[i]], i))
        return money
```
