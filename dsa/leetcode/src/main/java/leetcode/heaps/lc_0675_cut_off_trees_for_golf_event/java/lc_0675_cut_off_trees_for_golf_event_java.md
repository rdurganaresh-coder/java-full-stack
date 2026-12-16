<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #675 — Cut Off Trees for Golf Event

### *Heaps & Priority Queues · Array, Breadth-First Search, Heap (Priority Queue), Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#675** | 🔴 Hard | Array, Breadth-First Search, Heap (Priority Queue), Matrix | [`Solution0675_CutOffTreesForGolfEvent_Approach1.java`](./Solution0675_CutOffTreesForGolfEvent_Approach1.java) · [`Solution0675_CutOffTreesForGolfEvent_Approach2.java`](./Solution0675_CutOffTreesForGolfEvent_Approach2.java) · [`Solution0675_CutOffTreesForGolfEvent_Approach3.java`](./Solution0675_CutOffTreesForGolfEvent_Approach3.java) | [Open Problem](https://leetcode.com/problems/cut-off-trees-for-golf-event/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are asked to cut off all the trees in a forest for a golf event. The forest is represented as an `m x n` matrix. In this matrix:

  * `0` means the cell cannot be walked through.
  * `1` represents an empty cell that can be walked through.
  * A number greater than `1` represents a tree in a cell that can be walked through, and this number is the tree's height.



In one step, you can walk in any of the four directions: north, east, south, and west. If you are standing in a cell with a tree, you can choose whether to cut it off.

You must cut off the trees in order from shortest to tallest. When you cut off a tree, the value at its cell becomes `1` (an empty cell).

Starting from the point `(0, 0)`, return _the minimum steps you need to walk to cut off all the trees_. If you cannot cut off all the trees, return `-1`.

**Note:** The input is generated such that no two trees have the same height, and there is at least one tree needs to be cut off.

**Example 1:**

![](./images/lc_0675_cut_off_trees_for_golf_event_img1.jpg)
    
    
    **Input:** forest = [[1,2,3],[0,0,4],[7,6,5]]
    **Output:** 6
    **Explanation:** Following the path above allows you to cut off the trees from shortest to tallest in 6 steps.
    

**Example 2:**

![](./images/lc_0675_cut_off_trees_for_golf_event_img2.jpg)
    
    
    **Input:** forest = [[1,2,3],[0,0,0],[7,6,5]]
    **Output:** -1
    **Explanation:** The trees in the bottom row cannot be accessed as the middle row is blocked.
    

**Example 3:**
    
    
    **Input:** forest = [[2,3,4],[0,0,5],[8,7,6]]
    **Output:** 6
    **Explanation:** You can follow the same path as Example 1 to cut off all the trees.
    Note that you can cut off the first tree at (0, 0) before making any steps.
    

**Constraints:**

  * `m == forest.length`
  * `n == forest[i].length`
  * `1 <= m, n <= 50`
  * `0 <= forest[i][j] <= 10^9`
  * Heights of all trees are **distinct**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0675_CutOffTreesForGolfEvent_Approach1.java`](./Solution0675_CutOffTreesForGolfEvent_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

Have priority queue that stores (height,x,y) for each tree in order of min to max.
Use BFS to find the next available smallest height in priority queue.

**Complexity**

Let m=len(forest), n=len(forest[0]), N=m*n

Time: O(N^2) - 692ms (45.50%)
- N^2: N for each BFS search between two elements. The priority queue can have N elements. In total, this is N^2.
- NlogN for building the priority queue, but it gets dominated by N^2.

Space: O(N) - 14.9MB (56.88%)
For storing elements in the priority queue.

_Explanation source: [original post](https://leetcode.com/problems/cut-off-trees-for-golf-event/solutions/1033258/)_

```java
import java.util.*;

public class Solution0675_CutOffTreesForGolfEvent_Approach1 {
    int[] dr = {-1, 1, 0, 0};
    int[] dc = {0, 0, -1, 1};

    public int cutOffTree(List<List<Integer>> forest) {
        List<int[]> trees = new ArrayList();
        for (int r = 0; r < forest.size(); ++r) {
            for (int c = 0; c < forest.get(0).size(); ++c) {
                int v = forest.get(r).get(c);
                if (v > 1) trees.add(new int[]{v, r, c});
            }
        }

        Collections.sort(trees, (a, b) -> Integer.compare(a[0], b[0]));

        int ans = 0, sr = 0, sc = 0;
        for (int[] tree: trees) {
            int d = dist(forest, sr, sc, tree[1], tree[2]);
            if (d < 0) return -1;
            ans += d;
            sr = tree[1]; sc = tree[2];
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0675_CutOffTreesForGolfEvent_Approach2.java`](./Solution0675_CutOffTreesForGolfEvent_Approach2.java)

```java
import java.util.*;

public class Solution0675_CutOffTreesForGolfEvent_Approach2 {
    public int bfs(List<List<Integer>> forest, int sr, int sc, int tr, int tc) {
        int R = forest.size(), C = forest.get(0).size();
        Queue<int[]> queue = new LinkedList();
        queue.add(new int[]{sr, sc, 0});
        boolean[][] seen = new boolean[R][C];
        seen[sr][sc] = true;
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            if (cur[0] == tr && cur[1] == tc) return cur[2];
            for (int di = 0; di < 4; ++di) {
                int r = cur[0] + dr[di];
                int c = cur[1] + dc[di];
                if (0 <= r && r < R && 0 <= c && c < C &&
                        !seen[r][c] && forest.get(r).get(c) > 0) {
                    seen[r][c] = true;
                    queue.add(new int[]{r, c, cur[2]+1});
                }
            }
        }
        return -1;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0675_CutOffTreesForGolfEvent_Approach3.java`](./Solution0675_CutOffTreesForGolfEvent_Approach3.java)

```java
import java.util.*;

public class Solution0675_CutOffTreesForGolfEvent_Approach3 {
    public int cutOffTree(List<List<Integer>> forest, int sr, int sc, int tr, int tc) {
        int R = forest.size(), C = forest.get(0).size();
        PriorityQueue<int[]> heap = new PriorityQueue<int[]>(
            (a, b) -> Integer.compare(a[0], b[0]));
        heap.offer(new int[]{0, 0, sr, sc});
    
        HashMap<Integer, Integer> cost = new HashMap();
        cost.put(sr * C + sc, 0);
    
        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            int g = cur[1], r = cur[2], c = cur[3];
            if (r == tr && c == tc) return g;
            for (int di = 0; di < 4; ++di) {
                int nr = r + dr[di], nc = c + dc[di];
                if (0 <= nr && nr < R && 0 <= nc && nc < C && forest.get(nr).get(nc) > 0) {
                    int ncost = g + 1 + Math.abs(nr-tr) + Math.abs(nc-tr);
                    if (ncost < cost.getOrDefault(nr * C + nc, 9999)) {
                        cost.put(nr * C + nc, ncost);
                        heap.offer(new int[]{ncost, g+1, nr, nc});
                    }
                }
            }
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0675_CutOffTreesForGolfEvent_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_0675_cut_off_trees_for_golf_event/java/Solution0675_CutOffTreesForGolfEvent_Approach1Test.java)
- [`Solution0675_CutOffTreesForGolfEvent_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_0675_cut_off_trees_for_golf_event/java/Solution0675_CutOffTreesForGolfEvent_Approach2Test.java)
- [`Solution0675_CutOffTreesForGolfEvent_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_0675_cut_off_trees_for_golf_event/java/Solution0675_CutOffTreesForGolfEvent_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
