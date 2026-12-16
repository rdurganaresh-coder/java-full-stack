<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2280 — Minimum Lines to Represent a Line Chart

### *Bit Manipulation & Math · Array, Math, Geometry, Sorting, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2280** | 🟡 Medium | Array, Math, Geometry, Sorting, Number Theory | [`Solution2280_MinimumLinesToRepresentALineChart.java`](./Solution2280_MinimumLinesToRepresentALineChart.java) | [Open Problem](https://leetcode.com/problems/minimum-lines-to-represent-a-line-chart/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `stockPrices` where `stockPrices[i] = [day_i, price_i]` indicates the price of the stock on day `day_i` is `price_i`. A **line chart** is created from the array by plotting the points on an XY plane with the X-axis representing the day and the Y-axis representing the price and connecting adjacent points. One such example is shown below:

![](./images/lc_2280_minimum_lines_to_represent_a_line_chart_img1.png)

Return _the**minimum number of lines** needed to represent the line chart_.

**Example 1:**

![](./images/lc_2280_minimum_lines_to_represent_a_line_chart_img2.png)
    
    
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

![](./images/lc_2280_minimum_lines_to_represent_a_line_chart_img3.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2280_MinimumLinesToRepresentALineChart.java`](./Solution2280_MinimumLinesToRepresentALineChart.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Applying the slope formula:
the slopes of parallel lines are equal. Note that two lines are parallel if their slopes are equal and they have different y-intercepts. In other words, perpendicular slopes are negative reciprocals of each other.
(y2 - y1)/(x2-x1) = (y4 - y3)/(x4-x3)

Let dy = y2 - y1
Let dx = x2 - x1

Let dy1 = y4 - y3
Let dx1 = x4 - x3

Now just check
(dx1*dy != dx*dy1)  if they are not equal then lines++

and keep modifying there dx and dy
dy = dy1
dx = dx1

// code
class Solution {
    public int minimumLines(int[][] stockPrices) {

        int n = stockPrices.length;
        if(n == 1 || n == 2) return n - 1;

        Arrays.sort(stockPrices,(a,b) ->{
              return a[0] - b[0];
        });

        int x2 = stockPrices[1][0];
        int x1 = stockPrices[0][0];

        int y2 = stockPrices[1][1];
        int y1 = stockPrices[0][1];

        int dx = x2 - x1;
        int dy = y2 - y1;

        int lines = 1;

        for(int i=2;i<n;i++){

            int x4 = stockPrices[i][0];
            int x3 = stockPrices[i-1][0];

            int y4 = stockPrices[i][1];
            int y3 = stockPrices[i-1][1];

            int dx1 = (x4 - x3);
            int dy1 = (y4 - y3);

            if(dx1*dy != dx*dy1) lines++;
            dy = dy1;
            dx = dx1;
        }
        return lines;
    }
}

_Explanation source: [original post](https://leetcode.com/problems/minimum-lines-to-represent-a-line-chart/solutions/2063469/)_

```java
import java.util.*;

public class Solution2280_MinimumLinesToRepresentALineChart {
    public int minimumLines(int[][] stockPrices) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2280_MinimumLinesToRepresentALineChartTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2280_minimum_lines_to_represent_a_line_chart/java/Solution2280_MinimumLinesToRepresentALineChartTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
