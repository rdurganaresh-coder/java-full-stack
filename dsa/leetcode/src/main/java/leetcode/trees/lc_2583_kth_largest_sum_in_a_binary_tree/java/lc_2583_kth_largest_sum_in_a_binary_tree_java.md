<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2583 — Kth Largest Sum in a Binary Tree

### *Trees & Tries · Tree, Breadth-First Search, Sorting, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2583** | 🟡 Medium | Tree, Breadth-First Search, Sorting, Binary Tree | [`Solution2583_KthLargestSumInABinaryTree_Approach1.java`](./Solution2583_KthLargestSumInABinaryTree_Approach1.java) · [`Solution2583_KthLargestSumInABinaryTree_Approach2.java`](./Solution2583_KthLargestSumInABinaryTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/kth-largest-sum-in-a-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a binary tree and a positive integer `k`.

The **level sum** in the tree is the sum of the values of the nodes that are on the **same** level.

Return _the_`k^th` _**largest** level sum in the tree (not necessarily distinct)_. If there are fewer than `k` levels in the tree, return `-1`.

**Note** that two nodes are on the same level if they have the same distance from the root.

**Example 1:**

![](./images/lc_2583_kth_largest_sum_in_a_binary_tree_img1.png)
    
    
    **Input:** root = [5,8,9,2,1,3,7,4,6], k = 2
    **Output:** 13
    **Explanation:** The level sums are the following:
    - Level 1: 5.
    - Level 2: 8 + 9 = 17.
    - Level 3: 2 + 1 + 3 + 7 = 13.
    - Level 4: 4 + 6 = 10.
    The 2^nd largest level sum is 13.
    

**Example 2:**

![](./images/lc_2583_kth_largest_sum_in_a_binary_tree_img2.png)
    
    
    **Input:** root = [1,2,null,3], k = 1
    **Output:** 3
    **Explanation:** The largest level sum is 3.
    

**Constraints:**

  * The number of nodes in the tree is `n`.
  * `2 <= n <= 10^5`
  * `1 <= Node.val <= 10^6`
  * `1 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2583_KthLargestSumInABinaryTree_Approach1.java`](./Solution2583_KthLargestSumInABinaryTree_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The problem involves calculating the sum of node values at each level of a binary tree, then finding the k-th largest sum. Given that the binary tree can be processed level by level using breadth-first search (BFS), the key idea is to traverse the tree while keeping track of the sums for each level. Sorting these sums allows us to extract the k-th largest value.

**Approach**

1. Perform a level-order traversal (BFS) of the binary tree. Use a queue to process each node level by level.
2. For each level, compute the sum of the node values.
3. Store the sums in a list. Once the entire tree is traversed, this list will contain the sum for each level.
4. Sort the list in descending order to get the sums from largest to smallest.
5. Return the k-th largest sum (considering that `k` is 1-based, so retrieve `res[k-1]`).
6. If `k` is larger than the number of levels, return `-1` as the tree doesn\u2019t have enough levels.

**Complexity**

- Time complexity:
  The BFS traversal takes $$O(N)$$, where $$N$$ is the number of nodes in the tree. Sorting the level sums takes $$O(LlogL)$$, where $$L$$ is the number of levels in the tree. Therefore, the overall time complexity is $$O(N + L \\log L)$$.

- Space complexity:
  The space complexity is $$O(N)$$ because of the queue used for BFS and the list storing level sums.

**Code Breakdown**

1. **TreeNode Definition**: The `TreeNode` structure is used to represent each node in the binary tree. Each node contains an integer value, a pointer to the left child, and a pointer to the right child.

2. **Solution Class and kthLargestLevelSum Function**:
   - The function starts by initializing a queue for BFS traversal and a result vector `res` to store the sum of node values at each level.
   - Using a while-loop, the queue processes all nodes level by level. For each level, it calculates the sum of the node values and appends this sum to the `res` vector.
   - After the tree is processed, the vector `res` contains the sums of all levels. The function then checks if `k` is valid (i.e., smaller than or equal to the number of levels).
   - Finally, the function sorts the sums in descending order and returns the k-th largest value from the sorted list. If `k` is greater than the number of levels, it returns `-1`.

_Explanation source: [original post](https://leetcode.com/problems/kth-largest-sum-in-a-binary-tree/solutions/5949739/)_

```java
import java.util.*;

public class Solution2583_KthLargestSumInABinaryTree_Approach1 {

    public long kthLargestLevelSum(TreeNode root, int k) {
        // max heap
        PriorityQueue<Long> pq = new PriorityQueue<>(
            Collections.reverseOrder()
        );

        Queue<TreeNode> bfsQueue = new LinkedList<>();
        bfsQueue.add(root);
        while (!bfsQueue.isEmpty()) {
            //level order traversal
            int size = bfsQueue.size();
            long sum = 0;
            for (int i = 0; i < size; i++) {
                TreeNode poppedNode = bfsQueue.remove();
                sum += poppedNode.val;
                if (poppedNode.left != null) {
                    //add left child
                    bfsQueue.add(poppedNode.left);
                }
                if (poppedNode.right != null) {
                    // add right child
                    bfsQueue.add(poppedNode.right);
                }
            }
            pq.add(sum);
        }
        if (pq.size() < k) return -1;
        for (int i = 0; i < k - 1; i++) pq.remove();
        return pq.peek();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2583_KthLargestSumInABinaryTree_Approach2.java`](./Solution2583_KthLargestSumInABinaryTree_Approach2.java)

```java
import java.util.*;

public class Solution2583_KthLargestSumInABinaryTree_Approach2 {

    public long kthLargestLevelSum(TreeNode root, int k) {
        // min heap of size k
        // at the end, top element is kth largest
        PriorityQueue<Long> pq = new PriorityQueue<>();

        Queue<TreeNode> bfsQueue = new LinkedList<>();
        bfsQueue.add(root);
        while (!bfsQueue.isEmpty()) {
            //level order traversal
            int size = bfsQueue.size();
            long sum = 0;
            for (int i = 0; i < size; i++) {
                TreeNode poppedNode = bfsQueue.remove();
                sum += poppedNode.val;
                if (poppedNode.left != null) {
                    //add left child
                    bfsQueue.add(poppedNode.left);
                }
                if (poppedNode.right != null) {
                    // add right child
                    bfsQueue.add(poppedNode.right);
                }
            }
            pq.add(sum);
            if (pq.size() > k) {
                // evict top element
                pq.remove();
            }
        }
        if (pq.size() < k) return -1;
        return pq.peek();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2583_KthLargestSumInABinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2583_kth_largest_sum_in_a_binary_tree/java/Solution2583_KthLargestSumInABinaryTree_Approach1Test.java)
- [`Solution2583_KthLargestSumInABinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2583_kth_largest_sum_in_a_binary_tree/java/Solution2583_KthLargestSumInABinaryTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
