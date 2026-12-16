<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #968 — Binary Tree Cameras

### *Trees & Tries · Dynamic Programming, Tree, Depth-First Search, Binary Tree, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#968** | 🔴 Hard | Dynamic Programming, Tree, Depth-First Search, Binary Tree, DP on Trees | [`Solution0968_BinaryTreeCameras_Approach1.java`](./Solution0968_BinaryTreeCameras_Approach1.java) · [`Solution0968_BinaryTreeCameras_Approach2.java`](./Solution0968_BinaryTreeCameras_Approach2.java) | [Open Problem](https://leetcode.com/problems/binary-tree-cameras/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a binary tree. We install cameras on the tree nodes where each camera at a node can monitor its parent, itself, and its immediate children.

Return _the minimum number of cameras needed to monitor all nodes of the tree_.

**Example 1:**

![](./images/lc_0968_binary_tree_cameras_img1.png)
    
    
    **Input:** root = [0,0,null,0,0]
    **Output:** 1
    **Explanation:** One camera is enough to monitor all nodes if placed as shown.
    

**Example 2:**

![](./images/lc_0968_binary_tree_cameras_img2.png)
    
    
    **Input:** root = [0,0,null,0,null,0,null,null,0]
    **Output:** 2
    **Explanation:** At least two cameras are needed to monitor all nodes of the tree. The above image shows one of the valid configurations of camera placement.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 1000]`.
  * `Node.val == 0`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0968_BinaryTreeCameras_Approach1.java`](./Solution0968_BinaryTreeCameras_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

One of the first realizations that we can make is that we never need to place a camera on a leaf, since it would always be better to place a camera on the node _above_ a leaf. This should lead us to thinking that we need to start from the bottom of the binary tree and work our way up.

This naturally calls for a **depth first search** (**DFS**) approach with a **recursive** helper function (**dfs**). We can navigate to the lowest part of the tree, then deal with placing cameras on the way back up the recursion stack, using the **return** values to pass information from child to parent.

First, we should consider the different information that will be necessary to pass up to the parent about the child node, and in fact there are only three:
 - Nothing below needs monitoring.
 - A camera was placed below and can monitor the parent.
 - An unmonitored node below needs a camera placed above.

The next challenge is to identify the different scenarios that we\'ll face once we\'ve collected the values (**val**) of the children of the current **node**. Again, there are three scenarios:
 - No child needs monitoring, so hold off on placing a camera and instead **return** a value that indicates that the parent will have to place one.
 - One or more of the chidren need monitoring, so we will have to place a camera here. We\'ll want to **return** a value indicating that the parent will be monitored.
 - One of the children has a camera and the other child either has a camera or doesn\'t need monitoring (otherwise we would trigger the second scenario instead). This tree is fully monitored, but has no monitoring to provide to the parent; it will **return** the same value as a **null** branch.

With all this in mind, we can let the **return** value indicate how we move from one state to another. At each **node** if the combined **val** from below is greater than **2**, then we need to place a camera. If so we should increment our counter (**ans**) before moving on.

One last tricky piece is the **root** node. If the **root** node returns a value indicating that it still needs a camera, we should add **1** to **ans** before we **return** it.

 - _**Time Complexity: O(N)** where N is the number of nodes in the binary tree_
 - _**Space Complexity: O(M)** where M is the maximum depth of the binary tree, which can range up to N, for the recursion stack_

---

**Javascript Code**

The best result for the code below is **84ms / 41.5MB** (beats 93% / 78%).

---

**Python Code**

The best result for the code below is **28ms / 14.4MB** (beats 100% / 97%).

---

**Java Code**

The best result for the code below is **0ms / 38.1MB** (beats 100% / 100%).

---

**C++ Code**

The best result for the code below is **0ms / 21.1MB** (beats 100% / 97%).

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-cameras/solutions/1211695/)_

```java
import java.util.*;

public class Solution0968_BinaryTreeCameras_Approach1 {
    public int minCameraCover(TreeNode root) {
        int[] ans = solve(root);
        return Math.min(ans[1], ans[2]);
    }

    // 0: Strict ST; All nodes below this are covered, but not this one
    // 1: Normal ST; All nodes below and incl this are covered - no camera
    // 2: Placed camera; All nodes below this are covered, plus camera here
    public int[] solve(TreeNode node) {
        if (node == null)
            return new int[]{0, 0, 99999};

        int[] L = solve(node.left);
        int[] R = solve(node.right);
        int mL12 = Math.min(L[1], L[2]);
        int mR12 = Math.min(R[1], R[2]);

        int d0 = L[1] + R[1];
        int d1 = Math.min(L[2] + mR12, R[2] + mL12);
        int d2 = 1 + Math.min(L[0], mL12) + Math.min(R[0], mR12);
        return new int[]{d0, d1, d2};
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0968_BinaryTreeCameras_Approach2.java`](./Solution0968_BinaryTreeCameras_Approach2.java)

```java
import java.util.*;

public class Solution0968_BinaryTreeCameras_Approach2 {
    int ans;
    Set<TreeNode> covered;
    public int minCameraCover(TreeNode root) {
        ans = 0;
        covered = new HashSet();
        covered.add(null);

        dfs(root, null);
        return ans;
    }

    public void dfs(TreeNode node, TreeNode par) {
        if (node != null) {
            dfs(node.left, node);
            dfs(node.right, node);

            if (par == null && !covered.contains(node) ||
                    !covered.contains(node.left) ||
                    !covered.contains(node.right)) {
                ans++;
                covered.add(node);
                covered.add(par);
                covered.add(node.left);
                covered.add(node.right);
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0968_BinaryTreeCameras_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0968_binary_tree_cameras/java/Solution0968_BinaryTreeCameras_Approach1Test.java)
- [`Solution0968_BinaryTreeCameras_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0968_binary_tree_cameras/java/Solution0968_BinaryTreeCameras_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
