[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1518 — Water Bottles (Python)

## 📖 Problem Statement

There are `numBottles` water bottles that are initially full of water. You can exchange `numExchange` empty water bottles from the market with one full water bottle.

The operation of drinking a full water bottle turns it into an empty bottle.

Given the two integers `numBottles` and `numExchange`, return _the**maximum** number of water bottles you can drink_.

**Example 1:**

![](../java/images/lc_1518_water_bottles_img1.png)
    
    
    **Input:** numBottles = 9, numExchange = 3
    **Output:** 13
    **Explanation:** You can exchange 3 empty bottles to get 1 full water bottle.
    Number of water bottles you can drink: 9 + 3 + 1 = 13.
    

**Example 2:**

![](../java/images/lc_1518_water_bottles_img2.png)
    
    
    **Input:** numBottles = 15, numExchange = 4
    **Output:** 19
    **Explanation:** You can exchange 4 empty bottles to get 1 full water bottle. 
    Number of water bottles you can drink: 15 + 3 + 1 = 19.
    

**Constraints:**

  * `1 <= numBottles <= 100`
  * `2 <= numExchange <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1518_WaterBottles_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1518_water_bottles/Solution1518_WaterBottles_Approach1_test.py) · [`Solution1518_WaterBottles_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1518_water_bottles/Solution1518_WaterBottles_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1518_WaterBottles_Approach1.py`](./Solution1518_WaterBottles_Approach1.py)

```python
class Solution1518_WaterBottles_Approach1:
    def numWaterBottles(self, numBottles: int, numExchange: int) -> int:
        consumed_bottles = 0

        while numBottles >= numExchange:
            # Consume numExchange full bottles.
            consumed_bottles += numExchange
            numBottles -= numExchange

            # Exchange them for one full bottle.
            numBottles += 1

        # Consume the remaining numBottles (less than numExchange).
        return consumed_bottles + numBottles
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1518_WaterBottles_Approach2.py`](./Solution1518_WaterBottles_Approach2.py)

```python
class Solution1518_WaterBottles_Approach2:
    def numWaterBottles(self, numBottles: int, numExchange: int) -> int:
        consumed_bottles = 0

        while numBottles >= numExchange:
            # Maximum number of times we can consume numExchange
            # number of bottles using numBottles.
            K = numBottles // numExchange

            consumed_bottles += numExchange * K
            numBottles -= numExchange * K

            numBottles += K

        return consumed_bottles + numBottles
```
