[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #319 — Bulb Switcher (Python)

## 📖 Problem Statement

There are `n` bulbs that are initially off. You first turn on all the bulbs, then you turn off every second bulb.

On the third round, you toggle every third bulb (turning on if it's off or turning off if it's on). For the `i^th` round, you toggle every `i` bulb. For the `n^th` round, you only toggle the last bulb.

Return _the number of bulbs that are on after`n` rounds_.

**Example 1:**

![](../java/images/lc_0319_bulb_switcher_img1.jpg)
    
    
    **Input:** n = 3
    **Output:** 1
    **Explanation:** At first, the three bulbs are [off, off, off].
    After the first round, the three bulbs are [on, on, on].
    After the second round, the three bulbs are [on, off, on].
    After the third round, the three bulbs are [on, off, off]. 
    So you should return 1 because there is only one bulb is on.

**Example 2:**
    
    
    **Input:** n = 0
    **Output:** 0
    

**Example 3:**
    
    
    **Input:** n = 1
    **Output:** 1
    

**Constraints:**

  * `0 <= n <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0319_BulbSwitcher_test.py`](../../../../../../test/python/math_bits/lc_0319_bulb_switcher/Solution0319_BulbSwitcher_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0319_BulbSwitcher.py`](./Solution0319_BulbSwitcher.py)

```python
class Solution0319_BulbSwitcher:
    def bulbSwitch(self, n: int) -> int:
        return int(sqrt(n))
```
