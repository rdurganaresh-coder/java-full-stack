[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #2392 — Build a Matrix With Conditions (Python)

## 📖 Problem Statement

You are given a **positive** integer `k`. You are also given:

  * a 2D integer array `rowConditions` of size `n` where `rowConditions[i] = [above_i, below_i]`, and
  * a 2D integer array `colConditions` of size `m` where `colConditions[i] = [left_i, right_i]`.



The two arrays contain integers from `1` to `k`.

You have to build a `k x k` matrix that contains each of the numbers from `1` to `k` **exactly once**. The remaining cells should have the value `0`.

The matrix should also satisfy the following conditions:

  * The number `above_i` should appear in a **row** that is strictly **above** the row at which the number `below_i` appears for all `i` from `0` to `n - 1`.
  * The number `left_i` should appear in a **column** that is strictly **left** of the column at which the number `right_i` appears for all `i` from `0` to `m - 1`.



Return _**any** matrix that satisfies the conditions_. If no answer exists, return an empty matrix.

**Example 1:**

![](../java/images/lc_2392_build_a_matrix_with_conditions_img1.png)
    
    
    **Input:** k = 3, rowConditions = [[1,2],[3,2]], colConditions = [[2,1],[3,2]]
    **Output:** [[3,0,0],[0,0,1],[0,2,0]]
    **Explanation:** The diagram above shows a valid example of a matrix that satisfies all the conditions.
    The row conditions are the following:
    - Number 1 is in row _1_ , and number 2 is in row _2_ , so 1 is above 2 in the matrix.
    - Number 3 is in row _0_ , and number 2 is in row _2_ , so 3 is above 2 in the matrix.
    The column conditions are the following:
    - Number 2 is in column _1_ , and number 1 is in column _2_ , so 2 is left of 1 in the matrix.
    - Number 3 is in column _0_ , and number 2 is in column _1_ , so 3 is left of 2 in the matrix.
    Note that there may be multiple correct answers.
    

**Example 2:**
    
    
    **Input:** k = 3, rowConditions = [[1,2],[2,3],[3,1],[2,3]], colConditions = [[2,1]]
    **Output:** []
    **Explanation:** From the first two conditions, 3 has to be below 1 but the third conditions needs 3 to be above 1 to be satisfied.
    No matrix can satisfy all the conditions, so we return the empty matrix.
    

**Constraints:**

  * `2 <= k <= 400`
  * `1 <= rowConditions.length, colConditions.length <= 10^4`
  * `rowConditions[i].length == colConditions[i].length == 2`
  * `1 <= above_i, below_i, left_i, right_i <= k`
  * `above_i != below_i`
  * `left_i != right_i`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2392_BuildAMatrixWithConditions_Approach1_test.py`](../../../../../../test/python/graphs/lc_2392_build_a_matrix_with_conditions/Solution2392_BuildAMatrixWithConditions_Approach1_test.py) · [`Solution2392_BuildAMatrixWithConditions_Approach2_test.py`](../../../../../../test/python/graphs/lc_2392_build_a_matrix_with_conditions/Solution2392_BuildAMatrixWithConditions_Approach2_test.py) · [`Solution2392_BuildAMatrixWithConditions_Approach3_test.py`](../../../../../../test/python/graphs/lc_2392_build_a_matrix_with_conditions/Solution2392_BuildAMatrixWithConditions_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2392_BuildAMatrixWithConditions_Approach1.py`](./Solution2392_BuildAMatrixWithConditions_Approach1.py)

```python
class Solution2392_BuildAMatrixWithConditions_Approach1:
    def buildMatrix(
        self,
        k: int,
        row_conditions: List[List[int]],
        col_conditions: List[List[int]],
    ) -> List[List[int]]:
        # Get the topologically sorted sequences.
        order_rows = self.topo_sort(row_conditions, k)
        order_columns = self.topo_sort(col_conditions, k)

        # If no topological sort exists, return an empty matrix.
        if not order_rows or not order_columns:
            return []

        # Map elements to their respective indices in the column order.
        position = {val: i for i, val in enumerate(order_columns)}

        # Initialize the matrix.
        matrix = [[0] * k for _ in range(k)]
        for i, row_val in enumerate(order_rows):
            if row_val in position:
                col_index = position[row_val]
                matrix[i][col_index] = row_val

        return matrix

    def topo_sort(self, edges: List[List[int]], n: int) -> List[int]:
        # Build adjacency list.
        adj = [[] for _ in range(n + 1)]
        for u, v in edges:
            adj[u].append(v)

        # 0: not visited, 1: visiting, 2: visited
        visited = [0] * (n + 1)
        order = []
        self.has_cycle = False

        # Perform DFS for each node.
        for i in range(1, n + 1):
            if visited[i] == 0:
                self.dfs(i, adj, visited, order)
                if self.has_cycle:
                    return []

        # Reverse to get the correct order.
        return order[::-1]

    def dfs(
        self,
        node: int,
        adj: List[List[int]],
        visited: List[int],
        order: List[int]
    ):
        visited[node] = 1  # Mark node as visiting.
        for neighbor in adj[node]:
            if visited[neighbor] == 0:  # Not visited.
                self.dfs(neighbor, adj, visited, order)
                if self.has_cycle:
                    return
            elif visited[neighbor] == 1:  # Cycle detected.
                self.has_cycle = True
                return

        visited[node] = 2  # Mark node as visited.
        order.append(node)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2392_BuildAMatrixWithConditions_Approach2.py`](./Solution2392_BuildAMatrixWithConditions_Approach2.py)

