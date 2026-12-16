[← Back to Trees & Tries](../../README.md)

# 🧩 #1339 — Maximum Product of Splitted Binary Tree (Python)

## 📖 Problem Statement

Given the `root` of a binary tree, split the binary tree into two subtrees by removing one edge such that the product of the sums of the subtrees is maximized.

Return _the maximum product of the sums of the two subtrees_. Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Note** that you need to maximize the answer before taking the mod and not after taking it.

**Example 1:**

![](../java/images/lc_1339_maximum_product_of_splitted_binary_tree_img1.png)
    
    
    **Input:** root = [1,2,3,4,5,6]
    **Output:** 110
    **Explanation:** Remove the red edge and get 2 binary trees with sum 11 and 10. Their product is 110 (11*10)
    

**Example 2:**

![](../java/images/lc_1339_maximum_product_of_splitted_binary_tree_img2.png)
    
    
    **Input:** root = [1,null,2,3,4,null,null,5,6]
    **Output:** 90
    **Explanation:** Remove the red edge and get 2 binary trees with sum 15 and 6.Their product is 90 (15*6)
    

**Constraints:**

  * The number of nodes in the tree is in the range `[2, 5 * 10^4]`.
  * `1 <= Node.val <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1339_MaximumProductOfSplittedBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_1339_maximum_product_of_splitted_binary_tree/Solution1339_MaximumProductOfSplittedBinaryTree_Approach1_test.py) · [`Solution1339_MaximumProductOfSplittedBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_1339_maximum_product_of_splitted_binary_tree/Solution1339_MaximumProductOfSplittedBinaryTree_Approach2_test.py) · [`Solution1339_MaximumProductOfSplittedBinaryTree_Approach3_test.py`](../../../../../../test/python/trees/lc_1339_maximum_product_of_splitted_binary_tree/Solution1339_MaximumProductOfSplittedBinaryTree_Approach3_test.py)

### 🐍 Python 1: Simple Total Minus SubtreeSum — [`Solution1339_MaximumProductOfSplittedBinaryTree_Approach1.py`](./Solution1339_MaximumProductOfSplittedBinaryTree_Approach1.py)

#### 📝 Explanation

**Maximum Product of Splitted Binary Tree**

**Intuition**

The problem asks us to remove one edge to split a binary tree into two separate subtrees such that the product of their sums is maximized.

If we know the total sum of all nodes in the tree (**S**) and the sum of any given subtree (**s**), then removing the edge connecting that subtree to its parent results in two trees with sums **s** and **(S − s)**.

Our goal is to find an edge where the product:

s *  (S - s)

is as large as possible.

> **Note:** Mathematically, for a constant sum **S**, the product
> \[ s(S - s)  \]
> is maximized when **s** is as close to **S / 2** as possible.

---

**Approach**

The solution follows a **two-pass approach** to efficiently calculate subtree sums and the maximum product.

---

**Phase 1: Calculate Subtree Sums (DFS)**

- We use **Depth First Search (DFS)** to traverse the tree.
- For each node, we calculate the sum of all values in its subtree (including itself).
- In the provided code, we **update `node.val` in-place** to store this sum.
  This avoids using extra hash maps.
- The value returned by the root after this DFS is the **total sum of the tree**.

---

**Phase 2: Find Maximum Product (BFS)**

- Once every node stores the sum of its subtree, we traverse the tree again using **Breadth First Search (BFS)**.
- For every node, we treat it as the root of one of the split subtrees.
- We compute the product:

\[ \text{Current Product} = \text{node.val} \times (\text{Total Sum} - \text{node.val}) \]

- We maintain a variable `ans` to keep track of the maximum product encountered.

---

**Phase 3: Modulo Operation**

- The problem requires the result modulo **\(10^9 + 7\)**.
- We apply the modulo **at the very end** to ensure the true maximum product is not affected during comparison.

---

**Complexity Analysis**

- **Time Complexity:**
  \[   O(n)   \]
  Each node is visited twice:
  - Once during DFS
  - Once during BFS

- **Space Complexity:**
  \[   O(n)   \]
  - DFS recursion stack can take \(O(n)\) in the worst case (skewed tree).
  - BFS queue can take \(O(n)\) in a balanced tree.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-splitted-binary-tree/solutions/7473681/)_

```python
class Solution1339_MaximumProductOfSplittedBinaryTree_Approach1:
    def maxProduct(self, root: Optional[TreeNode]) -> int:
        MOD = 10**9 + 7

        def dfs(node):
            if not node:
                return 0

            node.val += dfs(node.left) + dfs(node.right)
            return node.val

        total = dfs(root)

        ans = 0
        q = deque([root])

        while q:
            node = q.popleft()
            if not node:
                continue


            current_product = (total - node.val) * node.val
            ans = max(ans, current_product)

            if node.left:
                q.append(node.left)
            if node.right:
                q.append(node.right)

        return ans % MOD
```

### 🐍 Python 2: DFS twice|beats 100% — [`Solution1339_MaximumProductOfSplittedBinaryTree_Approach2.py`](./Solution1339_MaximumProductOfSplittedBinaryTree_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done before
Use DFS to find the total sum of node & then use it again to find  maximum product of the sums of the two subtrees.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `int mod=1e9+7`
2. let `long long ans=INT_MIN, total=0` be the member variables
3. define `int dfs(TreeNode* root)` as follows:

4. In `int maxProduct(TreeNode* root)` apply `total=dfs(root)` to otain the true total sum `total`
5. apply `dfs(root)` again to obtain the real `ans`
6. return `ans`
7. Add Python code
8. Add a C++ variant by adding an extra parameter `compute_ans=1` in dfs
9. Add a C++ code by using  min diff between `sum` & `total/2` suggested by @Kostiantyn Lazukin & @Sergei. The additions & subtractions are faster than multiplications!!!
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n)$
**Code DFS|0ms**

**min diff approach|0ms**

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-splitted-binary-tree/solutions/7473445/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution1339_MaximumProductOfSplittedBinaryTree_Approach2:
    def maxProduct(self, root: Optional[TreeNode]) -> int:
        ans, total=-inf, 0
        def dfs(root):
            nonlocal ans, total
            if not root: return 0
            Sum=root.val+dfs(root.left)+dfs(root.right)
            ans=max(ans, (total-Sum)*Sum)
            return Sum
        total=dfs(root)
        dfs(root)
        return ans%(10**9+7)
```

### 🐍 Python 3: || ALL LANGUAGE SOLUTION || C++ / Java / Python / Rust / Go / JS / TS / C / C# / kotlin / Swift || — [`Solution1339_MaximumProductOfSplittedBinaryTree_Approach3.py`](./Solution1339_MaximumProductOfSplittedBinaryTree_Approach3.py)

#### 📝 Explanation

**If this solution helped you, please consider upvoting.**

**Have a nice day.**

**(DAY - 7)**

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-splitted-binary-tree/solutions/7473434/)_

```python
class Solution1339_MaximumProductOfSplittedBinaryTree_Approach3:
    def maxProduct(self, root: Optional[TreeNode]) -> int:
        MOD = 10**9 + 7
        self.best = 0

        def total_sum(node):
            if not node:
                return 0
            return node.val + total_sum(node.left) + total_sum(node.right)

        total = total_sum(root)

        def dfs(node):
            if not node:
                return 0
            s = node.val + dfs(node.left) + dfs(node.right)
            self.best = max(self.best, s * (total - s))
            return s

        dfs(root)
        return self.best % MOD
```
