<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2641 — Cousins in Binary Tree II

### *Trees & Tries · Hash Table, Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2641** | 🟡 Medium | Hash Table, Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution2641_CousinsInBinaryTreeIi_Approach1.java`](./Solution2641_CousinsInBinaryTreeIi_Approach1.java) · [`Solution2641_CousinsInBinaryTreeIi_Approach2.java`](./Solution2641_CousinsInBinaryTreeIi_Approach2.java) · [`Solution2641_CousinsInBinaryTreeIi_Approach3.java`](./Solution2641_CousinsInBinaryTreeIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/cousins-in-binary-tree-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, replace the value of each node in the tree with the **sum of all its cousins' values**.

Two nodes of a binary tree are **cousins** if they have the same depth with different parents.

Return _the_`root` _of the modified tree_.

**Note** that the depth of a node is the number of edges in the path from the root node to it.

**Example 1:**

![](./images/lc_2641_cousins_in_binary_tree_ii_img1.png)
    
    
    **Input:** root = [5,4,9,1,10,null,7]
    **Output:** [0,0,0,7,7,null,11]
    **Explanation:** The diagram above shows the initial binary tree and the binary tree after changing the value of each node.
    - Node with value 5 does not have any cousins so its sum is 0.
    - Node with value 4 does not have any cousins so its sum is 0.
    - Node with value 9 does not have any cousins so its sum is 0.
    - Node with value 1 has a cousin with value 7 so its sum is 7.
    - Node with value 10 has a cousin with value 7 so its sum is 7.
    - Node with value 7 has cousins with values 1 and 10 so its sum is 11.
    

**Example 2:**

![](./images/lc_2641_cousins_in_binary_tree_ii_img2.png)
    
    
    **Input:** root = [3,1,2]
    **Output:** [0,0,0]
    **Explanation:** The diagram above shows the initial binary tree and the binary tree after changing the value of each node.
    - Node with value 3 does not have any cousins so its sum is 0.
    - Node with value 1 does not have any cousins so its sum is 0.
    - Node with value 2 does not have any cousins so its sum is 0.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^5]`.
  * `1 <= Node.val <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2641_CousinsInBinaryTreeIi_Approach1.java`](./Solution2641_CousinsInBinaryTreeIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The code is designed to replace the value of each node in a binary tree with a new value that depends on its sibling nodes. Specifically, for each node, the new value is calculated as the sum of the values of all child nodes across the current level, excluding the current node\'s children.

Here\'s the intuition broken down step-by-step:

Current Node\'s Children Influence: For each node at a certain level, we look at the sum of all child nodes at that level (across all nodes at the same level).

Replacement Calculation: The node\'s left and right child values are replaced by the sum of all child nodes at that level minus the sum of their own children. In essence, each child node receives the sum of its "cousins" (children of its parent\'s sibling nodes).

Level-by-Level Traversal: The replacement process happens one level at a time, similar to a breadth-first traversal (BFS), but using DFS recursion to traverse down the tree while calculating and setting new values for each child node based on its cousins.

Root Initialization: The root node is initialized to 0, as it has no cousins at its level.
**Approach**

<!-- Describe your approach to solving the problem. -->
The execution can be broken down into these key steps:

1. Initialize Root Value:
The root of the tree is set to 0 since there are no sibling nodes for it at the top level.
2. Start DFS from the Root:
The dfs function is initially called with an array containing only the root node. This array represents the nodes at the current level of the tree.
3. Calculate Sum of Children:
For the current level of nodes (held in the arr array), you calculate the sum of all the child node values. This sum will be used to update the values of nodes at the next level.

You iterate over each node in the arr, checking if they have left and/or right children, and if so, you add their values to the sum.

4. Update Child Node Values:
For each node in the current level, you calculate the sum of its own children. Then, for each child (left and right), you subtract the sum of its own children from the total sum of all children at this level. This gives the new value for the child (which is essentially the sum of "cousins").

After updating each child\u2019s value, you add the child node to the childArr array to be processed in the next recursive call.

5. Recursive Call for the Next Level:
After processing all nodes at the current level, you recursively call dfs with the childArr, which now contains all the nodes at the next level.

The recursion continues level by level until all nodes are processed.

6. End Condition:
The recursion stops when arr (the array of nodes at the current level) is empty, meaning no more child nodes are left to process.

Consider a simple tree:

      10
     /  \\
    5    15
   / \\   / \\
  2   6 12  20
Initial root value: Set the root node 10 to 0.

First level (Nodes: 5, 15):

Calculate the sum of children: 2 + 6 + 12 + 20 = 40.

Replace 5\'s children:

5 has children 2 and 6. The sum of their values is 8. Replace 2 and 6 with 40 - 8 = 32.
Replace 15\'s children:

15 has children 12 and 20. The sum of their values is 32. Replace 12 and 20 with 40 - 32 = 8.
After this step, the tree becomes:

      0
     /  \\
    5    15
   / \\   / \\
  32 32  8  8
Second level (Nodes: 32, 32, 8, 8):

Since these nodes have no children, the recursion will stop at this point.

disclaimer: i have written the code in js and converted it to other langs via gpt please resolve the conversion bugs if any thank you
**Complexity**

- Time complexity:O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(H)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/cousins-in-binary-tree-ii/solutions/5955106/)_

```java
import java.util.*;

