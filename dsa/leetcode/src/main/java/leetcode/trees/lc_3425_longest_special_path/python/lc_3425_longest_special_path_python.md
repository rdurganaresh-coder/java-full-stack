[← Back to Trees & Tries](../../README.md)

# 🧩 #3425 — Longest Special Path (Python)

## 📖 Problem Statement

You are given an undirected tree rooted at node `0` with `n` nodes numbered from `0` to `n - 1`, represented by a 2D array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i, length_i]` indicates an edge between nodes `u_i` and `v_i` with length `length_i`. You are also given an integer array `nums`, where `nums[i]` represents the value at node `i`.

A **special path** is defined as a **downward** path from an ancestor node to a descendant node such that all the values of the nodes in that path are **unique**.

**Note** that a path may start and end at the same node.

Return an array `result` of size 2, where `result[0]` is the **length** of the **longest** special path, and `result[1]` is the **minimum** number of nodes in all _possible_ **longest** special paths.

**Example 1:**

**Input:** edges = [[0,1,2],[1,2,3],[1,3,5],[1,4,4],[2,5,6]], nums = [2,1,2,1,3,1]

**Output:** [6,2]

**Explanation:**

#### In the image below, nodes are colored by their corresponding values in `nums`

![](../java/images/lc_3425_longest_special_path_img1.jpg)

The longest special paths are `2 -> 5` and `0 -> 1 -> 4`, both having a length of 6. The minimum number of nodes across all longest special paths is 2.

**Example 2:**

**Input:** edges = [[1,0,8]], nums = [2,2]

**Output:** [0,1]

**Explanation:**

![](../java/images/lc_3425_longest_special_path_img2.jpg)

The longest special paths are `0` and `1`, both having a length of 0. The minimum number of nodes across all longest special paths is 1.

**Constraints:**

  * `2 <= n <= 5 * 10^4`
  * `edges.length == n - 1`
  * `edges[i].length == 3`
  * `0 <= u_i, v_i < n`
  * `1 <= length_i <= 10^3`
  * `nums.length == n`
  * `0 <= nums[i] <= 5 * 10^4`
  * The input is generated such that `edges` represents a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3425_LongestSpecialPath_Approach1_test.py`](../../../../../../test/python/trees/lc_3425_longest_special_path/Solution3425_LongestSpecialPath_Approach1_test.py) · [`Solution3425_LongestSpecialPath_Approach2_test.py`](../../../../../../test/python/trees/lc_3425_longest_special_path/Solution3425_LongestSpecialPath_Approach2_test.py) · [`Solution3425_LongestSpecialPath_Approach3_test.py`](../../../../../../test/python/trees/lc_3425_longest_special_path/Solution3425_LongestSpecialPath_Approach3_test.py)

### 🐍 Python 1: 🔥🔥🔥 Easy Python Solution with Video 🔥🔥🔥 — [`Solution3425_LongestSpecialPath_Approach1.py`](./Solution3425_LongestSpecialPath_Approach1.py)

```python
class Solution3425_LongestSpecialPath_Approach1:
    def longestSpecialPath(self, edges: List[List[int]], nums: List[int]) -> List[int]:
        graph: list[dict[int, int]] = [{} for _ in range(len(nums))]
        for u, v, w in edges:
            graph[u][v] = w
            graph[v][u] = w

        path: list[tuple[int, int]] = []  # node, distance from root
        last_occurence: dict[int, int] = {}
        start: int = 0

        longest_length: int = -10**9
        minimum_number_of_nodes: int = 10**9

        def dfs(u: int, parent: int, distance_from_root: int) -> None:
            nonlocal start, longest_length, minimum_number_of_nodes

            old_nums_u_last_occurence: int = -1
            old_start: int = -1
            if nums[u] in last_occurence:
                old_nums_u_last_occurence = last_occurence[nums[u]]
                if last_occurence[nums[u]] >= start:
                    # path [1, 2, 3, 4, 5], start = 2, "I don't care" about 1 and 2
                    old_start = start
                    start = last_occurence[nums[u]] + 1
            path.append((u, distance_from_root))
            last_occurence[nums[u]] = len(path) - 1

            path_length: int = distance_from_root - path[start][1]
            num_nodes: int = len(path) - start

            if path_length > longest_length:
                longest_length = path_length
                minimum_number_of_nodes = num_nodes
            elif path_length == longest_length:
                minimum_number_of_nodes = min(minimum_number_of_nodes, num_nodes)

            for v in graph[u]:
                if v == parent:
                    continue
                dfs(v, u, distance_from_root + graph[u][v])

            if old_start != -1:
                start = old_start

            if old_nums_u_last_occurence != -1:
                last_occurence[nums[u]] = old_nums_u_last_occurence
            else:
                # if old_nums_u_last_occurence is -1 it means before getting to u, I had never seen nums[u]
                del last_occurence[nums[u]]
            path.pop()


        dfs(0, -1, 0)

        return [longest_length, minimum_number_of_nodes]
```

### 🐍 Python 2: Python - Easy to understand - DFS & Sliding Window — [`Solution3425_LongestSpecialPath_Approach2.py`](./Solution3425_LongestSpecialPath_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Run DFS. When visiting each node, update the answer.
The only problem, here, is when you encounter a path with the same value/color.
To resolve this, we can keep left and right pointer of the path, such that colors don't repeat.
**Approach**

