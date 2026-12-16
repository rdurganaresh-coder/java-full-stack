[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3310 — Remove Methods From Project (Python)

## 📖 Problem Statement

You are maintaining a project that has `n` methods numbered from `0` to `n - 1`.

You are given two integers `n` and `k`, and a 2D integer array `invocations`, where `invocations[i] = [a_i, b_i]` indicates that method `a_i` invokes method `b_i`.

There is a known bug in method `k`. Method `k`, along with any method invoked by it, either **directly** or **indirectly** , are considered **suspicious** and we aim to remove them.

A group of methods can only be removed if no method **outside** the group invokes any methods **within** it.

Return an array containing all the remaining methods after removing all the **suspicious** methods. You may return the answer in _any order_. If it is not possible to remove **all** the suspicious methods, **none** should be removed.

**Example 1:**

**Input:** n = 4, k = 1, invocations = [[1,2],[0,1],[3,2]]

**Output:** [0,1,2,3]

**Explanation:**

![](../java/images/lc_3310_remove_methods_from_project_img1.png)

Method 2 and method 1 are suspicious, but they are directly invoked by methods 3 and 0, which are not suspicious. We return all elements without removing anything.

**Example 2:**

**Input:** n = 5, k = 0, invocations = [[1,2],[0,2],[0,1],[3,4]]

**Output:** [3,4]

**Explanation:**

![](../java/images/lc_3310_remove_methods_from_project_img2.png)

Methods 0, 1, and 2 are suspicious and they are not directly invoked by any other method. We can remove them.

**Example 3:**

**Input:** n = 3, k = 2, invocations = [[1,2],[0,1],[2,0]]

**Output:** []

**Explanation:**

![](../java/images/lc_3310_remove_methods_from_project_img3.png)

All methods are suspicious. We can remove them.

**Constraints:**

  * `1 <= n <= 10^5`
  * `0 <= k <= n - 1`
  * `0 <= invocations.length <= 2 * 10^5`
  * `invocations[i] == [a_i, b_i]`
  * `0 <= a_i, b_i <= n - 1`
  * `a_i != b_i`
  * `invocations[i] != invocations[j]`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3310_RemoveMethodsFromProject_Approach1_test.py`](../../../../../../test/python/arrays/lc_3310_remove_methods_from_project/Solution3310_RemoveMethodsFromProject_Approach1_test.py) · [`Solution3310_RemoveMethodsFromProject_Approach2_test.py`](../../../../../../test/python/arrays/lc_3310_remove_methods_from_project/Solution3310_RemoveMethodsFromProject_Approach2_test.py) · [`Solution3310_RemoveMethodsFromProject_Approach3_test.py`](../../../../../../test/python/arrays/lc_3310_remove_methods_from_project/Solution3310_RemoveMethodsFromProject_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3310_RemoveMethodsFromProject_Approach1.py`](./Solution3310_RemoveMethodsFromProject_Approach1.py)

```python
class Solution3310_RemoveMethodsFromProject_Approach1:
    def remainingMethods(
        self, n: int, k: int, invocations: list[list[int]]
    ) -> list[int]:
        edges = [[] for _ in range(n)]
        in_degree = [0] * n

        for u, v in invocations:
            edges[u].append(v)
            in_degree[v] += 1

        queue = collections.deque([k])
        suspicious = bytearray(n)
        suspicious[k] = 1

        while queue:
            u = queue.popleft()
            for v in edges[u]:
                in_degree[v] -= 1

                if suspicious[v] == 0:
                    queue.append(v)
                    suspicious[v] = 1

        can_remove_all = True
        for i in range(n):
            if suspicious[i] == 1 and in_degree[i] > 0:
                can_remove_all = False
                break

        if not can_remove_all:
            return list(range(n))

        return [i for i in range(n) if suspicious[i] == 0]
```

### 🐍 Python 2: Breath First Search + Greedy | Simple Implementation — [`Solution3310_RemoveMethodsFromProject_Approach2.py`](./Solution3310_RemoveMethodsFromProject_Approach2.py)

#### 📝 Explanation

**Intuition**

The given `invocations` naturally forms a `directed~graph`.

Starting from the buggy method `k`, every method reachable from `k` is considered `suspicious`.

Therefore, our first task is simply to find all suspicious methods.

---

However, finding the suspicious methods alone is not sufficient.

A suspicious group can only be removed if **no regular method invokes any suspicious method**.

In graph terms, there must not exist an edge $regular → suspicious$.

If such an edge exists, removing the suspicious group would leave a remaining method invoking a removed method, which is not allowed.

---

**Graph Traversal**

