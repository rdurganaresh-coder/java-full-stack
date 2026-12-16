[← Back to Trees & Tries](../../README.md)

# 🧩 #894 — All Possible Full Binary Trees (Python)

## 📖 Problem Statement

Given an integer `n`, return _a list of all possible**full binary trees** with_ `n` _nodes_. Each node of each tree in the answer must have `Node.val == 0`.

Each element of the answer is the root node of one possible tree. You may return the final list of trees in **any order**.

A **full binary tree** is a binary tree where each node has exactly `0` or `2` children.

**Example 1:**

![](../java/images/lc_0894_all_possible_full_binary_trees_img1.png)
    
    
    **Input:** n = 7
    **Output:** [[0,0,0,null,null,0,0,null,null,0,0],[0,0,0,null,null,0,0,0,0],[0,0,0,0,0,0,0],[0,0,0,0,0,null,null,null,null,0,0],[0,0,0,0,0,null,null,0,0]]
    

**Example 2:**
    
    
    **Input:** n = 3
    **Output:** [[0,0,0]]
    

**Constraints:**

  * `1 <= n <= 20`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0894_AllPossibleFullBinaryTrees_Approach1_test.py`](../../../../../../test/python/trees/lc_0894_all_possible_full_binary_trees/Solution0894_AllPossibleFullBinaryTrees_Approach1_test.py) · [`Solution0894_AllPossibleFullBinaryTrees_Approach2_test.py`](../../../../../../test/python/trees/lc_0894_all_possible_full_binary_trees/Solution0894_AllPossibleFullBinaryTrees_Approach2_test.py) · [`Solution0894_AllPossibleFullBinaryTrees_Approach3_test.py`](../../../../../../test/python/trees/lc_0894_all_possible_full_binary_trees/Solution0894_AllPossibleFullBinaryTrees_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0894_AllPossibleFullBinaryTrees_Approach1.py`](./Solution0894_AllPossibleFullBinaryTrees_Approach1.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0894_AllPossibleFullBinaryTrees_Approach1:
    def allPossibleFBT(self, n: int) -> List[TreeNode]:
        if n % 2 == 0:
            return []
        if n == 1:
            return [TreeNode()]

        res = []
        for i in range(1, n, 2):
            left = self.allPossibleFBT(i)
            right = self.allPossibleFBT(n - i - 1)

            for l in left:
                for r in right:
                    root = TreeNode(0, l, r)
                    res.append(root)

        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0894_AllPossibleFullBinaryTrees_Approach2.py`](./Solution0894_AllPossibleFullBinaryTrees_Approach2.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0894_AllPossibleFullBinaryTrees_Approach2:
    def allPossibleFBT(self, n: int) -> List[TreeNode]:
        if n % 2 == 0:
            return []

        dp = [[] for _ in range(n + 1)]
        dp[1].append(TreeNode(0))

        for count in range(3, n + 1, 2):
            for i in range(1, count - 1, 2):
                j = count - 1 - i
                for left in dp[i]:
                    for right in dp[j]:
                        root = TreeNode(0, left, right)
                        dp[count].append(root)

        return dp[n]
```

### 🐍 Python 3: NeetCode Python — [`Solution0894_AllPossibleFullBinaryTrees_Approach3.py`](./Solution0894_AllPossibleFullBinaryTrees_Approach3.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0894_AllPossibleFullBinaryTrees_Approach3:
    def allPossibleFBT(self, n: int) -> List[Optional[TreeNode]]:
        dp = { 0 : [], 1 : [ TreeNode() ] }

        def backtrack(n):
            if n in dp:
                return dp[n]
            
            res = []
            for l in range(n):
                r = n - 1 - l
                leftTrees, rightTrees = backtrack(l), backtrack(r)

                for t1 in leftTrees:
                    for t2 in rightTrees:
                        res.append(TreeNode(0, t1, t2))
            dp[n] = res
            return res
        
        return backtrack(n)
```
