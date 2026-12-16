<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2050 — Parallel Courses III

### *Graphs & Shortest Path · Array, Dynamic Programming, Graph Theory, Topological Sort, Directed Acyclic Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2050** | 🔴 Hard | Array, Dynamic Programming, Graph Theory, Topological Sort, Directed Acyclic Graph | [`Solution2050_ParallelCoursesIii_Approach1.java`](./Solution2050_ParallelCoursesIii_Approach1.java) · [`Solution2050_ParallelCoursesIii_Approach2.java`](./Solution2050_ParallelCoursesIii_Approach2.java) · [`Solution2050_ParallelCoursesIii_Approach3.java`](./Solution2050_ParallelCoursesIii_Approach3.java) | [Open Problem](https://leetcode.com/problems/parallel-courses-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n`, which indicates that there are `n` courses labeled from `1` to `n`. You are also given a 2D integer array `relations` where `relations[j] = [prevCourse_j, nextCourse_j]` denotes that course `prevCourse_j` has to be completed **before** course `nextCourse_j` (prerequisite relationship). Furthermore, you are given a **0-indexed** integer array `time` where `time[i]` denotes how many **months** it takes to complete the `(i+1)^th` course.

You must find the **minimum** number of months needed to complete all the courses following these rules:

  * You may start taking a course at **any time** if the prerequisites are met.
  * **Any number of courses** can be taken at the **same time**.



Return _the**minimum** number of months needed to complete all the courses_.

**Note:** The test cases are generated such that it is possible to complete every course (i.e., the graph is a directed acyclic graph).

**Example 1:**

**![](./images/lc_2050_parallel_courses_iii_img1.png)**
    
    
    **Input:** n = 3, relations = [[1,3],[2,3]], time = [3,2,5]
    **Output:** 8
    **Explanation:** The figure above represents the given graph and the time required to complete each course. 
    We start course 1 and course 2 simultaneously at month 0.
    Course 1 takes 3 months and course 2 takes 2 months to complete respectively.
    Thus, the earliest time we can start course 3 is at month 3, and the total time required is 3 + 5 = 8 months.
    

**Example 2:**

**![](./images/lc_2050_parallel_courses_iii_img2.png)**
    
    
    **Input:** n = 5, relations = [[1,5],[2,5],[3,5],[3,4],[4,5]], time = [1,2,3,4,5]
    **Output:** 12
    **Explanation:** The figure above represents the given graph and the time required to complete each course.
    You can start courses 1, 2, and 3 at month 0.
    You can complete them after 1, 2, and 3 months respectively.
    Course 4 can be taken only after course 3 is completed, i.e., after 3 months. It is completed after 3 + 4 = 7 months.
    Course 5 can be taken only after courses 1, 2, 3, and 4 have been completed, i.e., after max(1,2,3,7) = 7 months.
    Thus, the minimum time needed to complete all the courses is 7 + 5 = 12 months.
    

**Constraints:**

  * `1 <= n <= 5 * 10^4`
  * `0 <= relations.length <= min(n * (n - 1) / 2, 5 * 10^4)`
  * `relations[j].length == 2`
  * `1 <= prevCourse_j, nextCourse_j <= n`
  * `prevCourse_j != nextCourse_j`
  * All the pairs `[prevCourse_j, nextCourse_j]` are **unique**.
  * `time.length == n`
  * `1 <= time[i] <= 10^4`
  * The given graph is a directed acyclic graph.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2050_ParallelCoursesIii_Approach1.java`](./Solution2050_ParallelCoursesIii_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem Explanation: \uD83E\uDDAF**

**You are given a list of courses with prerequisites and a duration for each course. You want to complete all the courses while adhering to the prerequisites. The goal is to minimize the time it takes to complete all the courses.**

---

**DFS + Memoization (Top-Down DP): \uD83D\uDE80**

**1. Create a graph to represent the prerequisites using an adjacency list.**

**2. Create a memoization table (an array) to store the minimum time needed to complete each course.**

**3. Define a recursive function to calculate the minimum time to complete a course**

- a. If the course has already been calculated, return its value from the memoization table.
- b. If the course has no prerequisites, its time is simply its own duration.
- c. Otherwise, calculate the time to complete this course as the maximum time among its prerequisites plus its own duration.
- d. Store this calculated time in the memoization table and return it.

**4. Initialize a variable to keep track of the overall minimum time.**

**5. For each course, calculate its minimum time using the recursive function and update the overall minimum time if necessary.**

**6. The overall minimum time is the answer.**

---

**Time and Space Complexity Analysis: \u23F2\uFE0F**

- **Time Complexity:** $$O(V + E)$$, where V is the number of courses and E is the number of prerequisite relations. The memoization table ensures that each course\'s time is calculated only once.
- **Space Complexity:** $$O(V)$$ for the memoization table and $$O(E)$$ for the graph.
---

_Explanation source: [original post](https://leetcode.com/problems/parallel-courses-iii/solutions/4180303/)_

```java
import java.util.*;

