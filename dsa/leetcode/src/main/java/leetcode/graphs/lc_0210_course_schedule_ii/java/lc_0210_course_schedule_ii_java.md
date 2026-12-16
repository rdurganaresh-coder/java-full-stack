<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #210 — Course Schedule II

### *Graphs & Shortest Path · Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#210** | 🟡 Medium | Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort | [`Solution0210_CourseScheduleIi_Approach1.java`](./Solution0210_CourseScheduleIi_Approach1.java) · [`Solution0210_CourseScheduleIi_Approach2.java`](./Solution0210_CourseScheduleIi_Approach2.java) · [`Solution0210_CourseScheduleIi_Approach3.java`](./Solution0210_CourseScheduleIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/course-schedule-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are a total of `numCourses` courses you have to take, labeled from `0` to `numCourses - 1`. You are given an array `prerequisites` where `prerequisites[i] = [a_i, b_i]` indicates that you **must** take course `b_i` first if you want to take course `a_i`.

  * For example, the pair `[0, 1]`, indicates that to take course `0` you have to first take course `1`.



Return _the ordering of courses you should take to finish all courses_. If there are many valid answers, return **any** of them. If it is impossible to finish all courses, return **an empty array**.

**Example 1:**
    
    
    **Input:** numCourses = 2, prerequisites = [[1,0]]
    **Output:** [0,1]
    **Explanation:** There are a total of 2 courses to take. To take course 1 you should have finished course 0. So the correct course order is [0,1].
    

**Example 2:**
    
    
    **Input:** numCourses = 4, prerequisites = [[1,0],[2,0],[3,1],[3,2]]
    **Output:** [0,2,1,3]
    **Explanation:** There are a total of 4 courses to take. To take course 3 you should have finished both courses 1 and 2. Both courses 1 and 2 should be taken after you finished course 0.
    So one correct course order is [0,1,2,3]. Another correct ordering is [0,2,1,3].
    

**Example 3:**
    
    
    **Input:** numCourses = 1, prerequisites = []
    **Output:** [0]
    

**Constraints:**

  * `1 <= numCourses <= 2000`
  * `0 <= prerequisites.length <= numCourses * (numCourses - 1)`
  * `prerequisites[i].length == 2`
  * `0 <= a_i, b_i < numCourses`
  * `a_i != b_i`
  * All the pairs `[a_i, b_i]` are **distinct**.

---

## ☕ Java Solutions

### 💡 Approach 1: CPP/JAVA/PYTHON ||🫅Kahn's Algo ||🫅Topological Sort ||🫅BFS ||👍100% beats ||😊Easy to understand — [`Solution0210_CourseScheduleIi_Approach1.java`](./Solution0210_CourseScheduleIi_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

The task is to determine an order in which to complete courses given their prerequisites. This is a classic **Topological Sorting** problem in a **Directed Acyclic Graph (DAG)**.

If such an order exists, we return it. If a cycle exists in the graph (i.e., circular dependency), it is impossible to complete all courses, so we return an empty array.

---

**🛠 Approach**

We use **Kahn’s Algorithm (BFS)** for topological sorting:

1. Build a graph and an array to store the in-degree (number of prerequisites) of each course.
2. Start with all courses having `in-degree = 0`, i.e., no prerequisites.
3. Process each course, reduce the in-degree of its neighbors, and if any neighbor’s in-degree becomes zero, add it to the processing queue.
4. If we can process all nodes, return the order; otherwise, return an empty array.

---

**📊 Complexity**

- **Time complexity:** $$O(V + E)$$
  - `V` = number of courses (vertices)
  - `E` = number of prerequisites (edges)

- **Space complexity:** $$O(V + E)$$
  - For the adjacency list and in-degree array

---

---

**✅ Code**

