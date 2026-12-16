[← Back to Trees & Tries](../../README.md)

# 🧩 #449 — Serialize and Deserialize BST (Python)

## 📖 Problem Statement

Serialization is converting a data structure or object into a sequence of bits so that it can be stored in a file or memory buffer, or transmitted across a network connection link to be reconstructed later in the same or another computer environment.

Design an algorithm to serialize and deserialize a **binary search tree**. There is no restriction on how your serialization/deserialization algorithm should work. You need to ensure that a binary search tree can be serialized to a string, and this string can be deserialized to the original tree structure.

**The encoded string should be as compact as possible.**

**Example 1:**
    
    
    **Input:** root = [2,1,3]
    **Output:** [2,1,3]
    

**Example 2:**
    
    
    **Input:** root = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `0 <= Node.val <= 10^4`
  * The input tree is **guaranteed** to be a binary search tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0449_SerializeAndDeserializeBst_test.py`](../../../../../../test/python/trees/lc_0449_serialize_and_deserialize_bst/Solution0449_SerializeAndDeserializeBst_test.py)

### 🐍 Python 1: Python3 | Recursive DFS | Inorder + Preorder 🔥 — [`Solution0449_SerializeAndDeserializeBst.py`](./Solution0449_SerializeAndDeserializeBst.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I choose to use inorder traversal, and preorder traversal to solve this question.

For serialization, we just put the binary search tree through inorder traversal dfs and preorder traversal dfs functions. Then we concatenate the two returned lists into one string and return it.

For deserialization, we split the concatenated string into the original preorder list and the inorder list. Then we put the two arrays through a DFS function that will put them back to a binary search tree. At the start of the function, we check if both arrays are valid, then we assign the first element of preorder list as root. This is due to how the 3 traversals of trees works with binary search tree. Then we go through a for-loop, when we find the root in the inorder list, we break it down into left and right of inorder and preorder. We recursively put them back with root. We return the result of the DFS function in the end.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/serialize-and-deserialize-bst/solutions/7291363/)_

```python
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None

class Codec:
    def serialize(self, root: Optional[TreeNode]) -> str:
        """Encodes a tree to a single string.
        """
        if not root:
            return ""

        def inorder(node, elements):
            if not node:
                return None
            inorder(node.left, elements)
            elements.append(node.val)
            inorder(node.right, elements)

        def preorder(node, elements):
            if not node:
                return None
            elements.append(node.val)
            preorder(node.left, elements)
            preorder(node.right, elements)

        in_elements = []
        pre_elements = []
        inorder(root, in_elements)
        preorder(root, pre_elements)
        res = ",".join(str(i) for i in in_elements)
        res += "|"
        res += ",".join(str(i) for i in pre_elements)
        return res

    def deserialize(self, data: str) -> Optional[TreeNode]:
        """Decodes your encoded data to tree.
        """
        if not data:
            return None
        split = data.split("|")
        inorder = [int(i) for i in split[0].split(",")]
        preorder = [int(i) for i in split[1].split(",")]

        def dfs(in_elements, pre_elements):
            if not in_elements or not pre_elements:
                return None
            val = pre_elements[0]
            root = TreeNode(val)

            for i in range(len(in_elements)):
                if in_elements[i] == val:
                    in_left = in_elements[:i]
                    in_right = in_elements[i+1:]
                    left_length = len(in_left)
                    pre_left = pre_elements[1: 1+left_length]
                    pre_right = pre_elements[1+left_length:]
                    root.left = dfs(in_left, pre_left)
                    root.right = dfs(in_right, pre_right)
                    break
            return root

        return dfs(inorder, preorder)


# Your Codec object will be instantiated and called as such:
# Your Codec object will be instantiated and called as such:
# ser = Codec()
# deser = Codec()
# tree = ser.serialize(root)
# ans = deser.deserialize(tree)
# return ans
```
