<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #654 — Maximum Binary Tree

### *Trees & Tries · Array, Divide and Conquer, Stack, Tree, Monotonic Stack, Binary Tree, Cartesian Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#654** | 🟡 Medium | Array, Divide and Conquer, Stack, Tree, Monotonic Stack, Binary Tree, Cartesian Tree | [`Solution0654_MaximumBinaryTree_Approach1.java`](./Solution0654_MaximumBinaryTree_Approach1.java) · [`Solution0654_MaximumBinaryTree_Approach2.java`](./Solution0654_MaximumBinaryTree_Approach2.java) · [`Solution0654_MaximumBinaryTree_Approach3.java`](./Solution0654_MaximumBinaryTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` with no duplicates. A **maximum binary tree** can be built recursively from `nums` using the following algorithm:

  1. Create a root node whose value is the maximum value in `nums`.
  2. Recursively build the left subtree on the **subarray prefix** to the **left** of the maximum value.
  3. Recursively build the right subtree on the **subarray suffix** to the **right** of the maximum value.



Return _the**maximum binary tree** built from _`nums`.

**Example 1:**

![](./images/lc_0654_maximum_binary_tree_img1.jpg)
    
    
    **Input:** nums = [3,2,1,6,0,5]
    **Output:** [6,3,5,null,2,0,null,null,1]
    **Explanation:** The recursive calls are as follow:
    - The largest value in [3,2,1,6,0,5] is 6. Left prefix is [3,2,1] and right suffix is [0,5].
        - The largest value in [3,2,1] is 3. Left prefix is [] and right suffix is [2,1].
            - Empty array, so no child.
            - The largest value in [2,1] is 2. Left prefix is [] and right suffix is [1].
                - Empty array, so no child.
                - Only one element, so child is a node with value 1.
        - The largest value in [0,5] is 5. Left prefix is [0] and right suffix is [].
            - Only one element, so child is a node with value 0.
            - Empty array, so no child.
    

**Example 2:**

![](./images/lc_0654_maximum_binary_tree_img2.jpg)
    
    
    **Input:** nums = [3,2,1]
    **Output:** [3,null,2,null,1]
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `0 <= nums[i] <= 1000`
  * All integers in `nums` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0654_MaximumBinaryTree_Approach1.java`](./Solution0654_MaximumBinaryTree_Approach1.java)

```java
import java.util.*;

public class Solution0654_MaximumBinaryTree_Approach1 {
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        return construct(nums, 0, nums.length);
    }
    public TreeNode construct(int[] nums, int l, int r) {
        if (l == r)
            return null;
        int max_i = max(nums, l, r);
        TreeNode root = new TreeNode(nums[max_i]);
        root.left = construct(nums, l, max_i);
        root.right = construct(nums, max_i + 1, r);
        return root;
    }
    public int max(int[] nums, int l, int r) {
        int max_i = l;
        for (int i = l; i < r; i++) {
            if (nums[max_i] < nums[i])
                max_i = i;
        }
        return max_i;
    }
}
```

### 💡 Approach 2: Java || Python || ✅Monotonic Decreasing Stack || Clean code🔥🔥 — [`Solution0654_MaximumBinaryTree_Approach2.java`](./Solution0654_MaximumBinaryTree_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks us to build a Maximum Binary Tree such that:

- The root is the maximum element in the array.

- The left subtree is the maximum binary tree of the elements to the left.

- The right subtree is the maximum binary tree of the elements to the right.

The recursive approach works but may degrade to O(n²) if the array is sorted (always searching for the maximum and slicing subarrays).

We can do better by observing that each number in the array:

- Becomes a parent for all the numbers smaller than it to its left (they get popped off the stack).

- Becomes the right child of the nearest greater number to its left (the one that remains in the stack).

This leads to a monotonic decreasing stack solution that constructs the tree in O(n).

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize an empty stack to maintain nodes in decreasing order of values.

2. For each num in nums:

    - Create a new TreeNode current.

    - While the stack is not empty and the top element is smaller than num:

        - Pop nodes and set them as the left child of current.

    - If the stack is not empty after popping:

        - The current top (a larger number) should have current as its right child.

    - Push current onto the stack.

3. At the end, the bottom of the stack holds the root of the tree.

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**🥺Please Upvote🥺**

_Explanation source: [original post](https://leetcode.com/problems/maximum-binary-tree/solutions/7238071/)_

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
public class Solution0654_MaximumBinaryTree_Approach2 {
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        
        Stack<TreeNode> stack = new Stack<>();
        for(int num: nums) {

            TreeNode current = new TreeNode(num);
            while(!stack.isEmpty() && stack.peek().val < num) {
                current.left = stack.pop();
            }
            if(!stack.isEmpty()) {
                stack.peek().right = current;
            }
            stack.push(current);
        }
        while(stack.size() > 1) {
            stack.pop();
        }
        return stack.peek();
    }
}
```

### 💡 Approach 3: 100% Beats solution — [`Solution0654_MaximumBinaryTree_Approach3.java`](./Solution0654_MaximumBinaryTree_Approach3.java)

#### 📝 Explanation

**Intuition**

The largest element in the array will always become the root of the Maximum Binary Tree.

So, for every subarray:

Find the maximum element.
Create a node using that element.
Recursively construct the left subtree using elements before the maximum.
Recursively construct the right subtree using elements after the maximum.

If there are no elements in the range, return null.

**Approach**

1.Start with the entire array.
2.Find the maximum element and its index in the current range.
3.Make the maximum element the root.
4.Recursively construct the left subtree from start to index - 1.
5.Recursively construct the right subtree from index + 1 to end.
6.Return the root.

**Complexity**

- Time complexity:
**Time complexity:** \(O(n^2)\) in the worst case, because we may scan the array repeatedly to find the maximum element.

**Space complexity:** \(O(n)\) for the recursion stack in the worst case.

_Explanation source: [original post](https://leetcode.com/problems/maximum-binary-tree/solutions/8517537/)_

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
public class Solution0654_MaximumBinaryTree_Approach3 {
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        return helper(nums,0,nums.length-1);
    }
    public TreeNode helper(int[] nums,int start,int end){
        if(start>end)return null;
        int max = nums[start];
        int index = start;
        for(int i = start;i<=end;i++){
              if(nums[i]>max){
                max = nums[i];
                index = i;
            }
        }
        TreeNode root = new TreeNode(max);
        root.left = helper(nums,start,index-1);
        root.right = helper(nums,index+1,end);
        return root;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0654_MaximumBinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0654_maximum_binary_tree/java/Solution0654_MaximumBinaryTree_Approach1Test.java)
- [`Solution0654_MaximumBinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0654_maximum_binary_tree/java/Solution0654_MaximumBinaryTree_Approach2Test.java)
- [`Solution0654_MaximumBinaryTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0654_maximum_binary_tree/java/Solution0654_MaximumBinaryTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
