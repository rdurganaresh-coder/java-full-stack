[← Back to Trees & Tries](../../README.md)

# 🧩 #501 — Find Mode in Binary Search Tree (Python)

## 📖 Problem Statement

Given the `root` of a binary search tree (BST) with duplicates, return _all the[mode(s)](https://en.wikipedia.org/wiki/Mode_\(statistics\)) (i.e., the most frequently occurred element) in it_.

If the tree has more than one mode, return them in **any order**.

Assume a BST is defined as follows:

  * The left subtree of a node contains only nodes with keys **less than or equal to** the node's key.
  * The right subtree of a node contains only nodes with keys **greater than or equal to** the node's key.
  * Both the left and right subtrees must also be binary search trees.



**Example 1:**

![](../java/images/lc_0501_find_mode_in_binary_search_tree_img1.jpg)
    
    
    **Input:** root = [1,null,2,2]
    **Output:** [2]
    

**Example 2:**
    
    
    **Input:** root = [0]
    **Output:** [0]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `-10^5 <= Node.val <= 10^5`



**Follow up:** Could you do that without using any extra space? (Assume that the implicit stack space incurred due to recursion does not count).

---

## 🐍 Python Solutions

**Python tests:** [`Solution0501_FindModeInBinarySearchTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0501_find_mode_in_binary_search_tree/Solution0501_FindModeInBinarySearchTree_Approach1_test.py) · [`Solution0501_FindModeInBinarySearchTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0501_find_mode_in_binary_search_tree/Solution0501_FindModeInBinarySearchTree_Approach2_test.py) · [`Solution0501_FindModeInBinarySearchTree_Approach3_test.py`](../../../../../../test/python/trees/lc_0501_find_mode_in_binary_search_tree/Solution0501_FindModeInBinarySearchTree_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0501_FindModeInBinarySearchTree_Approach1.py`](./Solution0501_FindModeInBinarySearchTree_Approach1.py)

```python
class Solution0501_FindModeInBinarySearchTree_Approach1:
    def findMode(self, root: Optional[TreeNode]) -> List[int]:
        def dfs(node, counter):
            if not node:
                return

            counter[node.val] += 1
            dfs(node.left, counter)
            dfs(node.right, counter)

        counter = defaultdict(int)
        dfs(root, counter)
        max_freq = max(counter.values())

        ans = []
        for key in counter:
            if counter[key] == max_freq:
                ans.append(key)

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0501_FindModeInBinarySearchTree_Approach2.py`](./Solution0501_FindModeInBinarySearchTree_Approach2.py)

```python
class Solution0501_FindModeInBinarySearchTree_Approach2:
    def findMode(self, root: Optional[TreeNode]) -> List[int]:
        counter = defaultdict(int)
        stack = [root]

        while stack:
            node = stack.pop()
            counter[node.val] += 1

            if node.left:
                stack.append(node.left)
            if node.right:
                stack.append(node.right)

        max_freq = max(counter.values())

        ans = []
        for key in counter:
            if counter[key] == max_freq:
                ans.append(key)

        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0501_FindModeInBinarySearchTree_Approach3.py`](./Solution0501_FindModeInBinarySearchTree_Approach3.py)

```python
class Solution0501_FindModeInBinarySearchTree_Approach3:
    def findMode(self, root: Optional[TreeNode]) -> List[int]:
        counter = defaultdict(int)
        queue = deque([root])

        while queue:
            node = queue.popleft()
            counter[node.val] += 1

            if node.left:
                queue.append(node.left)
            if node.right:
                queue.append(node.right)

        max_freq = max(counter.values())

        ans = []
        for key in counter:
            if counter[key] == max_freq:
                ans.append(key)

        return ans
```
