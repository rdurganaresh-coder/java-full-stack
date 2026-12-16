<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3310 — Remove Methods From Project

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3310** | 🟡 Medium | Depth-First Search, Breadth-First Search, Graph Theory | [`Solution3310_RemoveMethodsFromProject_Approach1.java`](./Solution3310_RemoveMethodsFromProject_Approach1.java) · [`Solution3310_RemoveMethodsFromProject_Approach2.java`](./Solution3310_RemoveMethodsFromProject_Approach2.java) · [`Solution3310_RemoveMethodsFromProject_Approach3.java`](./Solution3310_RemoveMethodsFromProject_Approach3.java) | [Open Problem](https://leetcode.com/problems/remove-methods-from-project/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are maintaining a project that has `n` methods numbered from `0` to `n - 1`.

You are given two integers `n` and `k`, and a 2D integer array `invocations`, where `invocations[i] = [a_i, b_i]` indicates that method `a_i` invokes method `b_i`.

There is a known bug in method `k`. Method `k`, along with any method invoked by it, either **directly** or **indirectly** , are considered **suspicious** and we aim to remove them.

A group of methods can only be removed if no method **outside** the group invokes any methods **within** it.

Return an array containing all the remaining methods after removing all the **suspicious** methods. You may return the answer in _any order_. If it is not possible to remove **all** the suspicious methods, **none** should be removed.

**Example 1:**

**Input:** n = 4, k = 1, invocations = [[1,2],[0,1],[3,2]]

**Output:** [0,1,2,3]

**Explanation:**

![](./images/lc_3310_remove_methods_from_project_img1.png)

Method 2 and method 1 are suspicious, but they are directly invoked by methods 3 and 0, which are not suspicious. We return all elements without removing anything.

**Example 2:**

**Input:** n = 5, k = 0, invocations = [[1,2],[0,2],[0,1],[3,4]]

**Output:** [3,4]

**Explanation:**

![](./images/lc_3310_remove_methods_from_project_img2.png)

Methods 0, 1, and 2 are suspicious and they are not directly invoked by any other method. We can remove them.

**Example 3:**

**Input:** n = 3, k = 2, invocations = [[1,2],[0,1],[2,0]]

**Output:** []

**Explanation:**

![](./images/lc_3310_remove_methods_from_project_img3.png)

All methods are suspicious. We can remove them.

**Constraints:**

  * `1 <= n <= 10^5`
  * `0 <= k <= n - 1`
  * `0 <= invocations.length <= 2 * 10^5`
  * `invocations[i] == [a_i, b_i]`
  * `0 <= a_i, b_i <= n - 1`
  * `a_i != b_i`
  * `invocations[i] != invocations[j]`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3310_RemoveMethodsFromProject_Approach1.java`](./Solution3310_RemoveMethodsFromProject_Approach1.java)

```java
import java.util.*;

public class Solution3310_RemoveMethodsFromProject_Approach1 {

    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        List<Integer>[] edges = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            edges[i] = new ArrayList<>();
        }
        int[] inDegree = new int[n];

        for (int[] inv : invocations) {
            edges[inv[0]].add(inv[1]);
            inDegree[inv[1]]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(k);
        boolean[] suspicious = new boolean[n];
        suspicious[k] = true;

        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v : edges[u]) {
                inDegree[v]--;

                if (!suspicious[v]) {
                    queue.offer(v);
                    suspicious[v] = true;
                }
            }
        }

        boolean canRemoveAll = true;
        List<Integer> remaining = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (suspicious[i] && inDegree[i] > 0) {
                canRemoveAll = false;
                break;
            } else if (!suspicious[i]) {
                remaining.add(i);
            }
        }

        if (!canRemoveAll) {
            List<Integer> allNodes = new ArrayList<>(n);
            for (int i = 0; i < n; i++) {
                allNodes.add(i);
            }
            return allNodes;
        }

        return remaining;
    }
}
```

### 💡 Approach 2: Breath First Search + Greedy | Simple Implementation — [`Solution3310_RemoveMethodsFromProject_Approach2.java`](./Solution3310_RemoveMethodsFromProject_Approach2.java)

#### 📝 Explanation

**Intuition**

The given `invocations` naturally forms a `directed~graph`.

Starting from the buggy method `k`, every method reachable from `k` is considered `suspicious`.

Therefore, our first task is simply to find all suspicious methods.

---

However, finding the suspicious methods alone is not sufficient.

A suspicious group can only be removed if **no regular method invokes any suspicious method**.

In graph terms, there must not exist an edge $regular → suspicious$.

If such an edge exists, removing the suspicious group would leave a remaining method invoking a removed method, which is not allowed.

---

**Graph Traversal**

We first perform a graph traversal starting from `k` to mark every suspicious method.

During this traversal, whenever we visit an edge $$u\rightarrow v$$.

we decrement the in-degree of `v`.

This is equivalent to temporarily removing every edge originating from a suspicious method.

---

After the traversal finishes,

- every remaining in-degree represents an incoming edge from a `regular` method,
- since all incoming edges from suspicious methods have already been removed.

Therefore,

- if any suspicious method still has a positive in-degree,
- then there exists a regular method that invokes it,
- making the suspicious group impossible to remove.

Otherwise, every remaining incoming edge of a suspicious method has been eliminated, so the entire suspicious group can safely be removed.

---

**Complexity Analysis**

Time Complexity: `O(n + m)`
- where `n` is the number of nodes and `m` is the number of edges (i.e., the length of `invocations`). Initializing the various auxiliary arrays requires `O(n)` time; during search, each node is traversed at most once, and searching the entire graph requires `O(n + m)` time; constructing the result requires `O(n)` time. The total time required is `O(n + m)`.

Space Complexity: `O(n + m)`.
- Storing the graph with an adjacency list requires `O(n + m)`, and the remaining auxiliary arrays each require `O(n)` space.

{:style='width:230px'}

_Explanation source: [original post](https://leetcode.com/problems/remove-methods-from-project/solutions/8441793/)_

```java
import java.util.*;

