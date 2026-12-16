<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #558 — Logical OR of Two Binary Grids Represented as Quad-Trees

### *Trees & Tries · Divide and Conquer, Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#558** | 🟡 Medium | Divide and Conquer, Tree | [`Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach1.java`](./Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach1.java) · [`Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach2.java`](./Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach2.java) · [`Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach3.java`](./Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach3.java) | [Open Problem](https://leetcode.com/problems/logical-or-of-two-binary-grids-represented-as-quad-trees/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A Binary Matrix is a matrix in which all the elements are either **0** or **1**.

Given `quadTree1` and `quadTree2`. `quadTree1` represents a `n * n` binary matrix and `quadTree2` represents another `n * n` binary matrix.

Return _a Quad-Tree_ representing the `n * n` binary matrix which is the result of **logical bitwise OR** of the two binary matrixes represented by `quadTree1` and `quadTree2`.

Notice that you can assign the value of a node to **True** or **False** when `isLeaf` is **False** , and both are **accepted** in the answer.

A Quad-Tree is a tree data structure in which each internal node has exactly four children. Besides, each node has two attributes:

  * `val`: True if the node represents a grid of 1's or False if the node represents a grid of 0's.
  * `isLeaf`: True if the node is leaf node on the tree or False if the node has the four children.


    
    
    class Node {
        public boolean val;
        public boolean isLeaf;
        public Node topLeft;
        public Node topRight;
        public Node bottomLeft;
        public Node bottomRight;
    }

We can construct a Quad-Tree from a two-dimensional area using the following steps:

  1. If the current grid has the same value (i.e all `1's` or all `0's`) set `isLeaf` True and set `val` to the value of the grid and set the four children to Null and stop.
  2. If the current grid has different values, set `isLeaf` to False and set `val` to any value and divide the current grid into four sub-grids as shown in the photo.
  3. Recurse for each of the children with the proper sub-grid.

![](./images/lc_0558_logical_or_of_two_binary_grids_represented_as_quad_trees_img1.png)

