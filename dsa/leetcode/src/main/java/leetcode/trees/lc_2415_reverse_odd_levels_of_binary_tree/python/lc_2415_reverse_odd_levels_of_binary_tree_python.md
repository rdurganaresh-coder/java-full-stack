[← Back to Trees & Tries](../../README.md)

# 🧩 #2415 — Reverse Odd Levels of Binary Tree (Python)

## 📖 Problem Statement

Given the `root` of a **perfect** binary tree, reverse the node values at each **odd** level of the tree.

  * For example, suppose the node values at level 3 are `[2,1,3,4,7,11,29,18]`, then it should become `[18,29,11,7,4,3,1,2]`.



Return _the root of the reversed tree_.

A binary tree is **perfect** if all parent nodes have two children and all leaves are on the same level.

The **level** of a node is the number of edges along the path between it and the root node.

**Example 1:**

![](../java/images/lc_2415_reverse_odd_levels_of_binary_tree_img1.png)
    
    
    **Input:** root = [2,3,5,8,13,21,34]
    **Output:** [2,5,3,8,13,21,34]
    **Explanation:** 
    The tree has only one odd level.
    The nodes at level 1 are 3, 5 respectively, which are reversed and become 5, 3.
    

**Example 2:**

![](../java/images/lc_2415_reverse_odd_levels_of_binary_tree_img2.png)
    
    
    **Input:** root = [7,13,11]
    **Output:** [7,11,13]
    **Explanation:** 
    The nodes at level 1 are 13, 11, which are reversed and become 11, 13.
    

**Example 3:**
    
    
    **Input:** root = [0,1,2,0,0,0,0,1,1,1,1,2,2,2,2]
    **Output:** [0,2,1,0,0,0,0,2,2,2,2,1,1,1,1]
    **Explanation:** 
    The odd levels have non-zero values.
    The nodes at level 1 were 1, 2, and are 2, 1 after the reversal.
    The nodes at level 3 were 1, 1, 1, 1, 2, 2, 2, 2, and are 2, 2, 2, 2, 1, 1, 1, 1 after the reversal.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 2^14]`.
  * `0 <= Node.val <= 10^5`
  * `root` is a **perfect** binary tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2415_ReverseOddLevelsOfBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_2415_reverse_odd_levels_of_binary_tree/Solution2415_ReverseOddLevelsOfBinaryTree_Approach1_test.py) · [`Solution2415_ReverseOddLevelsOfBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_2415_reverse_odd_levels_of_binary_tree/Solution2415_ReverseOddLevelsOfBinaryTree_Approach2_test.py) · [`Solution2415_ReverseOddLevelsOfBinaryTree_Approach3_test.py`](../../../../../../test/python/trees/lc_2415_reverse_odd_levels_of_binary_tree/Solution2415_ReverseOddLevelsOfBinaryTree_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2415_ReverseOddLevelsOfBinaryTree_Approach1.py`](./Solution2415_ReverseOddLevelsOfBinaryTree_Approach1.py)

```python
class Solution2415_ReverseOddLevelsOfBinaryTree_Approach1:
    def reverseOddLevels(self, root) -> TreeNode:
        self.__traverse_DFS(root.left, root.right, 0)
        return root

    def __traverse_DFS(self, left_child, right_child, level):
        if left_child is None or right_child is None:
            return
        # If the current level is odd, swap the values of the children.
        if level % 2 == 0:
            temp = left_child.val
            left_child.val = right_child.val
            right_child.val = temp

        self.__traverse_DFS(left_child.left, right_child.right, level + 1)
        self.__traverse_DFS(left_child.right, right_child.left, level + 1)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2415_ReverseOddLevelsOfBinaryTree_Approach2.py`](./Solution2415_ReverseOddLevelsOfBinaryTree_Approach2.py)

```python
class Solution2415_ReverseOddLevelsOfBinaryTree_Approach2:
    def reverseOddLevels(self, root):
        if not root:
            return None  # Return None if the tree is empty.

        queue = [root]  # Start BFS with the root node.
        level = 0

        while queue:
            size = len(queue)
            current_level_nodes = []

            # Process all nodes at the current level.
            for _ in range(size):
                node = queue.pop(0)
                current_level_nodes.append(node)

                if node.left:
                    queue.append(node.left)
                if node.right:
                    queue.append(node.right)

            # Reverse node values if the current level is odd.
            if level % 2 == 1:
                left, right = 0, len(current_level_nodes) - 1
                while left < right:
                    tmp = current_level_nodes[left].val
                    current_level_nodes[left].val = current_level_nodes[
                        right
                    ].val
                    current_level_nodes[right].val = tmp
                    left += 1
                    right -= 1

            level += 1

        return root  # Return the modified tree root.
```

### 🐍 Python 3: BFS+ swap val on odd level||beats 100% — [`Solution2415_ReverseOddLevelsOfBinaryTree_Approach3.py`](./Solution2415_ReverseOddLevelsOfBinaryTree_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Recursive DFS is tricky & works only for the perfect binary tree. So try the standard BFS which transverses the binary tree levelwise & works for the more general cases. A 1 pass solution is possible.

Done for C++ & Python & C
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare queue `q` for `TreeNode*`
2. Push `root` to `q`
3. Set boolean variable `reversed=0`
4. Use the conditional loop while `q` is not empty
    - let `qz=|q|`
    - Construct an array `arr` for `TreeNode*` for later swapping val on odd level
    - Use a loop to proceed `i=0` to `qz-1` step 1 to deal with all nodes on this level

 - set reversed=!reversed // change parity for reversed
5. return `root`
6. Python code is made.
7. An old fashioned C solution is made.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
**Code BFS||C++ 0ms beats 100%|Python uses deque| old fashioned C 0ms beats 100%**

_Explanation source: [original post](https://leetcode.com/problems/reverse-odd-levels-of-binary-tree/solutions/6165761/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution2415_ReverseOddLevelsOfBinaryTree_Approach3:
    def reverseOddLevels(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        q=deque()
        q.append(root)
        rev=False
        while q:
            qz=len(q)
            arr=[]
            for i in range(qz):
                Node=q.popleft()
                if Node.left: q.append(Node.left)
                if Node.right: q.append(Node.right)
                if rev:
                    arr.append(Node)
                    if i>=qz/2:
                        arr[i].val, arr[qz-1-i].val=arr[qz-1-i].val, arr[i].val
            rev=not rev
        return root
```