public class Solution3310_RemoveMethodsFromProject_Approach2 {
    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        List<Integer>[] edges = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            edges[i] = new ArrayList<>();
        }
        int[] inDegree = new int[n];

        for (int[] inv : invocations) {
            edges[inv[0]].add(inv[1]);
            inDegree[inv[1]]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(k);
        boolean[] sus = new boolean[n];
        sus[k] = true;


        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v : edges[u]) {
                inDegree[v]--;

                if (!sus[v]) {
                    queue.offer(v);
                    sus[v] = true;
                }
            }
        }

        boolean canRemoveAll = true;
        List<Integer> rem = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (sus[i] && inDegree[i] > 0) {
                canRemoveAll = false;
                break;
            } else if (!sus[i]) {
                rem.add(i);
            }
        }

        if (!canRemoveAll) {
            List<Integer> allNodes = new ArrayList<>(n);
            for (int i = 0; i < n; i++) {
                allNodes.add(i);
            }
            return allNodes;
        }

        return rem;
    }
}
```

### 💡 Approach 3: DFS + Graph Traversal | Clean & Intuitive | O(N + M) | C++ | Java | Python — [`Solution3310_RemoveMethodsFromProject_Approach3.java`](./Solution3310_RemoveMethodsFromProject_Approach3.java)

#### 📝 Explanation

**Intuition**

The bug starts from method `k` and spreads to every method that can be reached from it through direct or indirect invocations. So, the first step is to identify all such suspicious methods.

However, we can only remove this entire suspicious group if it is completely isolated from the remaining methods. If there exists even one invocation from a non-suspicious method to a suspicious method, removing only the suspicious methods would leave the project in an invalid state. In that case, no method should be removed.

**Approach**

1. Build a directed graph where an edge `u -> v` means method `u` invokes method `v`.
2. Perform a DFS starting from method `k` to mark every reachable method as suspicious.
3. Traverse all invocation edges again.
   - If an edge goes from a **non-suspicious** method to a **suspicious** method, then the suspicious group cannot be removed.
   - Return all methods immediately.
4. Otherwise, collect and return all methods that are **not** marked suspicious.

**Complexity**

- **Time complexity:** `O(n + m)`
  - Building the graph takes `O(m)`.
  - DFS visits every method and invocation at most once: `O(n + m)`.
  - Checking all invocation edges takes `O(m)`.
  - Collecting the remaining methods takes `O(n)`.

- **Space complexity:** `O(n + m)`
  - Adjacency list: `O(m)`
  - Visited array: `O(n)`
  - DFS recursion stack: `O(n)` in the worst case.

_Explanation source: [original post](https://leetcode.com/problems/remove-methods-from-project/solutions/8441854/)_

```java
import java.util.*;

public class Solution3310_RemoveMethodsFromProject_Approach3 {

    void dfs(int node, HashMap<Integer, ArrayList<Integer>> invoke, int[] vis) {
        vis[node] = 1;

        if (!invoke.containsKey(node))
            return;

        for (int it : invoke.get(node)) {
            if (vis[it] == 0) {
                dfs(it, invoke, vis);
            }
        }
    }

    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        HashMap<Integer, ArrayList<Integer>> invoke = new HashMap<>();

        for (int[] it : invocations) {
            int u = it[0];
            int v = it[1];

            invoke.computeIfAbsent(u, x -> new ArrayList<>()).add(v);
        }

        int[] vis = new int[n];
        dfs(k, invoke, vis);

        List<Integer> rem = new ArrayList<>();

        for (int[] it : invocations) {
            int u = it[0];
            int v = it[1];

            if (vis[u] == 0 && vis[v] == 1) {
                for (int i = 0; i < n; i++)
                    rem.add(i);
                return rem;
            }
        }

        for (int i = 0; i < n; i++) {
            if (vis[i] == 0)
                rem.add(i);
        }

        return rem;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3310_RemoveMethodsFromProject_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3310_remove_methods_from_project/java/Solution3310_RemoveMethodsFromProject_Approach1Test.java)
- [`Solution3310_RemoveMethodsFromProject_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3310_remove_methods_from_project/java/Solution3310_RemoveMethodsFromProject_Approach2Test.java)
- [`Solution3310_RemoveMethodsFromProject_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3310_remove_methods_from_project/java/Solution3310_RemoveMethodsFromProject_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
