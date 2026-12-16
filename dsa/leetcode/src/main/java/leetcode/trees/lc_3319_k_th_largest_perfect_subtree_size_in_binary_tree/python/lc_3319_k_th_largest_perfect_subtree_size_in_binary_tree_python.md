[← Back to Trees & Tries](../../README.md)

# 🧩 #3319 — K-th Largest Perfect Subtree Size in Binary Tree (Python)

## 📖 Problem Statement

You are given the `root` of a **binary tree** and an integer `k`.

Return an integer denoting the size of the `k^th` **largest __ perfect binary** __ subtree, or `-1` if it doesn't exist.

A **perfect binary tree** is a tree where all leaves are on the same level, and every parent has two children.

**Example 1:**

**Input:** root = [5,3,6,5,2,5,7,1,8,null,null,6,8], k = 2

**Output:** 3

**Explanation:**

![](../java/images/lc_3319_k_th_largest_perfect_subtree_size_in_binary_tree_img1.png)

The roots of the perfect binary subtrees are highlighted in black. Their sizes, in non-increasing order are `[3, 3, 1, 1, 1, 1, 1, 1]`.  
The `2^nd` largest size is 3.

**Example 2:**

**Input:** root = [1,2,3,4,5,6,7], k = 1

**Output:** 7

**Explanation:**

![](../java/images/lc_3319_k_th_largest_perfect_subtree_size_in_binary_tree_img2.png)

The sizes of the perfect binary subtrees in non-increasing order are `[7, 3, 3, 1, 1, 1, 1]`. The size of the largest perfect binary subtree is 7.

**Example 3:**

**Input:** root = [1,2,3,null,4], k = 3

**Output:** -1

**Explanation:**

![](../java/images/lc_3319_k_th_largest_perfect_subtree_size_in_binary_tree_img3.png)

The sizes of the perfect binary subtrees in non-increasing order are `[1, 1]`. There are fewer than 3 perfect binary subtrees.

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 2000]`.
  * `1 <= Node.val <= 2000`
  * `1 <= k <= 1024`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_3319_k_th_largest_perfect_subtree_size_in_binary_tree/Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach1_test.py) · [`Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_3319_k_th_largest_perfect_subtree_size_in_binary_tree/Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach2_test.py) · [`Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach3_test.py`](../../../../../../test/python/trees/lc_3319_k_th_largest_perfect_subtree_size_in_binary_tree/Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach3_test.py)

### 🐍 Python 1: 3319. K-th Largest Perfect Subtree Size in Binary Tree — [`Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach1.py`](./Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach1.py)

#### 📝 Explanation

**Approach**

DFS Traversal (Post-Order Traversal)
**Complexity**

- Time complexity:15 ms
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:18.6 MB
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/k-th-largest-perfect-subtree-size-in-binary-tree/solutions/7387221/)_

```python
class Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach1:
    def kthLargestPerfectSubtree(self, root: Optional[TreeNode], k: int) -> int:
        arr = []
        def dfs(root):
            if not root:
                return 0
            left_h = dfs(root.left)
            right_h = dfs(root.right)
            if left_h!=right_h or left_h==-1 or right_h==-1:
                return -1
            arr.append(left_h+1)
            return left_h+1
        dfs(root)
        if k>len(arr):
            return -1
        arr.sort()
        return (1<<arr[-k])-1
```

### 🐍 Python 2: python DFS — [`Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach2.py`](./Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/k-th-largest-perfect-subtree-size-in-binary-tree/solutions/8303313/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach2:
    def check_perfect_subtree(self, node):
        if node is None:
            return (False, 0, 0)

        # leaf node
        if node.left is None and node.right is None:
            self.perfect_subtrees.append(1)
            return (True, 1, 1)

        # missing either children
        if node.left is None or node.right is None:
            _, left_height, left_size = self.check_perfect_subtree(node.left)
            _, right_height, right_size = self.check_perfect_subtree(node.right)
            return (False, max(left_height, right_height) + 1, left_size + right_size + 1)

        is_left_perfect, left_height, left_size = self.check_perfect_subtree(node.left)
        is_right_perfect, right_height, right_size = self.check_perfect_subtree(node.right)

        # curr. subtree is perfect iff 
        # both left and right subtrees are perfect and have the same height
        if is_left_perfect and is_right_perfect and left_height == right_height:
            tree_size = left_size + right_size + 1
            self.perfect_subtrees.append(tree_size)
            return (True, left_height + 1, tree_size)
        return (False, max(left_height, right_height) + 1, left_size + right_size + 1)

    def kthLargestPerfectSubtree(self, root: Optional[TreeNode], k: int) -> int:
        # For a subtree to form a perfect binary subtree, 
        # its children should also be perfect binary subtrees.

        # Check recursively that both the node and its children are perfect binary subtrees.
        self.perfect_subtrees = []
        self.check_perfect_subtree(root)

        # Gather all the perfect binary subtrees and return the kth largest.
        self.perfect_subtrees.sort(reverse=True)
        return self.perfect_subtrees[k - 1] if len(self.perfect_subtrees) >= k else -1
```

### 🐍 Python 3: Min Heap  + post-order Traversal Sol.  O(NlogK) - (DFS)  — [`Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach3.py`](./Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach3.py)

#### 📝 Explanation

**Approach**

- pre-order traversal with heap to store only topK elements.

**Complexity**

- Time complexity: $$O(NlogK)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(K)$$ - extra but $$O(N)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/k-th-largest-perfect-subtree-size-in-binary-tree/solutions/6290840/)_

```python
class Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach3:
    def postorder(self, root, heap, k):
        if(root == None):
            return 0
        left = self.preorder(root.left, heap, k)
        right = self.preorder(root.right, heap, k)

        if(left == right):
            totalNodes = left + right + 1
            if(len(heap) == k):
                val = heap[0]
                if(val < totalNodes):
                    heappop(heap)
                    heappush(heap,totalNodes)
            else:
                heappush(heap,totalNodes)
            return totalNodes
        return -1

    def kthLargestPerfectSubtree(self, root: Optional[TreeNode], k: int) -> int:
        minHeap = []
        self.postorder(root, minHeap, k)
        if(len(minHeap) < k):
            return -1
        else:
            minHeap = sorted(minHeap,reverse=True)
            return minHeap[k-1]
```
