[← Back to Trees & Tries](../../README.md)

# 🧩 #1361 — Validate Binary Tree Nodes (Python)

## 📖 Problem Statement

You have `n` binary tree nodes numbered from `0` to `n - 1` where node `i` has two children `leftChild[i]` and `rightChild[i]`, return `true` if and only if **all** the given nodes form **exactly one** valid binary tree.

If node `i` has no left child then `leftChild[i]` will equal `-1`, similarly for the right child.

Note that the nodes have no values and that we only use the node numbers in this problem.

**Example 1:**

![](../java/images/lc_1361_validate_binary_tree_nodes_img1.png)
    
    
    **Input:** n = 4, leftChild = [1,-1,3,-1], rightChild = [2,-1,-1,-1]
    **Output:** true
    

**Example 2:**

![](../java/images/lc_1361_validate_binary_tree_nodes_img2.png)
    
    
    **Input:** n = 4, leftChild = [1,-1,3,-1], rightChild = [2,3,-1,-1]
    **Output:** false
    

**Example 3:**

![](../java/images/lc_1361_validate_binary_tree_nodes_img3.png)
    
    
    **Input:** n = 2, leftChild = [1,0], rightChild = [-1,-1]
    **Output:** false
    

**Constraints:**

  * `n == leftChild.length == rightChild.length`
  * `1 <= n <= 10^4`
  * `-1 <= leftChild[i], rightChild[i] <= n - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1361_ValidateBinaryTreeNodes_Approach1_test.py`](../../../../../../test/python/trees/lc_1361_validate_binary_tree_nodes/Solution1361_ValidateBinaryTreeNodes_Approach1_test.py) · [`Solution1361_ValidateBinaryTreeNodes_Approach2_test.py`](../../../../../../test/python/trees/lc_1361_validate_binary_tree_nodes/Solution1361_ValidateBinaryTreeNodes_Approach2_test.py) · [`Solution1361_ValidateBinaryTreeNodes_Approach3_test.py`](../../../../../../test/python/trees/lc_1361_validate_binary_tree_nodes/Solution1361_ValidateBinaryTreeNodes_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1361_ValidateBinaryTreeNodes_Approach1.py`](./Solution1361_ValidateBinaryTreeNodes_Approach1.py)

```python
class Solution1361_ValidateBinaryTreeNodes_Approach1:
    def validateBinaryTreeNodes(self, n: int, leftChild: List[int], rightChild: List[int]) -> bool:
        def find_root():
            children = set(leftChild) | set(rightChild)

            for i in range(n):
                if i not in children:
                    return i

            return -1

        root = find_root()
        if root == -1:
            return False

        seen = {root}
        stack = [root]
        while stack:
            node = stack.pop()
            for child in [leftChild[node], rightChild[node]]:
                if child != -1:
                    if child in seen:
                        return False

                    stack.append(child)
                    seen.add(child)

        return len(seen) == n
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1361_ValidateBinaryTreeNodes_Approach2.py`](./Solution1361_ValidateBinaryTreeNodes_Approach2.py)

```python
class Solution1361_ValidateBinaryTreeNodes_Approach2:
    def validateBinaryTreeNodes(self, n: int, leftChild: List[int], rightChild: List[int]) -> bool:
        def find_root():
            children = set(leftChild) | set(rightChild)

            for i in range(n):
                if i not in children:
                    return i

            return -1

        root = find_root()
        if root == -1:
            return False

        seen = {root}
        queue = deque([root])
        while queue:
            node = queue.popleft()
            for child in [leftChild[node], rightChild[node]]:
                if child != -1:
                    if child in seen:
                        return False

                    queue.append(child)
                    seen.add(child)

        return len(seen) == n
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1361_ValidateBinaryTreeNodes_Approach3.py`](./Solution1361_ValidateBinaryTreeNodes_Approach3.py)

```python
class UnionFind:
    def __init__(self, n):
        self.components = n
        self.parents = list(range(n))

    def union(self, parent, child):
        parent_parent = self.find(parent)
        child_parent = self.find(child)

        if child_parent != child or parent_parent == child_parent:
            return False

        self.components -= 1
        self.parents[child_parent] = parent_parent

        return True

    def find(self, node):
        if self.parents[node] != node:
            self.parents[node] = self.find(self.parents[node])

        return self.parents[node]


class Solution1361_ValidateBinaryTreeNodes_Approach3:
    def validateBinaryTreeNodes(self, n: int, leftChild: List[int], rightChild: List[int]) -> bool:
        uf = UnionFind(n)
        for node in range(n):
            for child in [leftChild[node], rightChild[node]]:
                if child == -1:
                    continue

                if not uf.union(node, child):
                    return False

        return uf.components == 1
```
