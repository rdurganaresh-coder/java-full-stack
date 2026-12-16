[← Back to Trees & Tries](../../README.md)

# 🧩 #99 — Recover Binary Search Tree (Python)

## 📖 Problem Statement

You are given the `root` of a binary search tree (BST), where the values of **exactly** two nodes of the tree were swapped by mistake. _Recover the tree without changing its structure_.

**Example 1:**

![](../java/images/lc_0099_recover_binary_search_tree_img1.jpg)
    
    
    **Input:** root = [1,3,null,null,2]
    **Output:** [3,1,null,null,2]
    **Explanation:** 3 cannot be a left child of 1 because 3 > 1. Swapping 1 and 3 makes the BST valid.
    

**Example 2:**

![](../java/images/lc_0099_recover_binary_search_tree_img2.jpg)
    
    
    **Input:** root = [3,1,4,null,null,2]
    **Output:** [2,1,4,null,null,3]
    **Explanation:** 2 cannot be in the right subtree of 3 because 2 < 3. Swapping 2 and 3 makes the BST valid.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[2, 1000]`.
  * `-2^31 <= Node.val <= 2^31 - 1`



**Follow up:** A solution using `O(n)` space is pretty straight-forward. Could you devise a constant `O(1)` space solution?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0099_RecoverBinarySearchTree_test.py`](../../../../../../test/python/trees/lc_0099_recover_binary_search_tree/Solution0099_RecoverBinarySearchTree_test.py)

### 🐍 Python 1: [Beats 100% 🔥] | Beginner Friendly Explanation and Code🚀 | Java, Python, C++, JavaScript — [`Solution0099_RecoverBinarySearchTree.py`](./Solution0099_RecoverBinarySearchTree.py)

#### 📝 Explanation

**🧠 Intuition**

In a Binary Search Tree (BST), **inorder traversal** produces a **sorted sequence**.
If two nodes are swapped by mistake, the inorder traversal will show a violation of the increasing order.
We can detect these two nodes during inorder traversal and swap their values back to fix the BST.

---

**🛠️ Approach**

* Perform an inorder traversal of the tree.
* Track:

  * `prev` — the previously visited node.
  * `first` — the first node where violation occurs (`prev.val > curr.val`).
  * `second` — the node being visited at violation.
* There can be **one or two violations** depending on whether the swapped nodes are adjacent or not.
* After identifying both nodes, simply swap their values.

---

**📈 Complexity**

* **Time complexity:** \$O(n)\$ — Each node is visited once.
* **Space complexity:** \$O(h)\$ — Recursive stack space, where `h` is the height of the tree.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/recover-binary-search-tree/solutions/7021623/)_

```python
class Solution0099_RecoverBinarySearchTree:
    def recoverTree(self, root: Optional[TreeNode]) -> None:
        self.first = self.second = self.prev = None

        def inorder(node):
            if not node:
                return
            inorder(node.left)
            if self.prev and self.prev.val > node.val:
                if not self.first:
                    self.first = self.prev
                self.second = node
            self.prev = node
            inorder(node.right)

        inorder(root)

        # Swap the values
        self.first.val, self.second.val = self.second.val, self.first.val
```
