<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #450 — Delete Node in a BST

### *Trees & Tries · Tree, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#450** | 🟡 Medium | Tree, Binary Search Tree, Binary Tree | [`Solution0450_DeleteNodeInABst_Approach1.java`](./Solution0450_DeleteNodeInABst_Approach1.java) · [`Solution0450_DeleteNodeInABst_Approach2.java`](./Solution0450_DeleteNodeInABst_Approach2.java) · [`Solution0450_DeleteNodeInABst_Approach3.java`](./Solution0450_DeleteNodeInABst_Approach3.java) | [Open Problem](https://leetcode.com/problems/delete-node-in-a-bst/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a root node reference of a BST and a key, delete the node with the given key in the BST. Return _the**root node reference** (possibly updated) of the BST_.

Basically, the deletion can be divided into two stages:

  1. Search for a node to remove.
  2. If the node is found, delete the node.



**Example 1:**

![](./images/lc_0450_delete_node_in_a_bst_img1.jpg)
    
    
    **Input:** root = [5,3,6,2,4,null,7], key = 3
    **Output:** [5,4,6,2,null,null,7]
    **Explanation:** Given key to delete is 3. So we find the node with value 3 and delete it.
    One valid answer is [5,4,6,2,null,null,7], shown in the above BST.
    Please notice that another valid answer is [5,2,6,null,4,null,7] and it's also accepted.
    ![](./images/lc_0450_delete_node_in_a_bst_img2.jpg)
    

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

## ☕ Java Solutions

### 💡 Approach 1: Delete a Node in BST #EasyToUnderstand — [`Solution0450_DeleteNodeInABst_Approach1.java`](./Solution0450_DeleteNodeInABst_Approach1.java)

#### 📝 Explanation

**Intuition**

This code implements a recursive approach to delete a node with a given key from a binary search tree (BST). It handles cases where the node to be deleted has zero, one, or two children by appropriately reconnecting the tree. It ensures that the BST property is maintained after deletion by finding and updating the node with the smallest value in the right subtree as the replacement node.

**Approach**

I. Initialize a recursive function to delete a node from the BST based on the given key.

II. Search for the node with the given key by recursively traversing the tree. Determine the appropriate action based on the node's existence and the specified key.

III. Handle different cases:
   - a. If the node is a leaf (no children), simply remove it by returning null.
   - b. If the node has one child, connect the child directly to its parent by returning the child node.
   - c. If the node has two children, find the in-order successor, copy its value to the current node, and recursively delete the in-order successor.

IV. Ensure that the BST property is maintained throughout the deletion process by properly reconnecting the nodes in the tree.

V. Return the root of the updated BST after the deletion process is complete.

**Complexity**

**- Time complexity: O(h)**

- Worst case : O(n)
- Average case : O(logn)

**- Space complexity**

- Worst case : O(n)
- Average case : O(logn)

**If I've made any mistakes, please feel free to correct me. Thank you for your understanding!**

