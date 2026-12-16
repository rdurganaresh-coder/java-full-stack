[← Back to Dynamic Programming](../../README.md)

# 🧩 #1388 — Pizza With 3n Slices (Python)

## 📖 Problem Statement

There is a pizza with `3n` slices of varying size, you and your friends will take slices of pizza as follows:

  * You will pick **any** pizza slice.
  * Your friend Alice will pick the next slice in the anti-clockwise direction of your pick.
  * Your friend Bob will pick the next slice in the clockwise direction of your pick.
  * Repeat until there are no more slices of pizzas.



Given an integer array `slices` that represent the sizes of the pizza slices in a clockwise direction, return _the maximum possible sum of slice sizes that you can pick_.

**Example 1:**

![](../java/images/lc_1388_pizza_with_3n_slices_img1.png)
    
    
    **Input:** slices = [1,2,3,4,5,6]
    **Output:** 10
    **Explanation:** Pick pizza slice of size 4, Alice and Bob will pick slices with size 3 and 5 respectively. Then Pick slices with size 6, finally Alice and Bob will pick slice of size 2 and 1 respectively. Total = 4 + 6.
    

**Example 2:**

![](../java/images/lc_1388_pizza_with_3n_slices_img2.png)
    
    
    **Input:** slices = [8,9,8,6,1,1]
    **Output:** 16
    **Explanation:** Pick pizza slice of size 8 in each turn. If you pick slice with size 9 your partners will pick slices of size 8.
    

**Constraints:**

  * `3 * n == slices.length`
  * `1 <= slices.length <= 500`
  * `1 <= slices[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1388_PizzaWith3nSlices_Approach1_test.py`](../../../../../../test/python/dp/lc_1388_pizza_with_3n_slices/Solution1388_PizzaWith3nSlices_Approach1_test.py) · [`Solution1388_PizzaWith3nSlices_Approach2_test.py`](../../../../../../test/python/dp/lc_1388_pizza_with_3n_slices/Solution1388_PizzaWith3nSlices_Approach2_test.py)

### 🐍 Python 1: python3 — [`Solution1388_PizzaWith3nSlices_Approach1.py`](./Solution1388_PizzaWith3nSlices_Approach1.py)

```python
class Solution1388_PizzaWith3nSlices_Approach1:
    def maxSizeSlices(self, slices: list[int]) -> int:
        pick = len(slices) // 3

        @cache
        def dp(i, picked, pickedFirst):
            if picked == pick:
                return 0
            if i >= len(slices):
                return 0
            if i == len(slices) - 1 and pickedFirst:
                return 0
            ifSkip = dp(i + 1, picked, pickedFirst)
            ifTake = slices[i] + dp(i + 2, picked + 1, pickedFirst or i == 0)
            return max(ifSkip, ifTake)

        return dp(0, 0, False)
```

### 🐍 Python 2: Pizza With 3n Slices — DP & Circular Array Optimization for Maximum Sum Selection. — [`Solution1388_PizzaWith3nSlices_Approach2.py`](./Solution1388_PizzaWith3nSlices_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/pizza-with-3n-slices/solutions/7917705/)_

```python
class Solution1388_PizzaWith3nSlices_Approach2:
    def maxSizeSlices(self, slices: List[int]) -> int:
        n = len(slices)  # Total number of slices
        m = n // 3  # Maximum slices we can take

        # Function to perform dynamic programming
        def dp(slices_subset):
            k = len(slices_subset)
            # dp[i][j] = max sum using first i slices with j picks
            dp_table = [[0] * (m + 1) for _ in range(k + 1)]
            for i in range(1, k + 1):
                for j in range(1, min(i, m) + 1):
                    # Choose current slice or skip it
                    dp_table[i][j] = max(dp_table[i - 1][j], dp_table[i - 2][j - 1] + slices_subset[i - 1])
            return dp_table[k][m]

        # We need to consider two scenarios due to the circular nature:
        # 1. Including the first slice and excluding the last
        # 2. Excluding the first slice and including the last
        return max(dp(slices[:-1]), dp(slices[1:]))
```
