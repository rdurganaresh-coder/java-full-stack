<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2285 — Maximum Total Importance of Roads

### *Heaps & Priority Queues · Greedy, Graph Theory, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2285** | 🟡 Medium | Greedy, Graph Theory, Sorting, Heap (Priority Queue) | [`Solution2285_MaximumTotalImportanceOfRoads.java`](./Solution2285_MaximumTotalImportanceOfRoads.java) | [Open Problem](https://leetcode.com/problems/maximum-total-importance-of-roads/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` denoting the number of cities in a country. The cities are numbered from `0` to `n - 1`.

You are also given a 2D integer array `roads` where `roads[i] = [a_i, b_i]` denotes that there exists a **bidirectional** road connecting cities `a_i` and `b_i`.

You need to assign each city with an integer value from `1` to `n`, where each value can only be used **once**. The **importance** of a road is then defined as the **sum** of the values of the two cities it connects.

Return _the**maximum total importance** of all roads possible after assigning the values optimally._

**Example 1:**

![](./images/lc_2285_maximum_total_importance_of_roads_img1.png)
    
    
    **Input:** n = 5, roads = [[0,1],[1,2],[2,3],[0,2],[1,3],[2,4]]
    **Output:** 43
    **Explanation:** The figure above shows the country and the assigned values of [2,4,5,3,1].
    - The road (0,1) has an importance of 2 + 4 = 6.
    - The road (1,2) has an importance of 4 + 5 = 9.
    - The road (2,3) has an importance of 5 + 3 = 8.
    - The road (0,2) has an importance of 2 + 5 = 7.
    - The road (1,3) has an importance of 4 + 3 = 7.
    - The road (2,4) has an importance of 5 + 1 = 6.
    The total importance of all roads is 6 + 9 + 8 + 7 + 7 + 6 = 43.
    It can be shown that we cannot obtain a greater total importance than 43.
    

**Example 2:**

![](./images/lc_2285_maximum_total_importance_of_roads_img2.png)
    
    
    **Input:** n = 5, roads = [[0,3],[2,4],[1,3]]
    **Output:** 20
    **Explanation:** The figure above shows the country and the assigned values of [4,3,2,5,1].
    - The road (0,3) has an importance of 4 + 5 = 9.
    - The road (2,4) has an importance of 2 + 1 = 3.
    - The road (1,3) has an importance of 3 + 5 = 8.
    The total importance of all roads is 9 + 3 + 8 = 20.
    It can be shown that we cannot obtain a greater total importance than 20.
    

**Constraints:**

  * `2 <= n <= 5 * 10^4`
  * `1 <= roads.length <= 5 * 10^4`
  * `roads[i].length == 2`
  * `0 <= a_i, b_i <= n - 1`
  * `a_i != b_i`
  * There are no duplicate roads.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2285_MaximumTotalImportanceOfRoads.java`](./Solution2285_MaximumTotalImportanceOfRoads.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

**If you want a video for this question please write in the comments**

Follow me on Instagram : https://www.instagram.com/divyansh.nishad/

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To maximize the total importance of all roads, the cities with the highest degree (i.e., the cities that are connected to the most other cities) should be assigned the highest values. This ensures that the most frequently used roads contribute the highest possible sums to the total importance.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Calculate Degrees**: First, calculate the degree (number of connections) of each city.
2. **Assign Values**: Sort cities based on their degrees in descending order and assign the highest values to the cities with the highest degrees.
3. **Calculate Importance**: Compute the total importance of the roads based on the assigned values.

**Complexity**

- **Time Complexity**:
  - Calculating degrees takes \\(O(m)\\), where \\(m\\) is the number of roads.
  - Sorting the cities based on degrees takes \\(O(n log n)\\), where \\(n\\) is the number of cities.
  - Assigning values and calculating the total importance takes \\(O(m)\\).

  Thus, the overall time complexity is \\(O(n log n + m)\\).

- **Space Complexity**:
  - Storing degrees and the sorted list of cities takes \\(O(n)\\).

**Step by Step Explanation**

**Step 1: Calculate Degrees of Each City**

First, calculate the degree (number of connections) of each city.

| City | Degree Calculation                      | Final Degree |
|------|-----------------------------------------|--------------|
| 0    | Connected to 1, 2                       | 2            |
| 1    | Connected to 0, 2, 3                    | 3            |
| 2    | Connected to 1, 3, 0, 4                 | 4            |
| 3    | Connected to 1, 2                       | 2            |
| 4    | Connected to 2                          | 1            |

**Step 2: Sort Cities by Degree**

Next, sort the cities by their degree in descending order. Assign the highest value to the city with the highest degree.

| City | Degree | Sorted by Degree | Value Assignment |
|------|--------|------------------|------------------|
| 2    | 4      | 2                | 5                |
| 1    | 3      | 1                | 4                |
| 0    | 2      | 0                | 3                |
| 3    | 2      | 3                | 2                |
| 4    | 1      | 4                | 1                |

**Step 3: Assign Values and Calculate Importance**

Finally, assign values to each city based on the sorted order and calculate the importance of each road.

| Road  | Cities Involved       | Importance Calculation  | Importance Value |
|-------|------------------------|-------------------------|------------------|
| [0,1] | 3 (City 0) + 4 (City 1)| 3 + 4 = 7               | 7                |
| [1,2] | 4 (City 1) + 5 (City 2)| 4 + 5 = 9               | 9                |
| [2,3] | 5 (City 2) + 2 (City 3)| 5 + 2 = 7               | 7                |
| [0,2] | 3 (City 0) + 5 (City 2)| 3 + 5 = 8               | 8                |
| [1,3] | 4 (City 1) + 2 (City 3)| 4 + 2 = 6               | 6                |
| [2,4] | 5 (City 2) + 1 (City 4)| 5 + 1 = 6               | 6                |

**Total Importance Calculation**

- Sum of all importance values: `7 + 9 + 7 + 8 + 6 + 6 = 43`

**Explanation Table**

The following table summarizes the entire process:

| Step                     | Details                                             |
|--------------------------|-----------------------------------------------------|
| Calculate Degrees        | Calculate degree for each city                      |
| Sort Cities by Degree    | Sort cities in descending order of degree           |
| Assign Values            | Assign values from highest to lowest based on degree|
| Calculate Importance     | Calculate road importance and sum them up           |

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-total-importance-of-roads/solutions/5380283/)_

```java
import java.util.*;

public class Solution2285_MaximumTotalImportanceOfRoads {

    public long maximumImportance(int n, int[][] roads) {
        long[] degree = new long[n];

        for (int[] edge : roads) {
            degree[edge[0]]++;
            degree[edge[1]]++;
        }

        Arrays.sort(degree);

        long value = 1;
        long totalImportance = 0;
        for (long d : degree) {
            totalImportance += (value * d);
            value++;
        }

        return totalImportance;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2285_MaximumTotalImportanceOfRoadsTest.java`](../../../../../../test/java/leetcode/heaps/lc_2285_maximum_total_importance_of_roads/java/Solution2285_MaximumTotalImportanceOfRoadsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
