[← Back to Trees & Tries](../../README.md)

# 🧩 #987 — Vertical Order Traversal of a Binary Tree (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, calculate the **vertical order traversal** of the binary tree.

For each node at position `(row, col)`, its left and right children will be at positions `(row + 1, col - 1)` and `(row + 1, col + 1)` respectively. The root of the tree is at `(0, 0)`.

The **vertical order traversal** of a binary tree is a list of top-to-bottom orderings for each column index starting from the leftmost column and ending on the rightmost column. There may be multiple nodes in the same row and same column. In such a case, sort these nodes by their values.

Return _the**vertical order traversal** of the binary tree_.

**Example 1:**

![](../java/images/lc_0987_vertical_order_traversal_of_a_binary_tree_img1.jpg)
    
    
    **Input:** root = [3,9,20,null,null,15,7]
    **Output:** [[9],[3,15],[20],[7]]
    **Explanation:**
    Column -1: Only node 9 is in this column.
    Column 0: Nodes 3 and 15 are in this column in that order from top to bottom.
    Column 1: Only node 20 is in this column.
    Column 2: Only node 7 is in this column.

**Example 2:**

![](../java/images/lc_0987_vertical_order_traversal_of_a_binary_tree_img2.jpg)
    
    
    **Input:** root = [1,2,3,4,5,6,7]
    **Output:** [[4],[2],[1,5,6],[3],[7]]
    **Explanation:**
    Column -2: Only node 4 is in this column.
    Column -1: Only node 2 is in this column.
    Column 0: Nodes 1, 5, and 6 are in this column.
              1 is at the top, so it comes first.
              5 and 6 are at the same position (2, 0), so we order them by their value, 5 before 6.
    Column 1: Only node 3 is in this column.
    Column 2: Only node 7 is in this column.
    

**Example 3:**

![](../java/images/lc_0987_vertical_order_traversal_of_a_binary_tree_img3.jpg)
    
    
    **Input:** root = [1,2,3,4,6,5,7]
    **Output:** [[4],[2],[1,5,6],[3],[7]]
    **Explanation:**
    This case is the exact same as example 2, but with nodes 5 and 6 swapped.
    Note that the solution remains the same since 5 and 6 are in the same location and should be ordered by their values.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 1000]`.
  * `0 <= Node.val <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0987_VerticalOrderTraversalOfABinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0987_vertical_order_traversal_of_a_binary_tree/Solution0987_VerticalOrderTraversalOfABinaryTree_Approach1_test.py) · [`Solution0987_VerticalOrderTraversalOfABinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0987_vertical_order_traversal_of_a_binary_tree/Solution0987_VerticalOrderTraversalOfABinaryTree_Approach2_test.py)

### 🐍 Python 1: [Beats 99.53% 🔥] | Easy Explanation and Code using DFS | Java, Python, C++, JavaScript — [`Solution0987_VerticalOrderTraversalOfABinaryTree_Approach1.py`](./Solution0987_VerticalOrderTraversalOfABinaryTree_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

To visualize a binary tree vertically, we treat each node as having `(row, col)` coordinates.

* The root starts at `(0, 0)`
* Left child moves to `(row + 1, col - 1)`
* Right child moves to `(row + 1, col + 1)`

If we collect all nodes with their `(col, row, value)` and sort:

1. First by column
2. Then by row
3. Then by value

We can group them column-wise and return the vertical order traversal.

---

**🧩 Approach**

1. **DFS Traversal**:
   Perform a depth-first search, and for each node, record its `(col, row, value)` in a list.

2. **Sorting**:
   Sort the collected list of nodes with the rules:

   * By `col` (left to right)
   * Then by `row` (top to bottom)
   * Then by value (if same col and row)

3. **Grouping**:
   Traverse the sorted list and group values by the column number.

---

**📊 Complexity**

* **Time Complexity:**
  $O(N \log N)$ for sorting, where $N$ is the number of nodes

* **Space Complexity:**
  $O(N)$ for storing node info and result list

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/solutions/7018292/)_

```python
from collections import defaultdict

class Solution0987_VerticalOrderTraversalOfABinaryTree_Approach1:
    def verticalTraversal(self, root):
        nodes = []

        def dfs(node, row, col):
            if not node:
                return
            nodes.append((col, row, node.val))
            dfs(node.left, row + 1, col - 1)
            dfs(node.right, row + 1, col + 1)

        dfs(root, 0, 0)
        nodes.sort()

        res = []
        prev_col = float('-inf')

        for col, row, val in nodes:
            if col != prev_col:
                res.append([])
                prev_col = col
            res[-1].append(val)

        return res
```

### 🐍 Python 2: Simple Solution Beats 100%. — [`Solution0987_VerticalOrderTraversalOfABinaryTree_Approach2.py`](./Solution0987_VerticalOrderTraversalOfABinaryTree_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
****Understanding the Problem****
We need to traverse the tree vertically and return nodes in the correct order:

Columns: Nodes in the same vertical line should be grouped together.
Sorting Rules (If Multiple Nodes in the Same Column):
Sort first by row (top to bottom).
If two nodes have the same row, sort by value (ascending order).

**Approach**

<!-- Describe your approach to solving the problem. -->
Use BFS (Level Order Traversal) with a Queue:

Store (node, row, col) in a queue.
Process nodes level by level to maintain row order.
Use a Dictionary (mapp) to Store Nodes in Each Column:

Key = col (column index)
Value = A list of (row, node.val) tuples to track vertical order.
Sorting & Extracting the Result:

First, sort dictionary keys (columns) to maintain left-to-right order.
Then, for each column, sort nodes by (row, value) before appending to the final result.

**Complexity**

- Time complexity: O(N Log N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/solutions/6543055/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0987_VerticalOrderTraversalOfABinaryTree_Approach2:
    def verticalTraversal(self, root: Optional[TreeNode]) -> List[List[int]]:
        mapp = defaultdict(list)
        que = deque([(root,0,0)]) # root,rows,cols
        while que:
            for i in range(len(que)):
                node,row,col = que.popleft()
                mapp[col].append((row,node.val))
                if node.left:
                    que.append((node.left,row+1,col-1))
                if node.right:
                    que.append((node.right,row+1,col+1))
        result = []
        for col in sorted(mapp.keys()):
            nodes = sorted(mapp[col])
            result.append([val for i,val in nodes])
        return result
```
