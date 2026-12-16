<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #144 — Binary Tree Preorder Traversal

### *Trees & Tries · Stack, Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#144** | 🟢 Easy | Stack, Tree, Depth-First Search, Binary Tree | [`Solution0144_BinaryTreePreorderTraversal_Approach1.java`](./Solution0144_BinaryTreePreorderTraversal_Approach1.java) · [`Solution0144_BinaryTreePreorderTraversal_Approach2.java`](./Solution0144_BinaryTreePreorderTraversal_Approach2.java) | [Open Problem](https://leetcode.com/problems/binary-tree-preorder-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _the preorder traversal of its nodes' values_.

**Example 1:**

**Input:** root = [1,null,2,3]

**Output:** [1,2,3]

**Explanation:**

![](./images/lc_0144_binary_tree_preorder_traversal_img1.png)

**Example 2:**

**Input:** root = [1,2,3,4,5,null,8,null,null,6,7,9]

**Output:** [1,2,4,5,6,7,3,8,9]

**Explanation:**

![](./images/lc_0144_binary_tree_preorder_traversal_img2.png)

**Example 3:**

**Input:** root = []

**Output:** []

**Example 4:**

**Input:** root = [1]

**Output:** [1]

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 100]`.
  * `-100 <= Node.val <= 100`



**Follow up:** Recursive solution is trivial, could you do it iteratively?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Recursive Solution and Stack Solution — [`Solution0144_BinaryTreePreorderTraversal_Approach1.java`](./Solution0144_BinaryTreePreorderTraversal_Approach1.java)

#### 📝 Explanation

**Intuition**

We should know how to implement inorder, preorder and postorder.

**Solution Video**

■ Timeline
`0:09` Explain Recursive Solution
`1:02` Coding for Recursive Solution
`2:08` Time Complexity and Space Complexity for Recursive Solution
`2:27` Explain Stack Solution
`7:27` Coding for Stack Solution
`8:46` Time Complexity and Space Complexity for Stack Solution

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Solution 1 - Recursive Solution**

To be honest, we should know how to implement inorder, preorder and postorder.

Let's focus on `result.append(root.val)`

---

⭐️ Points

For `Inorder`, we do something `between` left and right.
For `Preorder`, we do something `before` left and right.
For `Postorder`, we do something `after` left and right.

---

We use preorder this time, so do something before left and right.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(h)$$

**Step by Step Algorithm**

**1. **Initialization of the Result List**

   - **Explanation:** An empty list `res` is created to store the values of the nodes as they are visited in preorder (root, left, right) traversal order.

**2. **Definition of the Preorder Function**

   - **Explanation:** A helper function `preorder` is defined, which takes a `node` as its argument. This function will be used to perform the preorder traversal recursively.

**3. **Base Case: Check for Null Node**

   - **Explanation:** This checks if the current `node` is `None` (i.e., if there is no node to process). If the `node` is `None`, the function returns immediately, effectively ending the recursion for that branch of the tree.

**4. **Process the Current Node**

   - **Explanation:** If the current `node` is not `None`, its value is added to the `res` list. This corresponds to visiting the root node in preorder traversal.

**5. **Recursive Call to Traverse the Left Subtree**

   - **Explanation:** The `preorder` function is called recursively on the left child of the current `node`. This moves the traversal to the left subtree, continuing the preorder pattern.

**6. **Recursive Call to Traverse the Right Subtree**

   - **Explanation:** After the left subtree has been fully traversed, the `preorder` function is called recursively on the right child of the current `node`. This ensures that the right subtree is visited after the left subtree, completing the preorder traversal for this node.

**7. **Initiating the Preorder Traversal**

   - **Explanation:** The `preorder` function is initially called with the `root` node of the binary tree. This starts the recursive traversal process from the root of the tree.

**8. **Returning the Result List**

   - **Explanation:** After the entire tree has been traversed, the `res` list, now containing all the node values in preorder order, is returned as the output of the `preorderTraversal` function.

---

**Solution 2 - Stack solution**

I explain stack solution with visualization in the video above.

**Step by Step Algorithm**

**1. **Initialization of the Result List**

   - **Explanation:** An empty list `res` is created to store the values of the nodes as they are visited in preorder (root, left, right) traversal order.

**2. **Check if the Root is Null**

   - **Explanation:** This checks if the `root` node is `None` (i.e., the tree is empty). If the `root` is `None`, the function immediately returns the empty `res` list since there's nothing to traverse.

**3. **Initialization of the Stack**

   - **Explanation:** A stack `st` is initialized with the `root` node as its only element. The stack will be used to manage the traversal process, simulating the recursive call stack in an iterative manner.

**4. **Start of the While Loop**

   - **Explanation:** This `while` loop continues to run as long as there are nodes in the stack (`st`). It ensures that the entire tree is traversed.

**5. **Pop the Top Node from the Stack**

   - **Explanation:** The top node is popped from the stack, meaning it's removed from the stack and assigned to the variable `node`. This is the node that will be processed next.

**6. **Process the Current Node**

   - **Explanation:** The value of the current `node` is added to the `res` list. This corresponds to visiting the root node in the preorder traversal.

**7. **Push the Right Child onto the Stack**

   - **Explanation:** If the current `node` has a right child, that right child is pushed onto the stack. This ensures that after the left subtree is processed, the traversal will move to the right subtree.

**8. **Push the Left Child onto the Stack**

   - **Explanation:** If the current `node` has a left child, that left child is pushed onto the stack. The left child is pushed after the right child so that it will be processed first (since the stack follows the Last-In-First-Out (LIFO) principle), ensuring the preorder sequence (root, left, right) is maintained.

**9. **End of the While Loop**

   - **Explanation:** The loop continues to run, processing each node in the stack in the order they were added, until the stack is empty. This ensures that all nodes are visited in the correct preorder sequence.

**10. **Return the Result List**

   - **Explanation:** After the entire tree has been traversed and all node values have been added to `res`, the `res` list is returned as the final output of the `preorderTraversal` function.

---

Thank you for reading my post.

**Related video.**

Binary Tree Inorder Traversal - LeetCode #94

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-preorder-traversal/solutions/6750158/)_

```java
import java.util.*;

public class Solution0144_BinaryTreePreorderTraversal_Approach1 {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();

        preorder(root, res);
        return res;        
    }

    private void preorder(TreeNode node, List<Integer> res) {
        if (node == null) {
            return;
        }

        res.add(node.val);
        preorder(node.left, res);
        preorder(node.right, res);
    }    
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0144_BinaryTreePreorderTraversal_Approach2.java`](./Solution0144_BinaryTreePreorderTraversal_Approach2.java)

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
public class Solution0144_BinaryTreePreorderTraversal_Approach2 {

    static void preOrder(TreeNode root, List<Integer> res){


        if(root == null){
            return;
        }
        res.add(root.val);
        preOrder(root.left,res);
        preOrder(root.right,res);

    }

    public List<Integer> preorderTraversal(TreeNode root) {

        List<Integer> res = new ArrayList<>();

        preOrder(root,res);

        return res;

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0144_BinaryTreePreorderTraversal_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0144_binary_tree_preorder_traversal/java/Solution0144_BinaryTreePreorderTraversal_Approach1Test.java)
- [`Solution0144_BinaryTreePreorderTraversal_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0144_binary_tree_preorder_traversal/java/Solution0144_BinaryTreePreorderTraversal_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
