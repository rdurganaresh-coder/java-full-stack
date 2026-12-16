[← Back to Trees & Tries](../../README.md)

# 🧩 #958 — Check Completeness of a Binary Tree (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, determine if it is a _complete binary tree_.

In a **[complete binary tree](http://en.wikipedia.org/wiki/Binary_tree#Types_of_binary_trees)** , every level, except possibly the last, is completely filled, and all nodes in the last level are as far left as possible. It can have between `1` and `2^h` nodes inclusive at the last level `h`.

**Example 1:**

![](../java/images/lc_0958_check_completeness_of_a_binary_tree_img1.png)
    
    
    **Input:** root = [1,2,3,4,5,6]
    **Output:** true
    **Explanation:** Every level before the last is full (ie. levels with node-values {1} and {2, 3}), and all nodes in the last level ({4, 5, 6}) are as far left as possible.
    

**Example 2:**

![](../java/images/lc_0958_check_completeness_of_a_binary_tree_img2.png)
    
    
    **Input:** root = [1,2,3,4,5,null,7]
    **Output:** false
    **Explanation:** The node with value 7 isn't as far left as possible.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 100]`.
  * `1 <= Node.val <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0958_CheckCompletenessOfABinaryTree_test.py`](../../../../../../test/python/trees/lc_0958_check_completeness_of_a_binary_tree/Solution0958_CheckCompletenessOfABinaryTree_test.py)

### 🐍 Python 1:  🌳Check Completeness of a Binary Tree | BFS vs DFS Explained with Visualization — [`Solution0958_CheckCompletenessOfABinaryTree.py`](./Solution0958_CheckCompletenessOfABinaryTree.py)

#### 📝 Explanation

**Intuition**

A complete binary tree has all levels completely filled except possibly the last level, which must be filled from left to right.

Using BFS, we traverse the tree level by level. Once we encounter a `null` node, every following node must also be `null`. If a non-null node appears afterward, the tree is not complete.

**Approach**

1. Use a queue to perform level-order traversal (BFS).
2. Maintain a boolean flag `past`, initially `false`, to track whether a `null` node has been encountered.
3. If the current node is `null`, set `past = true`.
4. If the current node is non-null and `past` is already `true`, return `false`.
5. Otherwise, add its left and right children to the queue.
6. If the traversal finishes without finding a violation, return `true`.

**Complexity**

- **Time Complexity:** \(O(n)\), where \(n\) is the number of nodes, because each node is processed once.
- **Space Complexity:** \(O(n)\) for the queue, including the `null` placeholders.

**Intuition**

A complete binary tree has no missing positions before its last node when nodes are indexed level by level from left to right, starting at `1`.

We first count the total number of nodes. Then, using DFS, we assign indices to nodes. If any node's index exceeds the total number of nodes, the tree is not complete.

**Approach**

1. Count the total number of nodes using recursion.
2. Use DFS, starting with index `1` for the root.
3. Assign the left child index `2 * i` and the right child index `2 * i + 1`.
4. If any node's index exceeds the total node count, return `false`.
5. If every node satisfies this condition, return `true`.

**Complexity**

- **Time Complexity:** \(O(n)\), where \(n\) is the number of nodes. Counting and DFS each visit every node once.
- **Space Complexity:** \(O(h)\) for the recursion stack, where \(h\) is the height of the tree. In the worst case, it is \(O(n)\).

_Explanation source: [original post](https://leetcode.com/problems/check-completeness-of-a-binary-tree/solutions/8574763/)_

```python
from collections import deque

class Solution0958_CheckCompletenessOfABinaryTree:
    def isCompleteTree(self, root):
        if root is None:
            return True

        q = deque([root])
        past = False

        while q:
            curr = q.popleft()

            if curr is None:
                past = True
            else:
                if past:
                    return False

                q.append(curr.left)
                q.append(curr.right)

        return True
```
