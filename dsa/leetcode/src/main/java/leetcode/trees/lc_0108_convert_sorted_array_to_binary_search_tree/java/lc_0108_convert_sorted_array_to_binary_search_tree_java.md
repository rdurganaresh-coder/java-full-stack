<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #108 — Convert Sorted Array to Binary Search Tree

### *Trees & Tries · Array, Divide and Conquer, Tree, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#108** | 🟢 Easy | Array, Divide and Conquer, Tree, Binary Search Tree, Binary Tree | [`Solution0108_ConvertSortedArrayToBinarySearchTree_Approach1.java`](./Solution0108_ConvertSortedArrayToBinarySearchTree_Approach1.java) · [`Solution0108_ConvertSortedArrayToBinarySearchTree_Approach2.java`](./Solution0108_ConvertSortedArrayToBinarySearchTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` where the elements are sorted in **ascending order** , convert _it to a_** _height-balanced_** _binary search tree_.

**Example 1:**

![](./images/lc_0108_convert_sorted_array_to_binary_search_tree_img1.jpg)
    
    
    **Input:** nums = [-10,-3,0,5,9]
    **Output:** [0,-3,9,-10,null,5]
    **Explanation:** [0,-10,5,null,-3,null,9] is also accepted:
    ![](./images/lc_0108_convert_sorted_array_to_binary_search_tree_img2.jpg)
    

**Example 2:**

![](./images/lc_0108_convert_sorted_array_to_binary_search_tree_img3.jpg)
    
    
    **Input:** nums = [1,3]
    **Output:** [3,1]
    **Explanation:** [1,null,3] and [3,1] are both height-balanced BSTs.
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^4 <= nums[i] <= 10^4`
  * `nums` is sorted in a **strictly increasing** order.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Find middle of Tree or Subtree! — [`Solution0108_ConvertSortedArrayToBinarySearchTree_Approach1.java`](./Solution0108_ConvertSortedArrayToBinarySearchTree_Approach1.java)

#### 📝 Explanation

**Intuition**

Find middle of Tree or Subtree!

**Solution Video**

**[⭐️ 108. Convert Sorted Array to Binary Search Tree video is available from here](https://youtu.be/_hXTS5gsiiw)**

Thank you for your support!

---

**Approach**

**🤔 What’s a Binary Search Tree (BST)?**

A Binary Search Tree is a special kind of binary tree where:

* All nodes in the **left subtree** are smaller than the root.
* All nodes in the **right subtree** are larger than the root.

Example:

A **height-balanced** BST means that the depth of the two subtrees of every node never differs by more than 1. This keeps operations like search, insert, and delete efficient (O(log n)).

---

**✨ The Key Idea**

To build a **balanced** BST from a sorted array, the best approach is:

* Pick the **middle element** as the root. This way, the left and right sides of the tree will be roughly balanced.
* Recursively repeat this process for the **left half** and the **right half** of the array.

This strategy guarantees a balanced binary search tree.

---

**🔁 How Recursion Helps**

Let’s say the array is:

We can build the tree like this:

1. Pick `4` (the middle) → it becomes the root.
2. Recursively build the **left subtree** with `[1, 2, 3]`
3. Recursively build the **right subtree** with `[5, 6, 7]`

This method ensures each subtree is as balanced as possible.

---

**🔍 Visual Example: `nums = [-10, -3, 0, 5, 9]`**

Let’s walk through how the tree is built step by step from this sorted array.

We want to build a **height-balanced binary search tree**, so at each step, we select the **middle element** of the current range to be the root of the (sub)tree.

**🟩 Step 1: Whole array `[-10, -3, 0, 5, 9]`**

* `left = 0`, `right = 4` → `mid = 2`
* `nums[2] = 0` becomes the **root** of the entire tree

**🟦 Step 2: Build left subtree with `[-10, -3]`**

* `left = 0`, `right = 1` → `mid = 0`
* `nums[0] = -10` becomes the **left child** of 0

**🟧 Step 3: Build right subtree of -10 using `[-3]`**

* `left = 1`, `right = 1` → `mid = 1`
* `nums[1] = -3` becomes the **right child** of -10

**🟨 Step 4: Build right subtree with `[5, 9]`**

* `left = 3`, `right = 4` → `mid = 3`
* `nums[3] = 5` becomes the **right child** of 0

**🟪 Step 5: Build right subtree of 5 using `[9]`**

* `left = 4`, `right = 4` → `mid = 4`
* `nums[4] = 9` becomes the **right child** of 5

---

**✅ Final Tree Structure**

* All elements are placed according to BST rules.
* The height difference between left and right subtrees at any node is at most 1 → **height-balanced**.
* All subtrees themselves are valid BSTs, formed using the same recursive strategy.

---

**📌 Key Concepts Recap**

* **Choose the middle** of the array/subarray as root.
* Recursively apply the same logic to left and right halves.

---

**✅ Conclusion**

This problem is a perfect example of combining:

* Binary Search Tree rules
* Divide-and-conquer thinking
* Recursion

Once you understand this pattern, you’ll find it much easier to tackle similar problems involving trees and recursion.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(log n)$$ or $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Coding Exercise**

If you use an original function, how do you write your code?

---

Thank you for reading my post.

⭐️ Similar question video

_Explanation source: [original post](https://leetcode.com/problems/convert-sorted-array-to-binary-search-tree/solutions/6892739/)_

```java
import java.util.*;

public class Solution0108_ConvertSortedArrayToBinarySearchTree_Approach1 {
    public TreeNode sortedArrayToBST(int[] nums) {
        return convert(nums, 0, nums.length - 1);        
    }

    private TreeNode convert(int[] nums, int left, int right) {
        if (left > right) {
            return null;
        }
        
        int mid = left + (right - left) / 2;
        
        TreeNode node = new TreeNode(nums[mid]);
        
        node.left = convert(nums, left, mid - 1);
        node.right = convert(nums, mid + 1, right);
        
        return node;
    }    
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0108_ConvertSortedArrayToBinarySearchTree_Approach2.java`](./Solution0108_ConvertSortedArrayToBinarySearchTree_Approach2.java)

```java
import java.util.*;

public class Solution0108_ConvertSortedArrayToBinarySearchTree_Approach2 {
    public TreeNode sortedArrayToBST(int[] nums) {
        return generateTree(nums, 0, nums.length - 1);
    }

    public TreeNode generateTree(int[] nums, int low, int high) {
        if (low > high) {
            return null;
        }

        int mid = low + ((high - low) / 2);
        TreeNode node = new TreeNode(nums[mid]);

        node.left = generateTree(nums, low, mid - 1);
        node.right = generateTree(nums, mid + 1, high);

        return node;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0108_ConvertSortedArrayToBinarySearchTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0108_convert_sorted_array_to_binary_search_tree/java/Solution0108_ConvertSortedArrayToBinarySearchTree_Approach1Test.java)
- [`Solution0108_ConvertSortedArrayToBinarySearchTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0108_convert_sorted_array_to_binary_search_tree/java/Solution0108_ConvertSortedArrayToBinarySearchTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
