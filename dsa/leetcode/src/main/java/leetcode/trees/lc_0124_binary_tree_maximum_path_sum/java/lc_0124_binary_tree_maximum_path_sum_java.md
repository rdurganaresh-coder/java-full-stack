<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #124 — Binary Tree Maximum Path Sum

### *Trees & Tries · Dynamic Programming, Tree, Depth-First Search, Binary Tree, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#124** | 🔴 Hard | Dynamic Programming, Tree, Depth-First Search, Binary Tree, DP on Trees | [`Solution0124_BinaryTreeMaximumPathSum_Approach1.java`](./Solution0124_BinaryTreeMaximumPathSum_Approach1.java) · [`Solution0124_BinaryTreeMaximumPathSum_Approach2.java`](./Solution0124_BinaryTreeMaximumPathSum_Approach2.java) · [`Solution0124_BinaryTreeMaximumPathSum_Approach3.java`](./Solution0124_BinaryTreeMaximumPathSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/binary-tree-maximum-path-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **path** in a binary tree is a sequence of nodes where each pair of adjacent nodes in the sequence has an edge connecting them. A node can only appear in the sequence **at most once**. Note that the path does not need to pass through the root.

The **path sum** of a path is the sum of the node's values in the path.

Given the `root` of a binary tree, return _the maximum**path sum** of any **non-empty** path_.

**Example 1:**

![](./images/lc_0124_binary_tree_maximum_path_sum_img1.jpg)
    
    
    **Input:** root = [1,2,3]
    **Output:** 6
    **Explanation:** The optimal path is 2 -> 1 -> 3 with a path sum of 2 + 1 + 3 = 6.
    

**Example 2:**

![](./images/lc_0124_binary_tree_maximum_path_sum_img2.jpg)
    
    
    **Input:** root = [-10,9,20,null,null,15,7]
    **Output:** 42
    **Explanation:** The optimal path is 15 -> 20 -> 7 with a path sum of 15 + 20 + 7 = 42.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 3 * 10^4]`.
  * `-1000 <= Node.val <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Need to understand what path is exactly! — [`Solution0124_BinaryTreeMaximumPathSum_Approach1.java`](./Solution0124_BinaryTreeMaximumPathSum_Approach1.java)

#### 📝 Explanation

**Intuition**

We need to understand whta path is.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

Understanding the concept of a path correctly is crucial for solving this problem.

- A path does not need to pass through the root node.
- A path can include each node at most once.

The key point to focus on is the second one: "A path can include each node at most once."

From this, do you notice anything important?

What I realized is that in a single path, **there is only one opportunity to split into both left and right subtrees.**

The reason is that if a path splits into both left and right subtrees more than once, the same node would appear twice, which is not allowed.

For examale,

We split the path from `1`. Let's continue.

That is invalid because `3` appeared twice. And `3 → 4 → 3 → 5` part if the second left and right split.

In this case, these are valid paths.

But maximum sum path should be

Since we need to compare different starting points for the maximum path sum, we must consider both cases:

- When a node acts as a split point, including both left and right subtrees.

- When the path continues only through the left or right subtree.

**What if we find negative number?**

One more important thing is that how do you handle negative number because negative number will not lead to maxinum path sum. Total `1` is the maxinum path sum which is only root node.

My strategy is to put `0` when we find negative number, so that negative numbers will never affect maxinum sum.

In the solution code, we compare total of left(or right) subtree with `0`. If total of the subtree is negative, we take `0`.

---

---

**Complexity**

Based on Python. Other might be different.

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**1. Initialize `res` to `root.val`**

- `res` stores the maximum path sum found so far.
- It is initially set to the root node’s value, ensuring that at least one node is considered in the sum.

---

**2. Define a Helper Function `dfs(node)` for Depth-First Search**

- This function performs a **postorder traversal** (left → right → root).
- It calculates the **maximum path sum for each subtree** and updates `res` with the highest possible value.

---

**3. Use `nonlocal` to Access `res` Inside `dfs`**

- Since `res` is defined outside `dfs`, using `nonlocal` allows modification inside the function.

---

**4. Base Case: Return 0 for `None` Nodes**

- If `node` is `None`, return `0` because an empty subtree contributes nothing to the sum.

---

**5. Compute Maximum Path Sum for Left and Right Subtrees**