<!-- Describe your approach to solving the problem. -->
This is a bit tricky to implement, as several things has to be taken into account.
Let's decompose the problem:
1) Base output = [0, 1] - when we pick a path of a lenght 1 (simply any node)
2) Build a graph;
3) Keep prefix sum of the costs of the DFS traversal, regardless the values (colors) of the nodes;
4) Keep left and right pointer of the sliding window of the valid path (containing only unique colors);
5) Keep track of the last index of the colors appeared in the path;
6) in case we want to go to the next node and we can't as it's color is alreadying within our sliding window -> we just move the left pointer to the last seen index + 1

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/longest-special-path/solutions/6300206/)_

```python
class Solution3425_LongestSpecialPath_Approach2:
    def longestSpecialPath(self, edges: List[List[int]], nums: List[int]) -> List[int]:
        res = [0, 1]
        graph = defaultdict(list)
        for a,b,c in edges:
            graph[a].append((b, c))
            graph[b].append((a, c))

        costs = []
        last = defaultdict(lambda: -1)

        def dfs(node, curr_cost, prev, left):
            node_color_index_prev = last.get(nums[node], -1)
            last[nums[node]] = len(costs)
            costs.append(curr_cost)

            if curr_cost - costs[left] > res[0]:
                res[0] = curr_cost - costs[left]
                res[1] = len(costs) - left
            elif curr_cost - costs[left] == res[0]:
                res[1] = min(res[1], len(costs) - left)

            for next_node, next_cost in graph[node]:
                if next_node == prev:
                    continue

                next_left = left
                if last[nums[next_node]] != -1 and left <= last[nums[next_node]]:
                    next_left = last[nums[next_node]] + 1
                dfs(next_node, curr_cost + next_cost, node, next_left)

            last[nums[node]] = node_color_index_prev
            costs.pop()

        dfs(0, 0, -1, 0)
        return res
```

### 🐍 Python 3: Python3: DFS with Sliding Window (beats 100%) — [`Solution3425_LongestSpecialPath_Approach3.py`](./Solution3425_LongestSpecialPath_Approach3.py)

#### 📝 Explanation

**Intuition**

As it is guaranteed that input data builds a tree, we can start at any node (let's start with node 0) and search in DFS manner. During this search, we will calculate for every visited node sum of distances from our start, and we are keeping the stack of visited nodes, and for every number, we remember its last occurent so at any point, we can simply calculate sum of longest possible path.

**Approach**

Result is stored in list containing 2 values - path length and number of nodes (called `maxi`). We are using set seen for preventing visiting parent again. `last_values` is mapping number to its last occurence in seen_stack, notice that once we finalize searching given node, we need to set the value to previously valid value. `seen_stack` is at any time holding path from node 0 to the current node, holding nodes in order we visited them. Mapping last_values holds index of the last occurece of number in seen_stack holding nodes so we can figure out the distance to given node from start using mapping `dists` (distance from zero to given node).

With all that information, we check in every pass if our current node value is already present in currently explored path (starting ad index `start_order` in `seen_stack`). If it is present, we increment starting point of our path (`start_order += 1`) and calculate total number of nodes in the path (difference between current index and new starting index `total_nodes = order - start_order`) and its total distance (`dists[n] - dists[seen_stack[start_order]]`). If you struggle to understand latter calculation, I suggest you visiting prefix sum problem like https://leetcode.com/problems/minimum-size-subarray-sum/description/.

**Complexity**

- Time complexity:
$$O(n)$$ - We only visit every node once.

- Space complexity:
$$O(n)$$ - We need to store constant amount of data for every node in worst possible scenario.

_Explanation source: [original post](https://leetcode.com/problems/longest-special-path/solutions/6300215/)_

```python
class Solution3425_LongestSpecialPath_Approach3:
    def longestSpecialPath(self, edges: List[List[int]], nums: List[int]) -> List[int]:
        graph = {}
        for a,b, l in edges:
            graph[a] = graph.get(a, [])
            graph[b] = graph.get(b, [])
            graph[a].append((b,l))
            graph[b].append((a,l))

        maxi = [0, 10000000000000]
        seen = set()

        last_values = {}
        seen_stack = []
        dists = {}
        seen.add(0)

        def dfs(n, start_order, total_dist):
            dists[n] = total_dist
            seen_stack.append(n)
            order = len(seen_stack)
            occur = last_values.get(nums[n])
            if occur is not None and occur >= start_order:
                start_order = occur
            last_values[nums[n]] = order


            total_size = dists[n] - dists[seen_stack[start_order]]
            total_nodes = order - start_order

            if total_size > maxi[0]:
                maxi[0] = total_size
                maxi[1] = total_nodes
            elif total_size == maxi[0] and total_nodes < maxi[1]:
                maxi[1] = total_nodes


            for next_node, l in graph[n]:
                if next_node not in seen:
                    seen.add(next_node)
                    dfs(next_node, start_order, total_dist + l)

            last_values[nums[n]] = occur
            seen_stack.pop()

        dfs(0,0,0)
        return maxi
```
