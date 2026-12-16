[← Back to Trees & Tries](../../README.md)

# 🧩 #1145 — Binary Tree Coloring Game (Python)

## 📖 Problem Statement

Two players play a turn based game on a binary tree. We are given the `root` of this binary tree, and the number of nodes `n` in the tree. `n` is odd, and each node has a distinct value from `1` to `n`.

Initially, the first player names a value `x` with `1 <= x <= n`, and the second player names a value `y` with `1 <= y <= n` and `y != x`. The first player colors the node with value `x` red, and the second player colors the node with value `y` blue.

Then, the players take turns starting with the first player. In each turn, that player chooses a node of their color (red if player 1, blue if player 2) and colors an **uncolored** neighbor of the chosen node (either the left child, right child, or parent of the chosen node.)

If (and only if) a player cannot choose such a node in this way, they must pass their turn. If both players pass their turn, the game ends, and the winner is the player that colored more nodes.

You are the second player. If it is possible to choose such a `y` to ensure you win the game, return `true`. If it is not possible, return `false`.

**Example 1:**

![](../java/images/lc_1145_binary_tree_coloring_game_img1.png)
    
    
    **Input:** root = [1,2,3,4,5,6,7,8,9,10,11], n = 11, x = 3
    **Output:** true
    **Explanation:** The second player can choose the node with value 2.
    

**Example 2:**
    
    
    **Input:** root = [1,2,3], n = 3, x = 1
    **Output:** false
    

**Constraints:**

  * The number of nodes in the tree is `n`.
  * `1 <= x <= n <= 100`
  * `n` is odd.
  * 1 <= Node.val <= n
  * All the values of the tree are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1145_BinaryTreeColoringGame_test.py`](../../../../../../test/python/trees/lc_1145_binary_tree_coloring_game/Solution1145_BinaryTreeColoringGame_test.py)

### 🐍 Python 1: O(n) | DFS | Simple — [`Solution1145_BinaryTreeColoringGame.py`](./Solution1145_BinaryTreeColoringGame.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

* **Tree Bottleneck / Firewall:** In a tree, there is only *one path* between any two nodes. Picking an immediate neighbor $y$ of $x$ acts as a strict barrier—Player 1 can never cross $y$ to color that region.
* **Bounded Choices:** A node in a binary tree has at most **3 neighbors** (Left Child, Right Child, Parent). Player 2 only ever needs to test these $\le 3$ candidates for $y$.
* **Zero-Sum Majority Partition:** Picking a neighbor splits the tree into two disjoint regions: Player 2's component size ($p_2$) and Player 1's remaining territory ($p_1 = n - p_2$). Player 2 wins if they secure a strict majority ($p_2 > n // 2$).

**Approach**

<!-- Describe your approach to solving the problem. -->

1. Build an undirected graph representation of the binary tree.
2. For each neighbor of $x$:
   * Compute the subtree/component size $p_2$.
   * Calculate Player 1's space: $p_1 = n - p_2$.
3. Return `True` if any neighbor satisfies $p_2 > p_1$ (or $p_2 > n // 2$).
4. Return `False` otherwise.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-coloring-game/solutions/8588060/)_

```python
from collections import deque
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution1145_BinaryTreeColoringGame:
    def btreeGameWinningMove(self, root: TreeNode | None, n: int, x: int) -> bool:
        g = [[] for _ in range(n+1)]

        def buildGraph(node):
            if node.left:
                g[node.val].append(node.left.val)
                g[node.left.val].append(node.val)
                buildGraph(node.left)
            if node.right:
                g[node.val].append(node.right.val)
                g[node.right.val].append(node.val)
                buildGraph(node.right)

        buildGraph(root)

        def nodeCount(node, visited):
            count = 1
            visited.add(node)
            for n in g[node]:
                if n not in visited:
                    count += nodeCount(n, visited)
            return count

        for i in g[x]:
            visited = {x}
            p2 = nodeCount(i, visited)
            p1 = n - p2
            if p2 > p1:
                return True

        return False
```