- Recursively compute the maximum path sum for **left** and **right** subtrees.
- Use `max(0, dfs(node.left))` to ignore negative sums (if a subtree has a negative sum, it’s better not to include it).

---

**6. Update the Global Maximum Path Sum**

- This considers the case where the current node **acts as a bridge** (splitting into left and right).
- The total sum in this case is: `left_sum + right_sum + node.val`
- `res` is updated to store the highest sum encountered so far.

---

**7. Return the Maximum Path Sum Without Splitting**

- A valid path **must be a single path** (it cannot split into left and right at different levels).
- The return value ensures we choose **either** the left or the right subtree (whichever has the larger sum), plus the current node’s value.

---

**8. Start DFS from the Root and Return `res`**

- Calls `dfs(root)`, which calculates the maximum path sum recursively.
- The final result is stored in `res`, which is returned.

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-maximum-path-sum/solutions/6601001/)_

```java
import java.util.*;

public class Solution0124_BinaryTreeMaximumPathSum_Approach1 {
    public int maxPathSum(TreeNode root) {
        int[] res = { root.val };
        dfs(root, res);
        return res[0];
    }

    private int dfs(TreeNode node, int[] res) {
        if (node == null) {
            return 0;
        }

        // Recursively compute the maximum sum of the left and right subtree paths.
        int leftSum = Math.max(0, dfs(node.left, res));
        int rightSum = Math.max(0, dfs(node.right, res));

        // Update the maximum path sum encountered so far (with split).
        res[0] = Math.max(res[0], leftSum + rightSum + node.val);

        // Return the maximum sum of the path (without split).
        return Math.max(leftSum, rightSum) + node.val;
    }    
}
```

### 💡 Approach 2: [Beats 100%🔥] | Hard problem made Easy🚀 | Java, C++, Python, JavaScript — [`Solution0124_BinaryTreeMaximumPathSum_Approach2.java`](./Solution0124_BinaryTreeMaximumPathSum_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

To find the **maximum path sum** in a binary tree, we must consider **any path**, not just from root to leaf. This includes paths that may start and end at **any node**, as long as the path moves only **downward** (parent → child).
We need to evaluate the best path that includes each node as the **highest point (peak)** of the path. This means computing the sum of the node + max path on left + max path on right.

---

**⚙️ Approach**

* Perform **postorder DFS traversal**.
* At each node:

  * Recursively compute the max gain from the left and right children.
  * Ignore negative gains (treat them as 0).
  * Update the **global max (`ans`)** with the path going through this node: `node.val + leftGain + rightGain`.
  * Return to the parent: `node.val + max(leftGain, rightGain)` since parent can only continue on one side.

---

**📊 Complexity**

* **Time complexity:** $O(n)$ where *n* is the number of nodes.
* **Space complexity:** $O(h)$ recursion stack, where *h* is the height of the tree.

---

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-maximum-path-sum/solutions/6966589/)_

```java
import java.util.*;

public class Solution0124_BinaryTreeMaximumPathSum_Approach2 {
    int ans = Integer.MIN_VALUE;
    
    public int maxPathSum(TreeNode root) {
        helper(root);
        return ans;
    }

    int helper(TreeNode node) {
        if (node == null) return 0;

        // Get left and right max path sum; ignore negative paths
        int left = Math.max(helper(node.left), 0);
        int right = Math.max(helper(node.right), 0);

        // Compute the path sum passing through current node
        int pathSum = node.val + left + right;
        
        // Update global max
        ans = Math.max(ans, pathSum);

        // Return max gain including current node to parent
        return node.val + Math.max(left, right);
    }
}
```

### 💡 Approach 3: [Animated Video] Simplest solution you'll see — [`Solution0124_BinaryTreeMaximumPathSum_Approach3.java`](./Solution0124_BinaryTreeMaximumPathSum_Approach3.java)

#### 📝 Explanation

**CodeInMotion Resources**

**Every Leetcode Pattern You Need To Know**

https://www.blog.codeinmotion.io/p/leetcode-patterns

**Blind 75 Animated Playlist**

**Subscribe to YouTube**

---
**Animated Video**

**Intuition**

First, ask yourself which tree traversal strategy you will use. Preorder, Inorder, or Postorder? For the different types of tree traversals see https://www.blog.codeinmotion.io/i/151790118/binary-tree-traversal.

In our case, to calculate the max path sum for a given node, we need to know the max path of the left and right subtrees first. Therefore, we will be using a postorder traversal.

