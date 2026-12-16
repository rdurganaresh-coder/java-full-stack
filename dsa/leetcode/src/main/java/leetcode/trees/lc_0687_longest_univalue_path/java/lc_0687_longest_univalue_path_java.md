<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #687 — Longest Univalue Path

### *Trees & Tries · Tree, Depth-First Search, Binary Tree, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#687** | 🟡 Medium | Tree, Depth-First Search, Binary Tree, DP on Trees | [`Solution0687_LongestUnivaluePath_Approach1.java`](./Solution0687_LongestUnivaluePath_Approach1.java) · [`Solution0687_LongestUnivaluePath_Approach2.java`](./Solution0687_LongestUnivaluePath_Approach2.java) · [`Solution0687_LongestUnivaluePath_Approach3.java`](./Solution0687_LongestUnivaluePath_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-univalue-path/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _the length of the longest path, where each node in the path has the same value_. This path may or may not pass through the root.

**The length of the path** between two nodes is represented by the number of edges between them.

**Example 1:**

![](./images/lc_0687_longest_univalue_path_img1.jpg)
    
    
    **Input:** root = [5,4,5,1,1,null,5]
    **Output:** 2
    **Explanation:** The shown image shows that the longest path of the same value (i.e. 5).
    

**Example 2:**

![](./images/lc_0687_longest_univalue_path_img2.jpg)
    
    
    **Input:** root = [1,4,5,4,4,null,5]
    **Output:** 2
    **Explanation:** The shown image shows that the longest path of the same value (i.e. 4).
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 10^4]`.
  * `-1000 <= Node.val <= 1000`
  * The depth of the tree will not exceed `1000`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0687_LongestUnivaluePath_Approach1.java`](./Solution0687_LongestUnivaluePath_Approach1.java)

```java
import java.util.*;

// Returns the length of the longest path (number of nodes) under the root
// that have the value same as the root. The path could either be
// on the left or right child of the root. The length includes the root as well.
public class Solution0687_LongestUnivaluePath_Approach1 {
    int ans;

    int solve(TreeNode root, int parent) {
        if (root == null) {
            return 0;
        }

        //The longest univalue path will cover nodes on both sides of the root.
        int left = solve(root.left, root.val);
        int right = solve(root.right, root.val);

        //The longest univalue path will cover nodes on both sides of the root.
        ans = Math.max(ans, left + right);

        // The number of nodes will be zero if the root value isn't equal to the root.
        // Otherwise return the max of left and right nodes plus one for the root itself.
        return root.val == parent ? Math.max(left, right) + 1 : 0;
    }

    public int longestUnivaluePath(TreeNode root) {
        // Use -1 for the parent value for the tree root node.
        solve(root, -1);

        return ans;
    }
}
```

### 💡 Approach 2: [Beats 95.43% 🔥] | Beginner Friendly Solution 🚀 | Java, Python, C++, JavaScript — [`Solution0687_LongestUnivaluePath_Approach2.java`](./Solution0687_LongestUnivaluePath_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

To find the **longest path where every node has the same value**, the key is to explore every node and check if its left and right children match its value. If yes, we can extend the path. This is very similar to the diameter of a tree but only allows the path to continue if node values match.

---

**🪜 Approach**

* Traverse the tree in postorder (DFS).
* For each node, calculate the longest same-value path in its left and right subtrees.
* If the child matches the node’s value, include it in the path (extend the arrow).
* The longest path through a node is `leftArrow + rightArrow + 1`, update the global max.
* At the end, return `max - 1` since the path length is in terms of edges, not nodes.

---

**⏱️ Complexity**

* **Time complexity:** $O(n)$ — We visit each node once.
* **Space complexity:** $O(h)$ — Call stack space in recursion (height of the tree).

---

---

**✅ Code**

_Explanation source: [original post](https://leetcode.com/problems/longest-univalue-path/solutions/6969205/)_

```java
import java.util.*;

public class Solution0687_LongestUnivaluePath_Approach2 {
    int max = 0;
    public int longestUnivaluePath(TreeNode root) {
        maxPath(root);
        return max > 0 ? max - 1 : 0;
    }

    int maxPath(TreeNode node) {
        if (node == null) return 0;

        int left = maxPath(node.left);
        int right = maxPath(node.right);

        int leftArrow = 0, rightArrow = 0;

        if (node.left != null && node.left.val == node.val) {
            leftArrow = left;
        }
        if (node.right != null && node.right.val == node.val) {
            rightArrow = right;
        }

        max = Math.max(max, leftArrow + rightArrow + 1);
        return Math.max(leftArrow, rightArrow) + 1;
    }
}
```

### 💡 Approach 3: Unique Approach Beats 100% | Brute Force && DFS | [Cpp/Java/Python] — [`Solution0687_LongestUnivaluePath_Approach3.java`](./Solution0687_LongestUnivaluePath_Approach3.java)

#### 📝 Explanation

**Approach 1: Brute Force**

**Intuition**

Try every node as the center of the univalue path.

For each node:

* Find the longest same-value chain in the left subtree.
* Find the longest same-value chain in the right subtree.
* The longest path passing through that node is:

`left + right`

Update the answer and repeat this process for all nodes.

The drawback is that the same subtree gets traversed many times.

**Approach**

1. Visit every node.
2. For the current node, compute the longest matching chain in the left subtree.
3. Compute the longest matching chain in the right subtree.
4. Update the answer with `left + right`.
5. Continue for all nodes.

**Complexity**

* Time Complexity: **O(n²)**
* Space Complexity: **O(h)**

where `h` is the height of the tree.

**Approach 2: Optimal DFS**

**Intuition**

Instead of starting from every node, think from the bottom.

For every node, return the longest same-value path that can be extended to its parent.

Then we only need to handle a few cases:

* Both children match the current node.
* Only left child matches.
* Only right child matches.
* Neither child matches.

This allows us to compute the answer in a single DFS traversal.

**Approach**

Let DFS return:

* Current node value
* Longest matching path that can be extended upward

For each node:

**Both children match**

Use both sides to update the answer.

Return only the longer side to the parent.

**Only left child matches**

Extend the left path by 1.

**Only right child matches**

Extend the right path by 1.

**Neither matches**

Return 0.

**Complexity**

* Time Complexity: **O(n)**
* Space Complexity: **O(h)**

where `h` is the height of the tree.

**DO UPVOTE AND SHARE IF YOU UNDERSTOOD THE SOLUTION !!❤️**

_Explanation source: [original post](https://leetcode.com/problems/longest-univalue-path/solutions/8356009/)_

```java
import java.util.*;

public class Solution0687_LongestUnivaluePath_Approach3 {
    int maxi = 0;

    private int pathLen(TreeNode root, int val) {
        if (root == null || root.val != val) return 0;

        return 1 + Math.max(
            pathLen(root.left, val),
            pathLen(root.right, val)
        );
    }

    private void dfs(TreeNode root) {
        if (root == null) return;

        int left = pathLen(root.left, root.val);
        int right = pathLen(root.right, root.val);

        maxi = Math.max(maxi, left + right);

        dfs(root.left);
        dfs(root.right);
    }

    public int longestUnivaluePath(TreeNode root) {
        dfs(root);
        return maxi;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0687_LongestUnivaluePath_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0687_longest_univalue_path/java/Solution0687_LongestUnivaluePath_Approach1Test.java)
- [`Solution0687_LongestUnivaluePath_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0687_longest_univalue_path/java/Solution0687_LongestUnivaluePath_Approach2Test.java)
- [`Solution0687_LongestUnivaluePath_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0687_longest_univalue_path/java/Solution0687_LongestUnivaluePath_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
