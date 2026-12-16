<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #501 — Find Mode in Binary Search Tree

### *Trees & Tries · Tree, Depth-First Search, Binary Search Tree, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#501** | 🟢 Easy | Tree, Depth-First Search, Binary Search Tree, Binary Tree | [`Solution0501_FindModeInBinarySearchTree_Approach1.java`](./Solution0501_FindModeInBinarySearchTree_Approach1.java) · [`Solution0501_FindModeInBinarySearchTree_Approach2.java`](./Solution0501_FindModeInBinarySearchTree_Approach2.java) · [`Solution0501_FindModeInBinarySearchTree_Approach3.java`](./Solution0501_FindModeInBinarySearchTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-mode-in-binary-search-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary search tree (BST) with duplicates, return _all the[mode(s)](https://en.wikipedia.org/wiki/Mode_\(statistics\)) (i.e., the most frequently occurred element) in it_.

If the tree has more than one mode, return them in **any order**.

Assume a BST is defined as follows:

  * The left subtree of a node contains only nodes with keys **less than or equal to** the node's key.
  * The right subtree of a node contains only nodes with keys **greater than or equal to** the node's key.
  * Both the left and right subtrees must also be binary search trees.



**Example 1:**

![](./images/lc_0501_find_mode_in_binary_search_tree_img1.jpg)
    
    
    **Input:** root = [1,null,2,2]
    **Output:** [2]
    

