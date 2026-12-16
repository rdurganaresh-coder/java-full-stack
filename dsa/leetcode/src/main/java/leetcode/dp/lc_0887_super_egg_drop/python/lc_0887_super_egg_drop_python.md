[← Back to Dynamic Programming](../../README.md)

# 🧩 #887 — Super Egg Drop (Python)

## 📖 Problem Statement

You are given `k` identical eggs and you have access to a building with `n` floors labeled from `1` to `n`.

You know that there exists a floor `f` where `0 <= f <= n` such that any egg dropped at a floor **higher** than `f` will **break** , and any egg dropped **at or below** floor `f` will **not break**.

Each move, you may take an unbroken egg and drop it from any floor `x` (where `1 <= x <= n`). If the egg breaks, you can no longer use it. However, if the egg does not break, you may **reuse** it in future moves.

Return _the**minimum number of moves** that you need to determine **with certainty** what the value of _`f` is.

**Example 1:**
    
    
    **Input:** k = 1, n = 2
    **Output:** 2
    **Explanation:**
    Drop the egg from floor 1. If it breaks, we know that f = 0.
    Otherwise, drop the egg from floor 2. If it breaks, we know that f = 1.
    If it does not break, then we know f = 2.
    Hence, we need at minimum 2 moves to determine with certainty what the value of f is.
    

**Example 2:**
    
    
    **Input:** k = 2, n = 6
    **Output:** 3
    

**Example 3:**
    
    
    **Input:** k = 3, n = 14
    **Output:** 4
    

**Constraints:**

  * `1 <= k <= 100`
  * `1 <= n <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0887_SuperEggDrop_test.py`](../../../../../../test/python/dp/lc_0887_super_egg_drop/Solution0887_SuperEggDrop_test.py)

### 🐍 Python 1: [Hard -> Easy🔥] | DP with Binary Search Optimization Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0887_SuperEggDrop.py`](./Solution0887_SuperEggDrop.py)

#### 📝 Explanation

**🧠 Intuition**

The **Super Egg Drop** problem is a classic optimization puzzle. We want to find the minimum number of attempts needed to determine the highest floor from which an egg can be dropped without breaking, given $k$ eggs and $n$ floors.

If you drop an egg from floor `mid`:

1. **It breaks:** You now have $k-1$ eggs and must check the $mid-1$ floors below.
2. **It doesn't break:** You still have $k$ eggs and must check the remaining $n-mid$ floors above.

We want to minimize the worst-case scenario. However, a standard linear search for the best `mid` results in $O(k \cdot n^2)$, which is too slow. Since the "broken" case increases with the floor number and the "not broken" case decreases, we can use **Binary Search** to find the intersection point where the worst of the two cases is minimized.

---

**🚀 Approach**

1. **State Definition:** `solve(eggs, floors)` returns the minimum attempts needed for a given number of eggs and floors.
2. **Base Cases:**
* If `floors` is 0 or 1, we need `floors` attempts.
* If we only have 1 egg, we must start from the 1st floor and go up, needing `floors` attempts.

3. **Memoization:** Store results in a 2D array `dp[k+1][n+1]` to avoid re-solving the same subproblems.
4. **Binary Search Optimization:**
* Instead of iterating `mid` from 1 to `floors`, we use binary search to find the optimal `mid`.
* `breakCase` (downward) is monotonically increasing with `mid`.
* `notBreakCase` (upward) is monotonically decreasing with `mid`.
* We move `low` or `high` to find the point where these two values are as close as possible.

5. **Minimax Calculation:** At each step, we take `1 + max(breakCase, notBreakCase)` and update our global minimum `ans`.

---

**📈 Complexity**

* **Time complexity:** $O(k \cdot n \log n)$ — There are $k \cdot n$ states, and each state uses Binary Search ($O(\log n)$) to find the optimal floor.
* **Space complexity:** $O(k \cdot n)$ — To store the memoization table.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/super-egg-drop/solutions/7608808/)_

```python
class Solution0887_SuperEggDrop:
    def superEggDrop(self, k: int, n: int) -> int:
        memo = {}

        def solve(eggs, floors):
            if floors <= 1 or eggs == 1:
                return floors
            if (eggs, floors) in memo:
                return memo[(eggs, floors)]

            low, high = 1, floors
            ans = floors

            while low <= high:
                mid = (low + high) // 2
                break_case = solve(eggs - 1, mid - 1)
                not_break_case = solve(eggs, floors - mid)

                ans = min(ans, 1 + max(break_case, not_break_case))
                if break_case < not_break_case:
                    low = mid + 1
                else:
                    high = mid - 1

            memo[(eggs, floors)] = ans
            return ans

        return solve(k, n)
```
