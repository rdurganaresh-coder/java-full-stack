[← Back to Trees & Tries](../../README.md)

# 🧩 #297 — Serialize and Deserialize Binary Tree (Python)

## 📖 Problem Statement

Serialization is the process of converting a data structure or object into a sequence of bits so that it can be stored in a file or memory buffer, or transmitted across a network connection link to be reconstructed later in the same or another computer environment.

Design an algorithm to serialize and deserialize a binary tree. There is no restriction on how your serialization/deserialization algorithm should work. You just need to ensure that a binary tree can be serialized to a string and this string can be deserialized to the original tree structure.

**Clarification:** The input/output format is the same as [how LeetCode serializes a binary tree](https://support.leetcode.com/hc/en-us/articles/32442719377939-How-to-create-test-cases-on-LeetCode#h_01J5EGREAW3NAEJ14XC07GRW1A). You do not necessarily need to follow this format, so please be creative and come up with different approaches yourself.

**Example 1:**

![](../java/images/lc_0297_serialize_and_deserialize_binary_tree_img1.jpg)
    
    
    **Input:** root = [1,2,3,null,null,4,5]
    **Output:** [1,2,3,null,null,4,5]
    

**Example 2:**
    
    
    **Input:** root = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `-1000 <= Node.val <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0297_SerializeAndDeserializeBinaryTree_Approach1_test.py`](../../../../../../test/python/trees/lc_0297_serialize_and_deserialize_binary_tree/Solution0297_SerializeAndDeserializeBinaryTree_Approach1_test.py) · [`Solution0297_SerializeAndDeserializeBinaryTree_Approach2_test.py`](../../../../../../test/python/trees/lc_0297_serialize_and_deserialize_binary_tree/Solution0297_SerializeAndDeserializeBinaryTree_Approach2_test.py) · [`Solution0297_SerializeAndDeserializeBinaryTree_Approach3_test.py`](../../../../../../test/python/trees/lc_0297_serialize_and_deserialize_binary_tree/Solution0297_SerializeAndDeserializeBinaryTree_Approach3_test.py)

### 🐍 Python 1: [BFS✅🔥] | Most Easy Implementation🚀 | Java, C++, JavaScript, Python — [`Solution0297_SerializeAndDeserializeBinaryTree_Approach1.py`](./Solution0297_SerializeAndDeserializeBinaryTree_Approach1.py)

#### 📝 Explanation

**💡 Intuition**

To **serialize**, we perform a level-order traversal (BFS) and append values (including `"null"` for missing nodes) to construct a string.
To **deserialize**, we use a queue and construct the tree level by level using the string array.

---

**🛠️ Approach**

**Serialize**:
- Use a `Queue` for BFS.
- Add each node’s value or `"null"` to the string.
- Add both left and right children to the queue.

**Deserialize**:
- Split the string by `,`.
- Use the first element to create the root.
- Iterate with a queue, adding left and right nodes by checking array values.

---

**⏱️ Complexity**

- **Time:** $$O(n)$$
- **Space:** $$O(n)$$
(n = number of nodes)

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/solutions/6932485/)_

```python
class Codec:
    def serialize(self, root):
        if not root: return "null"
        res, q = [], deque([root])
        while q:
            node = q.popleft()
            if node:
                res.append(str(node.val))
                q.append(node.left)
                q.append(node.right)
            else:
                res.append("null")
        return ','.join(res)

    def deserialize(self, data):
        if data == "null": return None
        nodes = data.split(',')
        root = TreeNode(int(nodes[0]))
        q = deque([root])
        i = 1
        while q:
            curr = q.popleft()
            if nodes[i] != "null":
                curr.left = TreeNode(int(nodes[i]))
                q.append(curr.left)
            i += 1
            if i < len(nodes) and nodes[i] != "null":
                curr.right = TreeNode(int(nodes[i]))
                q.append(curr.right)
            i += 1
        return root
```

### 🐍 Python 2: [Animated Video] 100% guarantee understanding — [`Solution0297_SerializeAndDeserializeBinaryTree_Approach2.py`](./Solution0297_SerializeAndDeserializeBinaryTree_Approach2.py)

#### 📝 Explanation

**CodeInMotion Resources**

**Every Leetcode Pattern You Need To Know**

https://www.blog.codeinmotion.io/p/leetcode-patterns

**Blind 75 Animated Playlist**

**Subscribe to YouTube**

---
**Animated Video**

**Intuition**

We can leverage a simple **pre-order traversal** of the tree to record its structure. Specifically, we record the node value if it is not null, and **N** if it is null. This serialization fully captures the shape of the tree. Then, to deserialize, we reverse the process by reading each token (value or **N**) and recursively building the tree. This ensures a 1:1 mapping from serialized data to the original tree structure.

**Approach**

1. **Serialize**:
   - Perform a **pre-order DFS**: **root -> left -> right**.
   - If the node is `null`, append **"N"** to our list.
   - Otherwise, append the numeric value of the node.
   - Join the results with commas to form the final string.

2. **Deserialize**:
   - Split the serialized string by commas into a list of tokens.
   - Use a recursive function that reads a token:
     - If it's **"N"**, return `null`.
     - Otherwise, parse the value, create a node, and recursively build its left and right subtrees.
   - Move a global or external pointer/index to iterate through the tokens.

This ensures we visit every node exactly once during serialization and again during deserialization, resulting in an **O(n)** time complexity.

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(n)$$

**Please thumbs up on the bottom-left corner!<br>It motivates me to create more solutions and videos for you!**

_Explanation source: [original post](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/solutions/6313014/)_

```python
class Codec:
    def serialize(self, root):
        """Encodes a tree to a single string.
        :type root: TreeNode
        :rtype: str
        """
        res = []
        def preorder(node):
            if not node:
                res.append('N')
            else:
                res.append(str(node.val))
                preorder(node.left)
                preorder(node.right)
        preorder(root)
        return ','.join(res)

    def deserialize(self, data):
        """Decodes your encoded data to tree.
        :type data: str
        :rtype: TreeNode
        """
        nodeValues = data.split(',')
        self.i = 0

        def construct():
            nodeVal = nodeValues[self.i]
            self.i += 1
            if nodeVal == 'N':
                return None
            node = TreeNode(int(nodeVal))
            node.left = construct()
            node.right = construct()
            return node

        return construct()
```

### 🐍 Python 3: NeetCode Python — [`Solution0297_SerializeAndDeserializeBinaryTree_Approach3.py`](./Solution0297_SerializeAndDeserializeBinaryTree_Approach3.py)

```python
# Definition for a binary tree node.
# class TreeNode(object):
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None


class Codec:
    def serialize(self, root):
        res = []

        def dfs(node):
            if not node:
                res.append("N")
                return
            res.append(str(node.val))
            dfs(node.left)
            dfs(node.right)

        dfs(root)
        return ",".join(res)

    def deserialize(self, data):
        vals = data.split(",")

        def dfs():
            val = vals.pop(0)
            if val == "N":
                return None
            node = TreeNode(val=int(val))
            node.left = dfs()
            node.right = dfs()
            return node

        return dfs()
```