_Explanation source: [original post](https://leetcode.com/problems/delete-node-in-a-bst/solutions/4861091/)_

```java
import java.util.*;

public class Solution0450_DeleteNodeInABst_Approach1 {
    public TreeNode deleteNode(TreeNode root, int key) {
        //search
        if(root == null ) {
            return null;
        }
        if(root.val<key){
            root.right = deleteNode(root.right,key);
        }
        else if(root.val>key) {
            root.left = deleteNode(root.left,key);
        }
        else{
            //case 1: leaf node
            if(root.left == null && root.right == null ) {
                return null;
            }
            //case 2 : one child
            if(root.left ==  null){
                return root.right;
            }
            else if(root.right ==  null ) {
                return root.left;
            }
            //case 3 : two children
            TreeNode IS = findInOrderSuccessor(root.right);
            root.val = IS.val;

            
            root.right = deleteNode(root.right,IS.val);
        }
        return root;

    }
    private TreeNode findInOrderSuccessor(TreeNode root){
        while(root.left != null){
            root = root.left;
        }
        return root;
    }
}
```

### 💡 Approach 2: 🔥Beat 100%🪜Simplest!!💥Stop Getting It Wrong!🌲Master the Art of Deleting a Node in BST  — [`Solution0450_DeleteNodeInABst_Approach2.java`](./Solution0450_DeleteNodeInABst_Approach2.java)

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

```java
import java.util.*;

public class Solution0450_DeleteNodeInABst_Approach2 {
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;
        if (root.val == key) return helper(root);

        TreeNode dummy = root;
        while (root != null) {
            if (root.val > key) {
                if (root.left != null && root.left.val == key) {
                    root.left = helper(root.left);
                    break;
                } else {
                    root = root.left;
                }
            } else {
                if (root.right != null && root.right.val == key) {
                    root.right = helper(root.right);
                    break;
                } else {
                    root = root.right;
                }
            }
        }
        return dummy;
    }

    private TreeNode helper(TreeNode root) {
        if (root.left == null) return root.right;
        if (root.right == null) return root.left;

        TreeNode rightChild = root.right;
        TreeNode lastRight = findLastRight(root.left);
        lastRight.right = rightChild;
        return root.left;
    }

    private TreeNode findLastRight(TreeNode root) {
        if (root.right == null) return root;
        return findLastRight(root.right);
    }
}
```

### 💡 Approach 3: 🌲 Delete Node from BST ( Beginner Friendly 💪, Beats 💯) — [`Solution0450_DeleteNodeInABst_Approach3.java`](./Solution0450_DeleteNodeInABst_Approach3.java)

#### 📝 Explanation

**✅ Intuition**

We are given a Binary Search Tree (BST) and asked to delete a node with a given value while maintaining the BST properties.
In a BST:

* Left subtree contains values < node.
* Right subtree contains values > node.

So we:

* Search for the node recursively.
* If found:

  * If it has no children → return null.
  * If it has one child → replace it with that child.
  * If it has two children → replace it with its inorder successor (smallest node in right subtree) and delete that successor recursively.

---

**🚀 Approach**

1️⃣ Recursively traverse:

* If `val < root.val`, recurse left.
* If `val > root.val`, recurse right.
* If equal → found the node to delete.

2️⃣ Deletion:

* **Leaf node:** return null.
* **One child:** return the non-null child.
* **Two children:**

  * Find the inorder successor (`minVal` in right subtree).
  * Copy its value to current node.
  * Delete successor in the right subtree.

---

**📊 Complexity**

* **Time complexity:**
  In a BST of height $h$, we visit at most $O(h)$ nodes.

  * Best case (balanced BST): $O(\log n)$
  * Worst case (skewed BST): $O(n)$

* **Space complexity:**
  Due to recursion stack: $O(h)$

---

**🧑‍💻 Code**

© Harish R.

_Explanation source: [original post](https://leetcode.com/problems/delete-node-in-a-bst/solutions/6970001/)_

```java
import java.util.*;

public class Solution0450_DeleteNodeInABst_Approach3 {
    public TreeNode minVal(TreeNode root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    public TreeNode deleteNode(TreeNode root, int val) {
        if (root == null) return null;

        if (val < root.val) {
            root.left = deleteNode(root.left, val);
        } else if (val > root.val) {
            root.right = deleteNode(root.right, val);
        } else {
            // Node found
            if (root.left == null && root.right == null) {
                return null;
            } else if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            } else {
                TreeNode successor = minVal(root.right);
                root.val = successor.val;
                root.right = deleteNode(root.right, successor.val);
            }
        }
        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0450_DeleteNodeInABst_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0450_delete_node_in_a_bst/java/Solution0450_DeleteNodeInABst_Approach1Test.java)
- [`Solution0450_DeleteNodeInABst_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0450_delete_node_in_a_bst/java/Solution0450_DeleteNodeInABst_Approach2Test.java)
- [`Solution0450_DeleteNodeInABst_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0450_delete_node_in_a_bst/java/Solution0450_DeleteNodeInABst_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
