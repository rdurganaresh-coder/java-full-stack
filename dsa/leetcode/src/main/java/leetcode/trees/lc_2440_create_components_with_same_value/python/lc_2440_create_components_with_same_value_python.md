[← Back to Trees & Tries](../../README.md)

# 🧩 #2440 — Create Components With Same Value (Python)

## 📖 Problem Statement

There is an undirected tree with `n` nodes labeled from `0` to `n - 1`.

You are given a **0-indexed** integer array `nums` of length `n` where `nums[i]` represents the value of the `i^th` node. You are also given a 2D integer array `edges` of length `n - 1` where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

You are allowed to **delete** some edges, splitting the tree into multiple connected components. Let the **value** of a component be the sum of **all** `nums[i]` for which node `i` is in the component.

Return _the**maximum** number of edges you can delete, such that every connected component in the tree has the same value._

**Example 1:**

![](../java/images/lc_2440_create_components_with_same_value_img1.png)
    
    
    **Input:** nums = [6,2,2,2,6], edges = [[0,1],[1,2],[1,3],[3,4]] 
    **Output:** 2 
    **Explanation:** The above figure shows how we can delete the edges [0,1] and [3,4]. The created components are nodes [0], [1,2,3] and [4]. The sum of the values in each component equals 6. It can be proven that no better deletion exists, so the answer is 2.
    

**Example 2:**
    
    
    **Input:** nums = [2], edges = []
    **Output:** 0
    **Explanation:** There are no edges to be deleted.
    

**Constraints:**

  * `1 <= n <= 2 * 10^4`
  * `nums.length == n`
  * `1 <= nums[i] <= 50`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= edges[i][0], edges[i][1] <= n - 1`
  * `edges` represents a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2440_CreateComponentsWithSameValue_Approach1_test.py`](../../../../../../test/python/trees/lc_2440_create_components_with_same_value/Solution2440_CreateComponentsWithSameValue_Approach1_test.py) · [`Solution2440_CreateComponentsWithSameValue_Approach2_test.py`](../../../../../../test/python/trees/lc_2440_create_components_with_same_value/Solution2440_CreateComponentsWithSameValue_Approach2_test.py)

### 🐍 Python 1: DFS math solution [EXPLAINED] — [`Solution2440_CreateComponentsWithSameValue_Approach1.py`](./Solution2440_CreateComponentsWithSameValue_Approach1.py)

#### 📝 Explanation

**Intuition**

Split the tree into parts where the sum of node values in each part is the same. We do this by exploring all ways to divide the total sum of node values evenly, using the tree structure to check if such a division is possible.

**Approach**

Traverse the tree using DFS and calculate subtree sums while checking if they can match a target sum, using an adjacency list for efficient neighbor lookups.

**Complexity**

- Time complexity:
O(n . divisors of total_sum),since DFS runs O(n) for each divisor of the total sum.

- Space complexity:
O(n), for the adjacency list and recursive call stack.

_Explanation source: [original post](https://leetcode.com/problems/create-components-with-same-value/solutions/6182947/)_

```python
class Solution2440_CreateComponentsWithSameValue_Approach1:
    def componentValue(self, nums, edges):
        from collections import defaultdict

        # Create an adjacency list for the tree
        graph = defaultdict(list)
        for a, b in edges:
            graph[a].append(b)
            graph[b].append(a)

        total_sum = sum(nums)

        def is_valid(target):
            """Check if it's possible to partition the tree into components with the target sum."""
            visited = [False] * len(nums)

            def dfs(node):
                visited[node] = True
                current_sum = nums[node]

                for neighbor in graph[node]:
                    if not visited[neighbor]:
                        subtree_sum = dfs(neighbor)
                        if subtree_sum == -1:
                            return -1
                        current_sum += subtree_sum

                if current_sum > target:
                    return -1
                return current_sum if current_sum < target else 0

            for i in range(len(nums)):
                if not visited[i]:
                    if dfs(i) == -1:
                        return False
            return True

        # Find the maximum number of deletable edges
        for k in range(total_sum, 0, -1):
            if total_sum % k == 0:
                target = total_sum // k
                if is_valid(target):
                    return k - 1

        return 0
```

### 🐍 Python 2: DFS Solution — [`Solution2440_CreateComponentsWithSameValue_Approach2.py`](./Solution2440_CreateComponentsWithSameValue_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem requires dividing the tree into components of equal value by removing edges. Initially, the solution can be thought of as exploring potential "component values" (sum of values in each component) and checking if the tree can be split accordingly. This approach stems from the observation that the total sum of all node values must be divisible by the desired component value.

**Approach**

1. **Graph Representation**: Represent the tree as an adjacency list for easy traversal.
2. **Sum and Divisors**: Calculate the total sum of node values. Iterate through all possible divisors of this total sum as potential "component values."
3. **DFS Validation**: Use Depth-First Search (DFS) to determine if the tree can be split into components where the sum of each component equals the target value.
   - If a subtree forms a valid component, return `0` for that branch, indicating that the component is complete.
   - If a subtree's sum exceeds the target, the current configuration is invalid.
4. **Result Calculation**: For each valid "component value," calculate the number of edges removed (`total_sum // target - 1`), which represents the maximum number of components.

**Complexity**

- Time complexity:
  - Constructing the adjacency list takes $$O(n)$$.
  - Testing all divisors of `total_sum` involves a loop over potential divisors (approximately $$O(\sqrt {{total\_sum}})$$) with a DFS call for each divisor. Each DFS traversal is $$O(n)$$.
  - Overall complexity: $$O(n \times \sqrt {\text{total\_sum}})$$.

- Space complexity:
  - The adjacency list uses $$O(n)$$ space.
  - The recursion stack for DFS can go up to $$O(n)$$.
  - Overall complexity: $$O(n)$$.

_Explanation source: [original post](https://leetcode.com/problems/create-components-with-same-value/solutions/6171940/)_

```python
class Solution2440_CreateComponentsWithSameValue_Approach2:
    def componentValue(self, nums: List[int], edges: List[List[int]]) -> int:
        if len(nums) == 1:
            return 0

        adj_list = defaultdict(list)
        for i, j in edges:
            adj_list[i].append(j)
            adj_list[j].append(i)

        total_sum = sum(nums)

        # Helper function to perform DFS and check if the tree can be split with `target` as the component value
        def dfs(curr, parent, target):
            total = nums[curr]
            for child in adj_list[curr]:
                if child != parent:
                    subtree_sum = dfs(child, curr, target)
                    # If the subtree can't form a valid component, return a large number to indicate failure
                    if subtree_sum == -1:
                        return -1
                    total += subtree_sum

            # If this subtree forms a valid component, "cut" it and return 0
            if total == target:
                return 0

            # Otherwise, return the current total for further propagation
            return total if total < target else -1

        # Try all possible component values (divisors of total_sum)
        for target in range(1, total_sum + 1):
            if total_sum % target == 0:
                # Try to partition the tree with this target value
                if dfs(0, -1, target) == 0:
                    # If successful, calculate the number of edges removed
                    return total_sum // target - 1

        return 0
```
