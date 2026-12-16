<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #297 — Serialize and Deserialize Binary Tree

### *Trees & Tries · String, Tree, Depth-First Search, Breadth-First Search, Design, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#297** | 🔴 Hard | String, Tree, Depth-First Search, Breadth-First Search, Design, Binary Tree | [`Solution0297_SerializeAndDeserializeBinaryTree_Approach1.java`](./Solution0297_SerializeAndDeserializeBinaryTree_Approach1.java) · [`Solution0297_SerializeAndDeserializeBinaryTree_Approach2.java`](./Solution0297_SerializeAndDeserializeBinaryTree_Approach2.java) · [`Solution0297_SerializeAndDeserializeBinaryTree_Approach3.java`](./Solution0297_SerializeAndDeserializeBinaryTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Serialization is the process of converting a data structure or object into a sequence of bits so that it can be stored in a file or memory buffer, or transmitted across a network connection link to be reconstructed later in the same or another computer environment.

Design an algorithm to serialize and deserialize a binary tree. There is no restriction on how your serialization/deserialization algorithm should work. You just need to ensure that a binary tree can be serialized to a string and this string can be deserialized to the original tree structure.

**Clarification:** The input/output format is the same as [how LeetCode serializes a binary tree](https://support.leetcode.com/hc/en-us/articles/32442719377939-How-to-create-test-cases-on-LeetCode#h_01J5EGREAW3NAEJ14XC07GRW1A). You do not necessarily need to follow this format, so please be creative and come up with different approaches yourself.

**Example 1:**

![](./images/lc_0297_serialize_and_deserialize_binary_tree_img1.jpg)
    
    
    **Input:** root = [1,2,3,null,null,4,5]
    **Output:** [1,2,3,null,null,4,5]
    

**Example 2:**
    
    
    **Input:** root = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `-1000 <= Node.val <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: [BFS✅🔥] | Most Easy Implementation🚀 | Java, C++, JavaScript, Python — [`Solution0297_SerializeAndDeserializeBinaryTree_Approach1.java`](./Solution0297_SerializeAndDeserializeBinaryTree_Approach1.java)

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

```java
import java.util.*;

public class Solution0297_SerializeAndDeserializeBinaryTree_Approach1 {
    public class Codec {
    
        // Encodes a tree to a single string.
        public String serialize(TreeNode root) {
            if (root == null) return "null";
    
            StringBuilder sb = new StringBuilder();
            Queue<TreeNode> q = new LinkedList<>();
            q.add(root);
    
            while (!q.isEmpty()) {
                TreeNode curr = q.poll();
    
                if (curr == null) {
                    sb.append("null,");
                    continue;
                }
    
                sb.append(curr.val).append(",");
                q.add(curr.left);
                q.add(curr.right);
            }
    
            return sb.toString();
        }
    
        // Decodes your encoded data to tree.
        public TreeNode deserialize(String data) {
            if (data.equals("null")) return null;
    
            String[] arr = data.split(",");
            TreeNode root = new TreeNode(Integer.parseInt(arr[0]));
            Queue<TreeNode> q = new LinkedList<>();
            q.add(root);
            int i = 1;
    
            while (!q.isEmpty() && i < arr.length) {
                TreeNode curr = q.poll();
    
                if (!arr[i].equals("null")) {
                    curr.left = new TreeNode(Integer.parseInt(arr[i]));
                    q.add(curr.left);
                }
                i++;
    
                if (i < arr.length && !arr[i].equals("null")) {
                    curr.right = new TreeNode(Integer.parseInt(arr[i]));
                    q.add(curr.right);
                }
                i++;
            }
    
            return root;
        }
    }
}
```

### 💡 Approach 2: [Animated Video] 100% guarantee understanding — [`Solution0297_SerializeAndDeserializeBinaryTree_Approach2.java`](./Solution0297_SerializeAndDeserializeBinaryTree_Approach2.java)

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

```java
import java.util.*;

public class Solution0297_SerializeAndDeserializeBinaryTree_Approach2 {
    public class Codec {
    
        // Encodes a tree to a single string.
        public String serialize(TreeNode root) {
            List<String> res = new ArrayList<>();
            buildString(root, res);
            return String.join(",", res);
        }
    
        private void buildString(TreeNode node, List<String> res) {
            if (node == null) {
                res.add("N");
            } else {
                res.add(String.valueOf(node.val));
                buildString(node.left, res);
                buildString(node.right, res);
            }
        }
    
        // Decodes your encoded data to tree.
        public TreeNode deserialize(String data) {
            String[] nodeValues = data.split(",");
            index = 0;
            return buildTree(nodeValues);
        }
    
        private int index;
        private TreeNode buildTree(String[] nodeValues) {
            if (nodeValues[index].equals("N")) {
                index++;
                return null;
            }
            TreeNode node = new TreeNode(Integer.parseInt(nodeValues[index]));
            index++;
            node.left = buildTree(nodeValues);
            node.right = buildTree(nodeValues);
            return node;
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0297_SerializeAndDeserializeBinaryTree_Approach3.java`](./Solution0297_SerializeAndDeserializeBinaryTree_Approach3.java)

```java
import java.util.*;

public class Solution0297_SerializeAndDeserializeBinaryTree_Approach3 {
    /**
     * Definition for a binary tree node.
     * public class TreeNode {
     *     int val;
     *     TreeNode left;
     *     TreeNode right;
     *     TreeNode(int x) { val = x; }
     * }
     */
    public class Codec {
    
        private int i;
    
        // Encodes a tree to a single string.
        public String serialize(TreeNode root) {
            List<String> list = new ArrayList<>();
            serializeDFS(root, list);
    
            return String.join(",", list);
        }
    
        private void serializeDFS(TreeNode root, List<String> list) {
            if (root == null) {
                list.add("N");
                return;
            }
            list.add(String.valueOf(root.val));
            serializeDFS(root.left, list);
            serializeDFS(root.right, list);
        }
    
        // Decodes your encoded data to tree.
        public TreeNode deserialize(String data) {
            String[] tokens = data.split(",");
            return deserializeDFS(tokens);
        }
    
        private TreeNode deserializeDFS(String[] tokens) {
            String token = tokens[this.i];
            if (token.equals("N")) {
                this.i++;
                return null;
            }
            var node = new TreeNode(Integer.parseInt(token));
            this.i++;
            node.left = deserializeDFS(tokens);
            node.right = deserializeDFS(tokens);
            return node;
        }
    }
    // Your Codec object will be instantiated and called as such:
    // Codec ser = new Codec();
    // Codec deser = new Codec();
    // TreeNode ans = deser.deserialize(ser.serialize(root));
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0297_SerializeAndDeserializeBinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0297_serialize_and_deserialize_binary_tree/java/Solution0297_SerializeAndDeserializeBinaryTree_Approach1Test.java)
- [`Solution0297_SerializeAndDeserializeBinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0297_serialize_and_deserialize_binary_tree/java/Solution0297_SerializeAndDeserializeBinaryTree_Approach2Test.java)
- [`Solution0297_SerializeAndDeserializeBinaryTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0297_serialize_and_deserialize_binary_tree/java/Solution0297_SerializeAndDeserializeBinaryTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
