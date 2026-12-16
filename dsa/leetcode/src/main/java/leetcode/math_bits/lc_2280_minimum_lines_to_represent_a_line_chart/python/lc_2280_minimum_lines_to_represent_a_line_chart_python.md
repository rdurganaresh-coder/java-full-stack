[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2280 — Minimum Lines to Represent a Line Chart (Python)

## 📖 Problem Statement

You are given a 2D integer array `stockPrices` where `stockPrices[i] = [day_i, price_i]` indicates the price of the stock on day `day_i` is `price_i`. A **line chart** is created from the array by plotting the points on an XY plane with the X-axis representing the day and the Y-axis representing the price and connecting adjacent points. One such example is shown below:

![](../java/images/lc_2280_minimum_lines_to_represent_a_line_chart_img1.png)

Return _the**minimum number of lines** needed to represent the line chart_.

**Example 1:**

![](../java/images/lc_2280_minimum_lines_to_represent_a_line_chart_img2.png)
    
    
    **Input:** stockPrices = [[1,7],[2,6],[3,5],[4,4],[5,4],[6,3],[7,2],[8,1]]
    **Output:** 3
    **Explanation:**
    The diagram above represents the input, with the X-axis representing the day and Y-axis representing the price.
    The following 3 lines can be drawn to represent the line chart:
    - Line 1 (in red) from (1,7) to (4,4) passing through (1,7), (2,6), (3,5), and (4,4).
    - Line 2 (in blue) from (4,4) to (5,4).
    - Line 3 (in green) from (5,4) to (8,1) passing through (5,4), (6,3), (7,2), and (8,1).
    It can be shown that it is not possible to represent the line chart using less than 3 lines.
    

**Example 2:**

![](../java/images/lc_2280_minimum_lines_to_represent_a_line_chart_img3.png)
    
    
    **Input:** stockPrices = [[3,4],[1,2],[7,8],[2,3]]
    **Output:** 1
    **Explanation:**
    As shown in the diagram above, the line chart can be represented with a single line.
    

**Constraints:**

  * `1 <= stockPrices.length <= 10^5`
  * `stockPrices[i].length == 2`
  * `1 <= day_i, price_i <= 10^9`
  * All `day_i` are **distinct**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2280_MinimumLinesToRepresentALineChart_test.py`](../../../../../../test/python/math_bits/lc_2280_minimum_lines_to_represent_a_line_chart/Solution2280_MinimumLinesToRepresentALineChart_test.py)

### 🐍 Python 1: 🚀 Optimized Spline Derivative Analysis — [`Solution2280_MinimumLinesToRepresentALineChart.py`](./Solution2280_MinimumLinesToRepresentALineChart.py)

#### 📝 Explanation

**Intuition**

In high-frequency trading or stock analysis, precision is everything. Most solutions for the **Minimum Lines to Represent a Line Chart** fail due to floating-point inaccuracies or slow iteration. We solve this by treating the chart as a **Degree-1 Piecewise Linear Spline**.

**The Mathematical "Normal Form": Knot Detection**

A line segment change only occurs at a "knot" where the slope of the spline changes. In calculus terms, we are looking for points where the **first derivative is discontinuous**.

To maintain **100% integer precision**, we avoid division entirely. Instead of comparing $\frac{dy_1}{dx_1} \neq \frac{dy_2}{dx_2}$, we use the **Cross-Product Property**:
$$dy_i \cdot dx_{i-1} \neq dy_{i-1} \cdot dx_i$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-lines-to-represent-a-line-chart/solutions/7601333/)_

```python
import numpy as np

class Solution2280_MinimumLinesToRepresentALineChart:
    def minimumLines(self, stockPrices: List[List[int]]) -> int:
        n = len(stockPrices)
        if n <= 1: return 0

        # 1. Sort by Day (The independent variable)
        # Standardize the input for spline analysis
        stockPrices.sort()
        pts = np.array(stockPrices, dtype=np.int64)

        # 2. Vectorized Difference (First Derivative)
        # Get dx and dy for every segment in one operation
        diffs = np.diff(pts, axis=0)
        dx = diffs[:, 0]
        dy = diffs[:, 1]

        if len(dx) == 1: return 1

        # 3. Vectorized Slope Transition Detection
        # We compare dy[i]*dx[i-1] with dy[i-1]*dx[i]
        # To do this without a loop, we align the 'current' and 'previous' vectors
        left_side = dy[1:] * dx[:-1]
        right_side = dy[:-1] * dx[1:]

        # 4. Sum the Boolean Discontinuities
        # A change in slope (knot point) occurs where left_side != right_side
        # We add 1 for the very first segment that always exists
        return int(np.sum(left_side != right_side) + 1)
```
