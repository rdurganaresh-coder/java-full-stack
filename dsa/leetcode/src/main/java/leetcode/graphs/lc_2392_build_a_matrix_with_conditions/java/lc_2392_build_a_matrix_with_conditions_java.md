<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2392 — Build a Matrix With Conditions

### *Graphs & Shortest Path · Array, Graph Theory, Topological Sort, Matrix, Directed Acyclic Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2392** | 🔴 Hard | Array, Graph Theory, Topological Sort, Matrix, Directed Acyclic Graph | [`Solution2392_BuildAMatrixWithConditions_Approach1.java`](./Solution2392_BuildAMatrixWithConditions_Approach1.java) · [`Solution2392_BuildAMatrixWithConditions_Approach2.java`](./Solution2392_BuildAMatrixWithConditions_Approach2.java) | [Open Problem](https://leetcode.com/problems/build-a-matrix-with-conditions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **positive** integer `k`. You are also given:

  * a 2D integer array `rowConditions` of size `n` where `rowConditions[i] = [above_i, below_i]`, and
  * a 2D integer array `colConditions` of size `m` where `colConditions[i] = [left_i, right_i]`.



The two arrays contain integers from `1` to `k`.

You have to build a `k x k` matrix that contains each of the numbers from `1` to `k` **exactly once**. The remaining cells should have the value `0`.

The matrix should also satisfy the following conditions:

  * The number `above_i` should appear in a **row** that is strictly **above** the row at which the number `below_i` appears for all `i` from `0` to `n - 1`.
  * The number `left_i` should appear in a **column** that is strictly **left** of the column at which the number `right_i` appears for all `i` from `0` to `m - 1`.



Return _**any** matrix that satisfies the conditions_. If no answer exists, return an empty matrix.

**Example 1:**

![](./images/lc_2392_build_a_matrix_with_conditions_img1.png)
    
    
    **Input:** k = 3, rowConditions = [[1,2],[3,2]], colConditions = [[2,1],[3,2]]
    **Output:** [[3,0,0],[0,0,1],[0,2,0]]
    **Explanation:** The diagram above shows a valid example of a matrix that satisfies all the conditions.
    The row conditions are the following:
    - Number 1 is in row _1_ , and number 2 is in row _2_ , so 1 is above 2 in the matrix.
    - Number 3 is in row _0_ , and number 2 is in row _2_ , so 3 is above 2 in the matrix.
    The column conditions are the following:
    - Number 2 is in column _1_ , and number 1 is in column _2_ , so 2 is left of 1 in the matrix.
    - Number 3 is in column _0_ , and number 2 is in column _1_ , so 3 is left of 2 in the matrix.
    Note that there may be multiple correct answers.
    

**Example 2:**
    
    
    **Input:** k = 3, rowConditions = [[1,2],[2,3],[3,1],[2,3]], colConditions = [[2,1]]
    **Output:** []
    **Explanation:** From the first two conditions, 3 has to be below 1 but the third conditions needs 3 to be above 1 to be satisfied.
    No matrix can satisfy all the conditions, so we return the empty matrix.
    

