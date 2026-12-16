[← Back to Binary Search](../../README.md)

# 🧩 #2234 — Maximum Total Beauty of the Gardens (Python)

## 📖 Problem Statement

Alice is a caretaker of `n` gardens and she wants to plant flowers to maximize the total beauty of all her gardens.

You are given a **0-indexed** integer array `flowers` of size `n`, where `flowers[i]` is the number of flowers already planted in the `i^th` garden. Flowers that are already planted **cannot** be removed. You are then given another integer `newFlowers`, which is the **maximum** number of flowers that Alice can additionally plant. You are also given the integers `target`, `full`, and `partial`.

A garden is considered **complete** if it has **at least** `target` flowers. The **total beauty** of the gardens is then determined as the **sum** of the following:

  * The number of **complete** gardens multiplied by `full`.
  * The **minimum** number of flowers in any of the **incomplete** gardens multiplied by `partial`. If there are no incomplete gardens, then this value will be `0`.



Return _the**maximum** total beauty that Alice can obtain after planting at most _`newFlowers` _flowers._

**Example 1:**
    
    
    **Input:** flowers = [1,3,1,1], newFlowers = 7, target = 6, full = 12, partial = 1
    **Output:** 14
    **Explanation:** Alice can plant
    - 2 flowers in the 0^th garden
    - 3 flowers in the 1^st garden
    - 1 flower in the 2^nd garden
    - 1 flower in the 3^rd garden
    The gardens will then be [3,6,2,2]. She planted a total of 2 + 3 + 1 + 1 = 7 flowers.
    There is 1 garden that is complete.
    The minimum number of flowers in the incomplete gardens is 2.
    Thus, the total beauty is 1 * 12 + 2 * 1 = 12 + 2 = 14.
    No other way of planting flowers can obtain a total beauty higher than 14.
    

**Example 2:**
    
    
    **Input:** flowers = [2,4,5,3], newFlowers = 10, target = 5, full = 2, partial = 6
    **Output:** 30
    **Explanation:** Alice can plant
    - 3 flowers in the 0^th garden
    - 0 flowers in the 1^st garden
    - 0 flowers in the 2^nd garden
    - 2 flowers in the 3^rd garden
    The gardens will then be [5,4,5,5]. She planted a total of 3 + 0 + 0 + 2 = 5 flowers.
    There are 3 gardens that are complete.
    The minimum number of flowers in the incomplete gardens is 4.
    Thus, the total beauty is 3 * 2 + 4 * 6 = 6 + 24 = 30.
    No other way of planting flowers can obtain a total beauty higher than 30.
    Note that Alice could make all the gardens complete but in this case, she would obtain a lower total beauty.
    

