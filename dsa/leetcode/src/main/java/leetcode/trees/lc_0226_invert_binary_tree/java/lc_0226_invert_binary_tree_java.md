<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #226 — Invert Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#226** | 🟢 Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0226_InvertBinaryTree_Approach1.java`](./Solution0226_InvertBinaryTree_Approach1.java) · [`Solution0226_InvertBinaryTree_Approach2.java`](./Solution0226_InvertBinaryTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/invert-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, invert the tree, and return _its root_.

**Example 1:**

![](./images/lc_0226_invert_binary_tree_img1.jpg)
    
    
    **Input:** root = [4,2,7,1,3,6,9]
    **Output:** [4,7,2,9,6,3,1]
    

**Example 2:**

![](./images/lc_0226_invert_binary_tree_img2.jpg)
    
    
    **Input:** root = [2,1,3]
    **Output:** [2,3,1]
    

**Example 3:**
    
    
    **Input:** root = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 100]`.
  * `-100 <= Node.val <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Swap left child and right child — [`Solution0226_InvertBinaryTree_Approach1.java`](./Solution0226_InvertBinaryTree_Approach1.java)

#### 📝 Explanation

**Intuition**

Swap left child and right child if current node is not null

---

**Solution Video**

**[⭐️ Invert Binary Tree video is available from here](https://youtu.be/0Fy-Lz231UE)**

Thank you for your support!

---

**Approach**

We start from root node(= 4). First of all, check if current node is null or not.

If not, Swap left child and right child. Now the tree should be

Move to left side. Now we are at `node 7`. Check if current node is null or not. It's not null, so swap left child(= `node 6`) and right child(= `node 9`)

Move to left side. Now we are at `node 9` and check if current node is null or not. It's not null, so swap left child(= null) and right child(= null). Now we have the same tree above.

Move to left side. Now we are at `null node`, so go back to `node 9` and move to right side. Now we are at `null node`, so go back to `node 9`. We already checked `node 9`, so go back to `node 7`, Move to right slide. Now we are at `node 6`.

Let me skip explantion from `node 6`, because nothing will happen.

After that, go back to `node 7` and go back to `node 4`, then go to right side. Now we are at `node 2`. Current node is not null, so swap left child(= `node 1`) and right child(= `node 3`).

Then move to left side. Now we are at `node 3`.

Let me skip rest of explanation. Nothing will happen. In the end, go back to `node 4` and finish traversing all node.

We should return

Easy!😆
Let's see solution codes and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Base Case**:

   - Check if the `root` is `None`. If it is, return `None`. This is the base case for the recursion, which handles empty subtrees.

2. **Swap Left and Right Children**:

   - Store the left child of the current node (`root.left`) in a temporary variable `temp`.
   - Assign the right child of the current node (`root.right`) to the left child (`root.left`).
   - Assign the value stored in `temp` (original left child) to the right child (`root.right`).
   - This effectively swaps the left and right children of the current node.

3. **Recursively Invert Left Subtree**:

   - Recursively call `invertTree` on the left child of the current node. Since we have swapped the children, this call will actually invert the original right subtree.

4. **Recursively Invert Right Subtree**:

   - Recursively call `invertTree` on the right child of the current node. Since we have swapped the children, this call will actually invert the original left subtree.

5. **Return the Root**:

   - Finally, return the current node (`root`). This ensures that the inverted tree is correctly assembled as the recursion unwinds.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**My previous video**

**[⭐️ 3. Longest Substring Without Repeating Characters video is avaiable from here](https://youtu.be/n4zCTMh03_M)**

**[](https://youtu.be/n4zCTMh03_M)**

_Explanation source: [original post](https://leetcode.com/problems/invert-binary-tree/solutions/5513149/)_

```java
import java.util.*;

public class Solution0226_InvertBinaryTree_Approach1 {
    public TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }
        
        TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
        
        invertTree(root.left);
        invertTree(root.right);
        
        return root;        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0226_InvertBinaryTree_Approach2.java`](./Solution0226_InvertBinaryTree_Approach2.java)

```java
import java.util.*;

public class Solution0226_InvertBinaryTree_Approach2 {

    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode node = new TreeNode(root.val);
        node.right = invertTree(root.left);
        node.left = invertTree(root.right);
        return node;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0226_InvertBinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0226_invert_binary_tree/java/Solution0226_InvertBinaryTree_Approach1Test.java)
- [`Solution0226_InvertBinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0226_invert_binary_tree/java/Solution0226_InvertBinaryTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
