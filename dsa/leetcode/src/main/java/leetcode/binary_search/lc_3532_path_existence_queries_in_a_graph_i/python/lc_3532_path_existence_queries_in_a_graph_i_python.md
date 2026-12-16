[← Back to Binary Search](../../README.md)

# 🧩 #3532 — Path Existence Queries in a Graph I (Python)

## 📖 Problem Statement

You are given an integer `n` representing the number of nodes in a graph, labeled from 0 to `n - 1`.

You are also given an integer array `nums` of length `n` sorted in **non-decreasing** order, and an integer `maxDiff`.

An **undirected** edge exists between nodes `i` and `j` if the **absolute** difference between `nums[i]` and `nums[j]` is **at most** `maxDiff` (i.e., `|nums[i] - nums[j]| <= maxDiff`).

You are also given a 2D integer array `queries`. For each `queries[i] = [u_i, v_i]`, determine whether there exists a path between nodes `u_i` and `v_i`.

Return a boolean array `answer`, where `answer[i]` is `true` if there exists a path between `u_i` and `v_i` in the `i^th` query and `false` otherwise.

**Example 1:**

**Input:** n = 2, nums = [1,3], maxDiff = 1, queries = [[0,0],[0,1]]

**Output:** [true,false]

**Explanation:**

  * Query `[0,0]`: Node 0 has a trivial path to itself.
  * Query `[0,1]`: There is no edge between Node 0 and Node 1 because `|nums[0] - nums[1]| = |1 - 3| = 2`, which is greater than `maxDiff`.
  * Thus, the final answer after processing all the queries is `[true, false]`.



**Example 2:**

**Input:** n = 4, nums = [2,5,6,8], maxDiff = 2, queries = [[0,1],[0,2],[1,3],[2,3]]

**Output:** [false,false,true,true]

**Explanation:**

The resulting graph is:

![](../java/images/lc_3532_path_existence_queries_in_a_graph_i_img1.png)

  * Query `[0,1]`: There is no edge between Node 0 and Node 1 because `|nums[0] - nums[1]| = |2 - 5| = 3`, which is greater than `maxDiff`.
  * Query `[0,2]`: There is no edge between Node 0 and Node 2 because `|nums[0] - nums[2]| = |2 - 6| = 4`, which is greater than `maxDiff`.
  * Query `[1,3]`: There is a path between Node 1 and Node 3 through Node 2 since `|nums[1] - nums[2]| = |5 - 6| = 1` and `|nums[2] - nums[3]| = |6 - 8| = 2`, both of which are within `maxDiff`.
  * Query `[2,3]`: There is an edge between Node 2 and Node 3 because `|nums[2] - nums[3]| = |6 - 8| = 2`, which is equal to `maxDiff`.
  * Thus, the final answer after processing all the queries is `[false, false, true, true]`.



**Constraints:**

  * `1 <= n == nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`
  * `nums` is sorted in **non-decreasing** order.
  * `0 <= maxDiff <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i] == [u_i, v_i]`
  * `0 <= u_i, v_i < n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3532_PathExistenceQueriesInAGraphI_Approach1_test.py`](../../../../../../test/python/binary_search/lc_3532_path_existence_queries_in_a_graph_i/Solution3532_PathExistenceQueriesInAGraphI_Approach1_test.py) · [`Solution3532_PathExistenceQueriesInAGraphI_Approach2_test.py`](../../../../../../test/python/binary_search/lc_3532_path_existence_queries_in_a_graph_i/Solution3532_PathExistenceQueriesInAGraphI_Approach2_test.py) · [`Solution3532_PathExistenceQueriesInAGraphI_Approach3_test.py`](../../../../../../test/python/binary_search/lc_3532_path_existence_queries_in_a_graph_i/Solution3532_PathExistenceQueriesInAGraphI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3532_PathExistenceQueriesInAGraphI_Approach1.py`](./Solution3532_PathExistenceQueriesInAGraphI_Approach1.py)

```python
class Solution3532_PathExistenceQueriesInAGraphI_Approach1:
    def pathExistenceQueries(
        self, n: int, nums: List[int], maxDiff: int, queries: List[List[int]]
    ) -> List[bool]:
        rights = [i - 1 for i in range(1, n) if nums[i] - nums[i - 1] > maxDiff]
        rights.append(n - 1)
        return [
            bisect_left(rights, x) == bisect_left(rights, y) for x, y in queries
        ]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3532_PathExistenceQueriesInAGraphI_Approach2.py`](./Solution3532_PathExistenceQueriesInAGraphI_Approach2.py)

```python
class Solution3532_PathExistenceQueriesInAGraphI_Approach2:
    def pathExistenceQueries(
        self, n: int, nums: List[int], maxDiff: int, queries: List[List[int]]
    ) -> List[bool]:
        tags = [0] * n
        for i in range(1, n):
            tags[i] = tags[i - 1] + (
                1 if nums[i] - nums[i - 1] > maxDiff else 0
            )

        return [tags[x] == tags[y] for x, y in queries]
```

### 🐍 Python 3: No Graph ❌| No DSU ❌| simple thought process✅  — [`Solution3532_PathExistenceQueriesInAGraphI_Approach3.py`](./Solution3532_PathExistenceQueriesInAGraphI_Approach3.py)

#### 📝 Explanation

**Intuition**

Since `nums` array is already **sorted**,
if two nodes are connected directly or indirectly,
their numbers will differ by at most `maxDiff` at every step.
So we can **group connected nodes together** while traversing once.

**Approach**

1. **Create a `group` array** to assign group numbers to each node.
2. **Traverse** the `nums` array:
   - If the difference between adjacent numbers is **greater than `maxDiff`**,
     it means they belong to **different groups**.
   - Otherwise, they belong to **the same group**.
3. After grouping is done:
   - For each query `[u, v]`,
     check if both nodes belong to **the same group**.
   - If yes, path exists → **True**, else **False**.

**Complexity**

- **Time Complexity:**  $$O(n + q)$$
  (where `n` = number of nodes, `q` = number of queries)

- **Space Complexity:**  $$O(n)$$
  (for the `group` array)

_Explanation source: [original post](https://leetcode.com/problems/path-existence-queries-in-a-graph-i/solutions/6690619/)_

```python
class Solution3532_PathExistenceQueriesInAGraphI_Approach3(object):
    def pathExistenceQueries(self, n, nums, maxDiff, queries):
        """
        :type n: int
        :type nums: List[int]
        :type maxDiff: int
        :type queries: List[List[int]]
        :rtype: List[bool]
        """
        group = [0] * n
        currentGroup = 0

        for i in range(1, n):
            if nums[i] - nums[i - 1] > maxDiff:
                currentGroup += 1
            group[i] = currentGroup

        res = []
        for u, v in queries:
            res.append(group[u] == group[v])

        return res
```