**Constraints:**

  * `1 <= flowers.length <= 10^5`
  * `1 <= flowers[i], target <= 10^5`
  * `1 <= newFlowers <= 10^10`
  * `1 <= full, partial <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2234_MaximumTotalBeautyOfTheGardens_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2234_maximum_total_beauty_of_the_gardens/Solution2234_MaximumTotalBeautyOfTheGardens_Approach1_test.py) · [`Solution2234_MaximumTotalBeautyOfTheGardens_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2234_maximum_total_beauty_of_the_gardens/Solution2234_MaximumTotalBeautyOfTheGardens_Approach2_test.py) · [`Solution2234_MaximumTotalBeautyOfTheGardens_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2234_maximum_total_beauty_of_the_gardens/Solution2234_MaximumTotalBeautyOfTheGardens_Approach3_test.py)

### 🐍 Python 1: Sort + Two Pointers: Complete the Largest, Level the Smallest | O(n log n) — [`Solution2234_MaximumTotalBeautyOfTheGardens_Approach1.py`](./Solution2234_MaximumTotalBeautyOfTheGardens_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-total-beauty-of-the-gardens/solutions/8644392/)_

```python
from bisect import bisect_left
from itertools import islice

class Solution2234_MaximumTotalBeautyOfTheGardens_Approach1:
    def maximumBeauty(self, flowers: list[int], newFlowers: int, target: int, full: int, partial: int) -> int:
        flowers.sort()
        n = len(flowers)
        m = bisect_left(flowers, target)  # number of incomplete gardens

        if m == 0:
            return n * full

        need = m * target - sum(islice(flowers, m))  # cost to complete all m
        ans = j = s = 0  # s = sum of the j smallest gardens

        for i in range(m + 1):  # i = gardens left incomplete
            if i:
                need -= target - flowers[i - 1]
            if need > newFlowers:
                continue

            remaining = newFlowers - need
            beauty = (n - i) * full

            if i:
                while j < i and flowers[j] * j - s <= remaining:
                    s += flowers[j]
                    j += 1
                low = (remaining + s) // j
                if low >= target:
                    low = target - 1
                beauty += low * partial

            if beauty > ans:
                ans = beauty

        return ans
```

### 🐍 Python 2: IMPLEMENTATION — [`Solution2234_MaximumTotalBeautyOfTheGardens_Approach2.py`](./Solution2234_MaximumTotalBeautyOfTheGardens_Approach2.py)

#### 📝 Explanation

**Intuition**

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-total-beauty-of-the-gardens/solutions/6515114/)_

```python
from typing import List
class Solution2234_MaximumTotalBeautyOfTheGardens_Approach2:
    def maximumBeauty(self, flowers: List[int], free: int, target: int, full: int, partial: int) -> int: 
        # 排序贪心，先灌满容易满足的，再挨个反悔
        n = len(flowers); flowers = [0] + flowers; flowers.sort()
        L = len(flowers)
        while (L - 1 >= 1 and free - max(0, target - flowers[L - 1]) >= 0): # 把 Flower 变成 FULL
            free -= max(0, target - flowers[L - 1]) 
            L -= 1

        # 目前 [L, -1] 全 FULL， 挨个反悔。

        j = sum = ans = 0 # j: [1, j] 淹没/变一样     sum: Σf[:j] 

        # free: [L, -1] 全 FULL， 剩下的水   

        while 1: # 枚举 L

            # 双指针， 随着 L ↑, free ↑, j & sum ↑，  

            while (j + 1) < L and flowers[j + 1] * (j + 1) <= free + (sum + flowers[j + 1]): 
                sum += flowers[j + 1]; j += 1

            fir = ((free + sum) // j) if j else 0
            fir = min(fir, target - 1)

            ans = max(ans,  fir * partial + (n - L + 1) * full)  

            if L > n: break
            if (target - flowers[L] <= 0): break # 不合法反悔
            free += target - flowers[L]; L += 1
        return ans
```

### 🐍 Python 3: pre sum + binary search — [`Solution2234_MaximumTotalBeautyOfTheGardens_Approach3.py`](./Solution2234_MaximumTotalBeautyOfTheGardens_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-total-beauty-of-the-gardens/solutions/6444459/)_

```python
class Solution2234_MaximumTotalBeautyOfTheGardens_Approach3:
    def maximumBeauty(self, flowers: List[int], newFlowers: int, target: int, full: int, partial: int) -> int:
        n = len(flowers)
        for i in range(n):
            if flowers[i] > target:
                flowers[i] = target

        flowers.sort()
        if flowers[0] == target:
            return full * n

        preSum = [0] * n
        preSum[0] = flowers[0]
        for i in range(1, n):
            preSum[i] = preSum[i-1] + flowers[i]

        cost = [0] * n
        for i in range(n):
            cost[i] = flowers[i] * (i+1) - preSum[i]

        cpl = 0
        res = 0
        while cpl <= n:
            pos = n - cpl
            if pos < n:
                newFlowers -= target - flowers[pos]
            if newFlowers < 0:
                break

            idx = bisect.bisect_right(cost, newFlowers)
            if idx > pos:
                idx =  pos
            idx -= 1

            remain = newFlowers - cost[idx]
            x, y = remain // (idx+1), remain % (idx+1)
            low = flowers[idx] + x
            if low < target - 1:
                res = max(res, cpl * full + low * partial)
            elif low == target - 1:
                res = max(res, (cpl + y) * full + low * partial)
            else:
                return max(full * n, full * (n-1) + partial * (target-1))

            cpl += 1

        return res
```
