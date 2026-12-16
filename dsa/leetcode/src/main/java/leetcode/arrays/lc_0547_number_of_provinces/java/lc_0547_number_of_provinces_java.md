<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #547 — Number of Provinces

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#547** | 🟡 Medium | Depth-First Search, Breadth-First Search, Union-Find, Graph Theory | [`Solution0547_NumberOfProvinces_Approach1.java`](./Solution0547_NumberOfProvinces_Approach1.java) · [`Solution0547_NumberOfProvinces_Approach2.java`](./Solution0547_NumberOfProvinces_Approach2.java) · [`Solution0547_NumberOfProvinces_Approach3.java`](./Solution0547_NumberOfProvinces_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-provinces/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` cities. Some of them are connected, while some are not. If city `a` is connected directly with city `b`, and city `b` is connected directly with city `c`, then city `a` is connected indirectly with city `c`.

A **province** is a group of directly or indirectly connected cities and no other cities outside of the group.

You are given an `n x n` matrix `isConnected` where `isConnected[i][j] = 1` if the `i^th` city and the `j^th` city are directly connected, and `isConnected[i][j] = 0` otherwise.

Return _the total number of**provinces**_.

**Example 1:**

![](./images/lc_0547_number_of_provinces_img1.jpg)
    
    
    **Input:** isConnected = [[1,1,0],[1,1,0],[0,0,1]]
    **Output:** 2
    

**Example 2:**

![](./images/lc_0547_number_of_provinces_img2.jpg)
    
    
    **Input:** isConnected = [[1,0,0],[0,1,0],[0,0,1]]
    **Output:** 3
    

**Constraints:**

  * `1 <= n <= 200`
  * `n == isConnected.length`
  * `n == isConnected[i].length`
  * `isConnected[i][j]` is `1` or `0`.
  * `isConnected[i][i] == 1`
  * `isConnected[i][j] == isConnected[j][i]`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0547_NumberOfProvinces_Approach1.java`](./Solution0547_NumberOfProvinces_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

In short, the Number of Provinces problem is about counting the number of connected components in a graph represented by an adjacency matrix of city connections.

---

⭐️ Points

1. Treat isConnected as the adjacency matrix of an undirected graph.
2. Use DFS or BFS to traverse all cities in the same connected component.
3. Each time you start a new traversal from an unvisited city, increment the province count.
4. The total number of traversals equals the number of provinces.

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Complexity**

- Time complexity: $$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/number-of-provinces/solutions/7063370/)_

```java
import java.util.*;

public class Solution0547_NumberOfProvinces_Approach1 {

    public void dfs(int node, int[][] isConnected, boolean[] visit) {
        visit[node] = true;
        for (int i = 0; i < isConnected.length; i++) {
            if (isConnected[node][i] == 1 && !visit[i]) {
                dfs(i, isConnected, visit);
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int numberOfComponents = 0;
        boolean[] visit = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (!visit[i]) {
                numberOfComponents++;
                dfs(i, isConnected, visit);
            }
        }

        return numberOfComponents;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0547_NumberOfProvinces_Approach2.java`](./Solution0547_NumberOfProvinces_Approach2.java)

```java
import java.util.*;

public class Solution0547_NumberOfProvinces_Approach2 {

    public void bfs(int node, int[][] isConnected, boolean[] visit) {
        Queue<Integer> q = new LinkedList<>();
        q.offer(node);
        visit[node] = true;

        while (!q.isEmpty()) {
            node = q.poll();

            for (int i = 0; i < isConnected.length; i++) {
                if (isConnected[node][i] == 1 && !visit[i]) {
                    q.offer(i);
                    visit[i] = true;
                }
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int numberOfComponents = 0;
        boolean[] visit = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (!visit[i]) {
                numberOfComponents++;
                bfs(i, isConnected, visit);
            }
        }

        return numberOfComponents;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0547_NumberOfProvinces_Approach3.java`](./Solution0547_NumberOfProvinces_Approach3.java)

```java
import java.util.*;

class UnionFind {

    int[] parent;
    int[] rank;

    public UnionFind(int size) {
        parent = new int[size];
        for (int i = 0; i < size; i++) parent[i] = i;
        rank = new int[size];
    }

    public int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }

    public void union_set(int x, int y) {
        int xset = find(x), yset = find(y);
        if (xset == yset) {
            return;
        } else if (rank[xset] < rank[yset]) {
            parent[xset] = yset;
        } else if (rank[xset] > rank[yset]) {
            parent[yset] = xset;
        } else {
            parent[yset] = xset;
            rank[xset]++;
        }
    }
}

public class Solution0547_NumberOfProvinces_Approach3 {

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        UnionFind dsu = new UnionFind(n);
        int numberOfComponents = n;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (isConnected[i][j] == 1 && dsu.find(i) != dsu.find(j)) {
                    numberOfComponents--;
                    dsu.union_set(i, j);
                }
            }
        }

        return numberOfComponents;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0547_NumberOfProvinces_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0547_number_of_provinces/java/Solution0547_NumberOfProvinces_Approach1Test.java)
- [`Solution0547_NumberOfProvinces_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0547_number_of_provinces/java/Solution0547_NumberOfProvinces_Approach2Test.java)
- [`Solution0547_NumberOfProvinces_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0547_number_of_provinces/java/Solution0547_NumberOfProvinces_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