**Constraints:**

  * `2 <= k <= 400`
  * `1 <= rowConditions.length, colConditions.length <= 10^4`
  * `rowConditions[i].length == colConditions[i].length == 2`
  * `1 <= above_i, below_i, left_i, right_i <= k`
  * `above_i != below_i`
  * `left_i != right_i`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2392_BuildAMatrixWithConditions_Approach1.java`](./Solution2392_BuildAMatrixWithConditions_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<blockquote>
        <p>
            <b>
                I am lucky that whatever fear I have inside me, my desire to win is always stronger.
            </b>
        </p>
        <p>
            --- Serena Williams ---
        </p>
</blockquote>

**\uD83D\uDC51Problem Explanation and Understanding**

**\uD83C\uDFAF Problem Description**

You are given an integer `k` and two 2d arrays `rowConditions` and `colConditions`. You need to create 2d matrix with sizes `k x k` where there\'s exactly k numbers from 1 to k and all other elements are 0. Elements in `rowConditions` and `colConditions` - arrays with 2 elements which just mean: `rowCondition[0] must be in a row ABOVE rowCondition[1]` and `colCondition[0] must be in a column LEFT to colCondition[1]`.

**\uD83D\uDCE5\u2935\uFE0F Input**

- Integer `k` representing sizes of the matrix
- Integer 2d array `rowConditions` representing conditions for rows
- Integer 2d array `colConditions` representing conditions for columns

**\uD83D\uDCE4\u2934\uFE0F Output**

The valid matrix you created OR the empty array if such matrix doesn\'t exist

---

**1\uFE0F\u20E3\uD83C\uDFC6 Approach: Topological Sorting With DFS**

**\uD83E\uDD14 Intuition**

**First of all - graphs is hard**. Okay, now forget about the graphs and let me explain how to think about this problem.
- Let\'s make problem easier for us, what if we will consider only `rowConditions` and for a second forget about `colConditions`? Like imagine we have matrix `K x 1` so all we need to do is place numbers correctly according to row ordering in `rowConditions`. Let\'s say somehow we created this matrixes (now this doesn\'t matter how, because you want to understand the logic of the problem)

- Okay, good, we know in which row every element will go, but what about columns? We want columns also to be *sorted* with `colConditions`. Can we do the same thing we did to rows? Absolutely, let\'s do this.

- Let\'s say now we have correct orders for both rows and columns, we know for sure in which row element must be and in which column, can we now esaily construct matrix with this? Sure

- In fact, this is the whole logic for this problem. But let\'s think about some edge cases and implementing details.
- First of all - we created these sortings for rows and columns by magic in the example but in fact behind this approach is algorithm *Topological Sorting*. Topological sorting - graph algorithm for directed graphs without cycles which just sort graph vertixes in manner `first comes my prerequisites (parents) then I come myself and only then come my childrens`

The sequence created above is just one of the possible sorting. Topological sort isn\'t unique which means that there can be multiple answers for one graph.

- How we will apply topological sort to our problem? Well, look at the my pictures above where I\'ve drawn relations between values as arrows. In fact, we can imagine for both rows and columns conditions as graph where given to us `rowConditions` and `colConditions` are edges for graph. This will look like this:

And now if you think about topological sorting of the row graph you will see that in fact there\'s actually two possible sorting.

- The one edge case I want to consider before we move on to the code - when there will be the case where matrix is impossible to create? Well, let\'s look on one more example from the description:

Do you see the problem? When I was explaining topological sorting I mentioned that it works only for graphs with no cycle (Acyclic) but there\'s actually the cycle and also logic drawback if you think about it - 1 must be higher than 2, 2 must be higher than 3 (so this can be [1, 2, 3]) but now what?.... 3 must be higher than 1 which is impossible because of previous conditions.

Hope this all makes sense - if not or you have any doubts feel free to ask questions in the comments!\u2764\uFE0F

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Define a nested helper function `dfs` for depth-first search:
  - `dfs` takes five arguments: `src` (current node), `graph` (adjacency list), `visited` (set of visited nodes), `cur_path` (current path nodes), and `res` (result list).
  - Return `False` if a cycle is detected (node is in `cur_path`) and `True` otherwise.
  - Mark the node as visited and add it to the current path.
  - Recursively call `dfs` for each neighbor; if any call returns `False`, return `False`.
  - Backtrack by removing the node from the current path and add it to the result list. (so last nodes visited will be first at list, that\'s why we reverse list in topo_sort)

- Define another helper function `topo_sort` for topological sorting:
  - `topo_sort` takes `edges` (list of edges) as input.
  - Build an adjacency list `graph` from the edges.
  - Initialize `visited` and `cur_path` as empty sets, and `res` as an empty list.
  - Perform DFS on all nodes from 1 to `k` using the `dfs` function.
  - Return an empty list if a cycle is detected, otherwise return the result list reversed.

- Perform topological sorting on `rowConditions` and `colConditions` using `topo_sort` and store the results in `row_sorting` and `col_sorting`.
- If either sorting result is an empty list (there was a cycle), return an empty list.
- Create a dictionary `value_position` to store the row and column indices for each value from 1 to `k`.
- Assign row indices to the values based on `row_sorting`.
- Assign column indices to the values based on `col_sorting`.
- Initialize the result matrix `res` as a `k x k` matrix filled with zeros.
- Populate the matrix `res` using the positions from `value_position`.
- Return the populated matrix `res`.

**\uD83D\uDCD5 Complexity Analysis**

- \u23F0 Time complexity: O(k), since you will run 2 dfs on `k` nodes and visit each exactly once -> O(2k) -> O(k) (You can also consider O(k^2) since you\'re created matrix k x k but there\'s no way to return matrix without creating it, so this doesn\'t make sense)
- \uD83E\uDDFA Space complexity: O(k), since we use several data structures like arrays and hashmaps with size up to `k` and there\'s dfs call stack which is also linear for `k`

**\uD83D\uDCBB Code (I\'ve saved comments for each language)**

**\uD83D\uDCA1\uD83D\uDCA1\uD83D\uDCA1I encourage you to check out [my profile](https://leetcode.com/heir-of-god/) and [Project-S](https://github.com/Heir-of-God/Project-S) project for detailed explanations and code for different problems (not only Leetcode). Happy coding and learning!\uD83D\uDCDA**

**Please consider *upvote*\u2B06\uFE0F\u2B06\uFE0F\u2B06\uFE0F because I try really hard not just to put here my code and rewrite testcase to show that it works but explain you WHY it works and HOW. Thank you\u2764\uFE0F**

**If you have any doubts or questions feel free to ask them in comments. I will be glad to help you with understanding\u2764\uFE0F\u2764\uFE0F\u2764\uFE0F**

_Explanation source: [original post](https://leetcode.com/problems/build-a-matrix-with-conditions/solutions/5510063/)_

```java
import java.util.*;

