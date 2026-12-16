[← Back to Trees & Tries](../../README.md)

# 🧩 #655 — Print Binary Tree (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, construct a **0-indexed** `m x n` string matrix `res` that represents a **formatted layout** of the tree. The formatted layout matrix should be constructed using the following rules:

  * The **height** of the tree is `height` and the number of rows `m` should be equal to `height + 1`.
  * The number of columns `n` should be equal to `2^height+1 - 1`.
  * Place the **root node** in the **middle** of the **top row** (more formally, at location `res[0][(n-1)/2]`).
  * For each node that has been placed in the matrix at position `res[r][c]`, place its **left child** at `res[r+1][c-2^height-r-1]` and its **right child** at `res[r+1][c+2^height-r-1]`.
  * Continue this process until all the nodes in the tree have been placed.
  * Any empty cells should contain the empty string `""`.



Return _the constructed matrix_`res`.

**Example 1:**

![](../java/images/lc_0655_print_binary_tree_img1.jpg)
    
    
    **Input:** root = [1,2]
    **Output:** 
    [["","1",""],
     ["2","",""]]
    

**Example 2:**

![](../java/images/lc_0655_print_binary_tree_img2.jpg)
    
    
    **Input:** root = [1,2,3,null,4]
    **Output:** 
    [["","","","1","","",""],
     ["","2","","","","3",""],
     ["","","4","","","",""]]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 2^10]`.
  * `-99 <= Node.val <= 99`
  * The depth of the tree will be in the range `[1, 10]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0655_PrintBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0655_print_binary_tree/Solution0655_PrintBinaryTree_Approach1_test.py) · [`Solution0655_PrintBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0655_print_binary_tree/Solution0655_PrintBinaryTree_Approach2_test.py)

### 🐍 Python 1: Python3 | Detailed Optimal Depth-first Search Solution🔥🔥🔥 — [`Solution0655_PrintBinaryTree_Approach1.py`](./Solution0655_PrintBinaryTree_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this problem with a depth-first search solution.

We need to figure out the height of the tree first, so we use a simple recursive algorithm to find the height.

Then we calculate `m` and `n`, and we create a list full of string with the size of `m * n`, and we set `root` to the position the question asked us to. As a side note, all of the calculation formula here for position is literally given to us by the question.

Now we use a dfs function to fill the grid. If `node` is null or if we out of bounds, we immediately return. The function itself doesn't have to return anything.

We calculate `offset` for easy access, which is also provided to us by the question. Here we just need to use the position formula given to us by the question, and place the string typed value of the node in it. For moving left or right, we must strictly follow the position given to us by the question.

Then we do our initial call with the root position we set earlier, and simply return `res`.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(h*2^h)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(h*2^h)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/print-binary-tree/solutions/7650679/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0655_PrintBinaryTree_Approach1:
    def printTree(self, root: Optional[TreeNode]) -> List[List[str]]:
        def calculate_height(node):
            if not node:
                return 0
            return 1 + max(calculate_height(node.left), calculate_height(node.right))

        height = calculate_height(root)
        m, n = height, 2 ** height - 1
        res = [[""] * n for _ in range(m)]
        res[0][(n-1)//2] = str(root.val)

        def dfs(node, row, col):
            if not node or row + 1 >= height:
                return

            offset = 2 ** (height - row - 2)
            if node.left:
                res[row+1][col-offset] = str(node.left.val)
                dfs(node.left, row+1, col-offset)
            if node.right:
                res[row+1][col+offset] = str(node.right.val)
                dfs(node.right, row+1, col + offset)

        dfs(root, 0, (n-1)//2)
        return res
```

### 🐍 Python 2: Beats 100% 🔥|| Very Easy and Understandable Python Solution — [`Solution0655_PrintBinaryTree_Approach2.py`](./Solution0655_PrintBinaryTree_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**The Position formulas are given for a reason...**

---

**🔍 Approach**

<!-- Describe your approach to solving the problem. -->
**Simple Steps**

1. Find the height.
2. Intialize the grid.
3. Use the formulas and run DFS on the Tree.

---

**1. Finding the height**

- Using usual DFS technique to find the height of the Tree.

---

**2. Intializing the grid**

- After determining the height of the tree, we create a grid with the number of rows equal to the tree's height and the number of columns equal to $$2^h - 1$$.

---

**3. Placing Node values in grid**

- Node values are placed in the grid by using the suggested formulas.
1. For the root Node.
$$grid[0][ (n - 1) / 2]$$.
Sending these values along the DFS func first call, so that the root will placed accordingly in the first execution of the DFS func.

2. Placing the next nodes in the grid using DFS and suggested formulas.

If the root node is placed at $$grid[r][c]$$, then
- it's left node at:
 $$grid[r+1][c - 2**(h-r-1)]$$
- it's right node at:
$$grid[r+1][c + 2**(h-r-1)]$$
- This is exactly what the last two lines of the `dfs()` function handle.

---

**Complexity**

- **Time complexity:**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- **Space complexity:**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- **Efficient Solution:
⏱ Beats 100% (0 ms) | 💾 Beats 78.47% (17.77 MB)**
**UpVote., If you find it helpful...**

---

_Explanation source: [original post](https://leetcode.com/problems/print-binary-tree/solutions/6671861/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0655_PrintBinaryTree_Approach2:
    def printTree(self, root: Optional[TreeNode]) -> List[List[str]]:
        def dfs(root, grid, r, c, height):
            if root == None:
                return
            grid[r][c] = str(root.val)
            dfs(root.left, grid, r + 1, c - 2 ** (height - r - 1), height)
            dfs(root.right, grid, r + 1, c + 2 ** (height - r - 1), height)

        def maxheight(root, depth):
            if root == None:
                return depth
            return max(maxheight(root.left, depth + 1), maxheight(root.right, depth + 1))

        m = maxheight(root, 0)
        n = 2**m - 1
        grid = [["" for _ in range(n)] for _ in range(m)]
        dfs(root, grid, 0, (n - 1) // 2, m - 1)
        return grid
```