public class Solution2050_ParallelCoursesIii_Approach1 {
    public int minimumTime(int n, int[][] relations, int[] time) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 0; i < n; i++) {
            graph.put(i, new ArrayList<>());
        }
        
        int[] indegree = new int[n];
        for (int[] edge: relations) {
            int x = edge[0] - 1;
            int y = edge[1] - 1;
            graph.get(x).add(y);
            indegree[y]++;
        }
        
        Queue<Integer> queue = new LinkedList<>();
        int[] maxTime = new int[n];
        
        for (int node = 0; node < n; node++) {
            if (indegree[node] == 0) {
                queue.add(node);
                maxTime[node] = time[node];
            }
        }
        
        while (!queue.isEmpty()) {
            int node = queue.remove();
            for (int neighbor: graph.get(node)) {
                maxTime[neighbor] = Math.max(maxTime[neighbor], maxTime[node] + time[neighbor]);
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }
        
        int ans = 0;
        for (int node = 0; node < n; node++) {
            ans = Math.max(ans, maxTime[node]);
        }

        return ans;
    }
    
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2050_ParallelCoursesIii_Approach2.java`](./Solution2050_ParallelCoursesIii_Approach2.java)

```java
import java.util.*;

public class Solution2050_ParallelCoursesIii_Approach2 {
    Map<Integer, List<Integer>> graph = new HashMap<>();
    Map<Integer, Integer> memo = new HashMap<>();
    
    public int minimumTime(int n, int[][] relations, int[] time) {
        for (int i = 0; i < n; i++) {
            graph.put(i, new ArrayList<>());
        }
        
        for (int[] edge: relations) {
            int x = edge[0] - 1;
            int y = edge[1] - 1;
            graph.get(x).add(y);
        }
        
        int ans = 0;
        for (int node = 0; node < n; node++) {
            ans = Math.max(ans, dfs(node, time));
        }

        return ans;
    }
    
    public int dfs(int node, int[] time) {
        if (memo.containsKey(node)) {
            return memo.get(node);
        }
        
        if (graph.get(node).size() == 0) {
            return time[node];
        }
        
        int ans = 0;
        for (int neighbor: graph.get(node)) {
            ans = Math.max(ans, dfs(neighbor, time));
        }
        
        memo.put(node, time[node] + ans);
        return time[node] + ans;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution2050_ParallelCoursesIii_Approach3.java`](./Solution2050_ParallelCoursesIii_Approach3.java)

```java
import java.util.*;

public class Solution2050_ParallelCoursesIii_Approach3 {
    public int minimumTime(int n, int[][] relations, int[] time) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int[] relation : relations) {
            int src = relation[0];
            int dst = relation[1];
            adj.putIfAbsent(src, new ArrayList<>());
            adj.get(src).add(dst);
        }

        Map<Integer, Integer> maxTime = new HashMap<>();

        for (int i = 1; i <= n; i++) {
            dfs(i, time, adj, maxTime);
        }

        return maxTime.values().stream().max(Integer::compareTo).get();
    }

    private int dfs(int src, int[] time, Map<Integer, List<Integer>> adj, Map<Integer, Integer> maxTime) {
        if (maxTime.containsKey(src)) {
            return maxTime.get(src);
        }

        int res = time[src - 1];
        for (int nei : adj.getOrDefault(src, new ArrayList<>())) {
            res = Math.max(res, time[src - 1] + dfs(nei, time, adj, maxTime));
        }
        maxTime.put(src, res);
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2050_ParallelCoursesIii_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2050_parallel_courses_iii/java/Solution2050_ParallelCoursesIii_Approach1Test.java)
- [`Solution2050_ParallelCoursesIii_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2050_parallel_courses_iii/java/Solution2050_ParallelCoursesIii_Approach2Test.java)
- [`Solution2050_ParallelCoursesIii_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_2050_parallel_courses_iii/java/Solution2050_ParallelCoursesIii_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
