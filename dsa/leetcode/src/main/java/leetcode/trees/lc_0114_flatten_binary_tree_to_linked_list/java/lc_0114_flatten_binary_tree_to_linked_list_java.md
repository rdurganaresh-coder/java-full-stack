<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #114 — Flatten Binary Tree to Linked List

### *Trees & Tries · Linked List, Stack, Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#114** | 🟡 Medium | Linked List, Stack, Tree, Depth-First Search, Binary Tree | [`Solution0114_FlattenBinaryTreeToLinkedList_Approach1.java`](./Solution0114_FlattenBinaryTreeToLinkedList_Approach1.java) · [`Solution0114_FlattenBinaryTreeToLinkedList_Approach2.java`](./Solution0114_FlattenBinaryTreeToLinkedList_Approach2.java) | [Open Problem](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, flatten the tree into a "linked list":

  * The "linked list" should use the same `TreeNode` class where the `right` child pointer points to the next node in the list and the `left` child pointer is always `null`.
  * The "linked list" should be in the same order as a [**pre-order****traversal**](https://en.wikipedia.org/wiki/Tree_traversal#Pre-order,_NLR) of the binary tree.



**Example 1:**

![](./images/lc_0114_flatten_binary_tree_to_linked_list_img1.jpg)
    
    
    **Input:** root = [1,2,5,3,4,null,6]
    **Output:** [1,null,2,null,3,null,4,null,5,null,6]
    

**Example 2:**
    
    
    **Input:** root = []
    **Output:** []
    

**Example 3:**
    
    
    **Input:** root = [0]
    **Output:** [0]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 2000]`.
  * `-100 <= Node.val <= 100`



**Follow up:** Can you flatten the tree in-place (with `O(1)` extra space)?

---

## ☕ Java Solutions

### 💡 Approach 1: 2-Approaches In place 🧠| Depth-First Search 🎯| Java, Javascript, Python, C++ 🔥 — [`Solution0114_FlattenBinaryTreeToLinkedList_Approach1.java`](./Solution0114_FlattenBinaryTreeToLinkedList_Approach1.java)

#### 📝 Explanation

**Intuition**

The problem asks us to flatten a binary tree into a linked list following preorder traversal (root → left → right).

We can solve this in **two ways**:

1. **Extra space approach (easy to implement):** Perform preorder traversal, collect nodes in a list, and then rebuild the linked list.
2. **In-place approach (optimized):** Rearrange pointers during traversal without using extra space.

---

**Approach**

**Approach 1: Using Extra Space (Preorder Traversal + Reconstruction)**

1. Do a preorder traversal and store all nodes in a list.
2. Iterate through the list and connect each node’s `right` to the next node, while setting `left = null`.

---

**Approach 2: In-Place (Optimized Morris-like Traversal)**

1. Start from the root node.
2. If the current node has a left child:

   * Find the rightmost node of the left subtree.
   * Attach that node’s right to the current node’s right subtree.
   * Move the left subtree to the right and set `left = null`.
3. Move to the right child and repeat.

---

**Complexity**

* **Approach 1 (Extra Space):**

  * Time Complexity: `O(n)`
  * Space Complexity: `O(n)`

* **Approach 2 (In-Place):**

  * Time Complexity: `O(n)`
  * Space Complexity: `O(1)`

---

**Please Upvote 🙏**

---

_Explanation source: [original post](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/solutions/7096855/)_

```java
import java.util.*;

// ✅ Approach 1: Extra Space (Preorder Traversal)
public class Solution0114_FlattenBinaryTreeToLinkedList_Approach1 {
    public void flatten(TreeNode root) {
        if (root == null) return;
        List<TreeNode> nodes = new ArrayList<>();
        preorder(root, nodes);

        for (int i = 0; i < nodes.size() - 1; i++) {
            nodes.get(i).left = null;
            nodes.get(i).right = nodes.get(i + 1);
        }
    }

    private void preorder(TreeNode node, List<TreeNode> nodes) {
        if (node == null) return;
        nodes.add(node);
        preorder(node.left, nodes);
        preorder(node.right, nodes);
    }
}

// ✅ Approach 2: In-Place Optimized
class Solution {
    public void flatten(TreeNode root) {
        TreeNode current = root;
        while (current != null) {
            if (current.left != null) {
                TreeNode temp = current.left;
                while (temp.right != null) {
                    temp = temp.right;
                }
                temp.right = current.right;
                current.right = current.left;
                current.left = null;
            }
            current = current.right;
        }
    }
}
```

### 💡 Approach 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0114_FlattenBinaryTreeToLinkedList_Approach2.java`](./Solution0114_FlattenBinaryTreeToLinkedList_Approach2.java)

#### 📝 Explanation

**Approach: Reverse Post-order Traversal**

This approach processes the tree in **reverse post-order** (right → left → root). It ensures that we directly link the nodes in the desired "linked list" order.

**Algorithm**

1. Use a pointer `prev` to track the last processed node in the flattened list.
2. Traverse the tree in reverse post-order:
   - Process the right subtree.
   - Process the left subtree.
   - Set the current node’s right child to `prev` and its left child to `null`.
   - Update `prev` to the current node.
3. Repeat until the entire tree is processed.

This method avoids extra space since it modifies the tree in place.

---

**Algorithm Complexity**

- **Time Complexity**: O(n), where n is the number of nodes (each node is visited once).
- **Space Complexity**: O(h), where h is the height of the tree (call stack for recursion).

---

**C++ Implementation**

---

**Python Implementation**

---

**Java Implementation**

---

**Iterative Approach (Alternative)**

If recursion needs to be avoided, an iterative approach using a stack can also achieve the same result.

**Steps**

1. Use a stack to simulate pre-order traversal.
2. Push the root onto the stack.
3. Iteratively:
   - Pop the current node.
   - Push its right and then left child onto the stack (to maintain pre-order).
   - Modify the current node’s right to point to the next node in the stack and set the left to `null`.

**Complexity**

- **Time**: O(n).
- **Space**: O(n) (for the stack).

---

**Why Reverse Post-order Traversal Is Optimal** : know this guys**

- It eliminates the need for a stack or additional traversal.
- It directly modifies the tree during traversal, ensuring \(O(h)\) auxiliary space.
- Traversing right → left → root ensures nodes are linked in the correct order for pre-order.

_Explanation source: [original post](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/solutions/6102240/)_

```java
import java.util.*;

public class Solution0114_FlattenBinaryTreeToLinkedList_Approach2 {
    private TreeNode prev = null;

    public void flatten(TreeNode root) {
        if (root == null) return;

        // Process right subtree first
        flatten(root.right);

        // Process left subtree
        flatten(root.left);

        // Set the current node's right to prev and left to null
        root.right = prev;
        root.left = null;

        // Update prev to current node
        prev = root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0114_FlattenBinaryTreeToLinkedList_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0114_flatten_binary_tree_to_linked_list/java/Solution0114_FlattenBinaryTreeToLinkedList_Approach1Test.java)
- [`Solution0114_FlattenBinaryTreeToLinkedList_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0114_flatten_binary_tree_to_linked_list/java/Solution0114_FlattenBinaryTreeToLinkedList_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
