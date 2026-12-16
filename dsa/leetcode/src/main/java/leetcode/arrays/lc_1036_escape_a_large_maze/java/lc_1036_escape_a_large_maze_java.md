<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1036 — Escape a Large Maze

### *Arrays, Hashing & Greedy · Array, Hash Table, Depth-First Search, Breadth-First Search, Bidirectional Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1036** | 🔴 Hard | Array, Hash Table, Depth-First Search, Breadth-First Search, Bidirectional Search | [`Solution1036_EscapeALargeMaze.java`](./Solution1036_EscapeALargeMaze.java) | [Open Problem](https://leetcode.com/problems/escape-a-large-maze/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a 1 million by 1 million grid on an XY-plane, and the coordinates of each grid square are `(x, y)`.

We start at the `source = [s_x, s_y]` square and want to reach the `target = [t_x, t_y]` square. There is also an array of `blocked` squares, where each `blocked[i] = [x_i, y_i]` represents a blocked square with coordinates `(x_i, y_i)`.

Each move, we can walk one square north, east, south, or west if the square is **not** in the array of `blocked` squares. We are also not allowed to walk outside of the grid.

Return `true` _if and only if it is possible to reach the_`target` _square from the_`source` _square through a sequence of valid moves_.

**Example 1:**
    
    
    **Input:** blocked = [[0,1],[1,0]], source = [0,0], target = [0,2]
    **Output:** false
    **Explanation:** The target square is inaccessible starting from the source square because we cannot move.
    We cannot move north or east because those squares are blocked.
    We cannot move south or west because we cannot go outside of the grid.
    

**Example 2:**
    
    
    **Input:** blocked = [], source = [0,0], target = [999999,999999]
    **Output:** true
    **Explanation:** Because there are no blocked cells, it is possible to reach the target square.
    

**Constraints:**

  * `0 <= blocked.length <= 200`
  * `blocked[i].length == 2`
  * `0 <= x_i, y_i < 10^6`
  * `source.length == target.length == 2`
  * `0 <= s_x, s_y, t_x, t_y < 10^6`
  * `source != target`
  * It is guaranteed that `source` and `target` are not blocked.

---

## ☕ Java Solutions

### 💡 Approach 1: ✔️ 🔥 Simple Solution Based On Area || Beats Everyone || Easy DFS — [`Solution1036_EscapeALargeMaze.java`](./Solution1036_EscapeALargeMaze.java)

#### 📝 Explanation

**🔍 Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The grid is massive (1 million x 1 million), but the number of blocked cells is small (≤ 200). So instead of searching the entire grid, we only need to check whether source or target is trapped inside a small blocked region.

- A blocked area can trap a region of maximum O(B²) (where B = blocked.size()). If we explore more than B² nodes without hitting the target, we can safely assume the path is not blocked.

**🧠 Approach**

<!-- Describe your approach to solving the problem. -->
1. Use BFS from the source to explore the grid.

2. Keep a visited set to avoid re-visiting.

3. If:
    - You reach the target, return true.

    - You explore more than B² nodes, it means the region is open ⇒ also return true.

4. Otherwise, return false.

5. Do the same BFS from the target to the source to ensure both are not trapped.

6. Final answer is the AND of both BFS results.

**🧮 Time and Space Complexity**

<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- Each BFS explores at most B² cells → O(B²)
Total: O(B²) twice ⇒ O(B²) (B ≤ 200 ⇒ B² ≤ 40,000)

- O(B) for blocked set + O(B²) for visited ⇒ O(B²)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/escape-a-large-maze/solutions/6898653/)_

```java
import java.util.*;

public class Solution1036_EscapeALargeMaze {
    Set<String> blockedSet = new HashSet<>();
    int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
    final int LIMIT = 200;

    public boolean isEscapePossible(int[][] blocked, int[] source, int[] target) {
        for (int[] b : blocked)
            blockedSet.add(b[0] + "," + b[1]);

        int maxArea = blocked.length * blocked.length;
        return bfs(source, target, maxArea) && bfs(target, source, maxArea);
    }

    private boolean bfs(int[] start, int[] end, int maxArea) {
        Set<String> visited = new HashSet<>();
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(start);
        visited.add(start[0] + "," + start[1]);

        int count = 0;

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            if (curr[0] == end[0] && curr[1] == end[1]) return true;
            if (++count > maxArea) return true;

            for (int[] dir : dirs) {
                int nx = curr[0] + dir[0];
                int ny = curr[1] + dir[1];
                String pos = nx + "," + ny;
                if (nx >= 0 && ny >= 0 && nx < 1e6 && ny < 1e6 && 
                    !blockedSet.contains(pos) && !visited.contains(pos)) {
                    queue.offer(new int[]{nx, ny});
                    visited.add(pos);
                }
            }
        }

        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1036_EscapeALargeMazeTest.java`](../../../../../../test/java/leetcode/arrays/lc_1036_escape_a_large_maze/java/Solution1036_EscapeALargeMazeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
