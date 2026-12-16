[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #1462 — Course Schedule IV (Python)

## 📖 Problem Statement

There are a total of `numCourses` courses you have to take, labeled from `0` to `numCourses - 1`. You are given an array `prerequisites` where `prerequisites[i] = [a_i, b_i]` indicates that you **must** take course `a_i` first if you want to take course `b_i`.

  * For example, the pair `[0, 1]` indicates that you have to take course `0` before you can take course `1`.



Prerequisites can also be **indirect**. If course `a` is a prerequisite of course `b`, and course `b` is a prerequisite of course `c`, then course `a` is a prerequisite of course `c`.

You are also given an array `queries` where `queries[j] = [u_j, v_j]`. For the `j^th` query, you should answer whether course `u_j` is a prerequisite of course `v_j` or not.

Return _a boolean array_`answer` _, where_`answer[j]`_is the answer to the_`j^th` _query._

**Example 1:**

![](../java/images/lc_1462_course_schedule_iv_img1.jpg)
    
    
    **Input:** numCourses = 2, prerequisites = [[1,0]], queries = [[0,1],[1,0]]
    **Output:** [false,true]
    **Explanation:** The pair [1, 0] indicates that you have to take course 1 before you can take course 0.
    Course 0 is not a prerequisite of course 1, but the opposite is true.
    

**Example 2:**
    
    
    **Input:** numCourses = 2, prerequisites = [], queries = [[1,0],[0,1]]
    **Output:** [false,false]
    **Explanation:** There are no prerequisites, and each course is independent.
    

**Example 3:**

![](../java/images/lc_1462_course_schedule_iv_img2.jpg)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution1462_CourseScheduleIv_Approach1_test.py`](../../../../../../test/python/graphs/lc_1462_course_schedule_iv/Solution1462_CourseScheduleIv_Approach1_test.py) · [`Solution1462_CourseScheduleIv_Approach2_test.py`](../../../../../../test/python/graphs/lc_1462_course_schedule_iv/Solution1462_CourseScheduleIv_Approach2_test.py) · [`Solution1462_CourseScheduleIv_Approach3_test.py`](../../../../../../test/python/graphs/lc_1462_course_schedule_iv/Solution1462_CourseScheduleIv_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1462_CourseScheduleIv_Approach1.py`](./Solution1462_CourseScheduleIv_Approach1.py)

```python
class Solution1462_CourseScheduleIv_Approach1:
    # Performs DFS and returns true if there's a path between src and target and false otherwise.
    def isPrerequisite(
        self, adjList: dict, visited: List[bool], src: int, target: int
    ) -> bool:
        visited[src] = True

        if src == target:
            return True

        for adj in adjList.get(src, []):
            if not visited[adj]:
                if self.isPrerequisite(adjList, visited, adj, target):
                    return True
        return False

    def checkIfPrerequisite(
        self,
        numCourses: int,
        prerequisites: List[List[int]],
        queries: List[List[int]],
    ) -> List[bool]:
        adjList = {i: [] for i in range(numCourses)}

        for edge in prerequisites:
            adjList[edge[0]].append(edge[1])

        result = []

        for query in queries:
            # Reset the visited array for each query
            visited = [False] * numCourses
            result.append(
                self.isPrerequisite(adjList, visited, query[0], query[1])
            )

        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1462_CourseScheduleIv_Approach2.py`](./Solution1462_CourseScheduleIv_Approach2.py)

```python
class Solution1462_CourseScheduleIv_Approach2:
    # Iterate over each node and perform BFS starting from it.
    # Mark the starting node as a prerequisite to all the nodes in the BFS
    # traversal.
    def preprocess(
        self,
        numCourses: int,
        prerequisites: List[List[int]],
        adjList: dict[int, List[int]],
        isPrerequisite: List[List[bool]],
    ) -> None:
        for i in range(numCourses):
            q = deque([i])

            while q:
                node = q.popleft()

                for adj in adjList.get(node, []):
                    # If we have marked i as a prerequisite of adj it implies we
                    # have visited it. This is equivalent to using a visited
                    # array.
                    if not isPrerequisite[i][adj]:
                        isPrerequisite[i][adj] = True
                        q.append(adj)

    def checkIfPrerequisite(
        self,
        numCourses: int,
        prerequisites: List[List[int]],
        queries: List[List[int]],
    ) -> List[bool]:
        adjList = {}
        for edge in prerequisites:
            if edge[0] not in adjList:
                adjList[edge[0]] = []
            adjList[edge[0]].append(edge[1])

        isPrerequisite = [[False] * numCourses for _ in range(numCourses)]
        self.preprocess(numCourses, prerequisites, adjList, isPrerequisite)

        answer = []
        for query in queries:
            answer.append(isPrerequisite[query[0]][query[1]])

        return answer
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1462_CourseScheduleIv_Approach3.py`](./Solution1462_CourseScheduleIv_Approach3.py)

```python
class Solution1462_CourseScheduleIv_Approach3:
    def checkIfPrerequisite(
        self,
        numCourses: int,
        prerequisites: List[List[int]],
        queries: List[List[int]],
    ) -> List[bool]:
        adjList = defaultdict(list)
        indegree = [0] * numCourses

        for edge in prerequisites:
            adjList[edge[0]].append(edge[1])
            indegree[edge[1]] += 1

        q = deque()
        for i in range(numCourses):
            if indegree[i] == 0:
                q.append(i)

        nodePrerequisites = defaultdict(set)

        while q:
            node = q.popleft()

            for adj in adjList[node]:
                # Add node and prerequisite of the node to the prerequisites of adj
                nodePrerequisites[adj].add(node)
                for prereq in nodePrerequisites[node]:
                    nodePrerequisites[adj].add(prereq)

                indegree[adj] -= 1
                if indegree[adj] == 0:
                    q.append(adj)

        answer = []
        for q in queries:
            answer.append(q[0] in nodePrerequisites[q[1]])

        return answer
```
