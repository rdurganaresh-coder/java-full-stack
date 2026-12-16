<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #851 — Loud and Rich

### *Graphs & Shortest Path · Array, Depth-First Search, Graph Theory, Topological Sort, Directed Acyclic Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#851** | 🟡 Medium | Array, Depth-First Search, Graph Theory, Topological Sort, Directed Acyclic Graph | [`Solution0851_LoudAndRich_Approach1.java`](./Solution0851_LoudAndRich_Approach1.java) · [`Solution0851_LoudAndRich_Approach2.java`](./Solution0851_LoudAndRich_Approach2.java) | [Open Problem](https://leetcode.com/problems/loud-and-rich/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a group of `n` people labeled from `0` to `n - 1` where each person has a different amount of money and a different level of quietness.

You are given an array `richer` where `richer[i] = [a_i, b_i]` indicates that `a_i` has more money than `b_i` and an integer array `quiet` where `quiet[i]` is the quietness of the `i^th` person. All the given data in richer are **logically correct** (i.e., the data will not lead you to a situation where `x` is richer than `y` and `y` is richer than `x` at the same time).

Return _an integer array_`answer` _where_`answer[x] = y` _if_`y` _is the least quiet person (that is, the person_`y` _with the smallest value of_`quiet[y]`_) among all people who definitely have equal to or more money than the person_`x`.

**Example 1:**
    
    
    **Input:** richer = [[1,0],[2,1],[3,1],[3,7],[4,3],[5,3],[6,3]], quiet = [3,2,5,4,6,1,7,0]
    **Output:** [5,5,2,5,4,5,6,7]
    **Explanation:** 
    answer[0] = 5.
    Person 5 has more money than 3, which has more money than 1, which has more money than 0.
    The only person who is quieter (has lower quiet[x]) is person 7, but it is not clear if they have more money than person 0.
    answer[7] = 7.
    Among all people that definitely have equal to or more money than person 7 (which could be persons 3, 4, 5, 6, or 7), the person who is the quietest (has lower quiet[x]) is person 7.
    The other answers can be filled out with similar reasoning.
    

**Example 2:**
    
    
    **Input:** richer = [], quiet = [0]
    **Output:** [0]
    

**Constraints:**

  * `n == quiet.length`
  * `1 <= n <= 500`
  * `0 <= quiet[i] < n`
  * All the values of `quiet` are **unique**.
  * `0 <= richer.length <= n * (n - 1) / 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * All the pairs of `richer` are **unique**.
  * The observations in `richer` are all logically consistent.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0851_LoudAndRich_Approach1.java`](./Solution0851_LoudAndRich_Approach1.java)

```java
import java.util.*;

public class Solution0851_LoudAndRich_Approach1 {
    ArrayList<Integer>[] graph;
    int[] answer;
    int[] quiet;

    public int[] loudAndRich(int[][] richer, int[] quiet) {
        int N = quiet.length;
        graph = new ArrayList[N];
        answer = new int[N];
        this.quiet = quiet;

        for (int node = 0; node < N; ++node)
            graph[node] = new ArrayList<Integer>();

        for (int[] edge: richer)
            graph[edge[1]].add(edge[0]);

        Arrays.fill(answer, -1);

        for (int node = 0; node < N; ++node)
            dfs(node);
        return answer;
    }

    public int dfs(int node) {
        if (answer[node] == -1) {
            answer[node] = node;
            for (int child: graph[node]) {
                int cand = dfs(child);
                if (quiet[cand] < quiet[answer[node]])
                    answer[node] = cand;
            }
        }
        return answer[node];
    }
}
```

### 💡 Approach 2: DFS with Memoization || 6 ms ⏳ — [`Solution0851_LoudAndRich_Approach2.java`](./Solution0851_LoudAndRich_Approach2.java)

#### 📝 Explanation

**🎩💰 **Problem: Loud and Rich** 🏆**

**🎯 **Objective**

Given a list of **richer** relationships and an array representing the **quietness** of each person, return an array where the `i-th` index contains the person who is the **quietest** among all people who are at least as rich as `i`.

🔹 **Each person has a wealth ranking**
🔹 **We need to find the quietest person in their reach**

---

**🏗️ **Understanding the Problem with an Example**

