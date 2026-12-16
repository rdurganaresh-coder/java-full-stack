[← Back to Dynamic Programming](../../README.md)

# 🧩 #3534 — Path Existence Queries in a Graph II (Python)

## 📖 Problem Statement

You are given an integer `n` representing the number of nodes in a graph, labeled from 0 to `n - 1`.

You are also given an integer array `nums` of length `n` and an integer `maxDiff`.

An **undirected** edge exists between nodes `i` and `j` if the **absolute** difference between `nums[i]` and `nums[j]` is **at most** `maxDiff` (i.e., `|nums[i] - nums[j]| <= maxDiff`).

You are also given a 2D integer array `queries`. For each `queries[i] = [u_i, v_i]`, find the **minimum** distance between nodes `u_i` and `v_i`_. If no path exists between the two nodes, return -1 for that query.

Return an array `answer`, where `answer[i]` is the result of the `i^th` query.

**Note:** The edges between the nodes are unweighted.

**Example 1:**

**Input:** n = 5, nums = [1,8,3,4,2], maxDiff = 3, queries = [[0,3],[2,4]]

**Output:** [1,1]

**Explanation:**

The resulting graph is:

![](../java/images/lc_3534_path_existence_queries_in_a_graph_ii_img1.png)

Query | Shortest Path | Minimum Distance  
---|---|---  
[0, 3] | 0 → 3 | 1  
[2, 4] | 2 → 4 | 1  
  
Thus, the output is `[1, 1]`.

**Example 2:**

**Input:** n = 5, nums = [5,3,1,9,10], maxDiff = 2, queries = [[0,1],[0,2],[2,3],[4,3]]

**Output:** [1,2,-1,1]

**Explanation:**

The resulting graph is:

![](../java/images/lc_3534_path_existence_queries_in_a_graph_ii_img2.png)

Query | Shortest Path | Minimum Distance  
---|---|---  
[0, 1] | 0 → 1 | 1  
[0, 2] | 0 → 1 → 2 | 2  
[2, 3] | None | -1  
[4, 3] | 3 → 4 | 1  
  
Thus, the output is `[1, 2, -1, 1]`.

**Example 3:**

**Input:** n = 3, nums = [3,6,1], maxDiff = 1, queries = [[0,0],[0,1],[1,2]]

**Output:** [0,-1,-1]

**Explanation:**

There are no edges between any two nodes because:

  * Nodes 0 and 1: `|nums[0] - nums[1]| = |3 - 6| = 3 > 1`
  * Nodes 0 and 2: `|nums[0] - nums[2]| = |3 - 1| = 2 > 1`
  * Nodes 1 and 2: `|nums[1] - nums[2]| = |6 - 1| = 5 > 1`



Thus, no node can reach any other node, and the output is `[0, -1, -1]`.

