<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #117 — Populating Next Right Pointers in Each Node II

### *Trees & Tries · Linked List, Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#117** | 🟡 Medium | Linked List, Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0117_PopulatingNextRightPointersInEachNodeIi.java`](./Solution0117_PopulatingNextRightPointersInEachNodeIi.java) | [Open Problem](https://leetcode.com/problems/populating-next-right-pointers-in-each-node-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary tree
    
    
    struct Node {
      int val;
      Node *left;
      Node *right;
      Node *next;
    }
    

Populate each next pointer to point to its next right node. If there is no next right node, the next pointer should be set to `NULL`.

Initially, all next pointers are set to `NULL`.

**Example 1:**

![](./images/lc_0117_populating_next_right_pointers_in_each_node_ii_img1.png)
    
    
    **Input:** root = [1,2,3,4,5,null,7]
    **Output:** [1,#,2,3,#,4,5,7,#]
    **Explanation:** Given the above binary tree (Figure A), your function should populate each next pointer to point to its next right node, just like in Figure B. The serialized output is in level order as connected by the next pointers, with '#' signifying the end of each level.
    

**Example 2:**
    
    
    **Input:** root = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 6000]`.
  * `-100 <= Node.val <= 100`



**Follow-up:**

  * You may only use constant extra space.
  * The recursive approach is fine. You may assume implicit stack space does not count as extra space for this problem.

---

## ☕ Java Solutions

### 💡 Approach 1: [BFS🔥] | Easiest Explanation and Cod🌲| Java, Python, C++, JavaScript — [`Solution0117_PopulatingNextRightPointersInEachNodeIi.java`](./Solution0117_PopulatingNextRightPointersInEachNodeIi.java)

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

_Explanation source: [original post](https://leetcode.com/problems/populating-next-right-pointers-in-each-node-ii/solutions/6897946/)_

```java
import java.util.*;

public class Solution0117_PopulatingNextRightPointersInEachNodeIi {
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

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0117_PopulatingNextRightPointersInEachNodeIiTest.java`](../../../../../../test/java/leetcode/trees/lc_0117_populating_next_right_pointers_in_each_node_ii/java/Solution0117_PopulatingNextRightPointersInEachNodeIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
