<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #1462 — Course Schedule IV

### *Graphs & Shortest Path · Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1462** | 🟡 Medium | Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort | [`Solution1462_CourseScheduleIv_Approach1.java`](./Solution1462_CourseScheduleIv_Approach1.java) · [`Solution1462_CourseScheduleIv_Approach2.java`](./Solution1462_CourseScheduleIv_Approach2.java) · [`Solution1462_CourseScheduleIv_Approach3.java`](./Solution1462_CourseScheduleIv_Approach3.java) | [Open Problem](https://leetcode.com/problems/course-schedule-iv/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are a total of `numCourses` courses you have to take, labeled from `0` to `numCourses - 1`. You are given an array `prerequisites` where `prerequisites[i] = [a_i, b_i]` indicates that you **must** take course `a_i` first if you want to take course `b_i`.

  * For example, the pair `[0, 1]` indicates that you have to take course `0` before you can take course `1`.



Prerequisites can also be **indirect**. If course `a` is a prerequisite of course `b`, and course `b` is a prerequisite of course `c`, then course `a` is a prerequisite of course `c`.

You are also given an array `queries` where `queries[j] = [u_j, v_j]`. For the `j^th` query, you should answer whether course `u_j` is a prerequisite of course `v_j` or not.

Return _a boolean array_`answer` _, where_`answer[j]`_is the answer to the_`j^th` _query._

**Example 1:**

![](./images/lc_1462_course_schedule_iv_img1.jpg)
    
    
    **Input:** numCourses = 2, prerequisites = [[1,0]], queries = [[0,1],[1,0]]
    **Output:** [false,true]
    **Explanation:** The pair [1, 0] indicates that you have to take course 1 before you can take course 0.
    Course 0 is not a prerequisite of course 1, but the opposite is true.
    

**Example 2:**
    
    
    **Input:** numCourses = 2, prerequisites = [], queries = [[1,0],[0,1]]
    **Output:** [false,false]
    **Explanation:** There are no prerequisites, and each course is independent.
    

**Example 3:**

![](./images/lc_1462_course_schedule_iv_img2.jpg)
    
    
    **Input:** numCourses = 3, prerequisites = [[1,2],[1,0],[2,0]], queries = [[1,0],[1,2]]
    **Output:** [true,true]
    

**Constraints:**

  * `2 <= numCourses <= 100`
  * `0 <= prerequisites.length <= (numCourses * (numCourses - 1) / 2)`
  * `prerequisites[i].length == 2`
  * `0 <= a_i, b_i <= numCourses - 1`
  * `a_i != b_i`
  * All the pairs `[a_i, b_i]` are **unique**.
  * The prerequisites graph has no cycles.
  * `1 <= queries.length <= 10^4`
  * `0 <= u_i, v_i <= numCourses - 1`
  * `u_i != v_i`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1462_CourseScheduleIv_Approach1.java`](./Solution1462_CourseScheduleIv_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Brute force :
    for each i th query
        start dfs from queries[i][0]
        if you reach queries[i][1] return True
        else False

Since there can be 10^4 queries, we cannot do dfs every time for each query to
find if there is a path between queries[i][0] and queries[i][1]

We must answer each query in O(1) time

What is transitive closure of a graph

It is a matrix m in which
m[i][j] is True if there j is reachable from i (can be a more than 1 edge path)
m[i][j] is False if j cannot be reached from i

Once we get the matrix of transitive closure, each query can be answered in O(1) time
eg: query = (x,y) , answer will be m[x][y]

To compute the matrix of transitive closure we use Floyd Warshall\'s algorithm which takes O(n^3) time and O(n^2) space.

Python3

C++

Java

_Explanation source: [original post](https://leetcode.com/problems/course-schedule-iv/solutions/660578/)_

```java
import java.util.*;

public class Solution1462_CourseScheduleIv_Approach1 {

    // Performs DFS and returns true if there's a path between src and target
    // and false otherwise.
    private boolean isPrerequisite(
        Map<Integer, List<Integer>> adjList,
        boolean[] visited,
        int src,
        int target
    ) {
        visited[src] = true;

        if (src == target) {
            return true;
        }

        boolean answer = false;
        List<Integer> neighbors = adjList.getOrDefault(src, new ArrayList<>());
        for (int adj : neighbors) {
            if (!visited[adj]) {
                answer =
                    answer || isPrerequisite(adjList, visited, adj, target);
            }
        }
        return answer;
    }

