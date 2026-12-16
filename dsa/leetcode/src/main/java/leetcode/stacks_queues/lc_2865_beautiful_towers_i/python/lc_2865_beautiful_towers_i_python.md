[← Back to Stacks & Queues](../../README.md)

# 🧩 #2865 — Beautiful Towers I (Python)

## 📖 Problem Statement

You are given an array `heights` of `n` integers representing the number of bricks in `n` consecutive towers. Your task is to remove some bricks to form a **mountain-shaped** tower arrangement. In this arrangement, the tower heights are non-decreasing, reaching a maximum peak value with one or multiple consecutive towers and then non-increasing.

Return the **maximum possible sum** of heights of a mountain-shaped tower arrangement.

**Example 1:**

**Input:** heights = [5,3,4,1,1]

**Output:** 13

**Explanation:**

We remove some bricks to make `heights = [5,3,3,1,1]`, the peak is at index 0.

**Example 2:**

**Input:** heights = [6,5,3,9,2,7]

**Output:** 22

**Explanation:**

We remove some bricks to make `heights = [3,3,3,9,2,2]`, the peak is at index 3.

**Example 3:**

**Input:** heights = [3,2,5,5,2,3]

**Output:** 18

**Explanation:**

We remove some bricks to make `heights = [2,2,5,5,2,2]`, the peak is at index 2 or 3.

**Constraints:**

  * `1 <= n == heights.length <= 10^3`
  * `1 <= heights[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2865_BeautifulTowersI_test.py`](../../../../../../test/python/stacks_queues/lc_2865_beautiful_towers_i/Solution2865_BeautifulTowersI_test.py)

### 🐍 Python 1: 🏗️ Beautiful Towers | How to form Mountains/Towers Efficiently | Monotonic Stack |  — [`Solution2865_BeautifulTowersI.py`](./Solution2865_BeautifulTowersI.py)

#### 📝 Explanation

**🤔 Intuition**

Every tower's final height must be part of a **mountain shape**: non-decreasing up to some peak index, then non-increasing. So for **every possible peak index `i`**, we want:
- Max possible sum of a non-decreasing sequence ending at `i` (left side)
- Max possible sum of a non-increasing sequence starting at `i` (right side)

Combine both, subtract `heights[i]` once (counted twice), and take the best over all `i`.

**🛠️ Approach**

1. **Left pass (monotonic increasing stack):** For each `i`, pop all stack indices with `heights[stack.top] > heights[i]` (they'd break non-decreasing order).
   - If stack empty → `left[i] = (i+1) * heights[i]`
   - Else, `j = stack.top()`: `left[i] = left[j] + (i-j) * heights[i]`
2. **Right pass:** Mirror logic to get `right[i]` (non-increasing from `i` to end).
3. **Answer:** `max(left[i] + right[i] - heights[i])` over all `i`.

**🧮 Dry Run**

`heights = [5,3,4,1,1]`

| i | left[i] | right[i] | left+right-h |
|---|---------|----------|--------------|
| 0 | 5       | 13       | **13** ✅ |
| 1 | 6       | 8        | 11 |
| 2 | 10      | 6        | 12 |
| 3 | 4       | 2        | 5 |
| 4 | 5       | 1        | 5 |

👉 Peak at `i=0` → max = **13**, achieved by `[5,3,3,1,1]` ✔️

**⏱️ Complexity**

- **Time:** `O(n)`
- **Space:** `O(n)`

**💻 Code**

**🏔️ Real-World Use Cases of "Mountain/Beautiful Towers" Pattern**

The core idea — **finding an optimal peak with non-decreasing/non-increasing constraints** — appears in:

1. **📊 Stock Trend Analysis** — Detecting a single peak in a price series (buy-low, sell-high with one rise-then-fall pattern).

2. **🏗️ Building/Skyline Optimization** — Designing skylines or terrains where height must rise then fall smoothly (e.g., roller coaster track height constraints, city skyline silhouettes).

3. **📡 Signal Processing** — Finding the best single peak in noisy sensor data (e.g., audio waveform envelope, heart rate monitor peak detection).

4. **🌄 Terrain/Elevation Modeling** — Simulating realistic mountain ranges in games/graphics where elevation must increase then decrease.

5. **📈 Histogram Optimization** — Similar to "Largest Rectangle in Histogram" — monotonic stack technique reused for max-area under constraints.

6. **🚦 Traffic Flow Shaping** — Modeling traffic light timing or speed limits that ramp up then down smoothly across a road segment.

7. **🎮 Game Level Design** — Difficulty curves that increase to a peak challenge, then ease off (pacing design).

8. **🧬 Bioinformatics** — Finding a single peak expression pattern in gene sequence data (rise-then-fall signal in time-series experiments).

_Explanation source: [original post](https://leetcode.com/problems/beautiful-towers-i/solutions/8503251/)_

```python
class Solution2865_BeautifulTowersI:
    def maximumSumOfHeights(self, heights: List[int]) -> int:
        n = len(heights)
        left, right = [0]*n, [0]*n
        stk = []
        for i in range(n):
            while stk and heights[stk[-1]] > heights[i]:
                stk.pop()
            left[i] = (i+1)*heights[i] if not stk else left[stk[-1]] + (i-stk[-1])*heights[i]
            stk.append(i)
        stk = []
        for i in range(n-1, -1, -1):
            while stk and heights[stk[-1]] > heights[i]:
                stk.pop()
            right[i] = (n-i)*heights[i] if not stk else right[stk[-1]] + (stk[-1]-i)*heights[i]
            stk.append(i)
        return max(left[i]+right[i]-heights[i] for i in range(n))
```
