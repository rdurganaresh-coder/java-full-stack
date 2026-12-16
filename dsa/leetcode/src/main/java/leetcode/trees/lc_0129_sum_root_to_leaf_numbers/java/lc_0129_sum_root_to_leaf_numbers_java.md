<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #129 — Sum Root to Leaf Numbers

### *Trees & Tries · Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#129** | 🟡 Medium | Tree, Depth-First Search, Binary Tree | [`Solution0129_SumRootToLeafNumbers_Approach1.java`](./Solution0129_SumRootToLeafNumbers_Approach1.java) · [`Solution0129_SumRootToLeafNumbers_Approach2.java`](./Solution0129_SumRootToLeafNumbers_Approach2.java) | [Open Problem](https://leetcode.com/problems/sum-root-to-leaf-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a binary tree containing digits from `0` to `9` only.

Each root-to-leaf path in the tree represents a number.

  * For example, the root-to-leaf path `1 -> 2 -> 3` represents the number `123`.



Return _the total sum of all root-to-leaf numbers_. Test cases are generated so that the answer will fit in a **32-bit** integer.

A **leaf** node is a node with no children.

**Example 1:**

![](./images/lc_0129_sum_root_to_leaf_numbers_img1.jpg)
    
    
    **Input:** root = [1,2,3]
    **Output:** 25
    **Explanation:**
    The root-to-leaf path 1->2 represents the number 12.
    The root-to-leaf path 1->3 represents the number 13.
    Therefore, sum = 12 + 13 = 25.
    

**Example 2:**

![](./images/lc_0129_sum_root_to_leaf_numbers_img2.jpg)
    
    
    **Input:** root = [4,9,0,5,1]
    **Output:** 1026
    **Explanation:**
    The root-to-leaf path 4->9->5 represents the number 495.
    The root-to-leaf path 4->9->1 represents the number 491.
    The root-to-leaf path 4->0 represents the number 40.
    Therefore, sum = 495 + 491 + 40 = 1026.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 1000]`.
  * `0 <= Node.val <= 9`
  * The depth of the tree will not exceed `10`.

---

## ☕ Java Solutions

### 💡 Approach 1: [Beats 100%🔥] | Easiest Explanation and Code🌲| Java, Python, C++, JavaScript — [`Solution0129_SumRootToLeafNumbers_Approach1.java`](./Solution0129_SumRootToLeafNumbers_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

Every root-to-leaf path in the tree forms a number by concatenating the node values. For example, the path 1 → 2 → 3 becomes 123.

We want to **traverse all root-to-leaf paths** and compute the number formed by each path, then return their **sum**.

---

**🛠️ Approach**

* We use **DFS** to traverse the tree.
* At each step, we build the path by multiplying the previous path by 10 and adding the current node's value.
* If we reach a **leaf node**, we add the path value to a global sum.
* Recursively do this for left and right subtrees.

---

**🧮 Complexity**

* **Time Complexity:** $O(n)$ – visit each node once
* **Space Complexity:** $O(h)$ – recursion stack, where *h* is the height of the tree

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/sum-root-to-leaf-numbers/solutions/6965919/)_

```java
import java.util.*;

public class Solution0129_SumRootToLeafNumbers_Approach1 {
    int sum = 0;

    public int sumNumbers(TreeNode root) {
        helper(root, 0);
        return sum;
    }

    void helper(TreeNode node, int path) {
        if (node == null) return;
        path = path * 10 + node.val;
        if (node.left == null && node.right == null) {
            sum += path;
        }
        helper(node.left, path);
        helper(node.right, path);
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0129_SumRootToLeafNumbers_Approach2.java`](./Solution0129_SumRootToLeafNumbers_Approach2.java)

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
// solution from the video
public class Solution0129_SumRootToLeafNumbers_Approach2 {
    /*
        Time complexity: O(V) where V is the number of vertices
        Space complexity: O(h) where h is the height of the tree
    */

    public int sumNumbers(TreeNode root) {
        // track the sum that we want to add
        int solution = 0;

        // execute a dfs to find the leaf nodes
        solution = findLeafNodes(root, solution);

        // return the solution
        return solution;
    }

    // dfs method
    public int findLeafNodes(TreeNode node, int currentPath){
        // base case, if no node then return 0
        if(node==null){
            return 0;
        }

        // add the current node value to the currentPath (move decimal to right by 1 and add)
        currentPath = (currentPath * 10) + node.val;

        // if we are at a non-null node, check if it is a leaf
        if(node.left==null && node.right==null){
            // return the solution
            return currentPath;
        }

        // check find the leaf nodes on the left and right
        return findLeafNodes(node.left, currentPath) + findLeafNodes(node.right, currentPath);
    }
}

// solution using strings
class Solution {
    /*
        Time complexity: O(V) where V is the number of vertices
        Space complexity: O(V) where V is the number of vertices
    */

    // keep track of the different root to node values as a string
    List<String> rootToLeafs = new ArrayList<String>();

    public int sumNumbers(TreeNode root) {
        // track the sum that we want to add
        int solution = 0;

        String currentPath = "";

        // execute a dfs to find the leaf nodes
        findLeafNodes(root, currentPath);

        // loop through all the paths, convert to int, add to solution
        for(String curr:rootToLeafs){
            // save the current string as an integer
            int currentVal = Integer.parseInt(curr);

            // add the current value to the solution
            solution+=currentVal;
        }

        // return the solution
        return solution;
    }

    // dfs method
    public void findLeafNodes(TreeNode node, String currentPath){
        // base case, if no node then return
        if(node==null){
            return;
        }

        // add the current node value to the currentPath string
        currentPath+=Integer.toString(node.val);

        // check the left most value
        findLeafNodes(node.left, currentPath);

        // check the right most value
        findLeafNodes(node.right, currentPath);

        // if we are at a non-null node, check if it is a leaf
        if(node.left==null && node.right==null){
            // add the currentPath to the arraylist
            rootToLeafs.add(currentPath);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0129_SumRootToLeafNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0129_sum_root_to_leaf_numbers/java/Solution0129_SumRootToLeafNumbers_Approach1Test.java)
- [`Solution0129_SumRootToLeafNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0129_sum_root_to_leaf_numbers/java/Solution0129_SumRootToLeafNumbers_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