    public List<Boolean> checkIfPrerequisite(
        int numCourses,
        int[][] prerequisites,
        int[][] queries
    ) {
        Map<Integer, List<Integer>> adjList = new HashMap<>();

        for (int[] edge : prerequisites) {
            adjList
                .computeIfAbsent(edge[0], k -> new ArrayList<>())
                .add(edge[1]);
        }

        List<Boolean> result = new ArrayList<>();
        for (int i = 0; i < queries.length; i++) {
            // Reset the visited array for each query
            boolean[] visited = new boolean[numCourses];
            result.add(
                isPrerequisite(adjList, visited, queries[i][0], queries[i][1])
            );
        }

        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1462_CourseScheduleIv_Approach2.java`](./Solution1462_CourseScheduleIv_Approach2.java)

```java
import java.util.*;

public class Solution1462_CourseScheduleIv_Approach2 {

    // Iterate over each node and perform BFS starting from it.
    // Mark the starting node as a prerequisite to all the nodes in the BFS
    // traversal.
    private void preprocess(
        int numCourses,
        int[][] prerequisites,
        Map<Integer, List<Integer>> adjList,
        boolean[][] isPrerequisite
    ) {
        for (int i = 0; i < numCourses; i++) {
            Queue<Integer> q = new LinkedList<>();
            q.offer(i);

            while (!q.isEmpty()) {
                int node = q.poll();

                for (int adj : adjList.getOrDefault(node, new ArrayList<>())) {
                    // If we have marked i as a prerequisite of adj it implies we
                    // have visited it. This is equivalent to using a visited
                    // array.
                    if (!isPrerequisite[i][adj]) {
                        isPrerequisite[i][adj] = true;
                        q.offer(adj);
                    }
                }
            }
        }
    }

    public List<Boolean> checkIfPrerequisite(
        int numCourses,
        int[][] prerequisites,
        int[][] queries
    ) {
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        for (int[] edge : prerequisites) {
            adjList
                .computeIfAbsent(edge[0], k -> new ArrayList<>())
                .add(edge[1]);
        }

        boolean[][] isPrerequisite = new boolean[numCourses][numCourses];
        preprocess(numCourses, prerequisites, adjList, isPrerequisite);

        List<Boolean> answer = new ArrayList<>();
        for (int[] query : queries) {
            answer.add(isPrerequisite[query[0]][query[1]]);
        }

        return answer;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1462_CourseScheduleIv_Approach3.java`](./Solution1462_CourseScheduleIv_Approach3.java)

```java
import java.util.*;

public class Solution1462_CourseScheduleIv_Approach3 {

    public List<Boolean> checkIfPrerequisite(
        int numCourses,
        int[][] prerequisites,
        int[][] queries
    ) {
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        int[] indegree = new int[numCourses];

        for (int[] edge : prerequisites) {
            adjList
                .computeIfAbsent(edge[0], k -> new ArrayList<>())
                .add(edge[1]);
            indegree[edge[1]]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        // Map from the node as key to the set of prerequisite nodes.
        Map<Integer, Set<Integer>> nodePrerequisites = new HashMap<>();

        while (!q.isEmpty()) {
            int node = q.poll();

            for (int adj : adjList.getOrDefault(node, new ArrayList<>())) {
                // Add node and prerequisites of the node to the prerequisites of adj
                nodePrerequisites
                    .computeIfAbsent(adj, k -> new HashSet<>())
                    .add(node);
                for (int prereq : nodePrerequisites.getOrDefault(
                    node,
                    new HashSet<>()
                )) {
                    nodePrerequisites.get(adj).add(prereq);
                }

                indegree[adj]--;
                if (indegree[adj] == 0) {
                    q.offer(adj);
                }
            }
        }

        List<Boolean> answer = new ArrayList<>();
        for (int[] query : queries) {
            answer.add(
                nodePrerequisites
                    .getOrDefault(query[1], new HashSet<>())
                    .contains(query[0])
            );
        }

        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1462_CourseScheduleIv_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_1462_course_schedule_iv/java/Solution1462_CourseScheduleIv_Approach1Test.java)
- [`Solution1462_CourseScheduleIv_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_1462_course_schedule_iv/java/Solution1462_CourseScheduleIv_Approach2Test.java)
- [`Solution1462_CourseScheduleIv_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_1462_course_schedule_iv/java/Solution1462_CourseScheduleIv_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
