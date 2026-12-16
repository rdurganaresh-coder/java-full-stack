[← Back to Trees & Tries](../../README.md)

# 🧩 #116 — Populating Next Right Pointers in Each Node (Python)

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

![](../java/images/lc_0116_populating_next_right_pointers_in_each_node_img1.png)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution0116_PopulatingNextRightPointersInEachNode_Approach1_test.py`](../../../../../../test/python/trees/lc_0116_populating_next_right_pointers_in_each_node/Solution0116_PopulatingNextRightPointersInEachNode_Approach1_test.py) · [`Solution0116_PopulatingNextRightPointersInEachNode_Approach2_test.py`](../../../../../../test/python/trees/lc_0116_populating_next_right_pointers_in_each_node/Solution0116_PopulatingNextRightPointersInEachNode_Approach2_test.py)

### 🐍 Python 1: [BFS🔥] | Easiest Explanation and Cod🌲| Java, Python, C++, JavaScript — [`Solution0116_PopulatingNextRightPointersInEachNode_Approach1.py`](./Solution0116_PopulatingNextRightPointersInEachNode_Approach1.py)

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

```python
class Solution0116_PopulatingNextRightPointersInEachNode_Approach1:
    def connect(self, root: 'Node') -> 'Node':
        if not root:
            return root

        from collections import deque
        q = deque([root])

        while q:
            size = len(q)
            for i in range(size):
                node = q.popleft()
                if i < size - 1:
                    node.next = q[0]
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)

        return root
```

### 🐍 Python 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏 — [`Solution0116_PopulatingNextRightPointersInEachNode_Approach2.py`](./Solution0116_PopulatingNextRightPointersInEachNode_Approach2.py)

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

```python
# Definition for a Node.
class Node:
    def __init__(self, val=0, left=None, right=None, next=None):
        self.val = val
        self.left = left
        self.right = right
        self.next = next

class Solution0116_PopulatingNextRightPointersInEachNode_Approach2:
    def connect(self, root: 'Node') -> 'Node':
        if not root:
            return None

        leftMost = root

        while leftMost.left:
            currNode = leftMost

            while currNode:
                currNode.left.next = currNode.right
                if currNode.next:
                    currNode.right.next = currNode.next.left
                currNode = currNode.next

            leftMost = leftMost.left

        return root
```
