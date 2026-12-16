<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1104 — Path In Zigzag Labelled Binary Tree

### *Trees & Tries · Math, Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1104** | 🟡 Medium | Math, Tree, Binary Tree | [`Solution1104_PathInZigzagLabelledBinaryTree.java`](./Solution1104_PathInZigzagLabelledBinaryTree.java) | [Open Problem](https://leetcode.com/problems/path-in-zigzag-labelled-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In an infinite binary tree where every node has two children, the nodes are labelled in row order.

In the odd numbered rows (ie., the first, third, fifth,...), the labelling is left to right, while in the even numbered rows (second, fourth, sixth,...), the labelling is right to left.

![](./images/lc_1104_path_in_zigzag_labelled_binary_tree_img1.png)

Given the `label` of a node in this tree, return the labels in the path from the root of the tree to the node with that `label`.

**Example 1:**
    
    
    **Input:** label = 14
    **Output:** [1,3,4,14]
    

**Example 2:**
    
    
    **Input:** label = 26
    **Output:** [1,2,6,10,26]
    

**Constraints:**

  * `1 <= label <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy to understand -Using Bit Manipulation (Interviewer will be impressed ✨✨) — [`Solution1104_PathInZigzagLabelledBinaryTree.java`](./Solution1104_PathInZigzagLabelledBinaryTree.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
In a normal binary tree, the parent of a node at index label is simply label / 2. However, in a Zigzag Labeled Binary Tree, the levels alternate between left-to-right and right-to-left labeling. This reversal causes a mismatch between the actual value of a node and its "position" in the tree.

To navigate the tree and find the path from a given node to the root (1), we need a way to convert the current label to its "mirrored" label when on a reversed level, so we can move to the correct parent.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Calculate the level of the node using its binary length:

    i = Integer.toBinaryString(label).length() - 1.
    (here i is the level)

2. Loop until reaching the root (label = 1):

    Add the current label to the list.

    Move up one level (level--).

    In a zigzag tree, to get the actual parent, first:

    2.1. Find the "normal" parent with label / 2.

    2.2. Then, if the level is reversed, mirror the value using:

        label = label >> 1;
        label = label ^ ((1 << level) - 1);
    This will flip all the bits except the leftmost bit( if label is 7(111), we will get 4(100)).
3. Add root (1) to the list after the loop ends and reverse the list to get the path from root to label.

**Complexity**

- Time complexity:
- O(log n) where n = label
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
- O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/path-in-zigzag-labelled-binary-tree/solutions/6700821/)_

```java
import java.util.*;

public class Solution1104_PathInZigzagLabelledBinaryTree {
    public List<Integer> pathInZigZagTree(int label) {
        List<Integer> l = new ArrayList<>();
        int i = Integer.toBinaryString(label).length()-1;
        while(label>1) {
            l.add(label);
            i--;
            label = label>>1;
            label = label^((1<<i)-1);
        }
        l.add(1);
        Collections.reverse(l);
        return l;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1104_PathInZigzagLabelledBinaryTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_1104_path_in_zigzag_labelled_binary_tree/java/Solution1104_PathInZigzagLabelledBinaryTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
