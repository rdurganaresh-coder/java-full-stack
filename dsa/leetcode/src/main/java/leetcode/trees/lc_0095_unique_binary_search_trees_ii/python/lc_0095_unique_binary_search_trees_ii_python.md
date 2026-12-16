[← Back to Trees & Tries](../../README.md)

# 🧩 #95 — Unique Binary Search Trees II (Python)

## 📖 Problem Statement

Given an integer `n`, return _all the structurally unique**BST'** s (binary search trees), which has exactly _`n` _nodes of unique values from_ `1` _to_ `n`. Return the answer in **any order**.

**Example 1:**

![](../java/images/lc_0095_unique_binary_search_trees_ii_img1.jpg)
    
    
    **Input:** n = 3
    **Output:** [[1,null,2,null,3],[1,null,3,2],[2,1,3],[3,1,null,null,2],[3,2,null,1]]
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** [[1]]
    

**Constraints:**

  * `1 <= n <= 8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0095_UniqueBinarySearchTreesIi_Approach1_test.py`](../../../../../../test/python/trees/lc_0095_unique_binary_search_trees_ii/Solution0095_UniqueBinarySearchTreesIi_Approach1_test.py) · [`Solution0095_UniqueBinarySearchTreesIi_Approach2_test.py`](../../../../../../test/python/trees/lc_0095_unique_binary_search_trees_ii/Solution0095_UniqueBinarySearchTreesIi_Approach2_test.py) · [`Solution0095_UniqueBinarySearchTreesIi_Approach3_test.py`](../../../../../../test/python/trees/lc_0095_unique_binary_search_trees_ii/Solution0095_UniqueBinarySearchTreesIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0095_UniqueBinarySearchTreesIi_Approach1.py`](./Solution0095_UniqueBinarySearchTreesIi_Approach1.py)

```python
class Solution0095_UniqueBinarySearchTreesIi_Approach1:
    def allPossibleBST(self, start, end, memo):
        res = []
        if start > end:
            res.append(None)
            return res
        if (start, end) in memo:
            return memo[(start, end)]

        # Iterate through all values from start to end to construct left and right subtree recursively.
        for i in range(start, end + 1):
            leftSubTrees = self.allPossibleBST(start, i - 1, memo)
            rightSubTrees = self.allPossibleBST(i + 1, end, memo)

            # Loop through all left and right subtrees and connect them to ith root.
            for left in leftSubTrees:
                for right in rightSubTrees:
                    root = TreeNode(i, left, right)
                    res.append(root)

        memo[(start, end)] = res
        return res

    def generateTrees(self, n: int) -> List[Optional[TreeNode]]:
        memo = {}
        return self.allPossibleBST(1, n, memo)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0095_UniqueBinarySearchTreesIi_Approach2.py`](./Solution0095_UniqueBinarySearchTreesIi_Approach2.py)

```python
class Solution0095_UniqueBinarySearchTreesIi_Approach2:
    def generateTrees(self, n: int) -> List[TreeNode]:
        dp = [[[] for _ in range(n + 1)] for _ in range(n + 1)]
        for i in range(1, n + 1):
            dp[i][i] = [TreeNode(i)]

        for numberOfNodes in range(2, n + 1):
            for start in range(1, n - numberOfNodes + 2):
                end = start + numberOfNodes - 1
                for i in range(start, end + 1):
                    left_subtrees = dp[start][i - 1] if i != start else [None]
                    right_subtrees = dp[i + 1][end] if i != end else [None]

                    for left in left_subtrees:
                        for right in right_subtrees:
                            root = TreeNode(i, left, right)
                            dp[start][end].append(root)

        return dp[1][n]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0095_UniqueBinarySearchTreesIi_Approach3.py`](./Solution0095_UniqueBinarySearchTreesIi_Approach3.py)

```python
class Solution0095_UniqueBinarySearchTreesIi_Approach3:
    def generateTrees(self, n: int) -> List[Optional[TreeNode]]:
        dp = [[] for _ in range(n + 1)]
        dp[0].append(None)

        for numberOfNodes in range(1, n + 1):
            for i in range(1, numberOfNodes + 1):
                j = numberOfNodes - i
                for left in dp[i - 1]:
                    for right in dp[j]:
                        root = TreeNode(i, left, self.clone(right, i))
                        dp[numberOfNodes].append(root)

        return dp[n]

    def clone(
        self, node: Optional[TreeNode], offset: int
    ) -> Optional[TreeNode]:
        if not node:
            return None
        cloned_node = TreeNode(node.val + offset)
        cloned_node.left = self.clone(node.left, offset)
        cloned_node.right = self.clone(node.right, offset)
        return cloned_node
```
