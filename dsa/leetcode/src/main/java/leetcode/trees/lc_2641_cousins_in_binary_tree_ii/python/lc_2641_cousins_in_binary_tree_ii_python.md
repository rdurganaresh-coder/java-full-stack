[← Back to Trees & Tries](../../README.md)

# 🧩 #2641 — Cousins in Binary Tree II (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, replace the value of each node in the tree with the **sum of all its cousins' values**.

Two nodes of a binary tree are **cousins** if they have the same depth with different parents.

Return _the_`root` _of the modified tree_.

**Note** that the depth of a node is the number of edges in the path from the root node to it.

**Example 1:**

![](../java/images/lc_2641_cousins_in_binary_tree_ii_img1.png)
    
    
    **Input:** root = [5,4,9,1,10,null,7]
    **Output:** [0,0,0,7,7,null,11]
    **Explanation:** The diagram above shows the initial binary tree and the binary tree after changing the value of each node.
    - Node with value 5 does not have any cousins so its sum is 0.
    - Node with value 4 does not have any cousins so its sum is 0.
    - Node with value 9 does not have any cousins so its sum is 0.
    - Node with value 1 has a cousin with value 7 so its sum is 7.
    - Node with value 10 has a cousin with value 7 so its sum is 7.
    - Node with value 7 has cousins with values 1 and 10 so its sum is 11.
    

**Example 2:**

![](../java/images/lc_2641_cousins_in_binary_tree_ii_img2.png)
    
    
    **Input:** root = [3,1,2]
    **Output:** [0,0,0]
    **Explanation:** The diagram above shows the initial binary tree and the binary tree after changing the value of each node.
    - Node with value 3 does not have any cousins so its sum is 0.
    - Node with value 1 does not have any cousins so its sum is 0.
    - Node with value 2 does not have any cousins so its sum is 0.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^5]`.
  * `1 <= Node.val <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2641_CousinsInBinaryTreeIi_Approach1_test.py`](../../../../../../test/python/trees/lc_2641_cousins_in_binary_tree_ii/Solution2641_CousinsInBinaryTreeIi_Approach1_test.py) · [`Solution2641_CousinsInBinaryTreeIi_Approach2_test.py`](../../../../../../test/python/trees/lc_2641_cousins_in_binary_tree_ii/Solution2641_CousinsInBinaryTreeIi_Approach2_test.py) · [`Solution2641_CousinsInBinaryTreeIi_Approach3_test.py`](../../../../../../test/python/trees/lc_2641_cousins_in_binary_tree_ii/Solution2641_CousinsInBinaryTreeIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2641_CousinsInBinaryTreeIi_Approach1.py`](./Solution2641_CousinsInBinaryTreeIi_Approach1.py)

```python
class Solution2641_CousinsInBinaryTreeIi_Approach1:
    def replaceValueInTree(self, root):
        if not root:
            return root
        node_queue = deque([root])
        level_sums = []

        # First BFS: Calculate sum of nodes at each level
        while node_queue:
            level_sum = 0
            level_size = len(node_queue)
            for _ in range(level_size):
                current_node = node_queue.popleft()
                level_sum += current_node.val
                if current_node.left:
                    node_queue.append(current_node.left)
                if current_node.right:
                    node_queue.append(current_node.right)
            level_sums.append(level_sum)

        # Second BFS: Update each node's value to sum of its cousins
        node_queue.append(root)
        level_index = 1
        root.val = 0  # Root has no cousins
        while node_queue:
            level_size = len(node_queue)
            for _ in range(level_size):
                current_node = node_queue.popleft()

                sibling_sum = (
                    current_node.left.val if current_node.left else 0
                ) + (current_node.right.val if current_node.right else 0)

                if current_node.left:
                    current_node.left.val = (
                        level_sums[level_index] - sibling_sum
                    )
                    node_queue.append(current_node.left)
                if current_node.right:
                    current_node.right.val = (
                        level_sums[level_index] - sibling_sum
                    )
                    node_queue.append(current_node.right)
            level_index += 1

        return root
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2641_CousinsInBinaryTreeIi_Approach2.py`](./Solution2641_CousinsInBinaryTreeIi_Approach2.py)

```python
class Solution2641_CousinsInBinaryTreeIi_Approach2:
    def __init__(self):
        self.level_sums = [0] * 100000

    def replaceValueInTree(self, root):
        self._calculate_level_sum(root, 0)
        self.replace_value_in_tree_internal(root, 0, 0)
        return root

    def _calculate_level_sum(self, node, level):
        if node is None:
            return
        self.level_sums[level] += node.val
        self._calculate_level_sum(node.left, level + 1)
        self._calculate_level_sum(node.right, level + 1)

    def replace_value_in_tree_internal(self, node, sibling_sum, level):
        if node is None:
            return
        left_child_val = 0 if node.left is None else node.left.val
        right_child_val = 0 if node.right is None else node.right.val

        if level == 0 or level == 1:
            node.val = 0
        else:
            node.val = self.level_sums[level] - node.val - sibling_sum
        self.replace_value_in_tree_internal(
            node.left, right_child_val, level + 1
        )
        self.replace_value_in_tree_internal(
            node.right, left_child_val, level + 1
        )
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2641_CousinsInBinaryTreeIi_Approach3.py`](./Solution2641_CousinsInBinaryTreeIi_Approach3.py)

```python
class Solution2641_CousinsInBinaryTreeIi_Approach3:
    def replaceValueInTree(self, root):
        if root is None:
            return root
        node_queue = deque()
        node_queue.append(root)
        current_level_sum = root.val

        while node_queue:
            level_size = len(node_queue)
            next_level_sum = 0

            for _ in range(level_size):
                current_node = node_queue.popleft()
                # Update node value to cousin sum
                current_node.val = current_level_sum - current_node.val

                # Calculate sibling sum
                sibling_sum = (
                    0 if current_node.left is None else current_node.left.val
                ) + (
                    0 if current_node.right is None else current_node.right.val
                )

                if current_node.left is not None:
                    next_level_sum += (
                        current_node.left.val
                    )  # Accumulate next level sum
                    current_node.left.val = (
                        sibling_sum  # Update left child's value
                    )
                    node_queue.append(
                        current_node.left
                    )  # Add to queue for next level
                if current_node.right is not None:
                    next_level_sum += (
                        current_node.right.val
                    )  # Accumulate next level sum
                    current_node.right.val = (
                        sibling_sum  # Update right child's value
                    )
                    node_queue.append(
                        current_node.right
                    )  # Add to queue for next level

            # Update current level sum for next iteration
            current_level_sum = next_level_sum
        return root
```
