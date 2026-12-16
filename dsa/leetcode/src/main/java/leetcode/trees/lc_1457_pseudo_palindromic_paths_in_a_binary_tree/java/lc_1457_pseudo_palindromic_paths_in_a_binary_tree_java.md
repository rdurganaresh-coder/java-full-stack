<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1457 — Pseudo-Palindromic Paths in a Binary Tree

### *Trees & Tries · Bit Manipulation, Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1457** | 🟡 Medium | Bit Manipulation, Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution1457_PseudoPalindromicPathsInABinaryTree_Approach1.java`](./Solution1457_PseudoPalindromicPathsInABinaryTree_Approach1.java) · [`Solution1457_PseudoPalindromicPathsInABinaryTree_Approach2.java`](./Solution1457_PseudoPalindromicPathsInABinaryTree_Approach2.java) · [`Solution1457_PseudoPalindromicPathsInABinaryTree_Approach3.java`](./Solution1457_PseudoPalindromicPathsInABinaryTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/pseudo-palindromic-paths-in-a-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary tree where node values are digits from 1 to 9. A path in the binary tree is said to be **pseudo-palindromic** if at least one permutation of the node values in the path is a palindrome.

_Return the number of**pseudo-palindromic** paths going from the root node to leaf nodes._

**Example 1:**

![](./images/lc_1457_pseudo_palindromic_paths_in_a_binary_tree_img1.png)
    
    
    **Input:** root = [2,3,1,3,1,null,1]
    **Output:** 2 
    **Explanation:** The figure above represents the given binary tree. There are three paths going from the root node to leaf nodes: the red path [2,3,3], the green path [2,1,1], and the path [2,3,1]. Among these paths only red path and green path are pseudo-palindromic paths since the red path [2,3,3] can be rearranged in [3,2,3] (palindrome) and the green path [2,1,1] can be rearranged in [1,2,1] (palindrome).
    

**Example 2:**

**![](./images/lc_1457_pseudo_palindromic_paths_in_a_binary_tree_img2.png)**
    
    
    **Input:** root = [2,1,1,1,3,null,null,null,null,null,1]
    **Output:** 1 
    **Explanation:** The figure above represents the given binary tree. There are three paths going from the root node to leaf nodes: the green path [2,1,1], the path [2,1,3,1], and the path [2,1]. Among these paths only the green path is pseudo-palindromic since [2,1,1] can be rearranged in [1,2,1] (palindrome).
    

**Example 3:**
    
    
    **Input:** root = [9]
    **Output:** 1
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^5]`.
  * `1 <= Node.val <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1457_PseudoPalindromicPathsInABinaryTree_Approach1.java`](./Solution1457_PseudoPalindromicPathsInABinaryTree_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**PLEASE UPVOTE IF IT HELPED**

---

---
**Approaches**

(Also explained in the code)

**Appproach 1**

1. Use a depth-first search (DFS) with a stack to traverse the binary tree.
1. Maintain a `path` variable to keep track of the occurrences of each digit using bitwise XOR.
1. If a leaf node is reached, check if the current path is pseudo-palindromic.
1. Pseudo-palindromic path condition: At most one digit should have an odd frequency.
1. Use bitwise operations to efficiently handle digit occurrences.
1. Increment the count if the pseudo-palindromic condition is satisfied.

**Complexity**

- Time complexity:
   $$O(n)$$

- Space complexity:
   $$O(n)$$

**Appproach 2**

1. The function `pseudoPalindromicPaths` is the main entry point. It initializes the count of pseudo-palindromic paths and starts the recursive traversal.

1. The recursive helper function `countPseudoPalindromicPaths` is called with the current node and the XOR path value.

1. The XOR path is used to keep track of the occurrences of each digit in the current path.

1. If the current node is null, return 0 as there are no paths to consider.

1. XOR the current path with the value of the current node using `path ^= (1 << node->val)`.

1. If the current node is a leaf (both left and right are null), check if the path is pseudo-palindromic. If yes, return 1, otherwise return 0.

1. Recursively calculate the count for the left and right subtrees by calling `countPseudoPalindromicPaths` with updated path values.

1. Return the sum of counts from the left and right subtrees.

**Complexity**

- Time complexity:
   $$O(n)$$

- Space complexity:
   $$O(n)$$

**PLEASE UPVOTE IF IT HELPED**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/pseudo-palindromic-paths-in-a-binary-tree/solutions/4616403/)_

```java
import java.util.*;

public class Solution1457_PseudoPalindromicPathsInABinaryTree_Approach1 {
    public boolean checkPalindrom(ArrayList<Integer> nums) {
        int isPalindrom = 0;
    
        for (int i = 1; i < 10; ++i) {
            if (Collections.frequency(nums, i) % 2 == 1) {
                ++isPalindrom;
                if (isPalindrom > 1) {
                    return false;    
                }     
            }   
        }
        return true;    
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1457_PseudoPalindromicPathsInABinaryTree_Approach2.java`](./Solution1457_PseudoPalindromicPathsInABinaryTree_Approach2.java)

```java
import java.util.*;

public class Solution1457_PseudoPalindromicPathsInABinaryTree_Approach2 {
    public int pseudoPalindromicPaths (TreeNode root) {
        int count = 0, path = 0;
        
        Deque<Pair<TreeNode, Integer>> stack = new ArrayDeque();
        stack.push(new Pair(root, 0));
        while (!stack.isEmpty()) {
            Pair<TreeNode, Integer> p = stack.pop();
            TreeNode node = p.getKey();
            path = p.getValue();

            if (node != null) {
                // compute occurrence of each digit 
                // in the corresponding register
                path = path ^ (1 << node.val);
                // if it's a leaf check if the path is pseudo-palindromic
                if (node.left == null && node.right == null) {
                    // check if at most one digit has an odd frequency
                    if ((path & (path - 1)) == 0) {
                        ++count;
                    }
                } else {
                    stack.push(new Pair(node.right, path));
                    stack.push(new Pair(node.left, path));
                }
            }
        }
        return count;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1457_PseudoPalindromicPathsInABinaryTree_Approach3.java`](./Solution1457_PseudoPalindromicPathsInABinaryTree_Approach3.java)

```java
import java.util.*;

public class Solution1457_PseudoPalindromicPathsInABinaryTree_Approach3 {
    int count = 0;
        
    public void preorder(TreeNode node, int path) {
        if (node != null) {
            // compute occurences of each digit 
            // in the corresponding register
            path = path ^ (1 << node.val);
            // if it's a leaf check if the path is pseudo-palindromic
            if (node.left == null && node.right == null) {
                // check if at most one digit has an odd frequency
                if ((path & (path - 1)) == 0) {
                    ++count;
                }
            }
            preorder(node.left, path);
            preorder(node.right, path) ;
        }
    }

    public int pseudoPalindromicPaths (TreeNode root) {
        preorder(root, 0);
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1457_PseudoPalindromicPathsInABinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1457_pseudo_palindromic_paths_in_a_binary_tree/java/Solution1457_PseudoPalindromicPathsInABinaryTree_Approach1Test.java)
- [`Solution1457_PseudoPalindromicPathsInABinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1457_pseudo_palindromic_paths_in_a_binary_tree/java/Solution1457_PseudoPalindromicPathsInABinaryTree_Approach2Test.java)
- [`Solution1457_PseudoPalindromicPathsInABinaryTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1457_pseudo_palindromic_paths_in_a_binary_tree/java/Solution1457_PseudoPalindromicPathsInABinaryTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
