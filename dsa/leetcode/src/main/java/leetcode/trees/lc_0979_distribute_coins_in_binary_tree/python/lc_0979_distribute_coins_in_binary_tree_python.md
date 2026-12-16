[← Back to Trees & Tries](../../README.md)

# 🧩 #979 — Distribute Coins in Binary Tree (Python)

## 📖 Problem Statement

You are given the `root` of a binary tree with `n` nodes where each `node` in the tree has `node.val` coins. There are `n` coins in total throughout the whole tree.

In one move, we may choose two adjacent nodes and move one coin from one node to another. A move may be from parent to child, or from child to parent.

Return _the**minimum** number of moves required to make every node have **exactly** one coin_.

**Example 1:**

![](../java/images/lc_0979_distribute_coins_in_binary_tree_img1.png)
    
    
    **Input:** root = [3,0,0]
    **Output:** 2
    **Explanation:** From the root of the tree, we move one coin to its left child, and one coin to its right child.
    

**Example 2:**

![](../java/images/lc_0979_distribute_coins_in_binary_tree_img2.png)
    
    
    **Input:** root = [0,3,0]
    **Output:** 3
    **Explanation:** From the left child of the root, we move two coins to the root [taking two moves]. Then, we move one coin from the root of the tree to the right child.
    

**Constraints:**

  * The number of nodes in the tree is `n`.
  * `1 <= n <= 100`
  * `0 <= Node.val <= n`
  * The sum of all `Node.val` is `n`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0979_DistributeCoinsInBinaryTree_test.py`](../../../../../../test/python/trees/lc_0979_distribute_coins_in_binary_tree/Solution0979_DistributeCoinsInBinaryTree_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0979_DistributeCoinsInBinaryTree.py`](./Solution0979_DistributeCoinsInBinaryTree.py)

```python
class Solution0979_DistributeCoinsInBinaryTree:
    def distributeCoins(self, root: Optional[TreeNode]) -> int:
        self.moves = 0

        def dfs(current):
            if current == None:
                return 0

            # Calculate the coins each subtree has available to exchange
            left_coins = dfs(current.left)
            right_coins = dfs(current.right)

            # Add the total number of exchanges to moves
            self.moves += abs(left_coins) + abs(right_coins)

            # The number of coins current has available to exchange
            return (current.val - 1) + left_coins + right_coins

        dfs(root)

        return self.moves
```
