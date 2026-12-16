[← Back to Dynamic Programming](../../README.md)

# 🧩 #808 — Soup Servings (Python)

## 📖 Problem Statement

You have two soups, **A** and **B** , each starting with `n` mL. On every turn, one of the following four serving operations is chosen _at random_ , each with probability `0.25` **independent** of all previous turns:

  * pour 100 mL from type A and 0 mL from type B
  * pour 75 mL from type A and 25 mL from type B
  * pour 50 mL from type A and 50 mL from type B
  * pour 25 mL from type A and 75 mL from type B



**Note:**

  * There is no operation that pours 0 mL from A and 100 mL from B.
  * The amounts from A and B are poured _simultaneously_ during the turn.
  * If an operation asks you to pour **more than** you have left of a soup, pour all that remains of that soup.



The process stops immediately after any turn in which _one of the soups_ is used up.

Return the probability that A is used up _before_ B, plus half the probability that both soups are used up in the**same turn**. Answers within `10^-5` of the actual answer will be accepted.

**Example 1:**
    
    
    **Input:** n = 50
    **Output:** 0.62500
    **Explanation:** 
    If we perform either of the first two serving operations, soup A will become empty first.
    If we perform the third operation, A and B will become empty at the same time.
    If we perform the fourth operation, B will become empty first.
    So the total probability of A becoming empty first plus half the probability that A and B become empty at the same time, is 0.25 * (1 + 1 + 0.5 + 0) = 0.625.
    

**Example 2:**
    
    
    **Input:** n = 100
    **Output:** 0.71875
    **Explanation:** 
    If we perform the first serving operation, soup A will become empty first.
    If we perform the second serving operations, A will become empty on performing operation [1, 2, 3], and both A and B become empty on performing operation 4.
    If we perform the third operation, A will become empty on performing operation [1, 2], and both A and B become empty on performing operation 3.
    If we perform the fourth operation, A will become empty on performing operation 1, and both A and B become empty on performing operation 2.
    So the total probability of A becoming empty first plus half the probability that A and B become empty at the same time, is 0.71875.
    

