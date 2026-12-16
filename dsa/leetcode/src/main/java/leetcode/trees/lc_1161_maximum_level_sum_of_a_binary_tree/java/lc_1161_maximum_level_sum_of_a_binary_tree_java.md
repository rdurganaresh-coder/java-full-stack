<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1161 — Maximum Level Sum of a Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1161** | 🟡 Medium | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution1161_MaximumLevelSumOfABinaryTree_Approach1.java`](./Solution1161_MaximumLevelSumOfABinaryTree_Approach1.java) · [`Solution1161_MaximumLevelSumOfABinaryTree_Approach2.java`](./Solution1161_MaximumLevelSumOfABinaryTree_Approach2.java) · [`Solution1161_MaximumLevelSumOfABinaryTree_Approach3.java`](./Solution1161_MaximumLevelSumOfABinaryTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-level-sum-of-a-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, the level of its root is `1`, the level of its children is `2`, and so on.

Return the **smallest** level `x` such that the sum of all the values of nodes at level `x` is **maximal**.

**Example 1:**

![](./images/lc_1161_maximum_level_sum_of_a_binary_tree_img1.jpg)
    
    
    **Input:** root = [1,7,0,7,-8,null,null]
    **Output:** 2
    **Explanation:**
    Level 1 sum = 1.
    Level 2 sum = 7 + 0 = 7.
    Level 3 sum = 7 + -8 = -1.
    So we return the level with the maximum sum which is level 2.
    

**Example 2:**
    
    
    **Input:** root = [989,null,10250,98693,-89388,null,null,null,-32127]
    **Output:** 2
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `-10^5 <= Node.val <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1161_MaximumLevelSumOfABinaryTree_Approach1.java`](./Solution1161_MaximumLevelSumOfABinaryTree_Approach1.java)

```java
import java.util.*;

public class Solution1161_MaximumLevelSumOfABinaryTree_Approach1 {
    public int maxLevelSum(TreeNode root) {
        int maxSum = Integer.MIN_VALUE;
        int ans = 0, level = 0;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            level++;
            int sumAtCurrentLevel = 0;
            // Iterate over all the nodes in the current level.
            for (int sz = q.size(); sz > 0; --sz) {
                TreeNode node = q.poll();
                sumAtCurrentLevel += node.val;

                if (node.left != null) {
                    q.offer(node.left);
                }
                if (node.right != null) {
                    q.offer(node.right);
                }
            }

            if (maxSum < sumAtCurrentLevel) {
                maxSum = sumAtCurrentLevel;
                ans = level;
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1161_MaximumLevelSumOfABinaryTree_Approach2.java`](./Solution1161_MaximumLevelSumOfABinaryTree_Approach2.java)

```java
import java.util.*;

public class Solution1161_MaximumLevelSumOfABinaryTree_Approach2 {
    public void dfs(TreeNode node, int level, List<Integer> sumOfNodesAtLevel) {
        if (node == null) {
            return;
        }

        if (sumOfNodesAtLevel.size() == level) {
            sumOfNodesAtLevel.add(node.val);
        } else {
            sumOfNodesAtLevel.set(level, sumOfNodesAtLevel.get(level) + node.val);
        }

        dfs(node.left, level + 1, sumOfNodesAtLevel);
        dfs(node.right, level + 1, sumOfNodesAtLevel);
    }

    public int maxLevelSum(TreeNode root) {
        List<Integer> sumOfNodesAtLevel = new ArrayList<>();
        dfs(root, 0, sumOfNodesAtLevel);

        int maxSum = Integer.MIN_VALUE;
        int ans = 0;

        for (int i = 0; i < sumOfNodesAtLevel.size(); i++) {
            if (maxSum < sumOfNodesAtLevel.get(i)) {
                maxSum = sumOfNodesAtLevel.get(i);
                ans = i + 1;
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: ⚡O(n) Solution Using BFS to Get Maximum Level Sum [Python, C, C++, Java, Javascript] — [`Solution1161_MaximumLevelSumOfABinaryTree_Approach3.java`](./Solution1161_MaximumLevelSumOfABinaryTree_Approach3.java)

#### 📝 Explanation

**💡 Intuition**

The task is to find the **level in a binary tree whose node values sum up to the maximum**.
Since levels are clearly defined (root at level 1, its children at level 2, and so on), a **level-order traversal** is the most natural way to approach this problem.

Using **Breadth-First Search (BFS)** allows us to:
- Traverse the tree level by level
- Compute the sum at each level
- Track the level with the maximum sum efficiently

---

**🚀 Approach**

1. Use a **queue** to perform BFS starting from the root.
2. Initialize the current `level` as 1.
3. For each level:
   - Process all nodes currently in the queue.
   - Calculate the sum of their values.
   - Add their left and right children to the queue.
4. Maintain:
   - `max_val` → maximum level sum found so far
   - `max_level` → level corresponding to `max_val`
5. Update the maximum whenever a higher sum is found.
6. Return the level with the highest sum.
   (If multiple levels have the same sum, the smallest level is automatically chosen.)

---

**⏱️ Complexity**

- **Time Complexity:** `O(n)`
  Each node is visited exactly once.

- **Space Complexity:** `O(n)`
  In the worst case, the queue stores all nodes of a level.

---

**✅ Key Takeaways**

- BFS is ideal for **level-based binary tree problems** 🌊
- Level sums can be computed **on the fly** without extra arrays
- The earliest level with the maximum sum is returned naturally

⭐ If this solution helped you, please consider **upvoting** — it really helps and is much appreciated! 🚀

_Explanation source: [original post](https://leetcode.com/problems/maximum-level-sum-of-a-binary-tree/solutions/7470858/)_

```java
import java.util.*;

public class Solution1161_MaximumLevelSumOfABinaryTree_Approach3 {
    public int maxLevelSum(TreeNode root) {
        if (root == null) return 0;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int level = 1;
        int maxLevel = 1;
        int maxSum = Integer.MIN_VALUE;

        while (!queue.isEmpty()) {
            int size = queue.size();
            int levelSum = 0;

            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                levelSum += node.val;

                if (node.left != null)
                    queue.offer(node.left);
                if (node.right != null)
                    queue.offer(node.right);
            }

            if (levelSum > maxSum) {
                maxSum = levelSum;
                maxLevel = level;
            }

            level++;
        }

        return maxLevel;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1161_MaximumLevelSumOfABinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1161_maximum_level_sum_of_a_binary_tree/java/Solution1161_MaximumLevelSumOfABinaryTree_Approach1Test.java)
- [`Solution1161_MaximumLevelSumOfABinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1161_maximum_level_sum_of_a_binary_tree/java/Solution1161_MaximumLevelSumOfABinaryTree_Approach2Test.java)
- [`Solution1161_MaximumLevelSumOfABinaryTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1161_maximum_level_sum_of_a_binary_tree/java/Solution1161_MaximumLevelSumOfABinaryTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
