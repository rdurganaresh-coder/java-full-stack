<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #919 — Complete Binary Tree Inserter

### *Trees & Tries · Tree, Breadth-First Search, Design, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#919** | 🟡 Medium | Tree, Breadth-First Search, Design, Binary Tree | [`Solution0919_CompleteBinaryTreeInserter_Approach1.java`](./Solution0919_CompleteBinaryTreeInserter_Approach1.java) · [`Solution0919_CompleteBinaryTreeInserter_Approach2.java`](./Solution0919_CompleteBinaryTreeInserter_Approach2.java) · [`Solution0919_CompleteBinaryTreeInserter_Approach3.java`](./Solution0919_CompleteBinaryTreeInserter_Approach3.java) | [Open Problem](https://leetcode.com/problems/complete-binary-tree-inserter/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **complete binary tree** is a binary tree in which every level, except possibly the last, is completely filled, and all nodes are as far left as possible.

Design an algorithm to insert a new node to a complete binary tree keeping it complete after the insertion.

Implement the `CBTInserter` class:

  * `CBTInserter(TreeNode root)` Initializes the data structure with the `root` of the complete binary tree.
  * `int insert(int v)` Inserts a `TreeNode` into the tree with value `Node.val == val` so that the tree remains complete, and returns the value of the parent of the inserted `TreeNode`.
  * `TreeNode get_root()` Returns the root node of the tree.



**Example 1:**

![](./images/lc_0919_complete_binary_tree_inserter_img1.jpg)
    
    
    **Input**
    ["CBTInserter", "insert", "insert", "get_root"]
    [[[1, 2]], [3], [4], []]
    **Output**
    [null, 1, 2, [1, 2, 3, 4]]
    
    **Explanation**
    CBTInserter cBTInserter = new CBTInserter([1, 2]);
    cBTInserter.insert(3);  // return 1
    cBTInserter.insert(4);  // return 2
    cBTInserter.get_root(); // return [1, 2, 3, 4]
    

**Constraints:**

  * The number of nodes in the tree will be in the range `[1, 1000]`.
  * `0 <= Node.val <= 5000`
  * `root` is a complete binary tree.
  * `0 <= val <= 5000`
  * At most `10^4` calls will be made to `insert` and `get_root`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0919_CompleteBinaryTreeInserter_Approach1.java`](./Solution0919_CompleteBinaryTreeInserter_Approach1.java)

```java
import java.util.*;

public class Solution0919_CompleteBinaryTreeInserter_Approach1 {
    class CBTInserter {
        TreeNode root;
        Deque<TreeNode> deque;
        public CBTInserter(TreeNode root) {
            this.root = root;
            deque = new LinkedList();
            Queue<TreeNode> queue = new LinkedList();
            queue.offer(root);
    
            // BFS to populate deque
            while (!queue.isEmpty()) {
                TreeNode node = queue.poll();
                if (node.left == null || node.right == null)
                    deque.offerLast(node);
                if (node.left != null)
                    queue.offer(node.left);
                if (node.right != null)
                    queue.offer(node.right);
            }
        }
    
        public int insert(int v) {
            TreeNode node = deque.peekFirst();
            deque.offerLast(new TreeNode(v));
            if (node.left == null)
                node.left = deque.peekLast();
            else {
                node.right = deque.peekLast();
                deque.pollFirst();
            }
    
            return node.val;
        }
    
        public TreeNode get_root() {
            return root;
        }
    }
}
```

### 💡 Approach 2: BFS-Based Implementation | Efficient O(1) Insertion — [`Solution0919_CompleteBinaryTreeInserter_Approach2.java`](./Solution0919_CompleteBinaryTreeInserter_Approach2.java)

#### 📝 Explanation

**Intuition**

The goal is to efficiently insert nodes into a **Complete Binary Tree (CBT)** while maintaining its structure — meaning that all levels are completely filled except possibly the last, which is filled from left to right.
To achieve this, we maintain a queue (`q`) that always tracks nodes that are **not yet full** (i.e., they have at least one missing child).

**Approach**

1. **Initialization:**
   - Perform a **level-order traversal (BFS)** from the root.
   - Add every node that has **either a missing left or right child** into a queue (`q`).
   - This ensures that the queue always contains potential parent nodes for new insertions.

2. **Insertion Logic:**
   - For each new node:
     - Check the front of the queue (this is the current node that needs a child).
     - If its left child is `null`, insert the new node there.
     - Otherwise, insert it as the right child and **remove** the current node from the queue (since it’s now full).
   - Finally, add the new node to the queue since it might receive children later.

3. **Get Root:**
   - Simply return the stored `root` reference.

This structure allows O(1) amortized insertions because we directly know where the next node should be inserted.

**🔗 Join the DSA Group**

Guys, you can join the group for any doubts and connect with other coders.
Discuss problems, share solutions, and grow together.

👉 [Join the WhatsApp Group Now](https://chat.whatsapp.com/Bq2L17JF1cdDsYv1LYCXMH)

**💻 Code**

**🧪 Complexity**

- **Time Complexity:**
  - Constructor: O(N) — BFS traversal through all nodes.
  - `insert()`: O(1) amortized — direct access to the next insertion point.
  - `get_root()`: O(1).

- **Space Complexity:** O(N) — for storing nodes in the queue and BFS traversal.

_Explanation source: [original post](https://leetcode.com/problems/complete-binary-tree-inserter/solutions/7328531/)_

```java
import java.util.*;

