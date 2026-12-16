<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1022 — Sum of Root To Leaf Binary Numbers

### *Trees & Tries · Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1022** | 🟢 Easy | Tree, Depth-First Search, Binary Tree | [`Solution1022_SumOfRootToLeafBinaryNumbers_Approach1.java`](./Solution1022_SumOfRootToLeafBinaryNumbers_Approach1.java) · [`Solution1022_SumOfRootToLeafBinaryNumbers_Approach2.java`](./Solution1022_SumOfRootToLeafBinaryNumbers_Approach2.java) | [Open Problem](https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a binary tree where each node has a value `0` or `1`. Each root-to-leaf path represents a binary number starting with the most significant bit.

  * For example, if the path is `0 -> 1 -> 1 -> 0 -> 1`, then this could represent `01101` in binary, which is `13`.



For all leaves in the tree, consider the numbers represented by the path from the root to that leaf. Return _the sum of these numbers_.

The test cases are generated so that the answer fits in a **32-bits** integer.

**Example 1:**

![](./images/lc_1022_sum_of_root_to_leaf_binary_numbers_img1.png)
    
    
    **Input:** root = [1,0,1,0,1,0,1]
    **Output:** 22
    **Explanation:**(100) + (101) + (110) + (111) = 4 + 5 + 6 + 7 = 22
    

**Example 2:**
    
    
    **Input:** root = [0]
    **Output:** 0
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 1000]`.
  * `Node.val` is `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: 🔥Naruto Beats 100% | See It In Action | Video🔥 — [`Solution1022_SumOfRootToLeafBinaryNumbers_Approach1.java`](./Solution1022_SumOfRootToLeafBinaryNumbers_Approach1.java)

#### 📝 Explanation

**[SEE IT VISUALLY](https://code-crusaders-leetcode.vercel.app/potd/1022-sum-root-to-leaf-binary-numbers)🔥🔗**

 [potd/1022-sum-root-to-leaf-binary-numbers](https://code-crusaders-leetcode.vercel.app/potd/1022-sum-root-to-leaf-binary-numbers)🔗👆

**Explained Simply 👇**

---

**1022. Sum of Root To Leaf Binary Numbers**

---

**Problem Understanding**

You’re given a binary tree.

Each node has value:

Every root → leaf path forms a **binary number**.

You must:

1. Convert each root → leaf path into a decimal number.
2. Add all of them.
3. Return the total sum.

---

**Key Idea**

When moving down the tree:

If current number = `curr`
Next node value = `bit`

We update:

Because:

Appending a binary digit = multiply by 2 and add the digit.

Example:

That’s exactly what we do while going down the tree.

---

**Approach**

We use **DFS (Depth First Search)**.

At each node:

1. Update current number.
2. If it is a leaf → return current number.
3. Otherwise → return left sum + right sum.

---

**Why DFS?**

Because we need to explore every root → leaf path.

> "Naruto: So we go deep till the end of one path first? 🌪️"
> "Kakashi: Exactly. One full path. Then the next."

---

**Step-by-Step Flow**

Suppose tree is:

Paths:

Sum:

> "Naruto: Each path is like forming a secret code scroll 🌀"

---

**Complexity**

Time Complexity:

(visit every node once)

Space Complexity:

(recursion stack height)

Worst case: O(n)
Balanced tree: O(log n)

---

**Recap**

* Start with number = 0
* Move down the tree
* Shift left (×2)
* Add node value
* If leaf → add to answer
* Return total

> "Naruto: So we build the number while walking down the path? ⚡"
> "Sasuke: Yes. No strings. Just logic."

**PLEASE UPVOTE IF IT HELPED 😊👍**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/solutions/7604274/)_

```java
import java.util.*;

public class Solution1022_SumOfRootToLeafBinaryNumbers_Approach1 {
    
    public int sumRootToLeaf(TreeNode root) {
        return dfs(root, 0);
    }
    
    private int dfs(TreeNode node, int current) {
        if (node == null) {
            return 0;
        }
        
        current = current * 2 + node.val;
        
        if (node.left == null && node.right == null) {
            return current;
        }
        
        return dfs(node.left, current) + dfs(node.right, current);
    }
}
```

### 💡 Approach 2: Sum of Root To Leaf Binary Numbers | Beats 100% | Most Efficient | Java | C++ — [`Solution1022_SumOfRootToLeafBinaryNumbers_Approach2.java`](./Solution1022_SumOfRootToLeafBinaryNumbers_Approach2.java)

#### 📝 Explanation

**Intuition**

Each path from root to leaf represents a binary number.

While moving from root to child, we are adding one bit to the number.
In binary, adding a new bit means shifting the current number left (multiply by 2) and adding the node value (0 or 1).

So at every node:
currentNumber = currentNumber * 2 + node.val

When we reach a leaf node, the binary number for that path is complete.
We return that value and add it to the final answer.

This way, every root-to-leaf path contributes one number.

**Approach**

We use Depth First Search (DFS).

1. Start DFS from the root with current value = 0.
2. At each node:
   - Update the current value:
     current = current * 2 + node.val
3. Check if the node is a leaf (left == null and right == null):
   - If yes, return current value.
4. Otherwise:
   - Recursively compute the sum from left subtree
   - Recursively compute the sum from right subtree
   - Return their sum

The recursion naturally explores all root-to-leaf paths and accumulates the total sum.

**Complexity**

- Time complexity: $$O(N)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(H)$$
   >H is the hight of the tree
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/solutions/7603862/)_

```java
import java.util.*;

public class Solution1022_SumOfRootToLeafBinaryNumbers_Approach2 {
    public int sumRootToLeaf(TreeNode root) {
        return DFS(root, 0);
    }

    public int DFS(TreeNode rt, int x) {
        if (rt==null) return 0;
        x = x*2 + rt.val;
        if(rt.left==rt.right) return x;
        return DFS(rt.left, x) + DFS(rt.right, x);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1022_SumOfRootToLeafBinaryNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1022_sum_of_root_to_leaf_binary_numbers/java/Solution1022_SumOfRootToLeafBinaryNumbers_Approach1Test.java)
- [`Solution1022_SumOfRootToLeafBinaryNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1022_sum_of_root_to_leaf_binary_numbers/java/Solution1022_SumOfRootToLeafBinaryNumbers_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
