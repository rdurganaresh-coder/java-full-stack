<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #101 — Symmetric Tree

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#101** | 🟢 Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0101_SymmetricTree_Approach1.java`](./Solution0101_SymmetricTree_Approach1.java) · [`Solution0101_SymmetricTree_Approach2.java`](./Solution0101_SymmetricTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/symmetric-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, _check whether it is a mirror of itself_ (i.e., symmetric around its center).

**Example 1:**

![](./images/lc_0101_symmetric_tree_img1.jpg)
    
    
    **Input:** root = [1,2,2,3,4,4,3]
    **Output:** true
    

**Example 2:**

![](./images/lc_0101_symmetric_tree_img2.jpg)
    
    
    **Input:** root = [1,2,2,null,3,null,3]
    **Output:** false
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 1000]`.
  * `-100 <= Node.val <= 100`



**Follow up:** Could you solve it both recursively and iteratively?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Going to left side and right side at the same time — [`Solution0101_SymmetricTree_Approach1.java`](./Solution0101_SymmetricTree_Approach1.java)

#### 📝 Explanation

**Intuition**

Going to left side and right side at the same time

---

**Solution Video**

**[⭐️ Symmetric Tree video is available from here](https://youtu.be/ywAZyIjRmoo)**

Thank you for your support!

---

**Approach**

We are going to left side and right side at the same time.

We have two base cases.

---

◽️ Base Cases

If both sides are null at the same time, return `True` because we reach the end of a tree.

If one of sides is null, return `False` because it's not symmetric.

---

**How we move to left side and right side?**

Look at the tree below. This is a `True` case.

Every time we have to compare two nodes from both sides.

---

⭐️ Points

If we go left on the left side, we should go right on the right side.(= node `2` case).

If we go right on the left side, we should go left on the right side.(= node `3` case).

---

**Because `True` case of the tree is like mirror from center line.**

Easy!😄
Let's see solution codes!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(h)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**1. **Helper Function `is_mirror` Definition**

- **Explanation**: `is_mirror` is a nested helper function that checks if two subtrees (`n1` and `n2`) are mirror images of each other. This function will be called recursively to compare corresponding nodes in the left and right subtrees of the tree.

**2. **Base Case: Both Nodes Are `None`**

- **Explanation**: If both `n1` and `n2` are `None`, it means that both corresponding nodes in the left and right subtrees are absent. Since an empty subtree is symmetric to another empty subtree, this part of the code returns `True`.

**3. **Base Case: One Node Is `None` and the Other Is Not**

- **Explanation**: If one of the nodes (`n1` or `n2`) is `None` while the other is not, it means that the structure of the two subtrees is different, and therefore they cannot be mirror images of each other. This part of the code returns `False`.

**4. **Recursive Case: Compare Values and Subtrees**

- **Explanation**: This line checks three conditions:
  1. The values of `n1` and `n2` should be the same (`n1.val == n2.val`).
  2. The left subtree of `n1` should be a mirror image of the right subtree of `n2` (`is_mirror(n1.left, n2.right)`).
  3. The right subtree of `n1` should be a mirror image of the left subtree of `n2` (`is_mirror(n1.right, n2.left)`).

  If all three conditions are `True`, the function returns `True`, indicating that the subtrees rooted at `n1` and `n2` are mirror images of each other.

**5. **Initial Call to `is_mirror`**

- **Explanation**: The `isSymmetric` method calls the `is_mirror` function with the left and right children of the root node (`root.left` and `root.right`). This initiates the recursive process of checking whether the left and right subtrees of the root are mirror images of each other.

**6. **Return the Result**

- **Explanation**: The final result of the `is_mirror` function call determines whether the tree is symmetric. If the left and right subtrees of the root are mirror images, the function returns `True`; otherwise, it returns `False`.

---

**⭐️ Subscribe URL**

---

**Related Video**

**[⭐️ 100 Same Tree video is available from here](https://youtu.be/tRFQ7p0ucUw)**

_Explanation source: [original post](https://leetcode.com/problems/symmetric-tree/solutions/6104800/)_

```java
import java.util.*;

public class Solution0101_SymmetricTree_Approach1 {
    public boolean isSymmetric(TreeNode root) {
        return isMirror(root.left, root.right);
    }
    
    private boolean isMirror(TreeNode n1, TreeNode n2) {
        if (n1 == null && n2 == null) {
            return true;
        }
        
        if (n1 == null || n2 == null) {
            return false;
        }
        
        return n1.val == n2.val && isMirror(n1.left, n2.right) && isMirror(n1.right, n2.left);
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0101_SymmetricTree_Approach2.java`](./Solution0101_SymmetricTree_Approach2.java)

```java
import java.util.*;

public class Solution0101_SymmetricTree_Approach2 {
    public boolean isSymmetric(TreeNode root) {
        return dfs(root.left,root.right);
    }
    private boolean dfs(TreeNode a, TreeNode b){
        if(a == null && b == null ){
            return true;
        }
        if(a == null || b == null ){
            return false;
        }else if(a.val != b.val){
            return false;
        }else{ // normal path
            return dfs(a.left,b.right) && dfs(a.right,b.left) ;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0101_SymmetricTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0101_symmetric_tree/java/Solution0101_SymmetricTree_Approach1Test.java)
- [`Solution0101_SymmetricTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0101_symmetric_tree/java/Solution0101_SymmetricTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