public class Solution2641_CousinsInBinaryTreeIi_Approach1 {

    public TreeNode replaceValueInTree(TreeNode root) {
        if (root == null) return root;

        Queue<TreeNode> nodeQueue = new LinkedList<>();
        nodeQueue.offer(root);
        List<Integer> levelSums = new ArrayList<>();

        // First BFS: Calculate sum of nodes at each level
        while (!nodeQueue.isEmpty()) {
            int levelSum = 0;
            int levelSize = nodeQueue.size();
            for (int i = 0; i < levelSize; ++i) {
                TreeNode currentNode = nodeQueue.poll();
                levelSum += currentNode.val;
                if (currentNode.left != null) nodeQueue.offer(currentNode.left);
                if (currentNode.right != null) nodeQueue.offer(
                    currentNode.right
                );
            }
            levelSums.add(levelSum);
        }

        // Second BFS: Update each node's value to sum of its cousins
        nodeQueue.offer(root);
        int levelIndex = 1;
        root.val = 0; // Root has no cousins
        while (!nodeQueue.isEmpty()) {
            int levelSize = nodeQueue.size();
            for (int i = 0; i < levelSize; ++i) {
                TreeNode currentNode = nodeQueue.poll();

                int siblingSum =
                    (currentNode.left != null ? currentNode.left.val : 0) +
                    (currentNode.right != null ? currentNode.right.val : 0);

                if (currentNode.left != null) {
                    currentNode.left.val =
                        levelSums.get(levelIndex) - siblingSum;
                    nodeQueue.offer(currentNode.left);
                }
                if (currentNode.right != null) {
                    currentNode.right.val =
                        levelSums.get(levelIndex) - siblingSum;
                    nodeQueue.offer(currentNode.right);
                }
            }
            ++levelIndex;
        }

        return root;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2641_CousinsInBinaryTreeIi_Approach2.java`](./Solution2641_CousinsInBinaryTreeIi_Approach2.java)

```java
import java.util.*;

public class Solution2641_CousinsInBinaryTreeIi_Approach2 {

    private int[] levelSums = new int[100000];

    public TreeNode replaceValueInTree(TreeNode root) {
        calculateLevelSum(root, 0);
        replaceValueInTreeInternal(root, 0, 0);
        return root;
    }

    private void calculateLevelSum(TreeNode node, int level) {
        if (node == null) {
            return;
        }

        levelSums[level] += node.val;
        calculateLevelSum(node.left, level + 1);
        calculateLevelSum(node.right, level + 1);
    }

    private void replaceValueInTreeInternal(
        TreeNode node,
        int siblingSum,
        int level
    ) {
        if (node == null) {
            return;
        }

        int leftChildVal = (node.left == null) ? 0 : node.left.val;
        int rightChildVal = (node.right == null) ? 0 : node.right.val;

        if (level == 0 || level == 1) {
            node.val = 0;
        } else {
            node.val = levelSums[level] - node.val - siblingSum;
        }

        replaceValueInTreeInternal(node.left, rightChildVal, level + 1);
        replaceValueInTreeInternal(node.right, leftChildVal, level + 1);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2641_CousinsInBinaryTreeIi_Approach3.java`](./Solution2641_CousinsInBinaryTreeIi_Approach3.java)

```java
import java.util.*;

public class Solution2641_CousinsInBinaryTreeIi_Approach3 {

    public TreeNode replaceValueInTree(TreeNode root) {
        if (root == null) {
            return root;
        }

        Queue<TreeNode> nodeQueue = new LinkedList<>();
        nodeQueue.offer(root);
        int currentLevelSum = root.val;

        while (!nodeQueue.isEmpty()) {
            int levelSize = nodeQueue.size();
            int nextLevelSum = 0;

            for (int i = 0; i < levelSize; i++) {
                TreeNode currentNode = nodeQueue.poll();
                // Update node value to cousin sum
                currentNode.val = currentLevelSum - currentNode.val;

                // Calculate sibling sum
                int siblingSum =
                    (currentNode.left != null ? currentNode.left.val : 0) +
                    (currentNode.right != null ? currentNode.right.val : 0);

                if (currentNode.left != null) {
                    nextLevelSum += currentNode.left.val; // Accumulate next level sum
                    currentNode.left.val = siblingSum; // Update left child's value
                    nodeQueue.offer(currentNode.left); // Add to queue for next level
                }
                if (currentNode.right != null) {
                    nextLevelSum += currentNode.right.val; // Accumulate next level sum
                    currentNode.right.val = siblingSum; // Update right child's value
                    nodeQueue.offer(currentNode.right); // Add to queue for next level
                }
            }

            currentLevelSum = nextLevelSum; // Update current level sum for next iteration
        }
        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2641_CousinsInBinaryTreeIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2641_cousins_in_binary_tree_ii/java/Solution2641_CousinsInBinaryTreeIi_Approach1Test.java)
- [`Solution2641_CousinsInBinaryTreeIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2641_cousins_in_binary_tree_ii/java/Solution2641_CousinsInBinaryTreeIi_Approach2Test.java)
- [`Solution2641_CousinsInBinaryTreeIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2641_cousins_in_binary_tree_ii/java/Solution2641_CousinsInBinaryTreeIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