If you want to know more about the Quad-Tree, you can refer to the [wiki](https://en.wikipedia.org/wiki/Quadtree).

**Quad-Tree format:**

The input/output represents the serialized format of a Quad-Tree using level order traversal, where `null` signifies a path terminator where no node exists below.

It is very similar to the serialization of the binary tree. The only difference is that the node is represented as a list `[isLeaf, val]`.

If the value of `isLeaf` or `val` is True we represent it as **1** in the list `[isLeaf, val]` and if the value of `isLeaf` or `val` is False we represent it as **0**.

**Example 1:**

![](./images/lc_0558_logical_or_of_two_binary_grids_represented_as_quad_trees_img2.png) ![](./images/lc_0558_logical_or_of_two_binary_grids_represented_as_quad_trees_img3.png)
    
    
    **Input:** quadTree1 = [[0,1],[1,1],[1,1],[1,0],[1,0]]
    , quadTree2 = [[0,1],[1,1],[0,1],[1,1],[1,0],null,null,null,null,[1,0],[1,0],[1,1],[1,1]]
    **Output:** [[0,0],[1,1],[1,1],[1,1],[1,0]]
    **Explanation:** quadTree1 and quadTree2 are shown above. You can see the binary matrix which is represented by each Quad-Tree.
    If we apply logical bitwise OR on the two binary matrices we get the binary matrix below which is represented by the result Quad-Tree.
    Notice that the binary matrices shown are only for illustration, you don't have to construct the binary matrix to get the result tree.
    ![](./images/lc_0558_logical_or_of_two_binary_grids_represented_as_quad_trees_img4.png)
    

**Example 2:**
    
    
    **Input:** quadTree1 = [[1,0]], quadTree2 = [[1,0]]
    **Output:** [[1,0]]
    **Explanation:** Each tree represents a binary matrix of size 1*1. Each matrix contains only zero.
    The resulting matrix is of size 1*1 with also zero.
    

**Constraints:**

  * `quadTree1` and `quadTree2` are both **valid** Quad-Trees each representing a `n * n` grid.
  * `n == 2^x` where `0 <= x <= 9`.

---

## ☕ Java Solutions

### 💡 Approach 1: Doing this in Java because the Scala test runner won't compile — [`Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach1.java`](./Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach1.java)

```java
import java.util.*;

/*
// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft = null;
    public Node topRight = null;
    public Node bottomLeft = null;
    public Node bottomRight = null;

    public Node(boolean _val, boolean _isLeaf) {
        val = _val;
        isLeaf = _isLeaf;
    }
};
*/

public class Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach1 {

    private static final Node LEAF_0 = new Node(false, true);
    private static final Node LEAF_1 = new Node(true, true);

    // shameful display!
    public Node intersect(Node quadTree1, Node quadTree2) {
        return union(quadTree1, quadTree2);
    }

    private static Node union(Node quadTree1, Node quadTree2) {

        if (quadTree1.isLeaf && quadTree1.val) return LEAF_1;
        if (quadTree2.isLeaf && quadTree2.val) return LEAF_1;
        if (quadTree1.isLeaf && quadTree2.isLeaf) return LEAF_0;
        if (quadTree1.isLeaf) return quadTree2;
        if (quadTree2.isLeaf) return quadTree1;

        final Node topLeft = union(quadTree1.topLeft, quadTree2.topLeft);
        final Node topRight = union(quadTree1.topRight, quadTree2.topRight);
        final Node bottomLeft = union(quadTree1.bottomLeft, quadTree2.bottomLeft);
        final Node bottomRight = union(quadTree1.bottomRight, quadTree2.bottomRight);

        if (topLeft.isLeaf && topLeft.val
                && topRight.isLeaf && topRight.val
                && bottomLeft.isLeaf && bottomLeft.val
                && bottomRight.isLeaf && bottomRight.val) return LEAF_1;
        final Node result = new Node(false, false);
        result.topLeft = topLeft;
        result.topRight = topRight;
        result.bottomLeft = bottomLeft;
        result.bottomRight = bottomRight;
        return result;
    }
}
```

### 💡 Approach 2: Runtime 0 ms |Beats 100.00% — [`Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach2.java`](./Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/logical-or-of-two-binary-grids-represented-as-quad-trees/solutions/7655279/)_

```java
import java.util.*;

public class Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach2 {
    public Node intersect(Node quadTree1, Node quadTree2) {
        // Case 1: quadTree1 is leaf
        if (quadTree1.isLeaf) {
            if (quadTree1.val) return new Node(true, true);
            return quadTree2;
        }

        // Case 2: quadTree2 is leaf
        if (quadTree2.isLeaf) {
            if (quadTree2.val) return new Node(true, true);
            return quadTree1;
        }

        // Case 3: both are non-leaf → recurse
        Node topLeft = intersect(quadTree1.topLeft, quadTree2.topLeft);
        Node topRight = intersect(quadTree1.topRight, quadTree2.topRight);
        Node bottomLeft = intersect(quadTree1.bottomLeft, quadTree2.bottomLeft);
        Node bottomRight = intersect(quadTree1.bottomRight, quadTree2.bottomRight);

        // Optimization: compress if possible
        if (topLeft.isLeaf && topRight.isLeaf &&
            bottomLeft.isLeaf && bottomRight.isLeaf &&
            topLeft.val == topRight.val &&
            topLeft.val == bottomLeft.val &&
            topLeft.val == bottomRight.val) {
            
            return new Node(topLeft.val, true);
        }

        return new Node(false, false, topLeft, topRight, bottomLeft, bottomRight);
    }
}
```

### 💡 Approach 3: java code — [`Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach3.java`](./Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/logical-or-of-two-binary-grids-represented-as-quad-trees/solutions/7423983/)_

```java
import java.util.*;

public class Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach3 {
    public Node intersect(Node quadTree1, Node quadTree2) {
        // If one of the nodes is leaf
        if (quadTree1.isLeaf) {
            if (quadTree1.val) return new Node(true, true, null, null, null, null);
            else return quadTree2; // just return the other node
        }
        if (quadTree2.isLeaf) {
            if (quadTree2.val) return new Node(true, true, null, null, null, null);
            else return quadTree1;
        }

        // Both are not leaf, recurse on children
        Node topLeft = intersect(quadTree1.topLeft, quadTree2.topLeft);
        Node topRight = intersect(quadTree1.topRight, quadTree2.topRight);
        Node bottomLeft = intersect(quadTree1.bottomLeft, quadTree2.bottomLeft);
        Node bottomRight = intersect(quadTree1.bottomRight, quadTree2.bottomRight);

        // Merge children if all 4 are leaves with same value
        if (topLeft.isLeaf && topRight.isLeaf && bottomLeft.isLeaf && bottomRight.isLeaf &&
            topLeft.val == topRight.val && topLeft.val == bottomLeft.val && topLeft.val == bottomRight.val) {
            return new Node(true, topLeft.val, null, null, null, null);
        }

        return new Node(false, false, topLeft, topRight, bottomLeft, bottomRight);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0558_logical_or_of_two_binary_grids_represented_as_quad_trees/java/Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach1Test.java)
- [`Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0558_logical_or_of_two_binary_grids_represented_as_quad_trees/java/Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach2Test.java)
- [`Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0558_logical_or_of_two_binary_grids_represented_as_quad_trees/java/Solution0558_LogicalOrOfTwoBinaryGridsRepresentedAsQuadTrees_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
