[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #335 — Self Crossing (Python)

## 📖 Problem Statement

You are given an array of integers `distance`.

You start at the point `(0, 0)` on an **X-Y plane,** and you move `distance[0]` meters to the north, then `distance[1]` meters to the west, `distance[2]` meters to the south, `distance[3]` meters to the east, and so on. In other words, after each move, your direction changes counter-clockwise.

Return `true` _if your path crosses itself or_`false` _if it does not_.

**Example 1:**

![](../java/images/lc_0335_self_crossing_img1.jpg)
    
    
    **Input:** distance = [2,1,1,2]
    **Output:** true
    **Explanation:** The path crosses itself at the point (0, 1).
    

**Example 2:**

![](../java/images/lc_0335_self_crossing_img2.jpg)
    
    
    **Input:** distance = [1,2,3,4]
    **Output:** false
    **Explanation:** The path does not cross itself at any point.
    

**Example 3:**

![](../java/images/lc_0335_self_crossing_img3.jpg)
    
    
    **Input:** distance = [1,1,1,2,1]
    **Output:** true
    **Explanation:** The path crosses itself at the point (0, 0).
    

**Constraints:**

  * `1 <= distance.length <= 10^5`
  * `1 <= distance[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0335_SelfCrossing_test.py`](../../../../../../test/python/math_bits/lc_0335_self_crossing/Solution0335_SelfCrossing_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution0335_SelfCrossing.py`](./Solution0335_SelfCrossing.py)

```python
class Solution0335_SelfCrossing:
    def isSelfCrossing(self, distance: list[int]) -> bool:
        for i in range(3, len(distance)):
            #curr line crosses line 3 steps ahead
            if distance[i] >= distance[i - 2] and distance[i - 1] <= distance[i - 3]:
                return True
            #curr line meets line 4 steps ahead
            if i >= 4:
                if distance[i - 1] == distance[i - 3] and distance[i] + distance[i - 4] >= distance[i - 2]:
                    return True
            #curr line crosses line 5 steps ahead
            if i >= 5:
                if (distance[i - 2] > distance[i - 4] and
                    distance[i] >= distance[i - 2] - distance[i - 4] and
                    distance[i - 1] >= distance[i - 3] - distance[i - 5] and
                    distance[i - 1] <= distance[i - 3]):
                    return True
        return False
```
