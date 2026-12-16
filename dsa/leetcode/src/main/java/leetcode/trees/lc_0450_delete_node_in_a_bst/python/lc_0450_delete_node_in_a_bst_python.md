[← Back to Trees & Tries](../../README.md)

# 🧩 #450 — Delete Node in a BST (Python)

## 📖 Problem Statement

Given a root node reference of a BST and a key, delete the node with the given key in the BST. Return _the**root node reference** (possibly updated) of the BST_.

Basically, the deletion can be divided into two stages:

  1. Search for a node to remove.
  2. If the node is found, delete the node.



**Example 1:**

![](../java/images/lc_0450_delete_node_in_a_bst_img1.jpg)
    
    
    **Input:** root = [5,3,6,2,4,null,7], key = 3
    **Output:** [5,4,6,2,null,null,7]
    **Explanation:** Given key to delete is 3. So we find the node with value 3 and delete it.
    One valid answer is [5,4,6,2,null,null,7], shown in the above BST.
    Please notice that another valid answer is [5,2,6,null,4,null,7] and it's also accepted.
    ![](../java/images/lc_0450_delete_node_in_a_bst_img2.jpg)
    

**Example 2:**
    
    
    **Input:** root = [5,3,6,2,4,null,7], key = 0
    **Output:** [5,3,6,2,4,null,7]
    **Explanation:** The tree does not contain a node with value = 0.
    

**Example 3:**
    
    
    **Input:** root = [], key = 0
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `-10^5 <= Node.val <= 10^5`
  * Each node has a **unique** value.
  * `root` is a valid binary search tree.
  * `-10^5 <= key <= 10^5`



**Follow up:** Could you solve it with time complexity `O(height of tree)`?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0450_DeleteNodeInABst_Approach1_test.py`](../../../../../../test/python/trees/lc_0450_delete_node_in_a_bst/Solution0450_DeleteNodeInABst_Approach1_test.py) · [`Solution0450_DeleteNodeInABst_Approach2_test.py`](../../../../../../test/python/trees/lc_0450_delete_node_in_a_bst/Solution0450_DeleteNodeInABst_Approach2_test.py) · [`Solution0450_DeleteNodeInABst_Approach3_test.py`](../../../../../../test/python/trees/lc_0450_delete_node_in_a_bst/Solution0450_DeleteNodeInABst_Approach3_test.py)

### 🐍 Python 1: 🔥Beat 100%🪜Simplest!!💥Stop Getting It Wrong!🌲Master the Art of Deleting a Node in BST  — [`Solution0450_DeleteNodeInABst_Approach1.py`](./Solution0450_DeleteNodeInABst_Approach1.py)

#### 📝 Explanation

**🌲💥 Master the Art of Deleting a Node in BST – Stop Getting It Wrong! (Python + Java + C++) 🧠🔥**

> Most people mess up BST deletion 😵‍💫 – You won’t after seeing this crystal-clear explanation & multilingual code! 💯

---

**🧠 Intuition**

In a Binary Search Tree (BST), when we want to delete a node with a specific key, we must ensure the BST property is preserved after deletion.

There are 3 main cases:
1. **Leaf Node**: Just delete it.
2. **One Child**: Replace node with its only child.
3. **Two Children**: Replace with **inorder predecessor** (rightmost of left subtree) or **inorder successor** (leftmost of right subtree). We’ll use predecessor here.

---

**🧩 Visualization**

**Deleting Node with**

**🟦 No Child**

Becomes:

**🟧 One Child**

Becomes:

**🟥 Two Children**

Inorder Predecessor = 2 → 4
After replacing 3 with 2 or 4:

---

**🪜 Approach (Short & Simple)**

1. **Find the node** to delete
2. Use helper:
   - If no left → return right child
   - If no right → return left child
   - If both → find **rightmost in left subtree**, attach right subtree to it, and return left subtree
3. Maintain the BST structure

---

**📊 Complexity**

- **Time Complexity:** $O(h)$ — height of the tree
- **Space Complexity:** $O(1)$ — iterative traversal, no extra space

---

**🐍 Python Code**

**🧡JAI SHREE RAM !! Happy Learnings!!**

_Explanation source: [original post](https://leetcode.com/problems/delete-node-in-a-bst/solutions/6753688/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution0450_DeleteNodeInABst_Approach1:
    def deleteNode(self, root: Optional[TreeNode], key: int) -> Optional[TreeNode]:
        if root is None:
            return None 
        if root.val == key:
            return self.helper(root)

        dummy = root
        while root is not None:
            if root.val > key:
                if root.left is not None and root.left.val == key:
                    root.left = self.helper(root.left)
                    break
                else:
                    root = root.left
            else:
                if root.right is not None and root.right.val == key:
                    root.right = self.helper(root.right)
                    break
                else:
                    root = root.right
        return dummy

    def helper(self, root):
        if root.left is None:
            return root.right
        if root.right is None:
            return root.left

        rightChild = root.right
        lastRight = self.flr(root.left)  # rightmost node in left subtree
        lastRight.right = rightChild
        return root.left

    def flr(self, root):
        if root.right is None:
            return root
        return self.flr(root.right)
```

### 🐍 Python 2: Best Solution for Arrays 🚀 in C++, Python and Java || 100% working — [`Solution0450_DeleteNodeInABst_Approach2.py`](./Solution0450_DeleteNodeInABst_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

In a Binary Search Tree (BST), deleting a node depends on how many children the node has.
We can:
- 🔍 Search for the node recursively
- 🧹 Delete it and rearrange the subtree properly

---

**🚀 Approach**

1. If node to delete has no children ➡️ return `None`
2. If node has one child ➡️ return the non-null child
3. If node has two children:
   - Find the **inorder successor** (smallest in right subtree)
   - Replace node's value with successor's value
   - Delete successor from right subtree

---

**⏱️ Complexity**

- Time complexity: $$O(h)$$ where *h* is height of the tree
- Space complexity: $$O(h)$$ due to recursion stack

---

**💻 Code**

**Connect with me on LinkedIn for more insights! 🌟 Link in bio**

_Explanation source: [original post](https://leetcode.com/problems/delete-node-in-a-bst/solutions/6649930/)_

```python
class Solution0450_DeleteNodeInABst_Approach2:
    def deleteNode(self, root: Optional[TreeNode], key: int) -> Optional[TreeNode]:
        if not root:
            return None
        if key < root.val:
            root.left = self.deleteNode(root.left, key)
        elif key > root.val:
            root.right = self.deleteNode(root.right, key)
        else:
            if not root.right:
                return root.left
            if not root.left:
                return root.right
            temp = root.right
            while temp.left:
                temp = temp.left
            root.val = temp.val
            root.right = self.deleteNode(root.right, temp.val)
        return root
```

### 🐍 Python 3: NeetCode Python — [`Solution0450_DeleteNodeInABst_Approach3.py`](./Solution0450_DeleteNodeInABst_Approach3.py)

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution0450_DeleteNodeInABst_Approach3:
    def deleteNode(self, root: Optional[TreeNode], key: int) -> Optional[TreeNode]:
        if not root:
            return root
        
        if key > root.val:
            root.right = self.deleteNode(root.right, key)
        elif key < root.val:
            root.left = self.deleteNode(root.left, key)
        else:
            if not root.left:
                return root.right
            elif not root.right:
                return root.left
            
            # Find the min from right subtree
            cur = root.right
            while cur.left:
                cur = cur.left 
            root.val = cur.val
            root.right = self.deleteNode(root.right, root.val)
        return root
```