_Explanation source: [original post](https://leetcode.com/problems/course-schedule-ii/solutions/6786792/)_

```java
import java.util.*;

public class Solution0210_CourseScheduleIi_Approach1 {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] inDegree = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : prerequisites) {
            int course = edge[0];
            int prereq = edge[1];
            graph.get(prereq).add(course);
            inDegree[course]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) queue.offer(i);
        }

        int[] order = new int[numCourses];
        int index = 0;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order[index++] = curr;

            for (int neighbor : graph.get(curr)) {
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) queue.offer(neighbor);
            }
        }

        return index == numCourses ? order : new int[0];
    }
}
```

### 💡 Approach 2: ✅Topological Sort✨ | Simple Solution with key "Hints" | Java | C++ | Python — [`Solution0210_CourseScheduleIi_Approach2.java`](./Solution0210_CourseScheduleIi_Approach2.java)

#### 📝 Explanation

**Upvote if Found Useful**

<!-- Describe your first thoughts on how to solve this problem. -->
**My 207.Course Schedule-1 Solution**

https://leetcode.com/problems/course-schedule/post-solution/6648254/
**Hints**

<!-- Describe your approach to solving the problem. -->
<details>
  <summary>Hint - 1</summary>
  The Question says
  <br>
   return true if all prerequisites satisfied.
   <br>
  else false
</details>

<details>
  <summary>Hint - 2</summary>
  It's an indirect Application of Topological Sort, as prerequisites should be reached first.
</details>

<details>
  <summary>Hint - 3</summary>
  Does Top Sort Possible to all Graphs?
</details>

<details>
  <summary>Hint - 4</summary>
  Yupp!! Only for Directed- Acyclic Graph.
</details>

<details>
  <summary>Hint - 5</summary>
  clearly we can notice prerequisites are **Directed**.
<br>
  Now we Have check Acyclic(No cycles) by using DFS/BFS.
<br>
  return Empty List if loop present.
<br>
  return reverse order of stack elements.
</details>

**Complexity**

- Time complexity:O(V + E)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(V)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/course-schedule-ii/solutions/6648304/)_

```java
import java.util.*;

public class Solution0210_CourseScheduleIi_Approach2 {
    private boolean dfs(int i, List<List<Integer>> adj, HashSet<Integer> set,boolean[] visited,Stack<Integer> stack)
    {
        set.add(i);
        visited[i] = true;
        for(int num : adj.get(i)) {
            if(!visited[num] && !dfs(num, adj, set, visited, stack)) return false;
            else if(set.contains(num)) return false;
        }

        set.remove(i);
        stack.push(i);
        return true;
    }
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<numCourses;i++)
        adj.add(new ArrayList<>());

        for(int[] edge:prerequisites)
        adj.get(edge[1]).add(edge[0]);

        boolean[] visited = new boolean[numCourses];
        boolean acyclic = true;
        for(int i=0;i<numCourses;i++)
        {
            if(!visited[i])
            {
                HashSet<Integer> set = new HashSet<>();
                acyclic = dfs(i,adj,set,visited,stack);
                if(!acyclic) return new int[]{};
            }
        }
        int[] ans = new int[numCourses];
        int i=0;
        while(!stack.isEmpty())
        ans[i++] = stack.pop();

        return ans;

    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0210_CourseScheduleIi_Approach3.java`](./Solution0210_CourseScheduleIi_Approach3.java)

```java
import java.util.*;

public class Solution0210_CourseScheduleIi_Approach3 {

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> adjList = new HashMap<Integer, List<Integer>>();
        int[] indegree = new int[numCourses];
        int[] topologicalOrder = new int[numCourses];

        //creating the adjlist
        for (int i = 0; i < prerequisites.length; i++) {
            int post = prerequisites[i][0];
            int pre = prerequisites[i][1];
            List<Integer> lst = adjList.getOrDefault(
                pre,
                new ArrayList<Integer>()
            );
            lst.add(post);
            adjList.put(pre, lst);

            indegree[post] += 1;
        }

        Queue<Integer> q = new LinkedList<Integer>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        int i = 0;
        while (!q.isEmpty()) {
            int node = q.remove();
            topologicalOrder[i++] = node;

            if (adjList.containsKey(node)) {
                for (Integer neighbor : adjList.get(node)) {
                    indegree[neighbor]--;

                    if (indegree[neighbor] == 0) {
                        q.add(neighbor);
                    }
                }
            }
        }

        if (i == numCourses) {
            return topologicalOrder;
        }

        return new int[0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0210_CourseScheduleIi_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_0210_course_schedule_ii/java/Solution0210_CourseScheduleIi_Approach1Test.java)
- [`Solution0210_CourseScheduleIi_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_0210_course_schedule_ii/java/Solution0210_CourseScheduleIi_Approach2Test.java)
- [`Solution0210_CourseScheduleIi_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_0210_course_schedule_ii/java/Solution0210_CourseScheduleIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
