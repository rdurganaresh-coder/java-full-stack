<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #207 — Course Schedule

### *Graphs & Shortest Path · Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Directed Acyclic Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#207** | 🟡 Medium | Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Directed Acyclic Graph | [`Solution0207_CourseSchedule_Approach1.java`](./Solution0207_CourseSchedule_Approach1.java) · [`Solution0207_CourseSchedule_Approach2.java`](./Solution0207_CourseSchedule_Approach2.java) | [Open Problem](https://leetcode.com/problems/course-schedule/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are a total of `numCourses` courses you have to take, labeled from `0` to `numCourses - 1`. You are given an array `prerequisites` where `prerequisites[i] = [a_i, b_i]` indicates that you **must** take course `b_i` first if you want to take course `a_i`.

  * For example, the pair `[0, 1]`, indicates that to take course `0` you have to first take course `1`.



Return `true` if you can finish all courses. Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** numCourses = 2, prerequisites = [[1,0]]
    **Output:** true
    **Explanation:** There are a total of 2 courses to take. 
    To take course 1 you should have finished course 0. So it is possible.
    

**Example 2:**
    
    
    **Input:** numCourses = 2, prerequisites = [[1,0],[0,1]]
    **Output:** false
    **Explanation:** There are a total of 2 courses to take. 
    To take course 1 you should have finished course 0, and to take course 0 you should also have finished course 1. So it is impossible.
    

**Constraints:**

  * `1 <= numCourses <= 2000`
  * `0 <= prerequisites.length <= 5000`
  * `prerequisites[i].length == 2`
  * `0 <= a_i, b_i < numCourses`
  * All the pairs prerequisites[i] are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: BFS + DFS Approach Explained🧠| Kahn's Algorithm🎯| Java, Javascript, Python, C++ Code — [`Solution0207_CourseSchedule_Approach1.java`](./Solution0207_CourseSchedule_Approach1.java)

#### 📝 Explanation

**🎓 Approach I (DFS Approach)**

**Intuition**

The problem is equivalent to checking for a **cycle** in the prerequisite graph. A cycle means certain courses require each other, making completion impossible. **DFS** efficiently detects cycles in a directed graph using a recursion path tracker.

-----

**Approach**

Use **DFS** with two state arrays:

1.  **Graph:** Build the adjacency list where $pre \to course$.
2.  **State Arrays:** Use `vis` (fully explored) and `path` (on current recursion stack).
3.  **Cycle Check:** Start DFS from unvisited nodes. If DFS encounters a node already in the current `path`, a cycle is found, return `false`.
4.  **Completion:** If DFS finishes without finding a cycle, the schedule is possible, return `true`.

-----

**Complexity**

  * Time complexity: $$O(V + E)$$
      * Visits every course (V) and every prerequisite (E) once.
  * Space complexity: $$O(V + E)$$
      * For the adjacency list and the state arrays.

-----

-----

**🎓 Approach II (BFS/Kahn's Algorithm Approach)**

**Intuition**

The problem is solved if a **Topological Sort** exists, which is guaranteed if there are **no cycles**. **Kahn's Algorithm** (BFS) performs topological sorting by prioritizing courses with **zero in-degree** (no prerequisites).

-----

**Approach**

Use **Kahn's Algorithm (BFS)** based on in-degrees:

1.  **Graph & In-Degree:** Build the adjacency list and count the in-degree (prerequisites) for each course.
2.  **Queue Init:** Add all courses with an in-degree of **0** to a queue.
3.  **BFS:** Process the queue, decrementing the in-degree of neighbors. If a neighbor's in-degree hits 0, enqueue it. Track the count of processed courses.
4.  **Result:** If the final `count` equals `numCourses`, no cycle exists, return `true`.

-----

**Complexity**

  * Time complexity: $$O(V + E)$$
      * Processes every course (V) and every prerequisite (E) once.
  * Space complexity: $$O(V + E)$$
      * For the adjacency list, in-degree array, and the queue.

-----

**Upvote**

-----

_Explanation source: [original post](https://leetcode.com/problems/course-schedule/solutions/7298103/)_

```java
import java.util.*;

public class Solution0207_CourseSchedule_Approach1 {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());

        for (int[] pre : prerequisites)
            adj.get(pre[1]).add(pre[0]);

        boolean[] vis = new boolean[numCourses];
        boolean[] path = new boolean[numCourses];

        for (int i = 0; i < numCourses; i++)
            if (!vis[i] && dfs(i, adj, vis, path)) return false;

        return true;
    }

    private boolean dfs(int node, List<List<Integer>> adj, boolean[] vis, boolean[] path) {
        vis[node] = path[node] = true;

        for (int next : adj.get(node))
            if (!vis[next] && dfs(next, adj, vis, path)) return true;
            else if (path[next]) return true;
            
        path[node] = false;
        return false;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0207_CourseSchedule_Approach2.java`](./Solution0207_CourseSchedule_Approach2.java)

```java
import java.util.*;

public class Solution0207_CourseSchedule_Approach2 {

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < prerequisites.length; i++) {
            adj.get(prerequisites[i][0]).add(prerequisites[i][1]);
        }

        int[] visited = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            if (visited[i] == 0) {
                if (isCyclic(adj, visited, i)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isCyclic(List<List<Integer>> adj, int[] visited, int curr) {
        if (visited[curr] == 2) {
            return true;
        }

        visited[curr] = 2;
        for (int i = 0; i < adj.get(curr).size(); i++) {
            if (visited[adj.get(curr).get(i)] != 1) {
                if (isCyclic(adj, visited, adj.get(curr).get(i))) {
                    return true;
                }
            }
        }
        visited[curr] = 1;
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0207_CourseSchedule_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_0207_course_schedule/java/Solution0207_CourseSchedule_Approach1Test.java)
- [`Solution0207_CourseSchedule_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_0207_course_schedule/java/Solution0207_CourseSchedule_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
