[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #672 — Bulb Switcher II (Python)

## 📖 Problem Statement

There is a room with `n` bulbs labeled from `1` to `n` that all are turned on initially, and **four buttons** on the wall. Each of the four buttons has a different functionality where:

  * **Button 1:** Flips the status of all the bulbs.
  * **Button 2:** Flips the status of all the bulbs with even labels (i.e., `2, 4, ...`).
  * **Button 3:** Flips the status of all the bulbs with odd labels (i.e., `1, 3, ...`).
  * **Button 4:** Flips the status of all the bulbs with a label `j = 3k + 1` where `k = 0, 1, 2, ...` (i.e., `1, 4, 7, 10, ...`).



You must make **exactly** `presses` button presses in total. For each press, you may pick **any** of the four buttons to press.

Given the two integers `n` and `presses`, return _the number of**different possible statuses** after performing all _`presses` _button presses_.

**Example 1:**
    
    
    **Input:** n = 1, presses = 1
    **Output:** 2
    **Explanation:** Status can be:
    - [off] by pressing button 1
    - [on] by pressing button 2
    

**Example 2:**
    
    
    **Input:** n = 2, presses = 1
    **Output:** 3
    **Explanation:** Status can be:
    - [off, off] by pressing button 1
    - [on, off] by pressing button 2
    - [off, on] by pressing button 3
    

**Example 3:**
    
    
    **Input:** n = 3, presses = 1
    **Output:** 4
    **Explanation:** Status can be:
    - [off, off, off] by pressing button 1
    - [on, off, on] by pressing button 2
    - [off, on, off] by pressing button 3
    - [off, on, on] by pressing button 4
    

**Constraints:**

  * `1 <= n <= 1000`
  * `0 <= presses <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0672_BulbSwitcherIi_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0672_bulb_switcher_ii/Solution0672_BulbSwitcherIi_Approach1_test.py) · [`Solution0672_BulbSwitcherIi_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0672_bulb_switcher_ii/Solution0672_BulbSwitcherIi_Approach2_test.py) · [`Solution0672_BulbSwitcherIi_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0672_bulb_switcher_ii/Solution0672_BulbSwitcherIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0672_BulbSwitcherIi_Approach1.py`](./Solution0672_BulbSwitcherIi_Approach1.py)

```python
class Solution0672_BulbSwitcherIi_Approach1:
    def flipLights(self, n: int, presses: int) -> int:
        seen = set()
        for cand in itertools.product((0, 1), repeat = 4):
            if sum(cand) % 2 == presses % 2 and sum(cand) <= presses:
                A = []
                for i in range(min(n, 3)):
                    light = 1
                    light ^= cand[0]
                    light ^= cand[1] and i % 2
                    light ^= cand[2] and i % 2 == 0
                    light ^= cand[3] and i % 3 == 0
                    A.append(light)
                seen.add(tuple(A))

        return len(seen)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0672_BulbSwitcherIi_Approach2.py`](./Solution0672_BulbSwitcherIi_Approach2.py)

```python
class Solution0672_BulbSwitcherIi_Approach2(object):
    def flipLights(self, n, m):
        n = min(n, 3)
        if m == 0: return 1
        if m == 1: return [2, 3, 4][n-1]
        if m == 2: return [2, 4, 7][n-1]
        return [2, 4, 8][n-1]
```

### 🐍 Python 3: O(1) REALLY EASY SOLUTION PYTHON. STRAIGHT FORWARD ANSWER — [`Solution0672_BulbSwitcherIi_Approach3.py`](./Solution0672_BulbSwitcherIi_Approach3.py)

#### 📝 Explanation

**Approach**

Just Brute Force it

**Complexity**

O(1)

_Explanation source: [original post](https://leetcode.com/problems/bulb-switcher-ii/solutions/8087013/)_

```python
class Solution0672_BulbSwitcherIi_Approach3:
    def flipLights(self, n: int, m: int) -> int:
        if m == 0:
            return 1
        if n == 1:
            return 2
        if n == 2 and m == 1:
            return 3
        if n == 2 or m == 1:
            return 4
        if m == 2:
            return 7
        return 8
```
