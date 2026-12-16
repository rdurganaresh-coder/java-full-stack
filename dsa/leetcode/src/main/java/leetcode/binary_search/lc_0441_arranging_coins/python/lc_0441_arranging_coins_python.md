[← Back to Binary Search](../../README.md)

# 🧩 #441 — Arranging Coins (Python)

## 📖 Problem Statement

You have `n` coins and you want to build a staircase with these coins. The staircase consists of `k` rows where the `i^th` row has exactly `i` coins. The last row of the staircase **may be** incomplete.

Given the integer `n`, return _the number of**complete rows** of the staircase you will build_.

**Example 1:**

![](../java/images/lc_0441_arranging_coins_img1.jpg)
    
    
    **Input:** n = 5
    **Output:** 2
    **Explanation:** Because the 3^rd row is incomplete, we return 2.
    

**Example 2:**

![](../java/images/lc_0441_arranging_coins_img2.jpg)
    
    
    **Input:** n = 8
    **Output:** 3
    **Explanation:** Because the 4^th row is incomplete, we return 3.
    

**Constraints:**

  * `1 <= n <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0441_ArrangingCoins_test.py`](../../../../../../test/python/binary_search/lc_0441_arranging_coins/Solution0441_ArrangingCoins_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0441_ArrangingCoins.py`](./Solution0441_ArrangingCoins.py)

```python
class Solution0441_ArrangingCoins:
    def arrangeCoins(self, n: int) -> int:
        l, r = 1, n
        res = 0
        while l <=r:
            mid = (l+r)//2
            coins = (mid /2) * (mid+1)
            if coins > n:
                r = mid - 1
            else:
                l = mid + 1
                res = max(mid, res)
        return res
```
