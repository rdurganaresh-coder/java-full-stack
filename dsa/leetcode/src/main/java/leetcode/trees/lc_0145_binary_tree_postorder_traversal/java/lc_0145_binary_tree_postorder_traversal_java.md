<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #145 — Binary Tree Postorder Traversal

### *Trees & Tries · Stack, Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#145** | 🟢 Easy | Stack, Tree, Depth-First Search, Binary Tree | [`Solution0145_BinaryTreePostorderTraversal_Approach1.java`](./Solution0145_BinaryTreePostorderTraversal_Approach1.java) · [`Solution0145_BinaryTreePostorderTraversal_Approach2.java`](./Solution0145_BinaryTreePostorderTraversal_Approach2.java) · [`Solution0145_BinaryTreePostorderTraversal_Approach3.java`](./Solution0145_BinaryTreePostorderTraversal_Approach3.java) | [Open Problem](https://leetcode.com/problems/binary-tree-postorder-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _the postorder traversal of its nodes' values_.

**Example 1:**

**Input:** root = [1,null,2,3]

**Output:** [3,2,1]

**Explanation:**

![](./images/lc_0145_binary_tree_postorder_traversal_img1.png)

**Example 2:**

**Input:** root = [1,2,3,4,5,null,8,null,null,6,7,9]

**Output:** [4,6,7,5,2,9,8,3,1]

**Explanation:**

![](./images/lc_0145_binary_tree_postorder_traversal_img2.png)

**Example 3:**

**Input:** root = []

**Output:** []

**Example 4:**

**Input:** root = [1]

**Output:** [1]

**Constraints:**

  * The number of the nodes in the tree is in the range `[0, 100]`.
  * `-100 <= Node.val <= 100`



**Follow up:** Recursive solution is trivial, could you do it iteratively?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0145_BinaryTreePostorderTraversal_Approach1.java`](./Solution0145_BinaryTreePostorderTraversal_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Here I summarize the iterative implementation for preorder, inorder, and postorder traverse.

<hr>
<h3>Pre Order Traverse</h3>
<hr>

    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode p = root;
        while (p != null || !stack.isEmpty()) {
            if (p != null) {
                stack.push(p);
                result.add(p.val);  // Add before going to children
                p = p.left;
            } else {
                TreeNode node = stack.pop();
                p = node.right;
            }
        }
        return result;
    }

<hr>
<h3>In Order Traverse</h3>
<hr>

    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode p = root;
        while (p != null || !stack.isEmpty()) {
            if (p != null) {
                stack.push(p);
                p = p.left;
            } else {
                TreeNode node = stack.pop();
                result.add(node.val);  // Add after all left children
                p = node.right;
            }
        }
        return result;
    }

<hr>
<h3>Post Order Traverse</h3>
<hr>

    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode p = root;
        while (p != null || !stack.isEmpty()) {
            if (p != null) {
                result.add(p.val);  // Add before going to children
                stack.push(p);
                p = p.right;
            } else {
                p = stack.pop();
                p = p.left;
            }
        }
        Collections.reverse(result);
        return result;
    }

<hr>
<h3>Appendix: Post Order Traverse V2</h3>
<hr>

    public List<Integer> postorderTraversal(TreeNode root) {
        LinkedList<Integer> result = new LinkedList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode p = root;
        while(!stack.isEmpty() || p != null) {
            if(p != null) {
                stack.push(p);
                result.addFirst(p.val);  // Reverse the process of preorder
                p = p.right;             // Reverse the process of preorder
            } else {
                TreeNode node = stack.pop();
                p = node.left;           // Reverse the process of preorder
            }
        }
        return result;
    }

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-postorder-traversal/solutions/45551/)_

```java
import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

public class Solution0145_BinaryTreePostorderTraversal_Approach1 {

    private void postorderTraversalHelper(
        TreeNode currentNode,
        List<Integer> result
    ) {
        // Base case: if the node is null, return
        if (currentNode == null) {
            return;
        }
        // Traverse left subtree
        postorderTraversalHelper(currentNode.left, result);
        // Traverse right subtree
        postorderTraversalHelper(currentNode.right, result);
        // Add the current node's value to the result list
        result.add(currentNode.val);
    }

    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        // Start traversal from root
        postorderTraversalHelper(root, result);
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0145_BinaryTreePostorderTraversal_Approach2.java`](./Solution0145_BinaryTreePostorderTraversal_Approach2.java)

```java
import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

public class Solution0145_BinaryTreePostorderTraversal_Approach2 {

    public List<Integer> postorderTraversal(TreeNode root) {
        // List to store the result of postorder traversal
        List<Integer> result = new ArrayList<>();
        // Stack to facilitate the traversal of nodes
        Deque<TreeNode> traversalStack = new ArrayDeque<>();
        TreeNode currentNode = root;

        // Traverse the tree while there are nodes to process
        while (currentNode != null || !traversalStack.isEmpty()) {
            if (currentNode != null) {
                // Add current node's value to result list before going to its children
                result.add(currentNode.val);
                // Push current node onto the stack
                traversalStack.push(currentNode);
                // Move to the right child
                currentNode = currentNode.right;
            } else {
                // Pop the node from the stack and move to its left child
                currentNode = traversalStack.pop();
                currentNode = currentNode.left;
            }
        }
        // Reverse the result list to get the correct postorder sequence
        Collections.reverse(result);
        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0145_BinaryTreePostorderTraversal_Approach3.java`](./Solution0145_BinaryTreePostorderTraversal_Approach3.java)

```java
import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

public class Solution0145_BinaryTreePostorderTraversal_Approach3 {

    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();

        // If the root is null, return an empty list
        if (root == null) {
            return result;
        }

        // Stack to manage the traversal
        Stack<TreeNode> mainStack = new Stack<>();
        // Stack to manage the path
        Stack<TreeNode> pathStack = new Stack<>();

        // Start with the root node
        mainStack.push(root);

        // Process nodes until the main stack is empty
        while (!mainStack.isEmpty()) {
            root = mainStack.peek();

            // If the node is in the path stack and it's the top, add its value
            if (!pathStack.isEmpty() && pathStack.peek() == root) {
                result.add(root.val);
                mainStack.pop();
                pathStack.pop();
            } else {
                // Push the current node to the path stack
                pathStack.push(root);
                // Push right child if it exists
                if (root.right != null) {
                    mainStack.push(root.right);
                }
                // Push left child if it exists
                if (root.left != null) {
                    mainStack.push(root.left);
                }
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0145_BinaryTreePostorderTraversal_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0145_binary_tree_postorder_traversal/java/Solution0145_BinaryTreePostorderTraversal_Approach1Test.java)
- [`Solution0145_BinaryTreePostorderTraversal_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0145_binary_tree_postorder_traversal/java/Solution0145_BinaryTreePostorderTraversal_Approach2Test.java)
- [`Solution0145_BinaryTreePostorderTraversal_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0145_binary_tree_postorder_traversal/java/Solution0145_BinaryTreePostorderTraversal_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
