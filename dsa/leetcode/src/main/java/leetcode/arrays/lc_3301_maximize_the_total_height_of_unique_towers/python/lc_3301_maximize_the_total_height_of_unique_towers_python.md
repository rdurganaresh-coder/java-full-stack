[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3301 — Maximize the Total Height of Unique Towers (Python)

## 📖 Problem Statement

You are given an array `maximumHeight`, where `maximumHeight[i]` denotes the **maximum** height the `i^th` tower can be assigned.

Your task is to assign a height to each tower so that:

  1. The height of the `i^th` tower is a positive integer and does not exceed `maximumHeight[i]`.
  2. No two towers have the same height.



Return the **maximum** possible total sum of the tower heights. If it's not possible to assign heights, return `-1`.

**Example 1:**

**Input:** maximumHeight = [2,3,4,3]

**Output:** 10

**Explanation:**

We can assign heights in the following way: `[1, 2, 4, 3]`.

**Example 2:**

**Input:** maximumHeight = [15,10]

**Output:** 25

**Explanation:**

We can assign heights in the following way: `[15, 10]`.

**Example 3:**

**Input:** maximumHeight = [2,2,1]

**Output:** -1

**Explanation:**

It's impossible to assign positive heights to each index so that no two towers have the same height.

**Constraints:**

  * `1 <= maximumHeight.length <= 10^5`
  * `1 <= maximumHeight[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3301_MaximizeTheTotalHeightOfUniqueTowers_test.py`](../../../../../../test/python/arrays/lc_3301_maximize_the_total_height_of_unique_towers/Solution3301_MaximizeTheTotalHeightOfUniqueTowers_test.py)

### 🐍 Python 1: Friendly Code &  ✅Simple Solution beat 100%✅ — [`Solution3301_MaximizeTheTotalHeightOfUniqueTowers.py`](./Solution3301_MaximizeTheTotalHeightOfUniqueTowers.py)

```python
class Solution3301_MaximizeTheTotalHeightOfUniqueTowers:
    def maximumTotalSum(self, maximumHeight: List[int]) -> int:
        maximumHeight.sort(reverse=True)
        now = maximumHeight[0]
        sum = 0
        n = len(maximumHeight)
        for i in range(n):
            now = min(now, maximumHeight[i])
            if now<=0:
                return -1
            sum +=now  
            now-=1

        return sum
```
