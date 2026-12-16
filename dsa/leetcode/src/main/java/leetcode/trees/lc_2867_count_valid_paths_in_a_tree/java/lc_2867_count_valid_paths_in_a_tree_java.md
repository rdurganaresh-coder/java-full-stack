<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2867 — Count Valid Paths in a Tree

### *Trees & Tries · Math, Dynamic Programming, Tree, Depth-First Search, Number Theory, Primality Test, Sieve Theory, Prime Number Sieve*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2867** | 🔴 Hard | Math, Dynamic Programming, Tree, Depth-First Search, Number Theory, Primality Test, Sieve Theory, Prime Number Sieve | [`Solution2867_CountValidPathsInATree.java`](./Solution2867_CountValidPathsInATree.java) | [Open Problem](https://leetcode.com/problems/count-valid-paths-in-a-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an undirected tree with `n` nodes labeled from `1` to `n`. You are given the integer `n` and a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i]` indicates that there is an edge between nodes `u_i` and `v_i` in the tree.

Return _the**number of valid paths** in the tree_.

A path `(a, b)` is **valid** if there exists **exactly one** prime number among the node labels in the path from `a` to `b`.

**Note** that:

  * The path `(a, b)` is a sequence of **distinct** nodes starting with node `a` and ending with node `b` such that every two adjacent nodes in the sequence share an edge in the tree.
  * Path `(a, b)` and path `(b, a)` are considered the **same** and counted only **once**.



**Example 1:**

![](./images/lc_2867_count_valid_paths_in_a_tree_img1.png)
    
    
    **Input:** n = 5, edges = [[1,2],[1,3],[2,4],[2,5]]
    **Output:** 4
    **Explanation:** The pairs with exactly one prime number on the path between them are: 
    - (1, 2) since the path from 1 to 2 contains prime number 2. 
    - (1, 3) since the path from 1 to 3 contains prime number 3.
    - (1, 4) since the path from 1 to 4 contains prime number 2.
    - (2, 4) since the path from 2 to 4 contains prime number 2.
    It can be shown that there are only 4 valid paths.
    

**Example 2:**

![](./images/lc_2867_count_valid_paths_in_a_tree_img2.png)
    
    
    **Input:** n = 6, edges = [[1,2],[1,3],[2,4],[3,5],[3,6]]
    **Output:** 6
    **Explanation:** The pairs with exactly one prime number on the path between them are: 
    - (1, 2) since the path from 1 to 2 contains prime number 2.
    - (1, 3) since the path from 1 to 3 contains prime number 3.
    - (1, 4) since the path from 1 to 4 contains prime number 2.
    - (1, 6) since the path from 1 to 6 contains prime number 3.
    - (2, 4) since the path from 2 to 4 contains prime number 2.
    - (3, 6) since the path from 3 to 6 contains prime number 3.
    It can be shown that there are only 6 valid paths.
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `1 <= u_i, v_i <= n`
  * The input is generated such that `edges` represent a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Count Valid Paths in a Tree | DFS + Connected Components + Number Theory | Java — [`Solution2867_CountValidPathsInATree.java`](./Solution2867_CountValidPathsInATree.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
A valid path in the tree will always consist of a single prime number node only.

Rather than taking the pairs of nodes into consideration, we can calculate the number of valid paths by considering each of the prime nodes to be the single prime node in that path.

When we take out the prime nodes from the tree, the other nodes form components. For any valid path which is passing through a specific prime node, it can connect:
- The prime node itself with any other node of a neighboring non-prime component.
- A node from the first adjacent non-prime component with a node from another adjacent non-prime component.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Prime numbers identification: Use a prime() function to identify the nodes which have prime values and store the result in a boolean array.
2. Tree building: Build the adjacency list in a form of a HashMap.
3. Non-prime connected components search:
    - Start DFS from every unvisited non-prime node.
    - In DFS, traverse only the non-prime nodes.
    - Keep all nodes of the current component.
    - Calculate the size of the component and keep it for every node of the component.

4. Counting valid paths through each prime node:
    - Iterate through every prime node.
    - Keep a variable sum, which will hold the number of nodes in previously processed non-prime components.
    - For every adjacent non-prime component with size size:
        - Size contains the number of paths from the prime node to the nodes of the current component.
        - size * sum contains the number of paths between the nodes of the current component and nodes of the previously processed components.
    - Sum up size + size * sum to the answer.
    - Increase sum by the size of the current component.
5. Return the number of valid paths.

**Complexity**

- Time complexity: (O(n \sqrt{n}))
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Checking primes from 1 to n takes (O(n \sqrt{n})) time. Construction of adjacency list, finding of non-prime components, and calculation of the number of valid paths all take (O(n)) time.

- Space complexity: (O(n))
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Adjacency list, prime array, visited array, component sizes, and DFS stack all use (O(n)) additional space.

_Explanation source: [original post](https://leetcode.com/problems/count-valid-paths-in-a-tree/solutions/8631466/)_

```java
import java.util.*;

public class Solution2867_CountValidPathsInATree {
    public long countPaths(int n, int[][] edges) {

        boolean[] isPrime = new boolean[n + 1];

        for (int i = 1; i <= n; i++) {
            if (prime(i)) isPrime[i] = true;
        }

        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < n - 1; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            map.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            map.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
        }

        int[] componentSize = new int[n + 1];

        boolean[] visited = new boolean[n + 1];

        for (int i = 1; i <= n; i++) {
            if (!visited[i] && !isPrime[i]) {

                List<Integer> component = new ArrayList<>();

                dfs(i, map, visited, isPrime, component);

                int size = component.size();

                for (int node : component) {
                    componentSize[node] = size;
                }
            }
        }

        long ans = 0L;

        for (int i = 1; i <= n; i++) {

            if (!isPrime[i]) continue;

            long sum = 0L;

            List<Integer> neighbors = map.get(i);

            for (int neighbor : neighbors) {
                if (isPrime[neighbor]) continue;
                
                long size = componentSize[neighbor];
                ans += size + size * sum;

                sum += size;
            }
        }

        return ans;
    }

    public void dfs(int node, Map<Integer, List<Integer>> map, boolean[] visited, boolean[] isPrime, List<Integer> component) {

        Stack<Integer> stack = new Stack<>();

        stack.push(node);
        visited[node] = true;
        component.add(node);

        while (!stack.isEmpty()) {

            int curr = stack.pop();

            List<Integer> neighbors =
                map.getOrDefault(curr, Collections.emptyList());

            for (int neighbor : neighbors) {

                if (!visited[neighbor] && !isPrime[neighbor]) {

                    stack.push(neighbor);
                    visited[neighbor] = true;
                    component.add(neighbor);
                }
            }
        }
    }

    public boolean prime(int n) {
        if (n == 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2867_CountValidPathsInATreeTest.java`](../../../../../../test/java/leetcode/trees/lc_2867_count_valid_paths_in_a_tree/java/Solution2867_CountValidPathsInATreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