In the post order traversal, we need to account for two things:
1. **Global Maximum Path Sum**: This considers the current node as the root of the path and includes contributions from both its left and right subtrees. This value gives the highest path sum if the path is allowed to "turn" at the current node.
2. **Current Path Sum**: This is the maximum path sum at the current node that can continue upwards to its parent. A parent node can only use one of its child's paths in its calculation.

*For clarity:*
- If a subtree's contribution is negative, it's better to ignore it entirely, as adding it would reduce the overall sum.
- At each node, we calculate two values:
    - **Maximum path sum considering the node as the root**: `node.val + leftMaxPath + rightMaxPath`.
    - **Path sum for continuation**: `node.val + max(leftMaxPath, rightMaxPath)`.

**Approach**

Here’s how we can implement this efficiently using a recursive helper function:

1. **Base Case**: If a node is `Null`, its contribution to the path sum is `0`.
2. **Recursive Step**: At each node:
    - Calculate the maximum path sum for the left and right subtrees.
    - Ignore any subtree that has a negative contribution by taking `max(leftSubtreeSum, 0)` and `max(rightSubtreeSum, 0)`.
    - Compute the maximum path sum considering the current node as the root: `node.val + leftMaxPath + rightMaxPath`.
    - Update the global maximum if this value is greater than the previously recorded maximum.
3. **Return Value**: For the parent node, return the maximum path sum that can continue to be part of a larger path: `node.val + max(leftMaxPath, rightMaxPath)`.

**Example Walkthrough**

        -10
        /  \
       9   20
          /  \
         15   7

**Recursive Steps**

1. **At Node 9**:
   - Both left and right children are `None`, so their contributions are `0`.
   - The maximum path sum considering `9` as root is `9 + 0 + 0 = 9`.
   - For continuation, the contribution is `9 + max(0, 0) = 9`.

2. **At Node 15**:
   - Both left and right children are `None`, so their contributions are `0`.
   - The maximum path sum considering `15` as root is `15 + 0 + 0 = 15`.
   - For continuation, the contribution is `15 + max(0, 0) = 15`.

3. **At Node 7**:
   - Both left and right children are `None`, so their contributions are `0`.
   - The maximum path sum considering `7` as root is `7 + 0 + 0 = 7`.
   - For continuation, the contribution is `7 + max(0, 0) = 7`.

4. **At Node 20**:
   - Left subtree contributes `15`, right subtree contributes `7`.
   - The maximum path sum considering `20` as root is `20 + 15 + 7 = 42`.
   - For continuation, the contribution is `20 + max(15, 7) = 35`.

5. **At Node -10**:
   - Left subtree contributes `9`, right subtree contributes `35`.
   - The maximum path sum considering `-10` as root is `-10 + 9 + 35 = 34`.
   - For continuation, the contribution is `-10 + max(9, 35) = 25`.

**Final Result**

The **global maximum path sum** is `42`, achieved at the subtree rooted at `20`.

**Complexity**

- Time complexity:
$$O(N)$$

- Space complexity:
$$O(N)$$

**Please thumbs up on the bottom-left corner!<br>It motivates me to create more solutions and videos for you!**

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-maximum-path-sum/solutions/6182028/)_

```java
import java.util.*;

public class Solution0124_BinaryTreeMaximumPathSum_Approach3 {
    private int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        helper(root);
        return maxSum;
    }

    private int helper(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int leftMaxPath = Math.max(helper(node.left), 0);
        int rightMaxPath = Math.max(helper(node.right), 0);

        int maxIfNodeIsRoot = node.val + leftMaxPath + rightMaxPath;
        maxSum = Math.max(maxSum, maxIfNodeIsRoot);

        return node.val + Math.max(leftMaxPath, rightMaxPath);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0124_BinaryTreeMaximumPathSum_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0124_binary_tree_maximum_path_sum/java/Solution0124_BinaryTreeMaximumPathSum_Approach1Test.java)
- [`Solution0124_BinaryTreeMaximumPathSum_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0124_binary_tree_maximum_path_sum/java/Solution0124_BinaryTreeMaximumPathSum_Approach2Test.java)
- [`Solution0124_BinaryTreeMaximumPathSum_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0124_binary_tree_maximum_path_sum/java/Solution0124_BinaryTreeMaximumPathSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
