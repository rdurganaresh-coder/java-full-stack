<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #427 — Construct Quad Tree

### *Trees & Tries · Array, Divide and Conquer, Tree, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#427** | 🟡 Medium | Array, Divide and Conquer, Tree, Matrix | [`Solution0427_ConstructQuadTree_Approach1.java`](./Solution0427_ConstructQuadTree_Approach1.java) · [`Solution0427_ConstructQuadTree_Approach2.java`](./Solution0427_ConstructQuadTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/construct-quad-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a `n * n` matrix `grid` of `0's` and `1's` only. We want to represent `grid` with a Quad-Tree.

Return _the root of the Quad-Tree representing_`grid`.

A Quad-Tree is a tree data structure in which each internal node has exactly four children. Besides, each node has two attributes:

  * `val`: True if the node represents a grid of 1's or False if the node represents a grid of 0's. Notice that you can assign the `val` to True or False when `isLeaf` is False, and both are accepted in the answer.
  * `isLeaf`: True if the node is a leaf node on the tree or False if the node has four children.


    
    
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

![](./images/lc_0427_construct_quad_tree_img1.png)

If you want to know more about the Quad-Tree, you can refer to the [wiki](https://en.wikipedia.org/wiki/Quadtree).

**Quad-Tree format:**

You don't need to read this section for solving the problem. This is only if you want to understand the output format here. The output represents the serialized format of a Quad-Tree using level order traversal, where `null` signifies a path terminator where no node exists below.

It is very similar to the serialization of the binary tree. The only difference is that the node is represented as a list `[isLeaf, val]`.

If the value of `isLeaf` or `val` is True we represent it as **1** in the list `[isLeaf, val]` and if the value of `isLeaf` or `val` is False we represent it as **0**.

**Example 1:**

![](./images/lc_0427_construct_quad_tree_img2.png)
    
    
    **Input:** grid = [[0,1],[1,0]]
    **Output:** [[0,1],[1,0],[1,1],[1,1],[1,0]]
    **Explanation:** The explanation of this example is shown below:
    Notice that 0 represents False and 1 represents True in the photo representing the Quad-Tree.
    ![](./images/lc_0427_construct_quad_tree_img3.png)
    

**Example 2:**

![](./images/lc_0427_construct_quad_tree_img4.png)
    
    
    **Input:** grid = [[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0],[1,1,1,1,1,1,1,1],[1,1,1,1,1,1,1,1],[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0],[1,1,1,1,0,0,0,0]]
    **Output:** [[0,1],[1,1],[0,1],[1,1],[1,0],null,null,null,null,[1,0],[1,0],[1,1],[1,1]]
    **Explanation:** All values in the grid are not the same. We divide the grid into four sub-grids.
    The topLeft, bottomLeft and bottomRight each has the same value.
    The topRight have different values so we divide it into 4 sub-grids where each has the same value.
    Explanation is shown in the photo below:
    ![](./images/lc_0427_construct_quad_tree_img5.png)
    

**Constraints:**

  * `n == grid.length == grid[i].length`
  * `n == 2^x` where `0 <= x <= 6`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution — [`Solution0427_ConstructQuadTree_Approach1.java`](./Solution0427_ConstructQuadTree_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

- Here we have to construct a Quadtree from a 2D binary grid, where each node of the Quadtree represents a square of the grid.

**What is Quad Tree ?**

- A Quadtree is represented by a tree of Node objects, where each Node has four children (topLeft, topRight, bottomLeft, and bottomRight) that represent the four quadrants of its square.
- A Quadtree is a way of dividing the picture into smaller and smaller sections, with each node in the tree representing a section of the picture. The tree is built recursively, which means it keeps calling itself until it reaches the smallest possible section.
<!-- Describe your first thoughts on how to solve this problem. -->

**Detail Explanation to Approach**

**Class Solution :**
- Here we have to create a tree-like structure called a Quadtree from a picture that is made up of only black and white squares.

- This is the class definition for the solution, which contains one public method called construct.
- This method takes a 2D integer array called grid as input, and it returns a Node object that represents the root of the Quadtree for that grid.
- The helper method (defined later) is used to construct the Quadtree recursively, starting from the entire grid.

**Helper Function :**
- See , first start with the entire picture and check if all the squares in that section are the same color.
- If they are, create a single node in the Quadtree to represent that section of the picture.
- If they aren\'t, split that section into four smaller squares and repeats the process for each one.
- Keep doing this until you reach a point where all the squares in a section are the same color, and create a node to represent that section.

- This is the helper method, which is a private recursive function used to construct the Quadtree. It takes four parameters:

1. grid: the 2D integer array representing the current sub-grid.
2. i: the row index of the top-left corner of the current sub-grid.
3. j: the column index of the top-left corner of the current sub-grid.
4. w: the width of the current sub-grid.

**allSame Method :**
- The `allSame` method is a way of checking if all the squares in a section of the picture are the same color.
- It checks each square in the section and compares it to the top-left square to see if they are the same color.
- If any square is a different color, it returns false, which means that the section is not all the same color.
- If it gets to the end of the loop and all squares are the same color, it returns true, which means that the section is all the same color.

- This is the allSame helper method, which checks if all the squares in a given sub-grid are the same color. It takes four parameters:

1. grid: the 2D integer array representing the full grid.
2. i: the row index of the top-left corner of the sub-grid.
3. j: the column index of the top-left corner of the sub-grid.
4. w: the width of the sub-grid.

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity : O(n^2 * log n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity : O(n^2)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Please Upvote\uD83D\uDC4D\uD83D\uDC4D**

*Let\'s Code it Up .
There may be minor syntax difference in C++ and Python*
**Codes [C++ |Java |Python3]**

**Please Upvote\uD83D\uDC4D\uD83D\uDC4D**

_Explanation source: [original post](https://leetcode.com/problems/construct-quad-tree/solutions/3234703/)_

```java
import java.util.*;

public class Solution0427_ConstructQuadTree_Approach1 {
     public Node construct(int[][] grid) {
        return make(grid, 0, 0, grid.length);
    }
    private Node make(int grid[][], int r, int c, int length) {
        if(length == 1)
            return new Node(grid[r][c] == 1? true : false, true);
        Node topLeft = make(grid, r, c, length/2);
        Node topRight = make(grid, r, c + length/2, length/2);
        Node bottomLeft = make(grid, r + length/2, c, length/2);
        Node bottomRight = make(grid, r + length/2, c + length/2, length/2);
        if(topLeft.val == topRight.val && bottomLeft.val == bottomRight.val && topLeft.val == bottomLeft.val && topLeft.isLeaf && topRight.isLeaf && bottomLeft.isLeaf && bottomRight.isLeaf)
            return new Node(topLeft.val, true);
        else
            return new Node(true, false, topLeft, topRight, bottomLeft, bottomRight);
    }
}
//Please upvote :)
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0427_ConstructQuadTree_Approach2.java`](./Solution0427_ConstructQuadTree_Approach2.java)

```java
import java.util.*;

public class Solution0427_ConstructQuadTree_Approach2 {

    private int[][] grid;

    public Node construct(int[][] grid) {
        this.grid = grid;
        return dfs(0, 0, grid.length);
    }

    private Node dfs(int row, int column, int n) {
        Node node = new Node();

        if (areAllEqual(row, column, n)) {
            node.isLeaf = true;
            node.val = grid[row][column] == 1;
        } else {
            n /= 2;
            node.isLeaf = false;
            node.val = false;

            node.topLeft = dfs(row, column, n);
            node.bottomLeft = dfs(row + n, column, n);
            node.topRight = dfs(row, column + n, n);
            node.bottomRight = dfs(row + n, column + n, n);
        }

        return node;
    }

    private boolean areAllEqual(int row, int column, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[row][column] != grid[row + i][column + j]) {
                    return false;
                }
            }
        }

        return true;
    }

}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0427_ConstructQuadTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0427_construct_quad_tree/java/Solution0427_ConstructQuadTree_Approach1Test.java)
- [`Solution0427_ConstructQuadTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0427_construct_quad_tree/java/Solution0427_ConstructQuadTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
