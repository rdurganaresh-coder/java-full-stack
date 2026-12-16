<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2101 — Detonate the Maximum Bombs

### *Bit Manipulation & Math · Array, Math, Depth-First Search, Breadth-First Search, Graph Theory, Geometry*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2101** | 🟡 Medium | Array, Math, Depth-First Search, Breadth-First Search, Graph Theory, Geometry | [`Solution2101_DetonateTheMaximumBombs.java`](./Solution2101_DetonateTheMaximumBombs.java) | [Open Problem](https://leetcode.com/problems/detonate-the-maximum-bombs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a list of bombs. The **range** of a bomb is defined as the area where its effect can be felt. This area is in the shape of a **circle** with the center as the location of the bomb.

The bombs are represented by a **0-indexed** 2D integer array `bombs` where `bombs[i] = [x_i, y_i, r_i]`. `x_i` and `y_i` denote the X-coordinate and Y-coordinate of the location of the `i^th` bomb, whereas `r_i` denotes the **radius** of its range.

You may choose to detonate a **single** bomb. When a bomb is detonated, it will detonate **all bombs** that lie in its range. These bombs will further detonate the bombs that lie in their ranges.

Given the list of `bombs`, return _the**maximum** number of bombs that can be detonated if you are allowed to detonate **only one** bomb_.

**Example 1:**

![](./images/lc_2101_detonate_the_maximum_bombs_img1.png)
    
    
    **Input:** bombs = [[2,1,3],[6,1,4]]
    **Output:** 2
    **Explanation:**
    The above figure shows the positions and ranges of the 2 bombs.
    If we detonate the left bomb, the right bomb will not be affected.
    But if we detonate the right bomb, both bombs will be detonated.
    So the maximum bombs that can be detonated is max(1, 2) = 2.
    

**Example 2:**

![](./images/lc_2101_detonate_the_maximum_bombs_img2.png)
    
    
    **Input:** bombs = [[1,1,5],[10,10,5]]
    **Output:** 1
    **Explanation:** Detonating either bomb will not detonate the other bomb, so the maximum number of bombs that can be detonated is 1.
    

**Example 3:**

![](./images/lc_2101_detonate_the_maximum_bombs_img3.png)
    
    
    **Input:** bombs = [[1,2,3],[2,3,1],[3,4,2],[4,5,3],[5,6,4]]
    **Output:** 5
    **Explanation:**
    The best bomb to detonate is bomb 0 because:
    - Bomb 0 detonates bombs 1 and 2. The red circle denotes the range of bomb 0.
    - Bomb 2 detonates bomb 3. The blue circle denotes the range of bomb 2.
    - Bomb 3 detonates bomb 4. The green circle denotes the range of bomb 3.
    Thus all 5 bombs are detonated.
    

**Constraints:**

  * `1 <= bombs.length <= 100`
  * `bombs[i].length == 3`
  * `1 <= x_i, y_i, r_i <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: DFS || EASY TO UNDERSTAND || O(n^2) || C++ and JAVA — [`Solution2101_DetonateTheMaximumBombs.java`](./Solution2101_DetonateTheMaximumBombs.java)

#### 📝 Explanation

**Intuition**

Each bomb can potentially trigger other bombs within its blast radius, forming a directed graph. We simulate the chain reaction starting from each bomb using DFS, and track the maximum number of bombs detonated.

**Approach**

Build an adjacency list where an edge from bomb i to bomb j exists if j lies within the blast radius of i.

For each bomb, perform a DFS to count how many bombs it can trigger (including itself).

Return the maximum count among all starting bombs.

**Complexity**

 **- Time complexity: O(n²)**

O(n²) to build the adjacency list (checking all pairs of bombs).

O(n²) for worst-case DFS from each bomb.

Total: O(n²)

- Space complexity:
O(n²) for adjacency list.

O(n) for visited array in each DFS call.

**Total: O(n²)**

_Explanation source: [original post](https://leetcode.com/problems/detonate-the-maximum-bombs/solutions/6873995/)_

```java
import java.util.*;

public class Solution2101_DetonateTheMaximumBombs {

    public int dfs(int node, List<List<Integer>> adj, boolean[] visited) {
        visited[node] = true;
        int count = 1;
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                count += dfs(neighbor, adj, visited);
            }
        }
        return count;
    }

    public int maximumDetonation(int[][] bombs) {
        int n = bombs.length;
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            long x1 = bombs[i][0];
            long y1 = bombs[i][1];
            long r = bombs[i][2];

            for (int j = 0; j < n; j++) {
                if (i == j) continue;

                long x2 = bombs[j][0];
                long y2 = bombs[j][1];

                long dx = x1 - x2;
                long dy = y1 - y2;
                long distSq = dx * dx + dy * dy;

                if (distSq <= r * r) {
                    adj.get(i).add(j);
                }
            }
        }

        int maxDetonated = 0;
        for (int i = 0; i < n; i++) {
            boolean[] visited = new boolean[n];
            maxDetonated = Math.max(maxDetonated, dfs(i, adj, visited));
        }

        return maxDetonated;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2101_DetonateTheMaximumBombsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2101_detonate_the_maximum_bombs/java/Solution2101_DetonateTheMaximumBombsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
