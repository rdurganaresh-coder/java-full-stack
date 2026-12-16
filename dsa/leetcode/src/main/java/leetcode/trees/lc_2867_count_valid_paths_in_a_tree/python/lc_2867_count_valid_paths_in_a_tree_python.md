[← Back to Trees & Tries](../../README.md)

# 🧩 #2867 — Count Valid Paths in a Tree (Python)

## 📖 Problem Statement

There is an undirected tree with `n` nodes labeled from `1` to `n`. You are given the integer `n` and a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i]` indicates that there is an edge between nodes `u_i` and `v_i` in the tree.

Return _the**number of valid paths** in the tree_.

A path `(a, b)` is **valid** if there exists **exactly one** prime number among the node labels in the path from `a` to `b`.

**Note** that:

  * The path `(a, b)` is a sequence of **distinct** nodes starting with node `a` and ending with node `b` such that every two adjacent nodes in the sequence share an edge in the tree.
  * Path `(a, b)` and path `(b, a)` are considered the **same** and counted only **once**.



**Example 1:**

![](../java/images/lc_2867_count_valid_paths_in_a_tree_img1.png)
    
    
    **Input:** n = 5, edges = [[1,2],[1,3],[2,4],[2,5]]
    **Output:** 4
    **Explanation:** The pairs with exactly one prime number on the path between them are: 
    - (1, 2) since the path from 1 to 2 contains prime number 2. 
    - (1, 3) since the path from 1 to 3 contains prime number 3.
    - (1, 4) since the path from 1 to 4 contains prime number 2.
    - (2, 4) since the path from 2 to 4 contains prime number 2.
    It can be shown that there are only 4 valid paths.
    

**Example 2:**

![](../java/images/lc_2867_count_valid_paths_in_a_tree_img2.png)
    
    
    **Input:** n = 6, edges = [[1,2],[1,3],[2,4],[3,5],[3,6]]
    **Output:** 6
    **Explanation:** The pairs with exactly one prime number on the path between them are: 
    - (1, 2) since the path from 1 to 2 contains prime number 2.
    - (1, 3) since the path from 1 to 3 contains prime number 3.
    - (1, 4) since the path from 1 to 4 contains prime number 2.
    - (1, 6) since the path from 1 to 6 contains prime number 3.
    - (2, 4) since the path from 2 to 4 contains prime number 2.
    - (3, 6) since the path from 3 to 6 contains prime number 3.
    It can be shown that there are only 6 valid paths.
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `1 <= u_i, v_i <= n`
  * The input is generated such that `edges` represent a valid tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2867_CountValidPathsInATree_Approach1_test.py`](../../../../../../test/python/trees/lc_2867_count_valid_paths_in_a_tree/Solution2867_CountValidPathsInATree_Approach1_test.py) · [`Solution2867_CountValidPathsInATree_Approach2_test.py`](../../../../../../test/python/trees/lc_2867_count_valid_paths_in_a_tree/Solution2867_CountValidPathsInATree_Approach2_test.py)

### 🐍 Python 1: DFS | DP on Trees | Python — [`Solution2867_CountValidPathsInATree_Approach1.py`](./Solution2867_CountValidPathsInATree_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Let dp[node][x] be the number of vertically downward paths starting from the "node" and containing "x" primes.
Finally, we will multiply the number of paths with 0 prime to the number to paths with 1 prime at every node, to get our final result.
**Approach**

<!-- Describe your approach to solving the problem. -->
Initialize a global variable "cnt" and add results at each node to it.
cnt += dp[node][1] * dp[child][0] + dp[node][0] * dp[child][1]
**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-valid-paths-in-a-tree/solutions/7343155/)_

```python
prime = [True] * 100001
prime[1] = False
p = 2
while p * p <= 100000:
    if prime[p]:
        for i in range(p * p, 100001, p):
            prime[i] = False
    p += 1

class Solution2867_CountValidPathsInATree_Approach1:
    def countPaths(self, n: int, e: List[List[int]]) -> int:
        adj = defaultdict(list)
        for u, v in e:
            adj[u].append(v)
            adj[v].append(u)

        dp = [[0, 0] for _ in range(n + 1)]
        cnt = 0

        def dfs(node, par):
            nonlocal cnt
            if prime[node]:
                dp[node][1] = 1
            else:
                dp[node][0] = 1

            for child in adj[node]:
                if child != par:
                    dfs(child, node)
                    cnt += dp[node][1] * dp[child][0] + dp[node][0] * dp[child][1] 
                    if prime[node]:
                        dp[node][1] += dp[child][0]
                    else:
                        dp[node][1] += dp[child][1]
                        dp[node][0] += dp[child][0]


        dfs(1, 0)
        return cnt
```

### 🐍 Python 2: Divide and Conquer + Backtracking [EXPLAINED] — [`Solution2867_CountValidPathsInATree_Approach2.py`](./Solution2867_CountValidPathsInATree_Approach2.py)

#### 📝 Explanation

**Intuition**

The key to solving this problem is recognizing that a valid path between two nodes in a tree must contain exactly one prime number. To do this, we need to traverse the tree, count the prime numbers along the way, and check if the path meets the condition of having exactly one prime number.

**Approach**

Use DFS to explore the tree, where at each node we track the number of paths that contain one prime node. We start by marking all prime numbers using the Sieve of Eratosthenes, then traverse the tree, updating the result whenever we find a valid path that includes

**Complexity**

- Time complexity:
𝑂 (𝑛 log ⁡log ⁡𝑛) because of the sieve to identify prime numbers and 𝑂(𝑛) for the DFS traversal, so overall it is dominated by the sieve, which is efficient for this problem.

- Space complexity:
O(n) since we store the adjacency list for the tree and the prime markings, both requiring space proportional to the number of nodes in the tree.

_Explanation source: [original post](https://leetcode.com/problems/count-valid-paths-in-a-tree/solutions/6286178/)_

```python
class Solution2867_CountValidPathsInATree_Approach2:
    def __init__(self):
        self.res = 0

    def countPaths(self, n: int, edges: List[List[int]]) -> int:
        adj = [[] for _ in range(n + 1)]
        is_prime = [0] * (n + 1)

        # Sieve of Eratosthenes to mark primes
        is_prime[1] = 1
        for i in range(2, int(n ** 0.5) + 1):
            if is_prime[i] == 1:
                continue
            for j in range(i * i, n + 1, i):
                is_prime[j] = 1

        # Create adjacency list
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)

        # DFS helper function
        def dfs(node: int, parent: int) -> List[int]:
            prime0, prime1 = 0, 0
            if is_prime[node] == 0:
                prime1 += 1
            else:
                prime0 += 1

            for neighbor in adj[node]:
                if neighbor != parent:
                    v0, v1 = dfs(neighbor, node)
                    self.res += prime0 * v1 + prime1 * v0

                    if is_prime[node] == 0:
                        prime1 += v0
                    else:
                        prime0 += v0
                    if is_prime[node] == 1:
                        prime1 += v1
            return prime0, prime1

        # Start DFS from node 1
        dfs(1, -1)
        return self.res
```
