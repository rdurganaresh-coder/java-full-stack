[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3100 — Water Bottles II (Python)

## 📖 Problem Statement

You are given two integers `numBottles` and `numExchange`.

`numBottles` represents the number of full water bottles that you initially have. In one operation, you can perform one of the following operations:

  * Drink any number of full water bottles turning them into empty bottles.
  * Exchange `numExchange` empty bottles with one full water bottle. Then, increase `numExchange` by one.



Note that you cannot exchange multiple batches of empty bottles for the same value of `numExchange`. For example, if `numBottles == 3` and `numExchange == 1`, you cannot exchange `3` empty water bottles for `3` full bottles.

Return _the**maximum** number of water bottles you can drink_.

**Example 1:**

![](../java/images/lc_3100_water_bottles_ii_img1.png)
    
    
    **Input:** numBottles = 13, numExchange = 6
    **Output:** 15
    **Explanation:** The table above shows the number of full water bottles, empty water bottles, the value of numExchange, and the number of bottles drunk.
    

**Example 2:**

![](../java/images/lc_3100_water_bottles_ii_img2.png)
    
    
    **Input:** numBottles = 10, numExchange = 3
    **Output:** 13
    **Explanation:** The table above shows the number of full water bottles, empty water bottles, the value of numExchange, and the number of bottles drunk.
    

**Constraints:**

  * `1 <= numBottles <= 100 `
  * `1 <= numExchange <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3100_WaterBottlesIi_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3100_water_bottles_ii/Solution3100_WaterBottlesIi_Approach1_test.py) · [`Solution3100_WaterBottlesIi_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3100_water_bottles_ii/Solution3100_WaterBottlesIi_Approach2_test.py) · [`Solution3100_WaterBottlesIi_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3100_water_bottles_ii/Solution3100_WaterBottlesIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3100_WaterBottlesIi_Approach1.py`](./Solution3100_WaterBottlesIi_Approach1.py)

```python
class Solution3100_WaterBottlesIi_Approach1:
    def maxBottlesDrunk(self, numBottles: int, numExchange: int) -> int:
        ans = numBottles
        empty = numBottles
        while empty >= numExchange:
            ans += 1
            empty -= numExchange - 1
            numExchange += 1
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3100_WaterBottlesIi_Approach2.py`](./Solution3100_WaterBottlesIi_Approach2.py)

```python
class Solution3100_WaterBottlesIi_Approach2:
    def maxBottlesDrunk(self, numBottles: int, numExchange: int) -> int:
        a = 1
        b = 2 * numExchange - 3
        c = -2 * numBottles
        delta = b * b - 4 * a * c
        t = math.ceil((-b + math.sqrt(delta)) / (2 * a))
        return numBottles + t - 1
```

### 🐍 Python 3: Easy Solution || Beats 100% || JAVA,C++,PYTHON — [`Solution3100_WaterBottlesIi_Approach3.py`](./Solution3100_WaterBottlesIi_Approach3.py)

#### 📝 Explanation

**Intuition**

Unlike the standard problem where the exchange rate is fixed, here the exchange rate **increases by 1 after each exchange**.
So, every time you manage to exchange, the next exchange becomes harder.
We simulate the process step by step.

---

**Approach**

1. Start with `numBottles` bottles and drink them all.
2. Keep a count `emptyBottles` for empty bottles.
3. While you have enough empties for the current exchange rate:
   - Subtract `numExchange` empties.
   - Increment `numExchange` (next exchange harder).
   - Increment `bottleDrunk` (you got a new bottle to drink).
   - Add 1 empty bottle back.
4. Stop when you cannot exchange anymore.

---

**Complexity**

- **Time Complexity:** `O(bottleDrunk)` (each loop iteration drinks one more bottle).
- **Space Complexity:** `O(1)` (only counters).

---

_Explanation source: [original post](https://leetcode.com/problems/water-bottles-ii/solutions/7241408/)_

```python
class Solution3100_WaterBottlesIi_Approach3:
    def maxBottlesDrunk(self, numBottles: int, numExchange: int) -> int:
        bottleDrunk = numBottles
        emptyBottles = numBottles

        while emptyBottles >= numExchange:
            emptyBottles -= numExchange
            numExchange += 1
            bottleDrunk += 1
            emptyBottles += 1
        return bottleDrunk
```