public class Solution2392_BuildAMatrixWithConditions_Approach1 {

    public int[][] buildMatrix(
        int k,
        int[][] rowConditions,
        int[][] colConditions
    ) {
        // Store the topologically sorted sequences.
        List<Integer> orderRows = topoSort(rowConditions, k);
        List<Integer> orderColumns = topoSort(colConditions, k);

        // If no topological sort exists, return empty array.
        if (orderRows.isEmpty() || orderColumns.isEmpty()) return new int[0][0];

        int[][] matrix = new int[k][k];
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < k; j++) {
                if (orderRows.get(i).equals(orderColumns.get(j))) {
                    matrix[i][j] = orderRows.get(i);
                }
            }
        }
        return matrix;
    }

    private List<Integer> topoSort(int[][] edges, int n) {
        // Build adjacency list
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
        }

        List<Integer> order = new ArrayList<>();
        // 0: not visited, 1: visiting, 2: visited
        int[] visited = new int[n + 1];
        boolean hasCycle = false;

        // Perform DFS for each node
        for (int i = 1; i <= n; i++) {
            if (visited[i] == 0) {
                hasCycle = dfs(i, adj, visited, order);
                // Return empty if cycle detected
                if (hasCycle) return new ArrayList<>();
            }
        }

        // Reverse to get the correct order
        Collections.reverse(order);
        return order;
    }

    private boolean dfs(
        int node,
        List<List<Integer>> adj,
        int[] visited,
        List<Integer> order
    ) {
        visited[node] = 1; // Mark node as visiting
        for (int neighbor : adj.get(node)) {
            if (visited[neighbor] == 0) {
                if (dfs(neighbor, adj, visited, order)) {
                    return true; // Cycle detected
                }
            } else if (visited[neighbor] == 1) {
                return true; // Cycle detected
            }
        }
        // Mark node as visited
        visited[node] = 2;
        // Add node to the order
        order.add(node);
        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2392_BuildAMatrixWithConditions_Approach2.java`](./Solution2392_BuildAMatrixWithConditions_Approach2.java)

```java
import java.util.*;

public class Solution2392_BuildAMatrixWithConditions_Approach2 {

    public int[][] buildMatrix(
        int k,
        int[][] rowConditions,
        int[][] colConditions
    ) {
        int[] orderRows = topoSort(rowConditions, k);
        int[] orderColumns = topoSort(colConditions, k);
        if (
            orderRows.length == 0 || orderColumns.length == 0
        ) return new int[0][0];
        int[][] matrix = new int[k][k];
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < k; j++) {
                if (orderRows[i] == orderColumns[j]) {
                    matrix[i][j] = orderRows[i];
                }
            }
        }
        return matrix;
    }

    private int[] topoSort(int[][] edges, int n) {
        List<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 0; i <= n; i++) {
            adj[i] = new ArrayList<Integer>();
        }
        int[] deg = new int[n + 1], order = new int[n];
        int idx = 0;
        for (int[] x : edges) {
            adj[x[0]].add(x[1]);
            deg[x[1]]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 1; i <= n; i++) {
            if (deg[i] == 0) q.offer(i);
        }
        while (!q.isEmpty()) {
            int f = q.poll();
            order[idx++] = f;
            n--;
            for (int v : adj[f]) {
                if (--deg[v] == 0) q.offer(v);
            }
        }
        if (n != 0) return new int[0];
        return order;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2392_BuildAMatrixWithConditions_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2392_build_a_matrix_with_conditions/java/Solution2392_BuildAMatrixWithConditions_Approach1Test.java)
- [`Solution2392_BuildAMatrixWithConditions_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2392_build_a_matrix_with_conditions/java/Solution2392_BuildAMatrixWithConditions_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
