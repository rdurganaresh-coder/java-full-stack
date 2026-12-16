<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #988 — Smallest String Starting From Leaf

### *Trees & Tries · String, Backtracking, Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#988** | 🟡 Medium | String, Backtracking, Tree, Depth-First Search, Binary Tree | [`Solution0988_SmallestStringStartingFromLeaf_Approach1.java`](./Solution0988_SmallestStringStartingFromLeaf_Approach1.java) · [`Solution0988_SmallestStringStartingFromLeaf_Approach2.java`](./Solution0988_SmallestStringStartingFromLeaf_Approach2.java) | [Open Problem](https://leetcode.com/problems/smallest-string-starting-from-leaf/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a binary tree where each node has a value in the range `[0, 25]` representing the letters `'a'` to `'z'`.

Return _the**lexicographically smallest** string that starts at a leaf of this tree and ends at the root_.

As a reminder, any shorter prefix of a string is **lexicographically smaller**.

  * For example, `"ab"` is lexicographically smaller than `"aba"`.



A leaf of a node is a node that has no children.

**Example 1:**

![](./images/lc_0988_smallest_string_starting_from_leaf_img1.png)
    
    
    **Input:** root = [0,1,2,3,4,3,4]
    **Output:** "dba"
    

**Example 2:**

![](./images/lc_0988_smallest_string_starting_from_leaf_img2.png)
    
    
    **Input:** root = [25,1,3,1,3,0,2]
    **Output:** "adz"
    

**Example 3:**

![](./images/lc_0988_smallest_string_starting_from_leaf_img3.png)
    
    
    **Input:** root = [2,2,1,null,1,0,null,0]
    **Output:** "abc"
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 8500]`.
  * `0 <= Node.val <= 25`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0988_SmallestStringStartingFromLeaf_Approach1.java`](./Solution0988_SmallestStringStartingFromLeaf_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83D\uDE80 Hi, I\'m [Mohammed Raziullah Ansari](https://leetcode.com/Mohammed_Raziullah_Ansari/), and I\'m excited to share solution to this question with detailed explanation**

**\uD83C\uDFAFProblem Explaination**

The "Smallest String Starting From Leaf" problem asks us to find the lexicographically smallest string that starts from a leaf and ends at the root in a given binary tree, where each node contains a lowercase letter.
**\uD83E\uDDE0Thinking Behind the Solution**

We will use a recursive DFS traversal where:
- At each node, we\'ll append the current node\'s character to a string.
- If it\'s a leaf node (both children are `null`), we\'ll reverse the string (since we\'re building from leaf to root) and compare it with the smallest string found so far.
- Recursively continue the traversal for left and right children.

Here\'s why DFS is preferred for this task:

- **Depth-First Search (DFS)**: DFS is suitable for problems where you need to explore as far as possible along each branch before backtracking which perfectly alings to our problem requirement.

- **Breadth-First Search (BFS)**: BFS can also be used be solve this problem but with little more modifications to the traversal. Because BFS is ideal for finding the shortest path in an unweighted graph or tree. It explores all the neighboring nodes at the present depth before moving on to nodes at the next depth level.

**Approach\u2705**

- We are given a binary tree where each node contains a lowercase letter (`\'a\'` to `\'z\'`).
- Our goal is to find the lexicographically smallest string that starts from any leaf node and ends at the root.
- We\'ll use a recursive DFS traversal to explore the tree.

**Explanation of DFS Function (`dfs()`)**

- This function performs the depth-first search traversal.
- `node` is the current node being processed.
- `path` is the list that stores the current path of characters (from root to current node).
- `smallest` is a list containing the smallest string found (using list to pass by reference).

**Processing Inside `dfs()`**

- If `node` is `None`, we return immediately (base case for recursion).
- Append the current node\'s character (derived from `node.val`) to the `path`.
- If `node` is a leaf node (both `node.left` and `node.right` are `None`), construct the current string by reversing `path` and compare it with the smallest string found so far (`smallest[0]`).
- Recursively call `dfs()` for the left and right child nodes to continue the traversal.
- Backtrack by removing the last character (current node\'s character) from `path` after exploring a node.

**Initializing and Calling `smallestFromLeaf()`**

- Initialize `smallest` with a large value (`\'z\' + 1`) to ensure it gets updated with the smallest string found during traversal.
- Call `dfs()` starting from the `root` of the binary tree with an empty `path`.
- Return the smallest string (`smallest[0]`) after traversal completes.

**Edge Cases**

- Handle cases where the tree is empty (`root` is `None`).
- Handle cases where the tree has a single node (the root is also a leaf).

**Code\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB**

_Explanation source: [original post](https://leetcode.com/problems/smallest-string-starting-from-leaf/solutions/5034697/)_

```java
import java.util.*;

public class Solution0988_SmallestStringStartingFromLeaf_Approach1 {
    String smallestString = "";

    public String smallestFromLeaf(TreeNode root) {
        dfs(root, "");
        return smallestString;
    }

    // Helper function to find the lexicographically smallest string
    void dfs(TreeNode root, String currentString) {

        // If the current node is NULL, return
        if (root == null) {
            return;
        }

        // Construct the current string by appending 
        // the character corresponding to the node's value
        currentString = (char) (root.val + 'a') + currentString;

        // If the current node is a leaf node
        if (root.left == null && root.right == null) {

            // If the current string is smaller than the result 
            // or if the result is empty
            if (smallestString.isEmpty() || smallestString.compareTo(currentString) > 0) {
                smallestString = currentString;
            }
        }

        // Recursively traverse the left subtree
        if (root.left != null) {
            dfs(root.left, currentString);
        } 

        // Recursively traverse the right subtree
        if (root.right != null) {
            dfs(root.right, currentString);
        }

    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0988_SmallestStringStartingFromLeaf_Approach2.java`](./Solution0988_SmallestStringStartingFromLeaf_Approach2.java)

```java
import java.util.*;

public class Solution0988_SmallestStringStartingFromLeaf_Approach2 {
    public String smallestFromLeaf(TreeNode root) {
        String smallestString = "";
        Queue<Pair<TreeNode, String>> nodeQueue = new LinkedList<>();

        // Add root node to queue along with its value converted to a character
        nodeQueue.add(new Pair<>(root, String.valueOf((char)(root.val + 'a'))));

        // Perform BFS traversal until queue is empty
        while (!nodeQueue.isEmpty()) {

            // Pop the leftmost node and its corresponding string from queue
            Pair<TreeNode, String> pair = nodeQueue.poll();
            TreeNode node = pair.getKey();
            String currentString = pair.getValue();
    
            // If current node is a leaf node
            if (node.left == null && node.right == null) {
            
                // Update smallest_string if it's empty or current string is smaller
                if (smallestString.isEmpty()) {
                    smallestString = currentString;
                } else {
                    smallestString = currentString.compareTo(smallestString) < 0 ? currentString : smallestString;
                }
            }

            // If current node has a left child, append it to queue
            if (node.left != null) {
                nodeQueue.add(new Pair<>(node.left, (char)(node.left.val + 'a') + currentString));
            }

            // If current node has a right child, append it to queue
            if (node.right != null) {
                nodeQueue.add(new Pair<>(node.right, (char)(node.right.val + 'a') + currentString));
            }
        }

        return smallestString;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0988_SmallestStringStartingFromLeaf_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0988_smallest_string_starting_from_leaf/java/Solution0988_SmallestStringStartingFromLeaf_Approach1Test.java)
- [`Solution0988_SmallestStringStartingFromLeaf_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0988_smallest_string_starting_from_leaf/java/Solution0988_SmallestStringStartingFromLeaf_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