**Constraints:**

  * `0 <= n <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0808_SoupServings_Approach1_test.py`](../../../../../../test/python/dp/lc_0808_soup_servings/Solution0808_SoupServings_Approach1_test.py) · [`Solution0808_SoupServings_Approach2_test.py`](../../../../../../test/python/dp/lc_0808_soup_servings/Solution0808_SoupServings_Approach2_test.py) · [`Solution0808_SoupServings_Approach3_test.py`](../../../../../../test/python/dp/lc_0808_soup_servings/Solution0808_SoupServings_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0808_SoupServings_Approach1.py`](./Solution0808_SoupServings_Approach1.py)

```python
class Solution0808_SoupServings_Approach1:
    def soupServings(self, n: int) -> float:
        m = ceil(n / 25)
        dp = {}

        def calculate_dp(i, j):
            return (dp[max(0, i - 4)][j] + dp[max(0, i - 3)][j - 1] +
                    dp[max(0, i - 2)][max(0, j - 2)]
                    + dp[i - 1][max(0, j - 3)]) / 4

        dp[0] = {0: 0.5}
        for k in range(1, m + 1):
            dp[0][k] = 1
            dp[k] = {0: 0}
            for j in range(1, k + 1):
                dp[j][k] = calculate_dp(j, k)
                dp[k][j] = calculate_dp(k, j)
            if dp[k][k] > 1 - 1e-5:
                return 1
        return dp[m][m]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0808_SoupServings_Approach2.py`](./Solution0808_SoupServings_Approach2.py)

```python
class Solution0808_SoupServings_Approach2:
    def soupServings(self, n: int) -> float:
        m = ceil(n / 25)
        dp = collections.defaultdict(dict)

        def calculate_dp(i: int, j: int) -> float:
            if i <= 0 and j <= 0:
                return 0.5
            if i <= 0:
                return 1.0
            if j <= 0:
                return 0.0
            if i in dp and j in dp[i]:
                return dp[i][j]

            dp[i][j] = (
                calculate_dp(i - 4, j)
                + calculate_dp(i - 3, j - 1)
                + calculate_dp(i - 2, j - 2)
                + calculate_dp(i - 1, j - 3)
            ) / 4.0
            return dp[i][j]

        for k in range(1, m + 1):
            if calculate_dp(k, k) > 1 - 1e-5:
                return 1.0
        return calculate_dp(m, m)
```

### 🐍 Python 3: 🔥🚀Easiest💡100% Runtime Beat🏆|🧩Optimal Soup Servings Probability🎯|Smart DP + Large-N Shortcut💡 — [`Solution0808_SoupServings_Approach3.py`](./Solution0808_SoupServings_Approach3.py)

#### 📝 Explanation

**🥣 LeetCode 808 – Soup Servings | 100% Runtime | Java**

---

**💡 Intuition**

We have two soups — A and B — each starting with `n` mL.
At every step, one of four serving operations is chosen at random:

1. Pour **100 mL from A**, **0 mL from B**
2. Pour **75 mL from A**, **25 mL from B**
3. Pour **50 mL from A**, **50 mL from B**
4. Pour **25 mL from A**, **75 mL from B**

The process stops when either soup is empty.
We want:
- Probability that **A finishes first**
- Plus **half** the probability that **A and B finish at the same time**

---

**🧠 Key Observations**

1. **Unit Conversion**
   - All serving amounts are multiples of 25 mL.
   - We can scale down the problem by dividing `n` by 25.
     Example: `n = 50` → `m = 2` units of 25 mL each.

2. **Base Cases**
   - **A ≤ 0 and B ≤ 0** → Both empty → return **0.5**
   - **A ≤ 0 and B > 0** → A empty first → return **1.0**
   - **B ≤ 0 and A > 0** → B empty first → return **0.0**

3. **Large n Optimization**
   - For large `n`, the probability approaches 1.0 quickly.
   - We can safely return **1.0** if `n > 5000` without losing accuracy (`error < 1e-5`).

4. **Memoization**
   - We avoid recalculating states `(a, b)` by storing results in a `Double[][] dp`.

---

**🚀 Approach**

1. **Convert n to units** of 25 mL:  m = ceil(n / 25)
2. **Use DFS with memoization** to recursively compute probabilities.
3. For each state `(a, b)`:
- Explore the four possible serving operations.
- Each operation has **equal probability (0.25)**.
- Recursively compute the probability for the next state.
4. Store the result in `dp[a][b]` to reuse later.

---

**📝 Example**

**Input**

`n = 50` → `m = 2`

**Step-by-step**

Possible **first moves**:
1. `(A=0, B=2)` → A empty first → probability **1.0**
2. `(A=-1, B=1)` → A empty first → probability **1.0**
3. `(A=0, B=0)` → Both empty → probability **0.5**
4. `(A=1, B=-1)` → B empty first → probability **0.0**

Final probability:0.25 × (1.0 + 1.0 + 0.5 + 0.0) = 0.625

---

**⏳ Complexity**

- **Time Complexity:**
  \( O(m^2) \) where \( m = \lceil n / 25 \rceil \)
  (Each state `(a,b)` computed once.)

- **Space Complexity:**
  \( O(m^2) \) for memoization table.

---

_Explanation source: [original post](https://leetcode.com/problems/soup-servings/solutions/7056228/)_

```python
from functools import lru_cache
import math

class Solution0808_SoupServings_Approach3:
    def soupServings(self, n: int) -> float:
        if n > 5000:
            return 1.0
        units = math.ceil(n / 25)

        @lru_cache(None)
        def calc_prob(soupA, soupB):
            if soupA <= 0 and soupB <= 0:
                return 0.5
            if soupA <= 0:
                return 1.0
            if soupB <= 0:
                return 0.0
            return 0.25 * (
                calc_prob(soupA - 4, soupB) +
                calc_prob(soupA - 3, soupB - 1) +
                calc_prob(soupA - 2, soupB - 2) +
                calc_prob(soupA - 1, soupB - 3)
            )

        return calc_prob(units, units)
```
