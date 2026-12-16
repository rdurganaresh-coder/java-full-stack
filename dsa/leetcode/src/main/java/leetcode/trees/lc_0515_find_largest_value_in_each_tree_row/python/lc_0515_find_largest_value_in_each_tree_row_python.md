[← Back to Trees & Tries](../../README.md)

# 🧩 #515 — Find Largest Value in Each Tree Row (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, return _an array of the largest value in each row_ of the tree **(0-indexed)**.

**Example 1:**

![](../java/images/lc_0515_find_largest_value_in_each_tree_row_img1.jpg)
    
    
    **Input:** root = [1,3,2,5,3,null,9]
    **Output:** [1,3,9]
    

**Example 2:**
    
    
    **Input:** root = [1,2,3]
    **Output:** [1,3]
    

**Constraints:**

  * The number of nodes in the tree will be in the range `[0, 10^4]`.
  * `-2^31 <= Node.val <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0515_FindLargestValueInEachTreeRow_Approach1_test.py`](../../../../../../test/python/trees/lc_0515_find_largest_value_in_each_tree_row/Solution0515_FindLargestValueInEachTreeRow_Approach1_test.py) · [`Solution0515_FindLargestValueInEachTreeRow_Approach2_test.py`](../../../../../../test/python/trees/lc_0515_find_largest_value_in_each_tree_row/Solution0515_FindLargestValueInEachTreeRow_Approach2_test.py) · [`Solution0515_FindLargestValueInEachTreeRow_Approach3_test.py`](../../../../../../test/python/trees/lc_0515_find_largest_value_in_each_tree_row/Solution0515_FindLargestValueInEachTreeRow_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0515_FindLargestValueInEachTreeRow_Approach1.py`](./Solution0515_FindLargestValueInEachTreeRow_Approach1.py)

```python
class Solution0515_FindLargestValueInEachTreeRow_Approach1:
    def largestValues(self, root: Optional[TreeNode]) -> List[int]:
        if not root:
            return []

        ans = []
        queue = deque([root])

        while queue:
            current_length = len(queue)
            curr_max = float("-inf")

            for _ in range(current_length):
                node = queue.popleft()
                curr_max = max(curr_max, node.val)
                if node.left:
                    queue.append(node.left)
                if node.right:
                    queue.append(node.right)

            ans.append(curr_max)

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0515_FindLargestValueInEachTreeRow_Approach2.py`](./Solution0515_FindLargestValueInEachTreeRow_Approach2.py)

```python
class Solution0515_FindLargestValueInEachTreeRow_Approach2:
    def largestValues(self, root: Optional[TreeNode]) -> List[int]:
        def dfs(node, depth):
            if not node:
                return

            if depth == len(ans):
                ans.append(node.val)
            else:
                ans[depth] = max(ans[depth], node.val)

            dfs(node.left, depth + 1)
            dfs(node.right, depth + 1)

        ans = []
        dfs(root, 0)
        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0515_FindLargestValueInEachTreeRow_Approach3.py`](./Solution0515_FindLargestValueInEachTreeRow_Approach3.py)

```python
class Solution0515_FindLargestValueInEachTreeRow_Approach3:
    def largestValues(self, root: Optional[TreeNode]) -> List[int]:
        if not root:
            return []

        ans = []
        stack = [(root, 0)]

        while stack:
            node, depth = stack.pop()
            if depth == len(ans):
                ans.append(node.val)
            else:
                ans[depth] = max(ans[depth], node.val)

            if node.left:
                stack.append((node.left, depth + 1))
            if node.right:
                stack.append((node.right, depth + 1))

        return ans
```
