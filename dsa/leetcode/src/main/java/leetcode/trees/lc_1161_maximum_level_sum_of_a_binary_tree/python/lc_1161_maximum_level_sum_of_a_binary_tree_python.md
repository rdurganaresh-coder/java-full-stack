[← Back to Trees & Tries](../../README.md)

# 🧩 #1161 — Maximum Level Sum of a Binary Tree (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, the level of its root is `1`, the level of its children is `2`, and so on.

Return the **smallest** level `x` such that the sum of all the values of nodes at level `x` is **maximal**.

**Example 1:**

![](../java/images/lc_1161_maximum_level_sum_of_a_binary_tree_img1.jpg)
    
    
    **Input:** root = [1,7,0,7,-8,null,null]
    **Output:** 2
    **Explanation:**
    Level 1 sum = 1.
    Level 2 sum = 7 + 0 = 7.
    Level 3 sum = 7 + -8 = -1.
    So we return the level with the maximum sum which is level 2.
    

**Example 2:**
    
    
    **Input:** root = [989,null,10250,98693,-89388,null,null,null,-32127]
    **Output:** 2
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `-10^5 <= Node.val <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1161_MaximumLevelSumOfABinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_1161_maximum_level_sum_of_a_binary_tree/Solution1161_MaximumLevelSumOfABinaryTree_Approach1_test.py) · [`Solution1161_MaximumLevelSumOfABinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_1161_maximum_level_sum_of_a_binary_tree/Solution1161_MaximumLevelSumOfABinaryTree_Approach2_test.py) · [`Solution1161_MaximumLevelSumOfABinaryTree_Approach3_test.py`](../../../../../../test/python/trees/lc_1161_maximum_level_sum_of_a_binary_tree/Solution1161_MaximumLevelSumOfABinaryTree_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1161_MaximumLevelSumOfABinaryTree_Approach1.py`](./Solution1161_MaximumLevelSumOfABinaryTree_Approach1.py)

```python
class Solution1161_MaximumLevelSumOfABinaryTree_Approach1:
    def maxLevelSum(self, root: Optional[TreeNode]) -> int:
        max_sum, ans, level = float('-inf'), 0, 0

        q = collections.deque()
        q.append(root)

        while q:
            level += 1
            sum_at_current_level = 0
            # Iterate over all the nodes in the current level.
            for _ in range(len(q)):
                node = q.popleft()
                sum_at_current_level += node.val

                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)

            if max_sum < sum_at_current_level:
                max_sum, ans = sum_at_current_level, level

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1161_MaximumLevelSumOfABinaryTree_Approach2.py`](./Solution1161_MaximumLevelSumOfABinaryTree_Approach2.py)

```python
class Solution1161_MaximumLevelSumOfABinaryTree_Approach2:
    def dfs(
        self, node: Optional[TreeNode], level: int, sum_of_nodes_at_level: List[int]
    ) -> None:
        if node is None:
            return

        if len(sum_of_nodes_at_level) == level:
            sum_of_nodes_at_level.append(node.val)
        else:
            sum_of_nodes_at_level[level] += node.val

        self.dfs(node.left, level + 1, sum_of_nodes_at_level)
        self.dfs(node.right, level + 1, sum_of_nodes_at_level)

    def maxLevelSum(self, root: Optional[TreeNode]) -> int:
        sum_of_nodes_at_level = []
        self.dfs(root, 0, sum_of_nodes_at_level)

        max_sum = float("-inf")
        ans = 0

        for i in range(len(sum_of_nodes_at_level)):
            if max_sum < sum_of_nodes_at_level[i]:
                max_sum = sum_of_nodes_at_level[i]
                ans = i + 1

        return ans
```

### 🐍 Python 3: DFS vs BFS|Beats 100% — [`Solution1161_MaximumLevelSumOfABinaryTree_Approach3.py`](./Solution1161_MaximumLevelSumOfABinaryTree_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done long ago.
1st approach uses recursive DFS.
later try others if having time.
2nd approach is level-wise BFS.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. declare `vector<int> sum={INT_MIN}` as the member variable
2. define the recursive function `dfs(TreeNode* Node, int level=1)` as follows:

3. In `int maxLevelSum(TreeNode* root)` apply `dfs(root)`
4. `max_element(sum.begin(), sum.end())-sum.begin()` is the answer
---
5. 2nd approach uses BFS
6. the `std::queue` is used for holding `TreeNode*`
7. push `root` to q
8. Set level=1
9. Proceed the double-loop as follows:

10. `idx` is the answer
11. Add a BFS variant by using C-array to implement queue `q`; C code is almost the same
12. Add a Python BFS code in which `deque` is in use.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code|C++ DFS 0ms**

**BFS|C, C++ 0ms Py3 15ms**

**levelwise BFS can also be applied for [Leetcode 2471. Minimum Number of Operations to Sort a Binary Tree by Level](https://leetcode.com/problems/minimum-number-of-operations-to-sort-a-binary-tree-by-level/solutions/6175677/bsf-levelwise-transversal-compare-with-s-l164/)**

Please turn on the English subtitles if necessary

_Explanation source: [original post](https://leetcode.com/problems/maximum-level-sum-of-a-binary-tree/solutions/7470237/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution1161_MaximumLevelSumOfABinaryTree_Approach3:
    def maxLevelSum(self, root: Optional[TreeNode]) -> int:
        idx, Sum=0, -inf
        q=deque()
        q.append(root)
        level=1
        while q:
            qz=len(q)
            curSum=0
            for i in range(qz):
                Node=q.popleft()
                curSum+=Node.val
                if Node.left: q.append(Node.left)
                if Node.right: q.append(Node.right)
            if curSum>Sum:
                idx, Sum=level, curSum
            level+=1
        return idx
```
