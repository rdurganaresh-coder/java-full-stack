<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #513 — Find Bottom Left Tree Value

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#513** | 🟡 Medium | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0513_FindBottomLeftTreeValue_Approach1.java`](./Solution0513_FindBottomLeftTreeValue_Approach1.java) · [`Solution0513_FindBottomLeftTreeValue_Approach2.java`](./Solution0513_FindBottomLeftTreeValue_Approach2.java) · [`Solution0513_FindBottomLeftTreeValue_Approach3.java`](./Solution0513_FindBottomLeftTreeValue_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-bottom-left-tree-value/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a binary tree.

Return the **leftmost** value in the **last** row of the tree.

**Example 1:**

![](./images/lc_0513_find_bottom_left_tree_value_img1.jpg)
    
    
    **Input:** root = [2,1,3]
    **Output:** 1
    **Explanation:** The last row is [1,3], so the leftmost value is 1.
    

**Example 2:**

![](./images/lc_0513_find_bottom_left_tree_value_img2.jpg)
    
    
    **Input:** root = [1,2,3,4,null,5,6,null,null,7]
    **Output:** 7
    **Explanation:** The last row contains only the node 7.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `-2^31 <= Node.val <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0513_FindBottomLeftTreeValue_Approach1.java`](./Solution0513_FindBottomLeftTreeValue_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Method 1**
**Explanation**

The code finds the leftmost value of the bottom row in a binary tree using a breadth-first search (BFS) approach.

1. Declare an integer variable \'last\' to store the leftmost value.
2. Initialize a queue \'q\' of TreeNode pointers and push the root node into the queue.
3. While the queue is not empty:
   a. Get the size of the queue to determine the number of elements at the current level.
   b. Iterate through each element at the current level:
      i. Pop the element from the queue and store it in \'curr\'.
      ii. If it\'s the first element at the current level (i == 0), update \'last\' with the value of the current node (curr->val).
      iii. Push the left and right child nodes of \'curr\' into the queue.
   c. Move to the next level.

**Time Complexity: O(N)**
**Space Complexity: O(w)**   `w is the maximum width of the tree`
**C++**

**Python**

**Java**

**Method 2**
**Explanation**

The code recursively finds the value of the bottom-left node in a binary tree, tracking the current depth and leftmost value at each level.
1. Parameters: Accepts `root` (current node) and `currD` (current depth) as parameters.
2. Base Case: Checks if the current node (`root`) is NULL. Returns from the function if the node is NULL.
3. Depth Update: Checks if the current depth (`currD`) is greater than the previous maximum depth. If true, updates both `depth` and `left` variables with values corresponding to the new level.
4. Recursive Calls: Regardless of depth updates, recursively calls the function on both left and right subtrees. Increments `currD` by 1 for each recursive call.
5. Result: After all recursive calls finish, returns the leftmost value (`left`) and its level (`depth`).

**Time Complexity: O(N)**
**Space Complexity: O(w)**   `w is the maximum width of the tree`
**C++**

**Python**

**Java**

_Explanation source: [original post](https://leetcode.com/problems/find-bottom-left-tree-value/solutions/4791990/)_

```java
import java.util.*;

public class Solution0513_FindBottomLeftTreeValue_Approach1 {
    private int maxDepth;
    private int bottomLeftValue;

    public int findBottomLeftValue(TreeNode root) {
        maxDepth = -1;
        bottomLeftValue = 0;
        dfs(root, 0);
        return bottomLeftValue;
    }

    private void dfs(TreeNode current, int depth) {
        if (current == null) {
            return;
        }
        if (depth > maxDepth) {  // If true, we discovered a new level
            maxDepth = depth;
            bottomLeftValue = current.val;
        }
        dfs(current.left, depth + 1);
        dfs(current.right, depth + 1);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0513_FindBottomLeftTreeValue_Approach2.java`](./Solution0513_FindBottomLeftTreeValue_Approach2.java)

```java
import java.util.*;

public class Solution0513_FindBottomLeftTreeValue_Approach2 {
    public int findBottomLeftValue(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        TreeNode current = root;
        queue.add(current);

        while (!queue.isEmpty()) {
            current = queue.poll();
            if (current.right != null) {
                queue.add(current.right);
            }
            if (current.left != null) {
                queue.add(current.left);
            }
        }
        return current.val;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0513_FindBottomLeftTreeValue_Approach3.java`](./Solution0513_FindBottomLeftTreeValue_Approach3.java)

```java
import java.util.*;

public class Solution0513_FindBottomLeftTreeValue_Approach3 {
    
    static class pair {
        TreeNode node;
        int level;
        pair(TreeNode node, int level) {
            this.node = node;
            this.level = level;
        }
    }
    
    public static int findBottomLeftValue(TreeNode root) {
        Queue<pair> q = new ArrayDeque<>();
        q.add(new pair(root, 0));
        pair ans = new pair(root, 0);
        while (!q.isEmpty()) {
            pair current = q.poll();
            TreeNode currentNode = current.node;
            int currentLevel = current.level;
            if (currentNode.left != null) q.add(new pair(currentNode.left, currentLevel + 1));
            if (currentNode.right != null) q.add(new pair(currentNode.right, currentLevel + 1));
            if (ans.level < currentLevel) ans = current;
        }
        return ans.node.val;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0513_FindBottomLeftTreeValue_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0513_find_bottom_left_tree_value/java/Solution0513_FindBottomLeftTreeValue_Approach1Test.java)
- [`Solution0513_FindBottomLeftTreeValue_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0513_find_bottom_left_tree_value/java/Solution0513_FindBottomLeftTreeValue_Approach2Test.java)
- [`Solution0513_FindBottomLeftTreeValue_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0513_find_bottom_left_tree_value/java/Solution0513_FindBottomLeftTreeValue_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