**Example 2:**
    
    
    **Input:** root = [0]
    **Output:** [0]
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^4]`.
  * `-10^5 <= Node.val <= 10^5`



**Follow up:** Could you do that without using any extra space? (Assume that the implicit stack space incurred due to recursion does not count).

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0501_FindModeInBinarySearchTree_Approach1.java`](./Solution0501_FindModeInBinarySearchTree_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Traverse ascending order.

---

**Solution Video**

\u25A0 Timeline of the video
`0:04` Which traversal do you use for this question?
`0:34` Properties of a Binary Search Tree
`1:31` Key point of my solution code
`3:09` How to write Inorder, Preorder, Postorder
`4:08` Coding
`7:13` Time Complexity and Space Complexity

**\u2B50\uFE0F\u2B50\uFE0F Don\'t forget to subscribe to my channel! \u2B50\uFE0F\u2B50\uFE0F**

My initial goal is 10,000
Thank you for your support!

---

**Approach**

Before I start to explain, seems like the follow up question says we can solve this question with $$O(1)$$ space, but in real interviews, Nobody will come up with the solution for 10 minutes, so I think $$O(n)$$ space is enough to pass the interview.

**How we think about a solution**

We know that we have 3 well known traversals. inorder, preorder and postorder.

---

\u25A0 Question

Which traversal do you use for this question?

---

Thinking time...

...

...

...

My answer is inorder.

---

\u2B50\uFE0F Points

The reason why `inorder` traversal is a good choice for this question is due to the properties of a Binary Search Tree (BST) and the fact that `inorder` traversal visits nodes in ascending order.

Properties of a BST:

1. A BST is a binary tree where each node has a value greater than all nodes in its left subtree and smaller than all nodes in its right subtree.

2. `inorder` traversal of a BST visits the nodes in the tree in ascending order.

From these properties, it follows that traversing a BST using `inorder` will make the same values appear consecutively, making it well-suited for finding the mode (most frequently occurring value). This is because the same values are consecutive, and you can update the count as you traverse, making it easy to identify the most frequently occurring value.

That\'s why `inorder` traversal aligns with the characteristics of a BST and is a suitable approach for efficiently finding the mode.

---

- How do you keep modes?

So now we decided to use inorder. I think the next question is "How do you keep modes?".

There is a possibility that we have multiple modes in BST, so we use `array` as a return values.

We don\'t know how many modes we have in BST, but at least we can say this.

---

\u2B50\uFE0F Points

If number of occurrence of current value is greater than current max occurrence count, we delete all previous modes and have only current value, because current value is the next max count. We don\'t need previous all numbers anymore.

If number of occurrence of current value is equal to current max occurrence count, we keep all previous modes and append current value, because the all values may be answers.

---

- How to write inorder, preorder, postorder

This isn\'t directly related to this problem, but knowing how to write inorder, preorder, and postorder traversals might be helpful for other problems as well.

Let\'s focus on `result.append(root.val)`

---

\u2B50\uFE0F Points

For `Inorder`, we do something `between left and right`.
For `Preorder`, we do something `before left and right`.
For `Postorder`, we do something `after left and right`.

---

We use inorder this time, so do the key point above between left and right.
Let\'s see a real algorithm!

**Algorithm Overview**

The algorithm finds the mode (the most frequently occurring value) in a binary search tree using an "inorder" traversal.

**Detailed Explanation**

1. Initialize an empty dictionary `counts` to store the count of each unique value in the tree. Initialize `max_count` to 0 to keep track of the maximum count, and initialize an empty list `modes` to store the modes.

2. Define an `inorder` function that takes a `node` as its argument. This function performs an inorder traversal of the binary search tree.

3. Inside the `inorder` function:
   - If the `node` is `None` (i.e., there are no more nodes to visit), return from the function.
   - Recursively call `inorder` on the left child of the current `node`, which explores the left subtree.

4. Inside the `inorder` function (continued):
   - For the current `node`, update the `counts` dictionary to track the count of its value. If the value is not present in the dictionary, initialize its count to 1; otherwise, increment its count by 1.

5. Inside the `inorder` function (continued):
   - Check if the count of the current `node`\'s value is greater than the `max_count`. If it is, update `max_count` to the new count, and set the `modes` list to contain only the current value (reset the modes list).

6. Inside the `inorder` function (continued):
   - If the count of the current `node`\'s value is equal to the `max_count`, append the current value to the `modes` list (add it to the list of modes).

7. Recursively call `inorder` on the right child of the current `node`, which explores the right subtree.

8. Finally, call the `inorder` function on the `root` node to start the traversal of the binary search tree.

9. Return the `modes` list, which contains the modes of the tree.

In summary, the algorithm uses an inorder traversal to count the occurrences of each value in the BST and keeps track of the maximum count and the modes as it traverses the tree. This approach efficiently finds the mode(s) in the given binary search tree.

---

**Complexity**

- Time complexity: $$O(N)$$
N is the number of nodes in the binary search tree. This is because the algorithm performs an inorder traversal of the entire tree, visiting each node once.

- Space complexity: $$O(N)$$
In the worst case (unbalanced tree), it is $$O(N)$$. Additionally, the algorithm uses space for the counts dictionary and the modes list, both of which have a space complexity of $$O(N)$$ in the worst case if all unique values in the tree are different.

Example of unbalanced tree

No left child. In this case, we return `[1,2,3,4]` which is $$O(N)$$.

---

Thank you for reading my post.

\u25A0 Twitter
https://twitter.com/CodingNinjaAZ

**My next daily coding challenge post and video.**

post
https://leetcode.com/problems/count-nodes-equal-to-average-of-subtree/solutions/4237404/video-give-me-10-minutes-how-we-think-about-a-solution-why-we-use-postorder-traversal/

video

\u25A0 Timeline of the video
`0:05` Which traversal do you use for this question?
`1:55` How do you calculate information you need?
`3:34` How to write Inorder, Preorder, Postorder
`4:16` Coding
`7:50` Time Complexity and Space Complexity

**My previous daily coding challenge post and video.**

post
https://leetcode.com/problems/find-the-original-array-of-prefix-xor/solutions/4228796/video-give-me-5-minutes-how-we-think-about-a-solution-python-javascript-java-c/

video

\u25A0 Timeline of the video
`0:05` Solution code with build-in function
`0:06` quick recap of XOR calculation
`0:28` Demonstrate how to solve the question
`1:37` How you keep the original previous number
`2:29` Continue to demonstrate how to solve the question
`3:59` Coding
`4:43` Time Complexity and Space Complexity

_Explanation source: [original post](https://leetcode.com/problems/find-mode-in-binary-search-tree/solutions/6101335/)_

```java
import java.util.*;

public class Solution0501_FindModeInBinarySearchTree_Approach1 {
    public int[] findMode(TreeNode root) {
        Map<Integer, Integer> counter = new HashMap();
        dfs(root, counter);
        int maxFreq = 0;
        
        for (int key : counter.keySet()) {
            maxFreq = Math.max(maxFreq, counter.get(key));
        }
        
        List<Integer> ans = new ArrayList();
        for (int key : counter.keySet()) {
            if (counter.get(key) == maxFreq) {
                ans.add(key);
            }
        }
        
        int[] result = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {
            result[i] = ans.get(i);
        }
        
        return result;
    }
    
    public void dfs(TreeNode node, Map<Integer, Integer> counter) {
        if (node == null) {
            return;
        }
        
        counter.put(node.val, counter.getOrDefault(node.val, 0) + 1);
        dfs(node.left, counter);
        dfs(node.right, counter);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0501_FindModeInBinarySearchTree_Approach2.java`](./Solution0501_FindModeInBinarySearchTree_Approach2.java)

```java
import java.util.*;

public class Solution0501_FindModeInBinarySearchTree_Approach2 {
    public int[] findMode(TreeNode root) {
        Map<Integer, Integer> counter = new HashMap();
        Stack<TreeNode> stack = new Stack();
        stack.push(root);
        
        while (!stack.empty()) {
            TreeNode node = stack.pop();
            
            counter.put(node.val, counter.getOrDefault(node.val, 0) + 1);
            if (node.left != null) {
                stack.push(node.left);
            }
            if (node.right != null) {
                stack.push(node.right);
            }
        }
        
        
        int maxFreq = 0;
        for (int key : counter.keySet()) {
            maxFreq = Math.max(maxFreq, counter.get(key));
        }
        
        List<Integer> ans = new ArrayList();
        for (int key : counter.keySet()) {
            if (counter.get(key) == maxFreq) {
                ans.add(key);
            }
        }
        
        int[] result = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {
            result[i] = ans.get(i);
        }
        
        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0501_FindModeInBinarySearchTree_Approach3.java`](./Solution0501_FindModeInBinarySearchTree_Approach3.java)