**Constraints:**

  * `1 <= n == nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`
  * `0 <= maxDiff <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i] == [u_i, v_i]`
  * `0 <= u_i, v_i < n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3534_PathExistenceQueriesInAGraphIi_Approach1_test.py`](../../../../../../test/python/dp/lc_3534_path_existence_queries_in_a_graph_ii/Solution3534_PathExistenceQueriesInAGraphIi_Approach1_test.py) · [`Solution3534_PathExistenceQueriesInAGraphIi_Approach2_test.py`](../../../../../../test/python/dp/lc_3534_path_existence_queries_in_a_graph_ii/Solution3534_PathExistenceQueriesInAGraphIi_Approach2_test.py) · [`Solution3534_PathExistenceQueriesInAGraphIi_Approach3_test.py`](../../../../../../test/python/dp/lc_3534_path_existence_queries_in_a_graph_ii/Solution3534_PathExistenceQueriesInAGraphIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3534_PathExistenceQueriesInAGraphIi_Approach1.py`](./Solution3534_PathExistenceQueriesInAGraphIi_Approach1.py)

```python
class Solution3534_PathExistenceQueriesInAGraphIi_Approach1:
    def pathExistenceQueries(
        self, n: int, nums: List[int], maxDiff: int, queries: List[List[int]]
    ) -> List[int]:
        idx = sorted(range(n), key=lambda i: nums[i])
        pos = [0] * n
        for i, v in enumerate(idx):
            pos[v] = i

        m = n.bit_length()
        f = [[0] * m for _ in range(n)]

        left = 0
        for i in range(n):
            while left < i and nums[idx[i]] - nums[idx[left]] > maxDiff:
                left += 1
            f[i][0] = left

        for j in range(1, m):
            for i in range(n):
                f[i][j] = f[f[i][j - 1]][j - 1]

        res = []
        for query in queries:
            x, y = pos[query[0]], pos[query[1]]
            if x > y:
                x, y = y, x

            if x == y:
                res.append(0)
                continue

            step = 0
            for i in range(m - 1, -1, -1):
                if f[y][i] > x:
                    y = f[y][i]
                    step += 1 << i

            if f[y][0] <= x:
                res.append(step + 1)
            else:
                res.append(-1)

        return res
```

### 🐍 Python 2: ✅✅Sorting + Two Pointers + Binary Lifting | O(N log N + Q log N) — [`Solution3534_PathExistenceQueriesInAGraphIi_Approach2.py`](./Solution3534_PathExistenceQueriesInAGraphIi_Approach2.py)

#### 📝 Explanation

**Intuition**

Nodes can be connected if their value difference ≤ `maxDiff`. After sorting by value, connected components form contiguous segments. For each query, we need the minimum number of "jumps" between segments to reach from node `a` to node `b` — classic **Binary Lifting** on a sorted + windowed structure.

**Approach**

1. **Sort** nodes by value, recording original indices → `newNums`.
2. **Map** original index to sorted position → `getI`.
3. **Sliding window** on sorted array: for each `i`, find the farthest `r` reachable where no consecutive gap and total spread both stay ≤ `maxDiff`. Store as `st[i][0]`.
4. **Binary lifting**: build `st[i][j]` = farthest index reachable from `i` in `2^j` jumps.
5. **Per query**: convert both endpoints to sorted positions, binary lift from smaller to reach just before larger, check if one more jump covers it.

**Complexity**

- Time complexity: $$O((n + q) \log n)$$

- Space complexity: $$O(n \log n)$$

---

**DRY RUN**

**Example:** `nums = [1, 3, 6, 7, 10]`, `maxDiff = 2`

**Step 1 — Sort by Value**

**Step 2 — Sliding Window (st[i][0])**

**Step 3 — Binary Lifting Table**

**Step 4 — Query Example: node 0 → node 3**

**Segment Jump Summary**

**🟢Don't forget to UPVOTE⬆️**

_Explanation source: [original post](https://leetcode.com/problems/path-existence-queries-in-a-graph-ii/solutions/8387302/)_

```python
class Solution3534_PathExistenceQueriesInAGraphIi_Approach2:
    def pathExistenceQueries(self, n: int, nums: List[int], maxDiff: int, queries: List[List[int]]) -> List[int]:
        new_nums = sorted(enumerate(nums), key=lambda x: x[1])
        get_i = [0] * n
        for i, (orig, _) in enumerate(new_nums):
            get_i[orig] = i

        LOG = 18
        st = [[0] * LOG for _ in range(n)]

        r = 0
        for i in range(n):
            if r < i: r = i
            while (r + 1 < n and
                   new_nums[r + 1][1] - new_nums[r][1] <= maxDiff and
                   new_nums[r + 1][1] - new_nums[i][1] <= maxDiff):
                r += 1
            st[i][0] = r

        for j in range(1, LOG):
            for i in range(n):
                st[i][j] = st[st[i][j - 1]][j - 1]

        ans = []
        for u, v in queries:
            a, b = get_i[u], get_i[v]
            if a > b: a, b = b, a
            if a == b: ans.append(0); continue

            curr, steps = a, 0
            for j in range(LOG - 1, -1, -1):
                if st[curr][j] < b:
                    curr = st[curr][j]
                    steps += (1 << j)

            ans.append(steps + 1 if st[curr][0] >= b else -1)

        return ans
```

### 🐍 Python 3: 🚀 Binary Lifting + Two Pointers + Sorting | O((N + Q) log N) | Beginner Friendly :)  — [`Solution3534_PathExistenceQueriesInAGraphIi_Approach3.py`](./Solution3534_PathExistenceQueriesInAGraphIi_Approach3.py)

#### 📝 Explanation

**🚀 Binary Lifting + Two Pointers + Sorting | O((N + Q) log N)**

**Intuition**

Instead of constructing the graph explicitly (which could take **O(n²)**), sort the nodes by their values. After sorting, every node can only connect to a **continuous range** of nodes whose value difference is at most `maxDiff`.

Using a **two-pointer** approach, we find the farthest node reachable in one step for every position. Then, **Binary Lifting** allows us to jump multiple steps efficiently, making each query fast.

**Approach**

- Pair each value with its original index and sort the array.
- Map every original index to its position in the sorted order.
- Use a sliding window (two pointers) to compute the farthest reachable node (`up[]`) from every position.
- Build a Binary Lifting table where `dp[i][j]` stores the node reached after `2^j` jumps.
- For each query:
  - Convert both nodes to their sorted positions.
  - Jump as far as possible using Binary Lifting without crossing the destination.
  - If the destination becomes reachable, return the minimum number of jumps; otherwise return `-1`.

**Complexity**

- **Time:** `O((N + Q) log N)`
- **Space:** `O(N log N)`

_Explanation source: [original post](https://leetcode.com/problems/path-existence-queries-in-a-graph-ii/solutions/8387304/)_

```python
class Solution3534_PathExistenceQueriesInAGraphIi_Approach3:
    def pathExistenceQueries(self, n: int, nums: List[int], maxDiff: int, queries: List[List[int]]) -> List[int]:

        sortedNums = [(nums[i], i) for i in range(n)]
        sortedNums.sort()

        point = [0] * n
        for i in range(n):
            point[sortedNums[i][1]] = i

        up = [0] * (n + 1)

        j = 0
        for i in range(n):
            while j + 1 < n and sortedNums[j + 1][0] - sortedNums[i][0] <= maxDiff:
                j += 1
            if j < i:
                j = i
            up[i] = j

        temp = n
        k = 0
        while temp:
            k += 1
            temp //= 2

        dp = [[0] * (k + 1) for _ in range(n + 1)]

        for i in range(n):
            dp[i][0] = up[i]

        for col in range(1, k):
            for i in range(n):
                dp[i][col] = dp[dp[i][col - 1]][col - 1]

        ans = []

        for u, v in queries:

            if u == v:
                ans.append(0)
                continue

            st = min(point[u], point[v])
            en = max(point[u], point[v])

            if up[st] == st:
                ans.append(-1)
                continue

            node = st
            step = 0

            for i in range(k - 1, -1, -1):
                if dp[node][i] < en:
                    node = dp[node][i]
                    step += 1 << i

            if up[node] < en:
                ans.append(-1)
            else:
                ans.append(step + 1)

        return ans
```
