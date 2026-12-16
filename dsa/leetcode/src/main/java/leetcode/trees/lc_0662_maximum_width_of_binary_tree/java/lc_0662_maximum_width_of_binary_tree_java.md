<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #662 — Maximum Width of Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#662** | 🟡 Medium | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0662_MaximumWidthOfBinaryTree_Approach1.java`](./Solution0662_MaximumWidthOfBinaryTree_Approach1.java) · [`Solution0662_MaximumWidthOfBinaryTree_Approach2.java`](./Solution0662_MaximumWidthOfBinaryTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-width-of-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _the**maximum width** of the given tree_.

The **maximum width** of a tree is the maximum **width** among all levels.

The **width** of one level is defined as the length between the end-nodes (the leftmost and rightmost non-null nodes), where the null nodes between the end-nodes that would be present in a complete binary tree extending down to that level are also counted into the length calculation.

It is **guaranteed** that the answer will in the range of a **32-bit** signed integer.

**Example 1:**

![](./images/lc_0662_maximum_width_of_binary_tree_img1.jpg)
    
    
    **Input:** root = [1,3,2,5,3,null,9]
    **Output:** 4
    **Explanation:** The maximum width exists in the third level with length 4 (5,3,null,9).
    

**Example 2:**

![](./images/lc_0662_maximum_width_of_binary_tree_img2.jpg)
    
    
    **Input:** root = [1,3,2,5,null,null,9,6,null,7]
    **Output:** 7
    **Explanation:** The maximum width exists in the fourth level with length 7 (6,null,null,null,null,null,7).
    

**Example 3:**

![](./images/lc_0662_maximum_width_of_binary_tree_img3.jpg)
    
    
    **Input:** root = [1,3,2,5]
    **Output:** 2
    **Explanation:** The maximum width exists in the second level with length 2 (3,2).
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 3000]`.
  * `-100 <= Node.val <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0662_MaximumWidthOfBinaryTree_Approach1.java`](./Solution0662_MaximumWidthOfBinaryTree_Approach1.java)

#### 📝 Explanation

---

**Intuition**

The problem requires finding the **maximum width** of a binary tree. The width of a level is defined as the **distance between the leftmost and rightmost non-null nodes** in that level. Instead of storing all nodes explicitly, we can track their positions using an **indexing system** similar to a **binary heap** representation.

---

**Approach**

1. **Use a Queue for Level Order Traversal**
   - Store each node along with its position index.
   - The position of a node in **zero-based** indexing:
     - Left child: `2 * pos`
     - Right child: `2 * pos + 1`

2. **Track Width at Each Level**
   - At each level, store the **position of the leftmost and rightmost node**.
   - Compute the width as `rightmost - leftmost + 1`.
   - Update `maxWidth` accordingly.

3. **Edge Cases Considered**
   - **Single Node** → Width is `1`.
   - **Sparse Trees** → Ensures gaps in positions don’t affect the width.
   - **Deep Trees** → Handles large trees efficiently using indexing.

---

**Complexity Analysis**

- **Time Complexity**:
  - **O(n)**, since we visit each node once.

- **Space Complexity**:
  - **O(n)** in the worst case (if the tree is skewed, requiring storage for all nodes in memory).

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/maximum-width-of-binary-tree/solutions/6408908/)_

```java
import java.util.*;

class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int x) { val = x; }
}

public class Solution0662_MaximumWidthOfBinaryTree_Approach1 {
    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) return 0;

        Queue<Pair<TreeNode, Integer>> queue = new LinkedList<>();
        queue.offer(new Pair<>(root, 0));
        int maxWidth = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            int levelStart = queue.peek().getValue();
            int levelEnd = 0;

            for (int i = 0; i < levelSize; i++) {
                Pair<TreeNode, Integer> entry = queue.poll();
                TreeNode node = entry.getKey();
                int position = entry.getValue();
                levelEnd = position;

                if (node.left != null) queue.offer(new Pair<>(node.left, position * 2));
                if (node.right != null) queue.offer(new Pair<>(node.right, position * 2 + 1));
            }

            maxWidth = Math.max(maxWidth, levelEnd - levelStart + 1);
        }

        return maxWidth;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0662_MaximumWidthOfBinaryTree_Approach2.java`](./Solution0662_MaximumWidthOfBinaryTree_Approach2.java)

```java
import java.util.*;

public class Solution0662_MaximumWidthOfBinaryTree_Approach2 {
    public int widthOfBinaryTree(TreeNode root) {
        int res = 0;
        Queue<tuple> q = new LinkedList<>();
        q.add(new tuple(root, 1, 0));
        int prevLevel = 0, prevNum = 1;

        while(!q.isEmpty()){
            tuple curr = q.poll();
            TreeNode node = curr.node;
            int num = curr.num, level = curr.level;

            if(level > prevLevel){
                prevLevel = level;
                prevNum = num;
            }
            res = Math.max(res, num - prevNum + 1);
            if(node.left != null)
                q.add(new tuple(node.left, num*2, level + 1));
            if(node.right != null)
                q.add(new tuple(node.right, num*2 + 1, level + 1));    
        }
        return res;
    }
}
class tuple{
    TreeNode node;
    int num;
    int level;

    public tuple(TreeNode node, int num, int level){
        this.node = node;
        this.num = num;
        this.level = level;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0662_MaximumWidthOfBinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0662_maximum_width_of_binary_tree/java/Solution0662_MaximumWidthOfBinaryTree_Approach1Test.java)
- [`Solution0662_MaximumWidthOfBinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0662_maximum_width_of_binary_tree/java/Solution0662_MaximumWidthOfBinaryTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