```java
import java.util.*;

public class Solution0501_FindModeInBinarySearchTree_Approach3 {
    public int[] findMode(TreeNode root) {
        Map<Integer, Integer> counter = new HashMap();
        Queue<TreeNode> queue = new LinkedList();
        queue.add(root);
        
        while (!queue.isEmpty()) {
            TreeNode node = queue.remove();
            
            counter.put(node.val, counter.getOrDefault(node.val, 0) + 1);
            if (node.left != null) {
                queue.add(node.left);
            }
            if (node.right != null) {
                queue.add(node.right);
            }
        }
        
        int maxFreq = 0;
        for (int key : counter.keySet()) {
            maxFreq = Math.max(maxFreq, counter.get(key));
        }
        
        List<Integer> ans = new ArrayList();
        for (int key : counter.keySet()) {
            if (counter.get(key) == maxFreq) {
                ans.add(key);
            }
        }
        
        int[] result = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {
            result[i] = ans.get(i);
        }
        
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0501_FindModeInBinarySearchTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0501_find_mode_in_binary_search_tree/java/Solution0501_FindModeInBinarySearchTree_Approach1Test.java)
- [`Solution0501_FindModeInBinarySearchTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0501_find_mode_in_binary_search_tree/java/Solution0501_FindModeInBinarySearchTree_Approach2Test.java)
- [`Solution0501_FindModeInBinarySearchTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0501_find_mode_in_binary_search_tree/java/Solution0501_FindModeInBinarySearchTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