```python
class Solution2392_BuildAMatrixWithConditions_Approach2:
    def buildMatrix(
        self,
        k: int,
        row_conditions: List[List[int]],
        col_conditions: List[List[int]],
    ) -> List[List[int]]:
        order_rows = self.__topo_sort(row_conditions, k)
        order_columns = self.__topo_sort(col_conditions, k)
        if not order_rows or not order_columns:
            return []
        matrix = [[0] * k for _ in range(k)]
        for i in range(k):
            for j in range(k):
                if order_rows[i] == order_columns[j]:
                    matrix[i][j] = order_rows[i]
        return matrix

    def __topo_sort(self, edges, n):
        adj = [[] for _ in range(n + 1)]
        deg = [0] * (n + 1)
        order = []
        for x in edges:
            adj[x[0]].append(x[1])
            deg[x[1]] += 1
        q = deque()
        for i in range(1, n + 1):
            if deg[i] == 0:
                q.append(i)
        while q:
            f = q.popleft()
            order.append(f)
            n -= 1
            for v in adj[f]:
                deg[v] -= 1
                if deg[v] == 0:
                    q.append(v)
        if n != 0:
            return []
        return order
```

### 🐍 Python 3: Graph solution and runtime beats 97.22% [EXPLAINED] — [`Solution2392_BuildAMatrixWithConditions_Approach3.py`](./Solution2392_BuildAMatrixWithConditions_Approach3.py)

#### 📝 Explanation

**Intuition**

We are given conditions that specify the relative positions of numbers in a matrix, both row-wise and column-wise. The goal is to arrange numbers such that these conditions are satisfied while filling a k x k matrix.

**Approach**

Treat the row and column conditions as directed graphs and perform topological sorting on them to find a valid order for rows and columns, then place each number according to that order in the matrix.
This solution uses a graph to represent the conditions. Each condition (like "number a should be above number b in a row") forms a directed edge from a to b. The goal is to find a topological sort of the graph, which ensures that all conditions are satisfied, meaning numbers appear in the correct order in both rows and columns.

**Complexity**

- Time complexity:
O(n + m + k), where n and m are the lengths of row and column conditions, and k is the size of the matrix.

- Space complexity:
O(k + n + m), as we store the graph, in-degree arrays, and topological orders.

_Explanation source: [original post](https://leetcode.com/problems/build-a-matrix-with-conditions/solutions/6179232/)_

```python
class Solution2392_BuildAMatrixWithConditions_Approach3:
    def buildMatrix(self, k: int, rowConditions: list[list[int]], colConditions: list[list[int]]) -> list[list[int]]:

        # Helper function to perform topological sorting using Kahn's algorithm
        def topological_sort(conditions, k):
            graph = defaultdict(list)
            in_degree = [0] * (k + 1)

            # Build graph and in-degree array
            for u, v in conditions:
                graph[u].append(v)
                in_degree[v] += 1

            # Queue for nodes with in-degree of 0
            queue = deque([i for i in range(1, k + 1) if in_degree[i] == 0])
            order = []

            while queue:
                node = queue.popleft()
                order.append(node)
                for neighbor in graph[node]:
                    in_degree[neighbor] -= 1
                    if in_degree[neighbor] == 0:
                        queue.append(neighbor)

            # If the order does not contain all elements, a cycle exists
            return order if len(order) == k else []

        # Get the topological order for row and column conditions
        row_order = topological_sort(rowConditions, k)
        col_order = topological_sort(colConditions, k)

        # If no valid order exists, return an empty matrix
        if not row_order or not col_order:
            return []

        # Create an empty k x k matrix
        matrix = [[0] * k for _ in range(k)]

        # Map each number to its row and column position
        row_pos = {num: idx for idx, num in enumerate(row_order)}
        col_pos = {num: idx for idx, num in enumerate(col_order)}

        # Fill the matrix
        for num in range(1, k + 1):
            matrix[row_pos[num]][col_pos[num]] = num

        return matrix
```
