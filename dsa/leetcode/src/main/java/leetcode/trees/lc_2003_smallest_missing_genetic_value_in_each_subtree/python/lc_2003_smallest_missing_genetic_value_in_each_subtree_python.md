[← Back to Trees & Tries](../../README.md)

# 🧩 #2003 — Smallest Missing Genetic Value in Each Subtree (Python)

## 📖 Problem Statement

There is a **family tree** rooted at `0` consisting of `n` nodes numbered `0` to `n - 1`. You are given a **0-indexed** integer array `parents`, where `parents[i]` is the parent for node `i`. Since node `0` is the **root** , `parents[0] == -1`.

There are `10^5` genetic values, each represented by an integer in the **inclusive** range `[1, 10^5]`. You are given a **0-indexed** integer array `nums`, where `nums[i]` is a **distinct** genetic value for node `i`.

Return _an array_`ans` _of length_`n` _where_`ans[i]`_is_ _the**smallest** genetic value that is **missing** from the subtree rooted at node_ `i`.

The **subtree** rooted at a node `x` contains node `x` and all of its **descendant** nodes.

**Example 1:**

![](../java/images/lc_2003_smallest_missing_genetic_value_in_each_subtree_img1.png)
    
    
    **Input:** parents = [-1,0,0,2], nums = [1,2,3,4]
    **Output:** [5,1,1,1]
    **Explanation:** The answer for each subtree is calculated as follows:
    - 0: The subtree contains nodes [0,1,2,3] with values [1,2,3,4]. 5 is the smallest missing value.
    - 1: The subtree contains only node 1 with value 2. 1 is the smallest missing value.
    - 2: The subtree contains nodes [2,3] with values [3,4]. 1 is the smallest missing value.
    - 3: The subtree contains only node 3 with value 4. 1 is the smallest missing value.
    

**Example 2:**

![](../java/images/lc_2003_smallest_missing_genetic_value_in_each_subtree_img2.png)
    
    
    **Input:** parents = [-1,0,1,0,3,3], nums = [5,4,6,2,1,3]
    **Output:** [7,1,1,4,2,1]
    **Explanation:** The answer for each subtree is calculated as follows:
    - 0: The subtree contains nodes [0,1,2,3,4,5] with values [5,4,6,2,1,3]. 7 is the smallest missing value.
    - 1: The subtree contains nodes [1,2] with values [4,6]. 1 is the smallest missing value.
    - 2: The subtree contains only node 2 with value 6. 1 is the smallest missing value.
    - 3: The subtree contains nodes [3,4,5] with values [2,1,3]. 4 is the smallest missing value.
    - 4: The subtree contains only node 4 with value 1. 2 is the smallest missing value.
    - 5: The subtree contains only node 5 with value 3. 1 is the smallest missing value.
    

**Example 3:**
    
    
    **Input:** parents = [-1,2,3,0,2,4,1], nums = [2,3,4,5,6,7,8]
    **Output:** [1,1,1,1,1,1,1]
    **Explanation:** The value 1 is missing from all the subtrees.
    

**Constraints:**

  * `n == parents.length == nums.length`
  * `2 <= n <= 10^5`
  * `0 <= parents[i] <= n - 1` for `i != 0`
  * `parents[0] == -1`
  * `parents` represents a valid tree.
  * `1 <= nums[i] <= 10^5`
  * Each `nums[i]` is distinct.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1_test.py`](../../../../../../test/python/trees/lc_2003_smallest_missing_genetic_value_in_each_subtree/Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1_test.py) · [`Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach2_test.py`](../../../../../../test/python/trees/lc_2003_smallest_missing_genetic_value_in_each_subtree/Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach2_test.py) · [`Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach3_test.py`](../../../../../../test/python/trees/lc_2003_smallest_missing_genetic_value_in_each_subtree/Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach3_test.py)

### 🐍 Python 1: Smallest Missing Genetic Value in Each Subtree — DFS & Subtree Value Tracking Optimization. — [`Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1.py`](./Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/smallest-missing-genetic-value-in-each-subtree/solutions/8149629/)_

```python
class Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1:
    def smallestMissingValueSubtree(self, parents: List[int], nums: List[int]) -> List[int]:
        n = len(parents)
        graph = defaultdict(list)
        node_one = None

        # Build the tree structure and find the root and node with genetic value 1
        for child, parent in enumerate(parents):
            if parent == -1:
                root = child  # Root node identified
            else:
                graph[parent].append(child)
            if nums[child] == 1:
                node_one = child  # Node with genetic value 1 found

        # Initialize results and seen values
        results = [1] * n
        if node_one is None:
            return results  # Return early if there is no node with genetic value 1

        seen = [False] * 100002  # Boolean array to track seen genetic values
        current_node = node_one
        previous_missing = 1

        # Traverse upwards from the node with genetic value 1
        while current_node != -1:
            self._markSeen(current_node, graph, seen, nums)
            # Find the first missing genetic value
            while previous_missing < 100002 and seen[previous_missing]:
                previous_missing += 1
            results[current_node] = previous_missing  # Assign the missing value
            current_node = parents[current_node]  # Move to the parent node

        return results

    def _markSeen(self, node: int, graph: defaultdict, seen: List[bool], nums: List[int]):
        """DFS to mark genetic values seen in the subtree rooted at 'node'."""
        if not seen[nums[node]]:
            seen[nums[node]] = True  # Mark the current node's genetic value as seen
            for child in graph[node]:
                self._markSeen(child, graph, seen, nums)  # Recursively mark children
```

### 🐍 Python 2: O(N) DFS — [`Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach2.py`](./Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach2.py)

```python
class Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach2:
    def smallestMissingValueSubtree(self, parents: list[int], nums: list[int]) -> list[int]:

        l = len(nums)
        graph = defaultdict(list)

        for child, parent in enumerate(parents):
            if parent == -1:
                continue
            graph[parent].append(child)

        ans = [1] * l

        queue = deque()
        node = -1

        for i, num in enumerate(nums):
            if num == 1:
                node = i
                break

        if node == -1:
            return ans

        while node != -1:
            queue.append(node)

            node = parents[node]

        visitedNode = set()
        visitedValue = set()

        def dfs(node):
            visitedValue.add(nums[node])

            for child in graph[node]:
                if child in visitedNode:
                    continue

                visitedNode.add(child)   
                dfs(child)

        mini = 1

        while len(queue):
            node = queue.popleft()

            dfs(node)

            while mini in visitedValue:
                mini += 1

            ans[node] = mini

        return ans
```

### 🐍 Python 3: Python (Simple DFS) — [`Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach3.py`](./Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/smallest-missing-genetic-value-in-each-subtree/solutions/7124980/)_

```python
class Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach3:
    def smallestMissingValueSubtree(self, parents, nums):
        n, graph, node = len(parents), defaultdict(list), -1

        for i in range(n):
            if parents[i] != -1:
                graph[parents[i]].append(i)
            if nums[i] == 1:
                node = i

        def function(node):
            for neighbor in graph[node]:
                if neighbor not in visited:
                    visited.add(neighbor)
                    seen.add(nums[neighbor])
                    function(neighbor)

        missing, visited, seen, res = 1, set(), set(), [1]*n

        if node == -1:
            return res 

        while node != -1:
            visited.add(node)
            seen.add(nums[node])
            function(node)
            while missing in seen:
                missing += 1 
            res[node] = missing 
            node = parents[node]

        return res
```
