<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1145 — Binary Tree Coloring Game

### *Trees & Tries · Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1145** | 🟡 Medium | Tree, Depth-First Search, Binary Tree | [`Solution1145_BinaryTreeColoringGame.java`](./Solution1145_BinaryTreeColoringGame.java) | [Open Problem](https://leetcode.com/problems/binary-tree-coloring-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Two players play a turn based game on a binary tree. We are given the `root` of this binary tree, and the number of nodes `n` in the tree. `n` is odd, and each node has a distinct value from `1` to `n`.

Initially, the first player names a value `x` with `1 <= x <= n`, and the second player names a value `y` with `1 <= y <= n` and `y != x`. The first player colors the node with value `x` red, and the second player colors the node with value `y` blue.

Then, the players take turns starting with the first player. In each turn, that player chooses a node of their color (red if player 1, blue if player 2) and colors an **uncolored** neighbor of the chosen node (either the left child, right child, or parent of the chosen node.)

If (and only if) a player cannot choose such a node in this way, they must pass their turn. If both players pass their turn, the game ends, and the winner is the player that colored more nodes.

You are the second player. If it is possible to choose such a `y` to ensure you win the game, return `true`. If it is not possible, return `false`.

**Example 1:**

![](./images/lc_1145_binary_tree_coloring_game_img1.png)
    
    
    **Input:** root = [1,2,3,4,5,6,7,8,9,10,11], n = 11, x = 3
    **Output:** true
    **Explanation:** The second player can choose the node with value 2.
    

**Example 2:**
    
    
    **Input:** root = [1,2,3], n = 3, x = 1
    **Output:** false
    

**Constraints:**

  * The number of nodes in the tree is `n`.
  * `1 <= x <= n <= 100`
  * `n` is odd.
  * 1 <= Node.val <= n
  * All the values of the tree are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: 🌳🎮 Binary Tree Coloring Game - JAVA 🔥 || DFS 📊 || Smart Observation 💡 — [`Solution1145_BinaryTreeColoringGame.java`](./Solution1145_BinaryTreeColoringGame.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
👉 Player 1 colors node x.

Now Player 2 wants to choose a node from the largest possible part of the tree.

After choosing node x, the tree gets divided into 3 parts:
🌿 Left subtree of x
🌿 Right subtree of x
🌿 Remaining upper part (parent side)

👉 If any one part contains more than half of the nodes,
Player 2 can always win by choosing that region.

**Approach**

<!-- Describe your approach to solving the problem. -->
1.  Use DFS to calculate subtree sizes
2. When node x is found:
    🌳Store left subtree size
    🌳Store right subtree size

3. Calculate upper part:
    up = n - (leftSize + rightSize + 1)

4. Find largest region:
    maxPart = max(up, leftSize, rightSize)
5. If largest part contains more than n / 2 nodes:
    Player 2 wins

**Complexity**

- Time complexity: **O(n)**
👉 Every node is visited once
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(h)**
👉 Recursion stack height
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/binary-tree-coloring-game/solutions/8167891/)_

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
public class Solution1145_BinaryTreeColoringGame {

    private int leftSize;
    private int rightSize;

    public boolean btreeGameWinningMove(TreeNode root, int n, int x) {
        leftSize = 0;
        rightSize = 0;

        dfs(root,x);

        int up = n - (leftSize + rightSize + 1);
        int maxPart = Math.max(up,Math.max(leftSize,rightSize));

        return maxPart > n / 2;
    }

    private int dfs(TreeNode root,int x){
        if(root == null)
            return 0;

        int left = dfs(root.left,x);
        int right = dfs(root.right,x);

        if(root.val == x){
            leftSize = left;
            rightSize = right;
        }

        return left + right + 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1145_BinaryTreeColoringGameTest.java`](../../../../../../test/java/leetcode/trees/lc_1145_binary_tree_coloring_game/java/Solution1145_BinaryTreeColoringGameTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