We first perform a graph traversal starting from `k` to mark every suspicious method.

During this traversal, whenever we visit an edge $$u\rightarrow v$$.

we decrement the in-degree of `v`.

This is equivalent to temporarily removing every edge originating from a suspicious method.

---

After the traversal finishes,

- every remaining in-degree represents an incoming edge from a `regular` method,
- since all incoming edges from suspicious methods have already been removed.

Therefore,

- if any suspicious method still has a positive in-degree,
- then there exists a regular method that invokes it,
- making the suspicious group impossible to remove.

Otherwise, every remaining incoming edge of a suspicious method has been eliminated, so the entire suspicious group can safely be removed.

---

**Complexity Analysis**

Time Complexity: `O(n + m)`
- where `n` is the number of nodes and `m` is the number of edges (i.e., the length of `invocations`). Initializing the various auxiliary arrays requires `O(n)` time; during search, each node is traversed at most once, and searching the entire graph requires `O(n + m)` time; constructing the result requires `O(n)` time. The total time required is `O(n + m)`.

Space Complexity: `O(n + m)`.
- Storing the graph with an adjacency list requires `O(n + m)`, and the remaining auxiliary arrays each require `O(n)` space.

{:style='width:230px'}

_Explanation source: [original post](https://leetcode.com/problems/remove-methods-from-project/solutions/8441793/)_

```python
class Solution3310_RemoveMethodsFromProject_Approach2:
    def remainingMethods(self, n: int, k: int, invocations: list[list[int]]) -> list[int]:
        edges = [[] for _ in range(n)]
        in_degree = [0] * n

        for u, v in invocations:
            edges[u].append(v)
            in_degree[v] += 1

        queue = collections.deque([k])
        sus = bytearray(n)
        sus[k] = 1

        while queue:
            u = queue.popleft()
            for v in edges[u]:
                in_degree[v] -= 1

                if sus[v] == 0:
                    queue.append(v)
                    sus[v] = 1

        can_remove_all = True
        for i in range(n):
            if sus[i] == 1 and in_degree[i] > 0:
                can_remove_all = False
                break

        if not can_remove_all:
            return list(range(n))

        return [i for i in range(n) if sus[i] == 0]
```

### 🐍 Python 3: BFS vs DFS|C++ 8ms beats 100% — [`Solution3310_RemoveMethodsFromProject_Approach3.py`](./Solution3310_RemoveMethodsFromProject_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Provide 2 approaches: DFS & BFS
To keep it fast, I used an array-based linked list for the adjacency list, which is super handy.

Implementations: C++, Python
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare the global variables for the graph as follows:

This usage is also applied in solving hard Leetcode [1345. Jump Game IV.](https://leetcode.com/problems/jump-game-iv/solutions/8258515/bfshashtable59ms-beats-9953-by-anwendeng-lpze/) A video explains that in a detail way [There are English subtitles & English sound track, please turn on if necessary]
2.  For the BFS, implement the queue by using static array & variables: `int q[N], front, back`
3. Define `void bfs(int k)` as follows:

4. In the key method `vector<int> remainingMethods(int n, int k, vector<vector<int>>& invocations)` reset `eIdx=0`, `memset(adj, -1, n*sizeof(int));
        memset(vis, 0, n); `
5. Proceed the loop to build the adjacecy list as follows:

6. Apply `bfs(k)` or `dfs(k)` to find all  suspicious vertices
7. Proceed a loop to see whether there is any vertex outsides of these  suspicious connecting to them:

8. if `cnnt1` return the array `{0...(n-1)}`
9. otherwise add i to `ans` for i satisfying `vis[i]==0` & return `ans`
10. The DFS is also given which is slower than BFS, but more easily to implement.
11. Add a Python code by using DFS
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(V+E)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(V+E)$
**Code BFS|8ms beats 100%**

**C++ DFS function|18ms beats 100%**

**Python with DFS**

_Explanation source: [original post](https://leetcode.com/problems/remove-methods-from-project/solutions/8441765/)_

```python
class Solution3310_RemoveMethodsFromProject_Approach3:
    def remainingMethods(self, n: int, k: int, invocations: List[List[int]]) -> List[int]:
        adj=[[] for _ in range(n)]
        vis=[False]*n
        for u, v in invocations:
            adj[u].append(v)
        def dfs(u):
            vis[u]=True
            for v in adj[u]:
                if vis[v]: continue
                dfs(v)
        dfs(k)
        cnnt1=False
        for u, v in invocations:
            if not vis[u] and vis[v]:
                cnnt1=True
                break
        if cnnt1:
            return list(range(n))
        return [i for i in range(n) if not vis[i]]
```
