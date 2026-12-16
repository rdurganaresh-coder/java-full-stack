<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #637 — Average of Levels in Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#637** | 🟢 Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0637_AverageOfLevelsInBinaryTree_Approach1.java`](./Solution0637_AverageOfLevelsInBinaryTree_Approach1.java) · [`Solution0637_AverageOfLevelsInBinaryTree_Approach2.java`](./Solution0637_AverageOfLevelsInBinaryTree_Approach2.java) · [`Solution0637_AverageOfLevelsInBinaryTree_Approach3.java`](./Solution0637_AverageOfLevelsInBinaryTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/average-of-levels-in-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _the average value of the nodes on each level in the form of an array_. Answers within `10^-5` of the actual answer will be accepted. 

**Example 1:**

![](./images/lc_0637_average_of_levels_in_binary_tree_img1.jpg)
    
    
    **Input:** root = [3,9,20,null,null,15,7]
    **Output:** [3.00000,14.50000,11.00000]
    Explanation: The average value of nodes on level 0 is 3, on level 1 is 14.5, and on level 2 is 11.
    Hence return [3, 14.5, 11].
    

**Example 2:**

![](./images/lc_0637_average_of_levels_in_binary_tree_img2.jpg)
    
    
    **Input:** root = [3,9,20,15,7]
    **Output:** [3.00000,14.50000,11.00000]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `-2^31 <= Node.val <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: [Using BFS🔥] | Easiest Solution and Code🌲📊 | Java, Python, C++, JavaScript — [`Solution0637_AverageOfLevelsInBinaryTree_Approach1.java`](./Solution0637_AverageOfLevelsInBinaryTree_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

We are asked to compute the **average value of nodes on each level** of a binary tree.
This is a straightforward **level order traversal (BFS)** problem.
We process each level, **accumulate the sum** of node values, and divide by the number of nodes at that level.

---

**🛠️ Approach**

- Use a **queue** to perform BFS.
- For each level:
  - Track the number of nodes.
  - Add all node values at that level.
  - Compute the average and store it.
- Repeat this for all levels.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$
- **Space Complexity:** $$O(n)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/average-of-levels-in-binary-tree/solutions/6894465/)_

```java
import java.util.*;

public class Solution0637_AverageOfLevelsInBinaryTree_Approach1 {
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> res = new ArrayList<>();
        if (root == null) return res;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int level = queue.size();
            double sum = 0.0;

            for (int i = 0; i < level; i++) {
                TreeNode curr = queue.poll();
                sum += curr.val;
                if (curr.left != null) queue.offer(curr.left);
                if (curr.right != null) queue.offer(curr.right);
            }

            res.add(sum / level);
        }

        return res;
    }
}
```

### 💡 Approach 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏 — [`Solution0637_AverageOfLevelsInBinaryTree_Approach2.java`](./Solution0637_AverageOfLevelsInBinaryTree_Approach2.java)

#### 📝 Explanation

---

**Intuition**

We need to calculate the average value of nodes on each level of a binary tree. The natural approach is to use Breadth-First Search (BFS) with a queue to process nodes level by level. At each level, calculate the sum of node values and divide by the count of nodes in that level to get the average.

---

**Approach**

1. Use a queue to traverse the tree level by level.
2. At each level, calculate the sum of node values and divide by the count of nodes to compute the average.
3. Append the average to the result list and continue until all levels are processed.

---

**Complexity**

- **Time complexity:** $$O(n)$$, where $$n$$ is the number of nodes in the tree. We visit each node once.
- **Space complexity:** $$O(m)$$, where $$m$$ is the maximum number of nodes in any level of the tree (the width of the tree).

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/average-of-levels-in-binary-tree/solutions/6269757/)_

```java
import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class Solution0637_AverageOfLevelsInBinaryTree_Approach2 {
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            double sum = 0;
            int n = queue.size();
            for (int i = 0; i < n; i++) {
                TreeNode node = queue.poll();
                sum += node.val;
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            result.add(sum / n);
        }

        return result;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0637_AverageOfLevelsInBinaryTree_Approach3.java`](./Solution0637_AverageOfLevelsInBinaryTree_Approach3.java)

```java
import java.util.*;

//Apply Breadth first search.
//Asked in Amazon and Meta
public class Solution0637_AverageOfLevelsInBinaryTree_Approach3 {

    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> ans = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList();
        q.offer(root);
        while (!q.isEmpty()) {
            int queue_size = q.size();
            double avg = 0;
            for (int i = 0; i < queue_size; i++) {
                TreeNode cur = q.poll();
                avg += cur.val;
                if (cur.left != null) q.offer(cur.left);
                if (cur.right != null) q.offer(cur.right);
            }
            ans.add(avg / queue_size);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0637_AverageOfLevelsInBinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0637_average_of_levels_in_binary_tree/java/Solution0637_AverageOfLevelsInBinaryTree_Approach1Test.java)
- [`Solution0637_AverageOfLevelsInBinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0637_average_of_levels_in_binary_tree/java/Solution0637_AverageOfLevelsInBinaryTree_Approach2Test.java)
- [`Solution0637_AverageOfLevelsInBinaryTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0637_average_of_levels_in_binary_tree/java/Solution0637_AverageOfLevelsInBinaryTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
