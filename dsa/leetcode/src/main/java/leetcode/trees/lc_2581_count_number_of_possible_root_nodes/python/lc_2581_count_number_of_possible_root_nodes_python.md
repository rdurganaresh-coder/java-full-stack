[← Back to Trees & Tries](../../README.md)

# 🧩 #2581 — Count Number of Possible Root Nodes (Python)

## 📖 Problem Statement

Alice has an undirected tree with `n` nodes labeled from `0` to `n - 1`. The tree is represented as a 2D integer array `edges` of length `n - 1` where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

Alice wants Bob to find the root of the tree. She allows Bob to make several **guesses** about her tree. In one guess, he does the following:

  * Chooses two **distinct** integers `u` and `v` such that there exists an edge `[u, v]` in the tree.
  * He tells Alice that `u` is the **parent** of `v` in the tree.



Bob's guesses are represented by a 2D integer array `guesses` where `guesses[j] = [u_j, v_j]` indicates Bob guessed `u_j` to be the parent of `v_j`.

Alice being lazy, does not reply to each of Bob's guesses, but just says that **at least** `k` of his guesses are `true`.

Given the 2D integer arrays `edges`, `guesses` and the integer `k`, return _the**number of possible nodes** that can be the root of Alice's tree_. If there is no such tree, return `0`.

**Example 1:**

![](../java/images/lc_2581_count_number_of_possible_root_nodes_img1.png)
    
    
    **Input:** edges = [[0,1],[1,2],[1,3],[4,2]], guesses = [[1,3],[0,1],[1,0],[2,4]], k = 3
    **Output:** 3
    **Explanation:** 
    Root = 0, correct guesses = [1,3], [0,1], [2,4]
    Root = 1, correct guesses = [1,3], [1,0], [2,4]
    Root = 2, correct guesses = [1,3], [1,0], [2,4]
    Root = 3, correct guesses = [1,0], [2,4]
    Root = 4, correct guesses = [1,3], [1,0]
    Considering 0, 1, or 2 as root node leads to 3 correct guesses.
    
    

**Example 2:**

![](../java/images/lc_2581_count_number_of_possible_root_nodes_img2.png)
    
    
    **Input:** edges = [[0,1],[1,2],[2,3],[3,4]], guesses = [[1,0],[3,4],[2,1],[3,2]], k = 1
    **Output:** 5
    **Explanation:** 
    Root = 0, correct guesses = [3,4]
    Root = 1, correct guesses = [1,0], [3,4]
    Root = 2, correct guesses = [1,0], [2,1], [3,4]
    Root = 3, correct guesses = [1,0], [2,1], [3,2], [3,4]
    Root = 4, correct guesses = [1,0], [2,1], [3,2]
    Considering any node as root will give at least 1 correct guess. 
    
    

**Constraints:**

  * `edges.length == n - 1`
  * `2 <= n <= 10^5`
  * `1 <= guesses.length <= 10^5`
  * `0 <= a_i, b_i, u_j, v_j <= n - 1`
  * `a_i != b_i`
  * `u_j != v_j`
  * `edges` represents a valid tree.
  * `guesses[j]` is an edge of the tree.
  * `guesses` is unique.
  * `0 <= k <= guesses.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2581_CountNumberOfPossibleRootNodes_test.py`](../../../../../../test/python/trees/lc_2581_count_number_of_possible_root_nodes/Solution2581_CountNumberOfPossibleRootNodes_test.py)

### 🐍 Python 1: The Geometry of Trust: Differential Validation in High-Dependency Systems — [`Solution2581_CountNumberOfPossibleRootNodes.py`](./Solution2581_CountNumberOfPossibleRootNodes.py)

#### 📝 Explanation

**Intuition**

In systems with complex, shifting dependencies, the cost of re-validation is often the bottleneck. I recently applied a **Numerical Differential** approach to a "Hard" graph problem (LeetCode 2581) that achieved **100% Runtime (Top 2% efficiency)** by transforming a global search into a local perturbation.

**The Problem: Finding the "Source of Truth"**

Imagine an undirected tree of $N$ nodes where you have a set of $G$ "guesses" (directed parent-child dependencies). You need to find how many nodes, if treated as the **Root**, would satisfy at least $K$ of those dependencies.

A naive audit would re-traverse the entire tree for every potential root—an $O(N^2)$ operation that fails at scale.

**The Solution: The "Base + Delta" Calculus**

Instead of a full re-scan, we treat the "Root" as a moving coordinate and calculate the **Change Propagation**:
- **The Baseline**: Establish the "Ground Truth" score for a single arbitrary node (e.g., Root 0). This is our system's initial state.
- **The Differential**: When you migrate the Root from a parent $u$ to an adjacent child $v$, only one edge relationship in the entire tree flips: $(u \to v)$ becomes $(v \to u)$.
-** Local Update**: We update the score by checking only two specific dependencies against our hash-mapped "Guess Set":
-- If $(u, v)$ was a guess: **Score -1** (it's no longer a parent-child relationship).
-- If $(v, u)$ was a guess: **Score +1** (it's now a valid parent-child relationship).

**The Result: $O(N + G)$ Linear Convergence**

By propagating these deltas across the tree in a single second pass, we eliminate redundant computation entirely. The 100% runtime reflects the **Mathematical Economy** of the approach: we only process the changes in the system, not the system itself.

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-possible-root-nodes/solutions/7618332/)_

```python
import sys

# Increase recursion depth for deep "Legacy" trees
sys.setrecursionlimit(200000)

class Solution2581_CountNumberOfPossibleRootNodes:
    def rootCount(self, edges: List[List[int]], guesses: List[List[int]], k: int) -> int:
        # A tree with E edges always has E + 1 nodes.
        n = len(edges) + 1 
        adj = [[] for _ in range(n)]
        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)

        # 1. Domain Mapping: Hash the guesses into a single "Source of Truth"
        # We use a set of tuples for O(1) membership testing.
        guess_set = set((u, v) for u, v in guesses)

        # 2. First Pass: Base Case (Root 0)
        # Iterative DFS to avoid recursion overhead for the initial count.
        correct_at_root_0 = 0
        stack = [(0, -1)]
        while stack:
            u, p = stack.pop()
            for v in adj[u]:
                if v != p:
                    if (u, v) in guess_set:
                        correct_at_root_0 += 1
                    stack.append((v, u))

        # 3. Second Pass: The Re-rooting Calculus
        self.valid_roots = 0

        def dfs_reroot(u, p, current_score):
            # Check the threshold: Is this node a safe root?
            if current_score >= k:
                self.valid_roots += 1

            for v in adj[u]:
                if v != p:
                    # Apply the Delta:
                    # When v becomes root, the edge (u, v) flips to (v, u).
                    next_score = current_score
                    if (u, v) in guess_set: next_score -= 1
                    if (v, u) in guess_set: next_score += 1

                    dfs_reroot(v, u, next_score)

        dfs_reroot(0, -1, correct_at_root_0)
        return self.valid_roots
```
