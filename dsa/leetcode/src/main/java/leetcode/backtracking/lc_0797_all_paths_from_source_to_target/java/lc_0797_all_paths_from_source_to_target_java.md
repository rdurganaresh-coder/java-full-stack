<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #797 — All Paths From Source to Target

### *Backtracking · Backtracking, Depth-First Search, Breadth-First Search, Graph Theory, Directed Acyclic Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#797** | 🟡 Medium | Backtracking, Depth-First Search, Breadth-First Search, Graph Theory, Directed Acyclic Graph | [`Solution0797_AllPathsFromSourceToTarget_Approach1.java`](./Solution0797_AllPathsFromSourceToTarget_Approach1.java) · [`Solution0797_AllPathsFromSourceToTarget_Approach2.java`](./Solution0797_AllPathsFromSourceToTarget_Approach2.java) · [`Solution0797_AllPathsFromSourceToTarget_Approach3.java`](./Solution0797_AllPathsFromSourceToTarget_Approach3.java) | [Open Problem](https://leetcode.com/problems/all-paths-from-source-to-target/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a directed acyclic graph (**DAG**) of `n` nodes labeled from `0` to `n - 1`, find all possible paths from node `0` to node `n - 1` and return them in **any order**.

The graph is given as follows: `graph[i]` is a list of all nodes you can visit from node `i` (i.e., there is a directed edge from node `i` to node `graph[i][j]`).

**Example 1:**

![](./images/lc_0797_all_paths_from_source_to_target_img1.jpg)
    
    
    **Input:** graph = [[1,2],[3],[3],[]]
    **Output:** [[0,1,3],[0,2,3]]
    **Explanation:** There are two paths: 0 -> 1 -> 3 and 0 -> 2 -> 3.
    

**Example 2:**

![](./images/lc_0797_all_paths_from_source_to_target_img2.jpg)
    
    
    **Input:** graph = [[4,3,1],[3,2,4],[3],[4],[]]
    **Output:** [[0,4],[0,3,4],[0,1,3,4],[0,1,2,3,4],[0,1,4]]
    

**Constraints:**

  * `n == graph.length`
  * `2 <= n <= 15`
  * `0 <= graph[i][j] < n`
  * `graph[i][j] != i` (i.e., there will be no self-loops).
  * All the elements of `graph[i]` are **unique**.
  * The input graph is **guaranteed** to be a **DAG**.

---

## ☕ Java Solutions

### 💡 Approach 1: 90% Beats || Easy & Simple JAVA Solution — [`Solution0797_AllPathsFromSourceToTarget_Approach1.java`](./Solution0797_AllPathsFromSourceToTarget_Approach1.java)

#### 📝 Explanation

**Complexity**

Let P = total number of paths from source to target
Let L = average length of a path (≤ n)
- Time complexity:$$O(P*L)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(P*L)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/all-paths-from-source-to-target/solutions/7469999/)_

```java
import java.util.*;

public class Solution0797_AllPathsFromSourceToTarget_Approach1 {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>>ans = new ArrayList<>();
        List<Integer>list = new ArrayList<>();
        list.add(0);
        dfs(0,graph,ans,list);

        return ans;

    }

    public void dfs(int vtx,int graph[][], List<List<Integer>>ans, List<Integer>list){
        if(vtx==graph.length-1){
            ans.add(new ArrayList<>(list));
        }

        for(int ngbr : graph[vtx]){
            list.add(ngbr);
            dfs(ngbr,graph,ans,list);
            list.remove(list.size()-1);
        }
    }
}
```

### 💡 Approach 2: 🚀✨ Find All Paths 🛤️ from Source to Target 🎯 using DFS + Backtracking | Clean & Optimized 💯🔥 — [`Solution0797_AllPathsFromSourceToTarget_Approach2.java`](./Solution0797_AllPathsFromSourceToTarget_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

When we have a directed acyclic graph (DAG), we want to find all possible paths from node 0 (source) to node N-1 (target).
👉 The natural thought?
➡️ Explore every possible route starting from the source, track the nodes visited, and if we reach the target, save the path!

---

**🛠️ Approach**

1️⃣ DFS + Backtracking

Start DFS from node 0.

Maintain a current path list that records the nodes visited.

2️⃣ Base Case:

If we reach the last node (N-1) → add the current path to the result.

3️⃣ Recursive Exploration:

For each neighbor of the current node:

Add neighbor to the path ➕

Recurse (DFS)

Backtrack by removing the neighbor ➖

4️⃣ Return all collected paths.

---

**⏳ Complexity**

**Time Complexity**

🔹 **O(2^N)** in worst case (every node may branch into multiple paths).

**Space Complexity**

🔹 **O(N)** for recursion stack + path tracking.

---

_Explanation source: [original post](https://leetcode.com/problems/all-paths-from-source-to-target/solutions/7008528/)_

```java
import java.util.*;

public class Solution0797_AllPathsFromSourceToTarget_Approach2 {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        // Start DFS from node 0
        path.add(0);
        dfs(graph, 0, path, result);
        return result;
    }

    private void dfs(int[][] graph, int node, List<Integer> path, List<List<Integer>> result) {
        // If we reach the last node, add the path to result
        if (node == graph.length - 1) {
            result.add(new ArrayList<>(path)); // make a copy
            return;
        }

        // Explore neighbors
        for (int neighbor : graph[node]) {
            path.add(neighbor);          // Choose
            dfs(graph, neighbor, path, result); // Explore
            path.remove(path.size() - 1); // Un-choose (backtrack)
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0797_AllPathsFromSourceToTarget_Approach3.java`](./Solution0797_AllPathsFromSourceToTarget_Approach3.java)

```java
import java.util.*;

public class Solution0797_AllPathsFromSourceToTarget_Approach3 {

    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        list.add(0);
        dfs(ans, graph, list, 0);
        return ans;
    }

    public void dfs(
        List<List<Integer>> ans,
        int[][] graph,
        List<Integer> list,
        int i
    ) {
        if (i == graph.length - 1) {
            ans.add(new ArrayList<Integer>(list));
            return;
        }
        for (int val : graph[i]) {
            list.add(val);
            dfs(ans, graph, list, val);
            list.remove(list.size() - 1);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0797_AllPathsFromSourceToTarget_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0797_all_paths_from_source_to_target/java/Solution0797_AllPathsFromSourceToTarget_Approach1Test.java)
- [`Solution0797_AllPathsFromSourceToTarget_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0797_all_paths_from_source_to_target/java/Solution0797_AllPathsFromSourceToTarget_Approach2Test.java)
- [`Solution0797_AllPathsFromSourceToTarget_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0797_all_paths_from_source_to_target/java/Solution0797_AllPathsFromSourceToTarget_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
