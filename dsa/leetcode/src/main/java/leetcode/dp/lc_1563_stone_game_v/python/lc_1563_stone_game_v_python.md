[← Back to Dynamic Programming](../../README.md)

# 🧩 #1563 — Stone Game V (Python)

## 📖 Problem Statement

There are several stones **arranged in a row** , and each stone has an associated value which is an integer given in the array `stoneValue`.

In each round of the game, Alice divides the row into **two non-empty rows** (i.e. left row and right row), then Bob calculates the value of each row which is the sum of the values of all the stones in this row. Bob throws away the row which has the maximum value, and Alice's score increases by the value of the remaining row. If the value of the two rows are equal, Bob lets Alice decide which row will be thrown away. The next round starts with the remaining row.

The game ends when there is only **one stone remaining**. Alice's score is initially **zero**.

Return _the maximum score that Alice can obtain_.

**Example 1:**
    
    
    **Input:** stoneValue = [6,2,3,4,5,5]
    **Output:** 18
    **Explanation:** In the first round, Alice divides the row to [6,2,3], [4,5,5]. The left row has the value 11 and the right row has value 14. Bob throws away the right row and Alice's score is now 11.
    In the second round Alice divides the row to [6], [2,3]. This time Bob throws away the left row and Alice's score becomes 16 (11 + 5).
    The last round Alice has only one choice to divide the row which is [2], [3]. Bob throws away the right row and Alice's score is now 18 (16 + 2). The game ends because only one stone is remaining in the row.
    

**Example 2:**
    
    
    **Input:** stoneValue = [7,7,7,7,7,7,7]
    **Output:** 28
    

**Example 3:**
    
    
    **Input:** stoneValue = [4]
    **Output:** 0
    

**Constraints:**

  * `1 <= stoneValue.length <= 500`
  * `1 <= stoneValue[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1563_StoneGameV_Approach1_test.py`](../../../../../../test/python/dp/lc_1563_stone_game_v/Solution1563_StoneGameV_Approach1_test.py) · [`Solution1563_StoneGameV_Approach2_test.py`](../../../../../../test/python/dp/lc_1563_stone_game_v/Solution1563_StoneGameV_Approach2_test.py) · [`Solution1563_StoneGameV_Approach3_test.py`](../../../../../../test/python/dp/lc_1563_stone_game_v/Solution1563_StoneGameV_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1563_StoneGameV_Approach1.py`](./Solution1563_StoneGameV_Approach1.py)

```python
class Solution1563_StoneGameV_Approach1:
    def stoneGameV(self, stoneValue: List[int]) -> int:
        @lru_cache(None)
        def dfs(left: int, right: int) -> int:
            if left == right:
                return 0

            total = sum(stoneValue[left : right + 1])
            suml = ans = 0
            for i in range(left, right):
                suml += stoneValue[i]
                sumr = total - suml
                if suml < sumr:
                    ans = max(ans, dfs(left, i) + suml)
                elif suml > sumr:
                    ans = max(ans, dfs(i + 1, right) + sumr)
                else:
                    ans = max(ans, max(dfs(left, i), dfs(i + 1, right)) + suml)
            return ans

        n = len(stoneValue)
        return dfs(0, n - 1)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1563_StoneGameV_Approach2.py`](./Solution1563_StoneGameV_Approach2.py)

```python
class Solution1563_StoneGameV_Approach2:
    def stoneGameV(self, stoneValue: List[int]) -> int:
        n = len(stoneValue)
        f = [[0] * n for _ in range(n)]
        maxl = [[0] * n for _ in range(n)]
        maxr = [[0] * n for _ in range(n)]

        for left in range(n - 1, -1, -1):
            maxl[left][left] = maxr[left][left] = stoneValue[left]
            total = stoneValue[left]
            suml = 0
            i = left - 1
            for right in range(left + 1, n):
                total += stoneValue[right]
                while i + 1 < right and (suml + stoneValue[i + 1]) * 2 <= total:
                    suml += stoneValue[i + 1]
                    i += 1
                if left <= i:
                    f[left][right] = max(f[left][right], maxl[left][i])
                if i + 1 < right:
                    f[left][right] = max(f[left][right], maxr[i + 2][right])
                if suml * 2 == total:
                    f[left][right] = max(f[left][right], maxr[i + 1][right])
                maxl[left][right] = max(
                    maxl[left][right - 1], total + f[left][right]
                )
                maxr[left][right] = max(
                    maxr[left + 1][right], total + f[left][right]
                )

        return f[0][n - 1]
```

### 🐍 Python 3: God is Great 435 — [`Solution1563_StoneGameV_Approach3.py`](./Solution1563_StoneGameV_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/stone-game-v/solutions/8466410/)_

```python
class Solution1563_StoneGameV_Approach3:
    def stoneGameV(self, stoneValue: List[int]) -> int:
        ps = [0] + list(accumulate(stoneValue))
        @cache
        def dp(l: int, r: int) -> int:
            if l == r: return 0
            res = 0
            for i in range(l + 1, r + 1):
                left_sum, right_sum = ps[i] - ps[l], ps[r + 1] - ps[i]
                if left_sum > right_sum: res = max(res, dp(i, r) + right_sum)
                elif left_sum < right_sum: res = max(res, dp(l, i - 1) + left_sum)
                else: res = max(res, dp(l, i - 1) + left_sum, dp(i, r) + right_sum)
            return res

        return dp(0, len(stoneValue) - 1)
```
