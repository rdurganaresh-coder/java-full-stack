<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #103 — Binary Tree Zigzag Level Order Traversal

### *Trees & Tries · Tree, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#103** | 🟡 Medium | Tree, Breadth-First Search, Binary Tree | [`Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach1.java`](./Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach1.java) · [`Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach2.java`](./Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach2.java) | [Open Problem](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _the zigzag level order traversal of its nodes' values_. (i.e., from left to right, then right to left for the next level and alternate between).

**Example 1:**

![](./images/lc_0103_binary_tree_zigzag_level_order_traversal_img1.jpg)
    
    
    **Input:** root = [3,9,20,null,null,15,7]
    **Output:** [[3],[20,9],[15,7]]
    

**Example 2:**
    
    
    **Input:** root = [1]
    **Output:** [[1]]
    

**Example 3:**
    
    
    **Input:** root = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 2000]`.
  * `-100 <= Node.val <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: [Beats 100%🔥] | Using BFS and Deque🌲| Java, Python, C++, JavaScript — [`Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach1.java`](./Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

To perform a zigzag level order traversal of a binary tree, we alternate between left-to-right and right-to-left processing at each level.
Using a **deque** (double-ended queue) allows efficient popping and pushing from both ends to handle the direction change naturally.

---

**🛠️ Approach**

- Use a deque to store nodes of each level.
- Use a boolean flag `reverse` to toggle direction.
- If `reverse == false`:
  - Poll nodes from the **front** of deque, add their children **left → right** to the **back**.
- If `reverse == true`:
  - Poll nodes from the **back**, add their children **right → left** to the **front**.
- Toggle `reverse` after each level.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$
- **Space Complexity:** $$O(n)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/solutions/6896289/)_

```java
import java.util.*;

public class Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach1 {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;

        Deque<TreeNode> q = new LinkedList<>();
        q.addFirst(root);
        boolean reverse = false;

        while (!q.isEmpty()) {
            List<Integer> current = new ArrayList<>();
            int level = q.size();

            for (int i = 0; i < level; i++) {
                if (!reverse) {
                    TreeNode curr = q.pollFirst();
                    current.add(curr.val);
                    if (curr.left != null) q.addLast(curr.left);
                    if (curr.right != null) q.addLast(curr.right);
                } else {
                    TreeNode curr = q.pollLast();
                    current.add(curr.val);
                    if (curr.right != null) q.addFirst(curr.right);
                    if (curr.left != null) q.addFirst(curr.left);
                }
            }

            res.add(current);
            reverse = !reverse;
        }

        return res;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach2.java`](./Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach2.java)

```java
import java.util.*;

public class Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach2 {
    boolean reverse = false; // flag to detrmine the direction left or right
    List<List<Integer>> sol = new ArrayList<List<Integer>>();
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        if(root == null){return sol;}
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while( !queue.isEmpty()){  
            List<Integer> temp = new ArrayList<Integer>();
            int size =queue.size();
            for(int i=0; i < size; i++){
                TreeNode node = queue.poll();
                temp.add(node.val);
                if(node.left != null){
                    queue.add(node.left);
                }
                if(node.right != null){
                    queue.add(node.right);
                }
            }
            if(reverse){
                Collections.reverse(temp);
            }
            reverse = !reverse;
            sol.add(temp);
        }
        return sol;
    }

}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0103_binary_tree_zigzag_level_order_traversal/java/Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach1Test.java)
- [`Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0103_binary_tree_zigzag_level_order_traversal/java/Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
