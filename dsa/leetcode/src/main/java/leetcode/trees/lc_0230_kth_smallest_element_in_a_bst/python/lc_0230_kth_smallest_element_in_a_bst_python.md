[← Back to Trees & Tries](../../README.md)

# 🧩 #230 — Kth Smallest Element in a BST (Python)

## 📖 Problem Statement

Given the `root` of a binary search tree, and an integer `k`, return _the_ `k^th` _smallest value (**1-indexed**) of all the values of the nodes in the tree_.

**Example 1:**

![](../java/images/lc_0230_kth_smallest_element_in_a_bst_img1.jpg)
    
    
    **Input:** root = [3,1,4,null,2], k = 1
    **Output:** 1
    

**Example 2:**

![](../java/images/lc_0230_kth_smallest_element_in_a_bst_img2.jpg)
    
    
    **Input:** root = [5,3,6,2,4,null,null,1], k = 3
    **Output:** 3
    

**Constraints:**

  * The number of nodes in the tree is `n`.
  * `1 <= k <= n <= 10^4`
  * `0 <= Node.val <= 10^4`



**Follow up:** If the BST is modified often (i.e., we can do insert and delete operations) and you need to find the kth smallest frequently, how would you optimize?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0230_KthSmallestElementInABst_Approach1_test.py`](../../../../../../test/python/trees/lc_0230_kth_smallest_element_in_a_bst/Solution0230_KthSmallestElementInABst_Approach1_test.py) · [`Solution0230_KthSmallestElementInABst_Approach2_test.py`](../../../../../../test/python/trees/lc_0230_kth_smallest_element_in_a_bst/Solution0230_KthSmallestElementInABst_Approach2_test.py) · [`Solution0230_KthSmallestElementInABst_Approach3_test.py`](../../../../../../test/python/trees/lc_0230_kth_smallest_element_in_a_bst/Solution0230_KthSmallestElementInABst_Approach3_test.py)

### 🐍 Python 1: [Beats 100%🔥] | Easiest Explanation and Code🚀 | Java, Python, C++, JavaScript — [`Solution0230_KthSmallestElementInABst_Approach1.py`](./Solution0230_KthSmallestElementInABst_Approach1.py)

#### 📝 Explanation

**💡 Intuition**

Inorder traversal of a Binary Search Tree (BST) yields elements in **sorted ascending order**.
So, the **k-th element** in this traversal is the **k-th smallest** element.

---

**🛠️ Approach**

- Use recursive **inorder traversal**.
- Maintain a counter to track visited nodes.
- Return the node when the counter reaches `k`.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(H + k)$$ — H = height of tree (best case early stop)
- **Space Complexity:** $$O(H)$$ — due to recursion stack

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/kth-smallest-element-in-a-bst/solutions/6910664/)_

```python
class Solution0230_KthSmallestElementInABst_Approach1:
    def kthSmallest(self, root, k):
        self.count = 0
        self.res = None

        def inorder(node):
            if not node or self.res:
                return
            inorder(node.left)
            self.count += 1
            if self.count == k:
                self.res = node
                return
            inorder(node.right)

        inorder(root)
        return self.res.val
```

### 🐍 Python 2: ✅ One Line Solution — [`Solution0230_KthSmallestElementInABst_Approach2.py`](./Solution0230_KthSmallestElementInABst_Approach2.py)

#### 📝 Explanation

(Disclaimer: it is not an example to follow in a real project - it is written for fun and training)

**Code #1 - One Line**

Time complexity: $$O(n^2)$$. Space complexity: $$O(n)$$.

**Code #2 - Regular Solution on Stack**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

_Explanation source: [original post](https://leetcode.com/problems/kth-smallest-element-in-a-bst/solutions/6585482/)_

```python
class Solution0230_KthSmallestElementInABst_Approach2:
    def kthSmallest(self, r: Optional[TreeNode], k: int) -> int:
        return (f:=lambda n:n and f(n.left)+[n.val]+f(n.right) or [])(r)[k-1]
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0230_KthSmallestElementInABst_Approach3.py`](./Solution0230_KthSmallestElementInABst_Approach3.py)

#### 📝 Explanation

---

---

**Intuition**

The problem is to find the k-th smallest element in a binary search tree (BST). Since a BST is structured such that the left subtree contains values less than the parent node and the right subtree contains values greater than the parent node, an in-order traversal of the tree will yield the elements in sorted order. My initial thought is to perform an in-order traversal and count the nodes until we reach the k-th one.

**Approach**

1. **In-Order Traversal**:
   - Use a recursive helper function to perform an in-order traversal of the BST.
   - Maintain a counter (`count`) to track how many nodes have been visited.

2. **Base Cases**:
   - If the current node is null, return null.
   - Recursively traverse the left subtree first.
   - After returning from the left subtree, increment the counter.
   - If the counter equals `k`, return the current node as it represents the k-th smallest element.
   - If not, proceed to traverse the right subtree.

3. **Return Result**:
   - The main function (`kthSmallest`) calls this helper function and returns the value of the k-th smallest node found.

**Code Examples**

**Complexity**

- **Time complexity**: $$O(n)$$ where $$n$$ is the number of nodes in the binary tree. In the worst case scenario (unbalanced tree), we may need to visit all nodes.
- **Space complexity**: $$O(h)$$ where $$h$$ is the height of the tree due to recursion stack space. In a balanced BST constructed from sorted data, $$h$$ would be $$O(\log n)$$; in a skewed tree scenario (like a linked list), it could reach up to $$O(n)$$.

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/kth-smallest-element-in-a-bst/solutions/6362020/)_

```python
class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution0230_KthSmallestElementInABst_Approach3:
    def __init__(self):
        self.count = 0 # Counter for visited nodes

    def kthSmallest(self, root: TreeNode, k: int) -> int:
        result = self.helper(root, k)
        return result.val if result else 0 # Return value or 0 if not found

    def helper(self, node: TreeNode, k: int) -> TreeNode:
        if not node:
            return None

        # Traverse left subtree
        left = self.helper(node.left, k)
        if left:
            return left # If found in left subtree

        self.count += 1 # Increment count for current node
        if self.count == k:
            return node # Found k-th smallest

        # Traverse right subtree
        return self.helper(node.right, k)
```
