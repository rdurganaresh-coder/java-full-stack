<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #606 — Construct String from Binary Tree

### *Trees & Tries · String, Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#606** | 🟡 Medium | String, Tree, Depth-First Search, Binary Tree | [`Solution0606_ConstructStringFromBinaryTree.java`](./Solution0606_ConstructStringFromBinaryTree.java) | [Open Problem](https://leetcode.com/problems/construct-string-from-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` node of a binary tree, your task is to create a string representation of the tree following a specific set of formatting rules. The representation should be based on a preorder traversal of the binary tree and must adhere to the following guidelines:

  * **Node Representation** : Each node in the tree should be represented by its integer value.

  * **Parentheses for Children** : If a node has at least one child (either left or right), its children should be represented inside parentheses. Specifically:

    * If a node has a left child, the value of the left child should be enclosed in parentheses immediately following the node's value.
    * If a node has a right child, the value of the right child should also be enclosed in parentheses. The parentheses for the right child should follow those of the left child.
  * **Omitting Empty Parentheses** : Any empty parentheses pairs (i.e., `()`) should be omitted from the final string representation of the tree, with one specific exception: when a node has a right child but no left child. In such cases, you must include an empty pair of parentheses to indicate the absence of the left child. This ensures that the one-to-one mapping between the string representation and the original binary tree structure is maintained.

In summary, empty parentheses pairs should be omitted when a node has only a left child or no children. However, when a node has a right child but no left child, an empty pair of parentheses must precede the representation of the right child to reflect the tree's structure accurately.




**Example 1:**

![](./images/lc_0606_construct_string_from_binary_tree_img1.jpg)
    
    
    **Input:** root = [1,2,3,4]
    **Output:** "1(2(4))(3)"
    **Explanation:** Originally, it needs to be "1(2(4)())(3()())", but you need to omit all the empty parenthesis pairs. And it will be "1(2(4))(3)".
    

**Example 2:**

![](./images/lc_0606_construct_string_from_binary_tree_img2.jpg)
    
    
    **Input:** root = [1,2,3,null,4]
    **Output:** "1(2()(4))(3)"
    **Explanation:** Almost the same as the first example, except the () after 2 is necessary to indicate the absence of a left child for 2 and the presence of a right child.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `-1000 <= Node.val <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0606_ConstructStringFromBinaryTree.java`](./Solution0606_ConstructStringFromBinaryTree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---

**Example Explanation**

**Input: root = [1,2,3,null,4]**

| Step |     Code                           |   Result (res)          | Explanation |
|------|------------------------------------|--------------------------|-------------|
|  1   | StringBuilder res = new StringBuilder(); | ""                     | Initialize an empty StringBuilder. |
|  2   | dfs(root, res);                    | ""                     | Start DFS traversal from the root. |
|  3   | res.append(root.val);              | "1"                    | Append the value of the root node. |
|  4   | res.append(\'(\');                    | "1("                   | Append an opening parenthesis. |
|  5   | dfs(root.left, res);               | "1(2"                  | Recursively handle left child. |
|  6   | res.append("()");                   | "1(2()"                | Append empty parentheses for left child. |
|  7   | res.append(\')\');                    | "1(2())"               | Close parenthesis for left child. |
|  8   | dfs(root.right, res);              | "1(2())"               | Recursively handle right child. |
|  9   | res.append(\'(\');                    | "1(2())("              | Append an opening parenthesis. |
| 10   | dfs(root.right.left, res);         | "1(2()(4"              | Recursively handle left child of the right child. |
| 11   | res.append(\')\');                    | "1(2()(4))"            | Close parenthesis for left child of the right child. |
| 12   | dfs(root.right.right, res);        | "1(2()(4))"            | Recursively handle right child of the right child. |
| 13   | res.append(\')\');                    | "1(2()(4))"            | Close parenthesis for right child of the right child. |
| 14   | res.append(\')\');                    | "1(2()(4))(3)"         | Close parenthesis for the right child. |
| 15   | return res.toString();             | "1(2()(4))(3)"         | Convert StringBuilder to String. |

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires constructing a string representation of a binary tree using the preorder traversal approach. The key is to handle the omission of unnecessary empty parenthesis pairs while maintaining a one-to-one mapping relationship between the string and the original binary tree.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize a StringBuilder (`res`) to construct the final string representation.
2. Implement a recursive depth-first search (DFS) function (`dfs`) to traverse the binary tree.
3. Append the current node\'s value to the result string.
4. Check if the current node has left and right children:
    - If it has only a left child, append \'(\' and recursively call `dfs` on the left child.
    - If it has both left and right children, append \'(\' and recursively call `dfs` on both the left and right children.
5. After handling the left children, if the current node has a right child, append \'(\' and recursively call `dfs` on the right child.
6. Close the parenthesis after handling the left and right children.
7. The final result is obtained as a string from the `StringBuilder`.

**Complexity**

- The time complexity is O(N), where N is the number of nodes in the binary tree. We visit each node exactly once during the DFS traversal.

- The space complexity is O(H), where H is the height of the binary tree. In the worst case, the recursion stack can go as deep as the height of the tree.

_Explanation source: [original post](https://leetcode.com/problems/construct-string-from-binary-tree/solutions/4376654/)_

```java
import java.util.*;

public class Solution0606_ConstructStringFromBinaryTree {
    public String tree2str(TreeNode root) {
        if(root == null) return "";
        String output = String.valueOf(root.val);
        if(root.left != null || root.right != null)
            output += "(" + tree2str(root.left) + ")";
        if(root.right != null) 
            output += "(" + tree2str(root.right) + ")";

        return output;
    }
}
/*                Alternative Solution
-----------------------------------------------------------------*/
class Solution {
    public String tree2str(TreeNode root) {
        StringBuilder res = new StringBuilder();
        dfs(root, res);
        return res.toString().substring(1, res.length()-1);
    }
    private void dfs(TreeNode root, StringBuilder res){
        if(root == null)
            return;

        res.append("(");
        res.append(root.val);
        if(root.left == null && root.right != null)
            res.append("()");
        dfs(root.left, res);
        dfs(root.right, res);
        res.append(")");
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0606_ConstructStringFromBinaryTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_0606_construct_string_from_binary_tree/java/Solution0606_ConstructStringFromBinaryTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
