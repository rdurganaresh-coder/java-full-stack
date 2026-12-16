[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #207 — Course Schedule (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0207_CourseSchedule_Approach1_test.py`](../../../../../../test/python/graphs/lc_0207_course_schedule/Solution0207_CourseSchedule_Approach1_test.py) · [`Solution0207_CourseSchedule_Approach2_test.py`](../../../../../../test/python/graphs/lc_0207_course_schedule/Solution0207_CourseSchedule_Approach2_test.py)

### 🐍 Python 1: 【Video】Simple Solution — [`Solution0207_CourseSchedule_Approach1.py`](./Solution0207_CourseSchedule_Approach1.py)

#### 📝 Explanation

**[⭐️ 207 Course Schedule video is available from here](https://youtu.be/-Me_If-_jRs)**

Thank you for your support!

---

**Approach**

The goal is to determine whether all numCourses courses can be completed given the prerequisites. Each course may have prerequisites, meaning that some courses must be taken before others.

**Algorithm Overview**

- Build a directed graph where each course points to its prerequisites.
- Use DFS (Depth-First Search) to detect cycles.
- If a cycle is detected, it is impossible to complete all courses → return False.
- If no cycle is found, all courses can be taken → return True.

**1. Store Prerequisites in a Dictionary**

**2. Define the DFS Function (Cycle Detection)**

taken is a set that tracks currently visited courses.
dfs(course) works as follows:
1. If pre[course] is empty, return True (no prerequisites).
2. If course is already in taken, a cycle exists → return False.
3. Add course to taken (mark as visited).
4. Recursively call dfs(p) for each prerequisite p. If any dfs(p) returns False, return False.
5. If no cycle is detected, clear pre[course] (memoization) and return True.

**3. Run DFS for Each Course**

- Run DFS for each course in range(numCourses).
- If any course has a cycle, return False.

**4. If All Courses Can Be Taken, Return True**

- If no cycle is found in any course, return True.

---

**Python**

---

Thank you for reading my post.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

_Explanation source: [original post](https://leetcode.com/problems/course-schedule/solutions/8509824/)_

```python
class Solution0207_CourseSchedule_Approach1:
    def canFinish(self, numCourses: int, prerequisites: List[List[int]]) -> bool:

        pre = defaultdict(list)

        for course, p in prerequisites:
            pre[course].append(p)

        taken = set()

        def dfs(course):
            if not pre[course]:
                return True

            if course in taken:
                return False

            taken.add(course)

            for p in pre[course]:
                if not dfs(p): return False

            pre[course] = []
            return True

        for course in range(numCourses):
            if not dfs(course):
                return False

        return True
```

### 🐍 Python 2: NeetCode Python — [`Solution0207_CourseSchedule_Approach2.py`](./Solution0207_CourseSchedule_Approach2.py)

```python
class Solution0207_CourseSchedule_Approach2:
    def canFinish(self, numCourses: int, prerequisites: List[List[int]]) -> bool:
        # dfs
        preMap = {i: [] for i in range(numCourses)}

        # map each course to : prereq list
        for crs, pre in prerequisites:
            preMap[crs].append(pre)

        visiting = set()

        def dfs(crs):
            if crs in visiting:
                return False
            if preMap[crs] == []:
                return True

            visiting.add(crs)
            for pre in preMap[crs]:
                if not dfs(pre):
                    return False
            visiting.remove(crs)
            preMap[crs] = []
            return True

        for c in range(numCourses):
            if not dfs(c):
                return False
        return True
```