🔢 **Input:**

📊 **Graph Representation:**

🔹 **Each arrow points to a richer person**
🔹 **Our goal:** Find the **quietest** person reachable from each node

---

**💡 **Intuition** 🤔💭**

The problem can be modeled as a **Directed Graph**, where:
✅ **Each person is a node**
✅ **Each edge (`x → y`) means `x` is richer than `y`**
✅ **We need to find the quietest person reachable from each node**

🔍 **Depth-First Search (DFS) with Memoization** is a great choice because:
💾 **It avoids redundant calculations**
🔄 **It explores all richer connections recursively**

---

**🚀 **Approach: Graph + DFS with Memoization**

**🔢 **Steps**

🔹 **1️⃣ Create a Graph** → Convert `richer[][]` into an adjacency list where `y → x` (i.e., `y` is poorer than `x`)
🔹 **2️⃣ Initialize Answer Array (`ans[]`)** → Fill it with `-1` (indicating unprocessed nodes)
🔹 **3️⃣ Perform DFS Traversal**
   - Explore all **richer** nodes for each person
   - Find the **quietest** person in their reach
   - Store the result in `ans[]` (Memoization 🏆)

---

**📝 **Code Walkthrough** 🖥️⚡**

---

**📊 **Example Walkthrough**

| Person 🧑‍💼 | Richer People 💰 | Quietest Person 🤫 |
|------------|----------------|------------------|
| **0** | {1, 3, 7, 5} | `5` |
| **1** | {2, 3, 7, 5} | `5` |
| **2** | {} | `2` |
| **3** | {4, 5, 6} | `5` |
| **4** | {} | `4` |
| **5** | {} | `5` |
| **6** | {} | `6` |
| **7** | {} | `7` |

✅ **Final Output:**

---

**⏳ **Time and Space Complexity Analysis** 📊**

| Complexity ⏳ | Explanation 📝 |
|--------------|--------------|
| 🕒 **Time Complexity** | `O(N + E)`, where `N` is the number of people and `E` is the number of richer relations. DFS visits each node once. |
| 🗄 **Space Complexity** | `O(N + E)`, for storing the graph and recursion stack. |

---

**🎯 **Key Takeaways**

✅ **Graph-Based DFS Approach** ensures efficient traversal 🚀
✅ **Memoization (`ans[]`)** avoids redundant calculations 💾
✅ **Handles large constraints efficiently (`O(N + E)`)** 🎯

🔥 **Optimized, fast, and clean solution!** 🚀🎩

_Explanation source: [original post](https://leetcode.com/problems/loud-and-rich/solutions/6599982/)_

```java
import java.util.*;

public class Solution0851_LoudAndRich_Approach2 {
    public int[] loudAndRich(int[][] richer, int[] quiet) {
        int n = quiet.length;
        ArrayList<Integer>[] graph = new ArrayList[n];
        
        // 🔹 Step 1: Initialize adjacency list
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        
        // 🔹 Step 2: Build the graph (y → x means y is poorer than x)
        for (int[] rich : richer) {
            graph[rich[1]].add(rich[0]);
        }
        
        int[] ans = new int[n];
        Arrays.fill(ans, -1); // -1 means unprocessed
        
        // 🔹 Step 3: DFS to find the quietest person for each node
        for (int i = 0; i < n; i++) {
            if (ans[i] == -1) {
                dfs(graph, i, quiet, ans);
            }
        }
        
        return ans;
    }
    
    private int dfs(ArrayList<Integer>[] graph, int node, int[] quiet, int[] ans) {
        if (ans[node] != -1) {
            return ans[node]; // Return memoized result
        }
        
        int min = node; // Start with current person
        
        for (int next : graph[node]) {
            int cur = dfs(graph, next, quiet, ans); // Recursive DFS
            
            // 🔍 If a quieter person is found, update `min`
            if (quiet[cur] < quiet[min]) {
                min = cur;
            }
        }
        
        ans[node] = min; // Store the result for memoization
        return min;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0851_LoudAndRich_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_0851_loud_and_rich/java/Solution0851_LoudAndRich_Approach1Test.java)
- [`Solution0851_LoudAndRich_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_0851_loud_and_rich/java/Solution0851_LoudAndRich_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
