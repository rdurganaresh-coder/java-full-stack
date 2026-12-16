[← Back to Trees & Tries](../../README.md)

# 🧩 #3241 — Time Taken to Mark All Nodes (Python)

## 📖 Problem Statement

There exists an **undirected** tree with `n` nodes numbered `0` to `n - 1`. You are given a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i]` indicates that there is an edge between nodes `u_i` and `v_i` in the tree.

Initially, **all** nodes are **unmarked**. For each node `i`:

  * If `i` is odd, the node will get marked at time `x` if there is **at least** one node _adjacent_ to it which was marked at time `x - 1`.
  * If `i` is even, the node will get marked at time `x` if there is **at least** one node _adjacent_ to it which was marked at time `x - 2`.



Return an array `times` where `times[i]` is the time when all nodes get marked in the tree, if you mark node `i` at time `t = 0`.

**Note** that the answer for each `times[i]` is **independent** , i.e. when you mark node `i` all other nodes are _unmarked_.

**Example 1:**

**Input:** edges = [[0,1],[0,2]]

**Output:** [2,4,3]

**Explanation:**

![](../java/images/lc_3241_time_taken_to_mark_all_nodes_img1.png)

  * For `i = 0`: 
    * Node 1 is marked at `t = 1`, and Node 2 at `t = 2`.
  * For `i = 1`: 
    * Node 0 is marked at `t = 2`, and Node 2 at `t = 4`.
  * For `i = 2`: 
    * Node 0 is marked at `t = 2`, and Node 1 at `t = 3`.



**Example 2:**

**Input:** edges = [[0,1]]

**Output:** [1,2]

**Explanation:**

![](../java/images/lc_3241_time_taken_to_mark_all_nodes_img2.png)

  * For `i = 0`: 
    * Node 1 is marked at `t = 1`.
  * For `i = 1`: 
    * Node 0 is marked at `t = 2`.



**Example 3:**

**Input:** edges = [[2,4],[0,1],[2,3],[0,2]]

**Output:** [4,6,3,5,5]

**Explanation:**

![](../java/images/lc_3241_time_taken_to_mark_all_nodes_img3.png)

**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= edges[i][0], edges[i][1] <= n - 1`
  * The input is generated such that `edges` represents a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3241_TimeTakenToMarkAllNodes_test.py`](../../../../../../test/python/trees/lc_3241_time_taken_to_mark_all_nodes/Solution3241_TimeTakenToMarkAllNodes_test.py)

### 🐍 Python 1: DP + Tree || 2 Times DFS || Java, Python, C++ || Farthest and Second Farthest || O(n) — [`Solution3241_TimeTakenToMarkAllNodes.py`](./Solution3241_TimeTakenToMarkAllNodes.py)

#### 📝 Explanation

**Problem Statement**

Given an undirected tree represented as an edge list, we need to determine the maximum time required to traverse from the root node to any other node in the tree, following specific traversal rules:

If a node has an even index, the traversal time to its child nodes increases by 2.

If a node has an odd index, the traversal time to its child nodes increases by 1.

The goal is to compute the time taken for each node to be reached from the root node.
**Example**

**Input:**

edges = [[0, 1], [1, 2], [1, 3], [3, 4], [3, 5]]

Tree Representation:

                                 0
                                 |
                                 1
                                / \
                                2  3
                                  / \
                                 4   5
**Output:**

[6, 4, 4, 2, 0, 0]

**Explanation:**

    Node 0 takes 6 time to reach (maximum from its children).

    Node 1 takes 4 time.

    Node 3 takes 2 time.

    Leaves (Nodes 4 and 5) take 0 time as they are endpoints.
**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Since we are dealing with a tree, our objective is to determine the maximum depth while considering traversal time constraints based on even/odd node indices. We use depth-first search (DFS) to determine the longest path efficiently.

We store the path information because if we are calculating the time for a specific node, and that node belongs to the path, we must ignore that maximum path to avoid incorrect calculations.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Build the Tree:** Construct an adjacency list from the edge list.
2. **Depth-First Search (DFS)** - Compute Maximum Path:
    - Traverse the tree from any leaf node to compute the longest path.
    - Store the two longest paths for each node.
    - Use a DFS helper function to determine the longest traversal time.

3. **Propagate the Result:** Use another DFS to calculate the time taken for each node from the root, considering its parent’s maximum path.

**Complexity**

- Time complexity: **O(n)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    - Each edge is processed once, and since there are n-1 edges in a tree with n nodes, this takes O(n) time.
    - Bottom-Up DFS : This function performs a Depth-First Search (DFS) traversal of the tree. Since DFS visits each node once and explores all edges, the total time complexity is O(n).
    - Top-Down DFS : Similar to the bottom-up DFS, this function also traverses the tree exactly once. The total time complexity is O(n).

- Space complexity: **O(n)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- The adjacency list uses O(n) space since each node stores a list of its neighbors.
- The time array has dimensions n×3, which results in O(n) space.
- Recursive stack space - O(n)

_Explanation source: [original post](https://leetcode.com/problems/time-taken-to-mark-all-nodes/solutions/6611725/)_

```python
class Solution3241_TimeTakenToMarkAllNodes:
    def __init__(self):
        # Adjacency list to store the tree structure
        self.adj = []
        # 2D list to store marking time for each node
        self.time = []
        # Variable to track whether the current node is odd
        self.is_odd = False

    def timeTaken(self, edges):
        n = len(edges) + 1  # Since there are (n-1) edges in a tree with n nodes
        self.adj = [[] for _ in range(n)]
        self.time = [[0, 0, -1] for _ in range(n)]  # Stores {max time, second max time, child contributing to max}

        # Build adjacency list from the given edges
        for edge in edges:
            self.adj[edge[0]].append(edge[1])
            self.adj[edge[1]].append(edge[0])

        # Step 1: Perform a bottom-up DFS to compute downward marking times
        self.compute_downward_marking_times(0, -1)

        # Step 2: Perform a top-down DFS to compute final marking times
        ans = [0] * n
        ans[0] = self.time[0][0]  # Root node marking time
        self.compute_final_marking_times(0, -1, ans)

        return ans

    def compute_downward_marking_times(self, node, parent):
        temp = [0, 0, -1]  # Initialize with default values

        for neighbor in self.adj[node]:
            if neighbor == parent:
                continue  # Skip parent node to prevent cycles

            new_path = self.compute_downward_marking_times(neighbor, node) + (1 if self.is_odd else 2)

            # Update the longest and second longest marking times for the node
            if temp[0] < new_path:
                temp[1] = temp[0]  # Update second max time
                temp[0] = new_path  # Update max time
                temp[2] = neighbor  # Store the child contributing to max time
            elif temp[1] < new_path:
                temp[1] = new_path  # Update second max time

        self.is_odd = node % 2 == 1  # Update odd/even status
        self.time[node] = temp
        return max(temp[0], temp[1])

    def compute_final_marking_times(self, node, parent, ans):
        for neighbor in self.adj[node]:
            if neighbor == parent:
                continue  # Skip parent node

            # Compute marking time considering parent contribution
            if self.time[node][2] == neighbor:
                new_path = self.time[node][1] + (2 if node % 2 == 0 else 1)
            else:
                new_path = self.time[node][0] + (2 if node % 2 == 0 else 1)

            ans[neighbor] = max(self.time[neighbor][0], new_path)

            # Update the longest and second longest marking times for the node
            if self.time[neighbor][0] < new_path:
                self.time[neighbor][1] = self.time[neighbor][0]  # Update second max time
                self.time[neighbor][0] = new_path  # Update max time
                self.time[neighbor][2] = node  # Store the child contributing to max time
            elif self.time[neighbor][1] < new_path:
                self.time[neighbor][1] = new_path  # Update second max time

            # Recursive call for the child node
            self.compute_final_marking_times(neighbor, node, ans)
```
