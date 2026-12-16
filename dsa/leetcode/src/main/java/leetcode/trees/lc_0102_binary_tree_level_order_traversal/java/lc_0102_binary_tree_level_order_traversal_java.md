<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #102 — Binary Tree Level Order Traversal

### *Trees & Tries · Tree, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#102** | 🟡 Medium | Tree, Breadth-First Search, Binary Tree | [`Solution0102_BinaryTreeLevelOrderTraversal_Approach1.java`](./Solution0102_BinaryTreeLevelOrderTraversal_Approach1.java) · [`Solution0102_BinaryTreeLevelOrderTraversal_Approach2.java`](./Solution0102_BinaryTreeLevelOrderTraversal_Approach2.java) | [Open Problem](https://leetcode.com/problems/binary-tree-level-order-traversal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _the level order traversal of its nodes' values_. (i.e., from left to right, level by level).

**Example 1:**

![](./images/lc_0102_binary_tree_level_order_traversal_img1.jpg)
    
    
    **Input:** root = [3,9,20,null,null,15,7]
    **Output:** [[3],[9,20],[15,7]]
    

**Example 2:**
    
    
    **Input:** root = [1]
    **Output:** [[1]]
    

**Example 3:**
    
    
    **Input:** root = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 2000]`.
  * `-1000 <= Node.val <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: beats 100% || two solutions DFS and BFS  || simply explained — [`Solution0102_BinaryTreeLevelOrderTraversal_Approach1.java`](./Solution0102_BinaryTreeLevelOrderTraversal_Approach1.java)

#### 📝 Explanation

**Approach 1 - using queue for Breadth-First Search**

- beats 90%
- create a queue which will maintian the nodes of previous level
- initially push root into the queue
- previous level size n = q.size(), now for every TreeNode
    -  make new row array list
    -  remove the node from front
    -  add front node.value in ans
    -  add front's left to queue if not null
    -  and front's right to the queue if not null
    -  push row array into ans list

**Complexity**

- Time complexity:
$$O(n)$$

- Space complexity:
$$O(n)$$

**Approach 2 - using recursive way Depth-First Search beats 100%**

- create a helper funtion which passes level and ans array
- for current level, if level == ans.length , it means this is first time we are visiting this level, add new arraylist in ans
- now get the arraylist of curr level from ans and add root.val into it
- make recursive call for left by incrementing the level
- similarly, make a recursive call to right

**Complexity**

- Time complexity:
$$O(n)$$

- Space complexity:
$$O(h)$$ - height of tree, in worst case O(n)

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-level-order-traversal/solutions/6978266/)_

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

//Approach 1 - Level Order Traversal using Queue , standart BFS
public class Solution0102_BinaryTreeLevelOrderTraversal_Approach1 {
    public List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        if (root == null) return ans;
        q.offer(root);
        while (!q.isEmpty()){
            List<Integer> row = new ArrayList<>();
            int n = q.size();
            for (int i =0; i< n ; i++){
                TreeNode front = q.poll();
                row.add(front.val);
                if (front.left != null) q.offer(front.left);
                if (front.right != null) q.offer(front.right);
            }
            ans.add(row);
        }
        return ans;
    }
}

//Approach 2 - Level Order Traversal using DFS (recursion)
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        helper(root, 0, ans);
        return ans;
    }

    void helper(TreeNode root, int level, List<List<Integer>> ans){
        if (root == null) return;
        //add new array if not present
        if (level == ans.size()){
            ans.add(new ArrayList<>());
        }
        //add curr val
        ans.get(level).add(root.val);

        helper(root.left, level + 1 , ans);
        helper(root.right, level+1 , ans);

    }
    
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0102_BinaryTreeLevelOrderTraversal_Approach2.java`](./Solution0102_BinaryTreeLevelOrderTraversal_Approach2.java)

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
public class Solution0102_BinaryTreeLevelOrderTraversal_Approach2 {

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();

        if (root == null) return res;

        queue.add(root);
        while (!queue.isEmpty()) {
            int len = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < len; i++) {
                TreeNode curr = queue.poll();
                level.add(curr.val);
                if (curr.left != null) {
                    queue.add(curr.left);
                }
                if (curr.right != null) {
                    queue.add(curr.right);
                }
            }
            res.add(level);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0102_BinaryTreeLevelOrderTraversal_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0102_binary_tree_level_order_traversal/java/Solution0102_BinaryTreeLevelOrderTraversal_Approach1Test.java)
- [`Solution0102_BinaryTreeLevelOrderTraversal_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0102_binary_tree_level_order_traversal/java/Solution0102_BinaryTreeLevelOrderTraversal_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