public class Solution0919_CompleteBinaryTreeInserter_Approach2 {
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
    class CBTInserter {
    
        Queue<TreeNode> q;
        TreeNode root;
    
        public CBTInserter(TreeNode root) {
            this.q = new LinkedList<>();
            this.root = root;
            Queue<TreeNode> bfs = new LinkedList<>();
            bfs.add(root);
    
            while (!bfs.isEmpty()) {
                TreeNode curr = bfs.poll();
                if (curr.left == null || curr.right == null) {
                    q.add(curr);
                }
                if (curr.left != null) bfs.add(curr.left);
                if (curr.right != null) bfs.add(curr.right);
            }
        }
        
        public int insert(int val) {
            TreeNode newNode = new TreeNode(val);
            TreeNode curr = q.peek();
    
            if (curr.left == null) {
                curr.left = newNode;
            } else {
                curr.right = newNode;
                q.poll();
            }
    
            q.add(newNode);
            return curr.val;
        }
        
        public TreeNode get_root() {
            return root;
        }
    }
    
    /**
     * Your CBTInserter object will be instantiated and called as such:
     * CBTInserter obj = new CBTInserter(root);
     * int param_1 = obj.insert(val);
     * TreeNode param_2 = obj.get_root();
     */
}
```

### 💡 Approach 3: ⬆️↙️↘️BFS(root,left,right) | simple | easy — [`Solution0919_CompleteBinaryTreeInserter_Approach3.java`](./Solution0919_CompleteBinaryTreeInserter_Approach3.java)

#### 📝 Explanation

**Intuition✅**

<!-- Describe your first thoughts on how to solve this problem. -->
    1. traversed with BFS
    2. check state of (Root,Left,Right) are they capable to hold the inserted element no then
    3. follow this same process for the left.subtree & then the right.subtree.
----
**Approach✅**

<!-- Describe your approach to solving the problem. -->
    1. BFS traversing
    2. (Root,Left,Right)
    3. inserting node at proper location
    4. returning parents value;
---
**Complexity✅**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    TC : o(n)
---
    1. `CBTInserter` : O(1)
    2. `get_root` : O(1)
    3. `insert` :
    4. `while(!queue.isEmpty()){`` : O(w)`
    5.  if 1 : O(noOfChild) then O(w) : O(totalOfChild) ==> `O(w + n)` : O(n)
---
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    SC : O(n)
1. although iterative traversing happens for overall O(w + n) but but
2. each element does gets inserted only onces in the queue.
3. duplication of any node not possible here.
---
**Code✅**

_Explanation source: [original post](https://leetcode.com/problems/complete-binary-tree-inserter/solutions/7160646/)_

```java
import java.util.*;

public class Solution0919_CompleteBinaryTreeInserter_Approach3 {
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
    class CBTInserter {
        TreeNode parent;
        public CBTInserter(TreeNode root) {
           parent = root;
        }
        
        public int insert(int val) {
            TreeNode root = parent;
            Queue<TreeNode> queue = new LinkedList<>();
    
            queue.offer(root);
            TreeNode newNode = new TreeNode(val);
            while(!queue.isEmpty()){
                int size = queue.size();
    
                for(int i =0;i<size;i++){
                    TreeNode temp = queue.poll();
                    if(temp == null){
                        temp = newNode;
                        return temp.val;
                    }else if(temp.left == null){
                        temp.left = newNode;
                        return temp.val;
                    }else if(temp.right == null){
                        temp.right = newNode;
                        return temp.val;
                    }else
                    {
                        queue.offer(temp.left);
                        queue.offer(temp.right);
                    }
                }
            }
            return -1;
        }
        
        public TreeNode get_root() {
            return parent;
        }
    }
    
    /**
     * Your CBTInserter object will be instantiated and called as such:
     * CBTInserter obj = new CBTInserter(root);
     * int param_1 = obj.insert(val);
     * TreeNode param_2 = obj.get_root();
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0919_CompleteBinaryTreeInserter_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0919_complete_binary_tree_inserter/java/Solution0919_CompleteBinaryTreeInserter_Approach1Test.java)
- [`Solution0919_CompleteBinaryTreeInserter_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0919_complete_binary_tree_inserter/java/Solution0919_CompleteBinaryTreeInserter_Approach2Test.java)
- [`Solution0919_CompleteBinaryTreeInserter_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0919_complete_binary_tree_inserter/java/Solution0919_CompleteBinaryTreeInserter_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
