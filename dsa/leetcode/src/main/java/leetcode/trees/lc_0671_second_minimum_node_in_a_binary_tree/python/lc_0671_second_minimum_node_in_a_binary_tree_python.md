[← Back to Trees & Tries](../../README.md)

# 🧩 #671 — Second Minimum Node In a Binary Tree (Python)

## 📖 Problem Statement

Given a non-empty special binary tree consisting of nodes with the non-negative value, where each node in this tree has exactly `two` or `zero` sub-node. If the node has two sub-nodes, then this node's value is the smaller value among its two sub-nodes. More formally, the property `root.val = min(root.left.val, root.right.val)` always holds.

Given such a binary tree, you need to output the **second minimum** value in the set made of all the nodes' value in the whole tree.

If no such second minimum value exists, output -1 instead.

**Example 1:**

![](../java/images/lc_0671_second_minimum_node_in_a_binary_tree_img1.jpg)
    
    
    **Input:** root = [2,2,5,null,null,5,7]
    **Output:** 5
    **Explanation:** The smallest value is 2, the second smallest value is 5.
    

**Example 2:**

![](../java/images/lc_0671_second_minimum_node_in_a_binary_tree_img2.jpg)
    
    
    **Input:** root = [2,2,2]
    **Output:** -1
    **Explanation:** The smallest value is 2, but there isn't any second smallest value.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 25]`.
  * `1 <= Node.val <= 2^31 - 1`
  * `root.val == min(root.left.val, root.right.val)` for each internal node of the tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0671_SecondMinimumNodeInABinaryTree_test.py`](../../../../../../test/python/trees/lc_0671_second_minimum_node_in_a_binary_tree/Solution0671_SecondMinimumNodeInABinaryTree_test.py)

### 🐍 Python 1: 🌟🪄 The Easiest Beginner-Friendly Guide to Finding the Second Minimum in a Binary Tree 🌳💡 — [`Solution0671_SecondMinimumNodeInABinaryTree.py`](./Solution0671_SecondMinimumNodeInABinaryTree.py)

#### 📝 Explanation

**Problem Explanation✨**

**Input:** 📥 A Binary Tree. (Check the constraints given below!!)
**Output:** 📤 Integer (2nd Min value in the binary tree (or) -1 if there is no such node).

**Constraints:**
- The number of nodes in the tree is in the range [1, 25].
- 1 <= Node.val <= 2^31 - 1
- Each node in this tree has exactly $$2$$ or $$0$$ children.
- $$root.val == min(root.left.val, root.right.val)$$ for each internal node of the tree.

---

**Intuition💡**

<!-- Describe your first thoughts on how to solve this problem. -->
- Did you see the 3rd constraint? What does it mean? It means that every node contains the minimum of its children(Except the leaf nodes).
- This means that as level goes higher from bottom, the values of the nodes keep decreasing.
- Therefore, root node has the minimum value.
- We have to find 2nd minimum value right! As we know that root node has the min value, we are sure that 2nd min node is definitely greater that root node.
- So, we can traverse through the tree and find the 2nd min node.(**BFS** or **DFS**)

---

**Approach🤔**

<!-- Describe your approach to solving the problem. -->
1. **Initialization**:
    - Use a queue (for BFS) or a stack (for DFS) to traverse the tree.
    - Start with the root node and note its value as the smallest value (minVal).
    - Maintain a variable secondMin initialized to Infinity.

2. **Tree** **Traversal**:
    - Visit each node and compare its value:
    - If the node's value is greater than minVal and smaller than secondMin, update secondMin.
    - Add the node’s children to the queue/stack if they exist.
3. **Return** **the** **Result**:
    - If secondMin remains Infinity (indicating no valid second minimum exists), return -1.
    - Otherwise, return secondMin.
---

---
**Complexity📈**

- Time complexity: $$O(N)$$, where 𝑁 is the number of nodes in the tree. We traverse each node once.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(H)$$, where 𝐻 is the height of the tree (space required for the queue or stack).
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
---
**Code💻**

_Explanation source: [original post](https://leetcode.com/problems/second-minimum-node-in-a-binary-tree/solutions/6181734/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0671_SecondMinimumNodeInABinaryTree:
    def findSecondMinimumValue(self, root: Optional[TreeNode]) -> int:
        if not root.left:
            return -1

        nodes_queue = deque([root])
        second_min = float('inf')
        min_val = root.val

        while nodes_queue:
            current_node = nodes_queue.popleft()

            if current_node.left:
                nodes_queue.append(current_node.left)
                nodes_queue.append(current_node.right)

                if current_node.left.val > min_val:
                    second_min = min(second_min, current_node.left.val)

                if current_node.right.val > min_val:
                    second_min = min(second_min, current_node.right.val)

        return -1 if second_min == float('inf') else second_min
```
