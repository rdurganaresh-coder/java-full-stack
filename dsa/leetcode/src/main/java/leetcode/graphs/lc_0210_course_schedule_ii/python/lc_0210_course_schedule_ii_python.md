[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #210 — Course Schedule II (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0210_CourseScheduleIi_Approach1_test.py`](../../../../../../test/python/graphs/lc_0210_course_schedule_ii/Solution0210_CourseScheduleIi_Approach1_test.py) · [`Solution0210_CourseScheduleIi_Approach2_test.py`](../../../../../../test/python/graphs/lc_0210_course_schedule_ii/Solution0210_CourseScheduleIi_Approach2_test.py) · [`Solution0210_CourseScheduleIi_Approach3_test.py`](../../../../../../test/python/graphs/lc_0210_course_schedule_ii/Solution0210_CourseScheduleIi_Approach3_test.py)

### 🐍 Python 1: ✅Topological Sort✨ | Simple Solution with key "Hints" | Java | C++ | Python — [`Solution0210_CourseScheduleIi_Approach1.py`](./Solution0210_CourseScheduleIi_Approach1.py)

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

```python
from typing import List

class Solution0210_CourseScheduleIi_Approach1:
    def dfs(self, i: int, adj: List[List[int]], hash: set, visited: List[bool], stack: List[int]) -> bool:
        hash.add(i)
        visited[i] = True

        for neighbor in adj[i]:
            if not visited[neighbor]:
                if not self.dfs(neighbor, adj, hash, visited, stack):
                    return False
            elif neighbor in hash:
                return False

        hash.remove(i)
        stack.append(i)
        return True

    def findOrder(self, numCourses: int, prerequisites: List[List[int]]) -> List[int]:
        adj = [[] for _ in range(numCourses)]
        for dest, src in prerequisites:
            adj[src].append(dest)

        visited = [False] * numCourses
        stack = []

        for i in range(numCourses):
            if not visited[i]:
                hash = set()
                if not self.dfs(i, adj, hash, visited, stack):
                    return []

        return stack[::-1]
```

### 🐍 Python 2: Kahn's Algorithm | Beats 100% | O(n + m) Time & Space | Python + Java — [`Solution0210_CourseScheduleIi_Approach2.py`](./Solution0210_CourseScheduleIi_Approach2.py)

#### 📝 Explanation

**Intuition**

A course can be completed if all of its prerequisite courses have been completed, so the only thing worth knowing about any course is how many prerequisites still need to be completed before it. Every time one of those counts falls to zero, we have found the next course that can be a part of the answer.

It is tempting to treat this as two separate jobs: first we decide whether a legal ordering exists or not and then we go back and build one, but building it does both. A course becomes a part of the answer only after all of its prerequisite courses have been completed, so whatever comes out is legal by construction and never needs checking afterwards. But if the process runs dry before every course has gone in, that shortfall itself proves that no ordering where we could finish every course was ever possible. A single pass produces both the answer and the verdict on whether there is one.

We can visualize this as:

Course `4` is the only course with no prerequisites, so it is completed first which frees courses `2` and `1` together. Every course after that drops into the answer the instant its own count reaches zero, and `[4, 2, 1, 0, 3]` is legal without anything ever verifying it: `2` could never have landed before `4`, because the only thing that put it in the queue was the completion of course `4`. Had two courses been waiting on each other, neither count would have reached zero and `course_order` would have come up short. That shortfall is the only thing that the code consults before giving up

---

**Approach**

- One pass over `prerequisites` fills the `adjacency_list`, where every course points to the courses waiting on it, and `in_degree`, where every course holds the number of prerequisites it is still short of
- A course whose count starts at zero is blocked by nothing, so all such courses go into the `q` before the main loop begins
- Taking a course off the `q` marks it as completed, appends it to the `course_order` and then walks every course that was dependent on it, knocking one off each of their counts
- A course is pushed at the exact moment its count reaches zero, which happens only once, so nothing is ever queued twice
- `course_order` is handed back only when `courses_completed` matches `numCourses`, and an empty answer is returned instead if it falls short

---

**Complexity**

- Time complexity: $O(n + m)$ — Each of the $n$ courses is queued and completed once, and each of the $m$ prerequisite pairs is walked once, when the course it depends on is completed
- Space complexity: $O(n + m)$ — `adjacency_list` holds one entry per pair, next to a count, a queue slot and an answer slot per course

---

**If this helped, please Upvote! 🙂**

---

_Explanation source: [original post](https://leetcode.com/problems/course-schedule-ii/solutions/8518927/)_

```python
from collections import deque


class Solution0210_CourseScheduleIi_Approach2:
    def findOrder(self, numCourses: int, prerequisites: List[List[int]]) -> List[int]:
        adjacency_list = [[] for _ in range(numCourses)]
        in_degree = [0] * numCourses
        courses_completed = 0
        course_order = []


        for course, prerequisite in prerequisites:
            adjacency_list[prerequisite].append(course)
            in_degree[course] += 1


        q = deque([i for i in range(numCourses) if in_degree[i] == 0])


        while q:
            course = q.popleft()
            courses_completed += 1
            course_order.append(course)


            for neighbour in adjacency_list[course]:
                in_degree[neighbour] -= 1


                if in_degree[neighbour] == 0:
                    q.append(neighbour)


        return course_order if courses_completed == numCourses else []
```

### 🐍 Python 3: NeetCode Python — [`Solution0210_CourseScheduleIi_Approach3.py`](./Solution0210_CourseScheduleIi_Approach3.py)

```python
class Solution0210_CourseScheduleIi_Approach3:
    def findOrder(self, numCourses: int, prerequisites: List[List[int]]) -> List[int]:
        prereq = {c: [] for c in range(numCourses)}
        for crs, pre in prerequisites:
            prereq[crs].append(pre)

        output = []
        visit, cycle = set(), set()

        def dfs(crs):
            if crs in cycle:
                return False
            if crs in visit:
                return True

            cycle.add(crs)
            for pre in prereq[crs]:
                if dfs(pre) == False:
                    return False
            cycle.remove(crs)
            visit.add(crs)
            output.append(crs)
            return True

        for c in range(numCourses):
            if dfs(c) == False:
                return []
        return output
```
