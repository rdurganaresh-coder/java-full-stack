[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3443 — Maximum Manhattan Distance After K Changes (Python)

## 📖 Problem Statement

You are given a string `s` consisting of the characters `'N'`, `'S'`, `'E'`, and `'W'`, where `s[i]` indicates movements in an infinite grid:

  * `'N'` : Move north by 1 unit.
  * `'S'` : Move south by 1 unit.
  * `'E'` : Move east by 1 unit.
  * `'W'` : Move west by 1 unit.



Initially, you are at the origin `(0, 0)`. You can change **at most** `k` characters to any of the four directions.

Find the **maximum** **Manhattan distance** from the origin that can be achieved **at any time** while performing the movements **in order**.

The **Manhattan Distance** between two cells `(x_i, y_i)` and `(x_j, y_j)` is `|x_i - x_j| + |y_i - y_j|`. 

**Example 1:**

**Input:** s = "NWSE", k = 1

**Output:** 3

**Explanation:**

Change `s[2]` from `'S'` to `'N'`. The string `s` becomes `"NWNE"`.

Movement | Position (x, y) | Manhattan Distance | Maximum  
---|---|---|---  
s[0] == 'N' | (0, 1) | 0 + 1 = 1 | 1  
s[1] == 'W' | (-1, 1) | 1 + 1 = 2 | 2  
s[2] == 'N' | (-1, 2) | 1 + 2 = 3 | 3  
s[3] == 'E' | (0, 2) | 0 + 2 = 2 | 3  
  
The maximum Manhattan distance from the origin that can be achieved is 3. Hence, 3 is the output.

**Example 2:**

**Input:** s = "NSWWEW", k = 3

**Output:** 6

**Explanation:**

Change `s[1]` from `'S'` to `'N'`, and `s[4]` from `'E'` to `'W'`. The string `s` becomes `"NNWWWW"`.

The maximum Manhattan distance from the origin that can be achieved is 6. Hence, 6 is the output.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `0 <= k <= s.length`
  * `s` consists of only `'N'`, `'S'`, `'E'`, and `'W'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3443_maximum_manhattan_distance_after_k_changes/Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1_test.py) · [`Solution3443_MaximumManhattanDistanceAfterKChanges_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3443_maximum_manhattan_distance_after_k_changes/Solution3443_MaximumManhattanDistanceAfterKChanges_Approach2_test.py) · [`Solution3443_MaximumManhattanDistanceAfterKChanges_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3443_maximum_manhattan_distance_after_k_changes/Solution3443_MaximumManhattanDistanceAfterKChanges_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1.py`](./Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1.py)

```python
class Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1:
    def maxDistance(self, s: str, k: int) -> int:
        ans = 0
        north = south = east = west = 0
        for it in s:
            if it == "N":
                north += 1
            elif it == "S":
                south += 1
            elif it == "E":
                east += 1
            elif it == "W":
                west += 1
            times1 = min(north, south, k)  # modification times for N and S
            times2 = min(
                east, west, k - times1
            )  # modification times for E and W
            ans = max(
                ans,
                self.count(north, south, times1)
                + self.count(east, west, times2),
            )
        return ans

    def count(self, drt1: int, drt2: int, times: int) -> int:
        return (
            abs(drt1 - drt2) + times * 2
        )  # Calculate modified Manhattan distance
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3443_MaximumManhattanDistanceAfterKChanges_Approach2.py`](./Solution3443_MaximumManhattanDistanceAfterKChanges_Approach2.py)

```python
class Solution3443_MaximumManhattanDistanceAfterKChanges_Approach2:
    def maxDistance(self, s: str, k: int) -> int:
        latitude = 0
        longitude = 0
        ans = 0
        n = len(s)
        for i in range(n):
            if s[i] == "N":
                latitude += 1
            elif s[i] == "S":
                latitude -= 1
            elif s[i] == "E":
                longitude += 1
            elif s[i] == "W":
                longitude -= 1
            ans = max(ans, min(abs(latitude) + abs(longitude) + k * 2, i + 1))
        return ans
```

### 🐍 Python 3: Diagonals — [`Solution3443_MaximumManhattanDistanceAfterKChanges_Approach3.py`](./Solution3443_MaximumManhattanDistanceAfterKChanges_Approach3.py)

#### 📝 Explanation

We can achieve the maximum Manhattan distance if our moves are either "NE", "NW", "SE" or "SW".

So, for each diagonal direction, we explore the path while flipping opposite moves up to `k` times.

> For example, if our direction is "NW", we flip "S" and "E" moves.

Alternatively, as suggested by [Aditya Agrawal](https://leetcode.com/u/adityaaagrawal489/), we can do this in one pass by "extending" the current directions by up to `2 * k`.

See the C++ solution for the detail.

_Explanation source: [original post](https://leetcode.com/problems/maximum-manhattan-distance-after-k-changes/solutions/6360032/)_

```python
class Solution3443_MaximumManhattanDistanceAfterKChanges_Approach3:
    def maxDistance(self, s: str, k: int) -> int:
        res = 0
        for diag in [{"N", "E"}, {"N", "W"}, {"S", "E"}, {"S", "W"}]:
            kk, dist = k, 0
            for ch in s:
                if ch in diag or kk:
                    dist += 1
                    kk -= ch not in diag
                else:
                    dist -= 1
                res = max(res, dist)
        return res
```
