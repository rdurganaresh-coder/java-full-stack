<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #116 — Populating Next Right Pointers in Each Node

### *Trees & Tries · Linked List, Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#116** | 🟡 Medium | Linked List, Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0116_PopulatingNextRightPointersInEachNode_Approach1.java`](./Solution0116_PopulatingNextRightPointersInEachNode_Approach1.java) · [`Solution0116_PopulatingNextRightPointersInEachNode_Approach2.java`](./Solution0116_PopulatingNextRightPointersInEachNode_Approach2.java) · [`Solution0116_PopulatingNextRightPointersInEachNode_Approach3.java`](./Solution0116_PopulatingNextRightPointersInEachNode_Approach3.java) | [Open Problem](https://leetcode.com/problems/populating-next-right-pointers-in-each-node/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **perfect binary tree** where all leaves are on the same level, and every parent has two children. The binary tree has the following definition:
    
    
    struct Node {
      int val;
      Node *left;
      Node *right;
      Node *next;
    }
    

Populate each next pointer to point to its next right node. If there is no next right node, the next pointer should be set to `NULL`.

Initially, all next pointers are set to `NULL`.

**Example 1:**

![](./images/lc_0116_populating_next_right_pointers_in_each_node_img1.png)
    
    
    **Input:** root = [1,2,3,4,5,6,7]
    **Output:** [1,#,2,3,#,4,5,6,7,#]
    **Explanation:** Given the above perfect binary tree (Figure A), your function should populate each next pointer to point to its next right node, just like in Figure B. The serialized output is in level order as connected by the next pointers, with '#' signifying the end of each level.
    

**Example 2:**
    
    
    **Input:** root = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 2^12 - 1]`.
  * `-1000 <= Node.val <= 1000`



**Follow-up:**

  * You may only use constant extra space.
  * The recursive approach is fine. You may assume implicit stack space does not count as extra space for this problem.

---

## ☕ Java Solutions

### 💡 Approach 1: [BFS🔥] | Easiest Explanation and Cod🌲| Java, Python, C++, JavaScript — [`Solution0116_PopulatingNextRightPointersInEachNode_Approach1.java`](./Solution0116_PopulatingNextRightPointersInEachNode_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

We need to connect each node's `next` pointer to its right neighbor at the same level.
A level-order (BFS) traversal using a queue makes it easy to track nodes level-by-level and link their `next` pointers accordingly.

---

**🛠️ Approach**

- Use a queue for BFS traversal.
- For each level:
  - Process all nodes.
  - For every node except the last, set `curr.next = q.peek()` (next node in the same level).
  - Add `left` and `right` children to the queue for the next level.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$
- **Space Complexity:** $$O(n)$$ (for queue)

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/populating-next-right-pointers-in-each-node/solutions/6897948/)_

```java
import java.util.*;

public class Solution0116_PopulatingNextRightPointersInEachNode_Approach1 {
    public Node connect(Node root) {
        if (root == null) return root;

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            int level = q.size();
            while (level-- > 0) {
                Node curr = q.poll();
                if (level != 0) curr.next = q.peek();
                if (curr.left != null) q.add(curr.left);
                if (curr.right != null) q.add(curr.right);
            }
        }

        return root;
    }
}
```

### 💡 Approach 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏 — [`Solution0116_PopulatingNextRightPointersInEachNode_Approach2.java`](./Solution0116_PopulatingNextRightPointersInEachNode_Approach2.java)

#### 📝 Explanation

---

**Intuition**

The problem involves connecting all nodes at the same level in a perfect binary tree. Since the tree is perfect (all levels are completely filled), each node will have its left child, right child, and potentially a `next` sibling to its immediate right. We can utilize the tree's structure to link these nodes without requiring additional data structures.

---

**Approach**

1. Start at the root and use a pointer (`leftMost`) to traverse level by level.
2. For each level, traverse the nodes using another pointer (`currNode`).
3. Connect:
   - `currNode.left.next` to `currNode.right`.
   - If `currNode.next` exists, connect `currNode.right.next` to `currNode.next.left`.
4. Move `leftMost` to the leftmost node of the next level and repeat until all levels are processed.

---

**Complexity**

- **Time complexity:** $$O(n)$$, where $$n$$ is the number of nodes in the tree. Each node is visited once.
- **Space complexity:** $$O(1)$$, as no additional data structures are used, apart from a few pointers.

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/populating-next-right-pointers-in-each-node/solutions/6270202/)_

```java
import java.util.*;

/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

public class Solution0116_PopulatingNextRightPointersInEachNode_Approach2 {
    public Node connect(Node root) {
        if (root == null) return null;
        Node leftMost = root;

        while (leftMost.left != null) {
            Node currNode = leftMost;

            while (currNode != null) {
                currNode.left.next = currNode.right;
                if (currNode.next != null) {
                    currNode.right.next = currNode.next.left;
                }
                currNode = currNode.next;
            }

            leftMost = leftMost.left;
        }

        return root;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0116_PopulatingNextRightPointersInEachNode_Approach3.java`](./Solution0116_PopulatingNextRightPointersInEachNode_Approach3.java)

```java
import java.util.*;

public class Solution0116_PopulatingNextRightPointersInEachNode_Approach3 {
    public Node connect(Node root) {
        Node current = root;
        Node next = root == null ? null : root.left;

        while (current != null && next != null) {
            current.left.next = current.right;

            if (current.next != null) {
                current.right.next = current.next.left;
            }

            current = current.next;

            if (current == null) {
                current = next;
                next = current.left;
            }
        }

        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0116_PopulatingNextRightPointersInEachNode_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0116_populating_next_right_pointers_in_each_node/java/Solution0116_PopulatingNextRightPointersInEachNode_Approach1Test.java)
- [`Solution0116_PopulatingNextRightPointersInEachNode_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0116_populating_next_right_pointers_in_each_node/java/Solution0116_PopulatingNextRightPointersInEachNode_Approach2Test.java)
- [`Solution0116_PopulatingNextRightPointersInEachNode_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0116_populating_next_right_pointers_in_each_node/java/Solution0116_PopulatingNextRightPointersInEachNode_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
