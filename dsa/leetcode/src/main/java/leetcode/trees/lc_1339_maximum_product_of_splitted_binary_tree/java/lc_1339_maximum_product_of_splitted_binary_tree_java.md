<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1339 — Maximum Product of Splitted Binary Tree

### *Trees & Tries · Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1339** | 🟡 Medium | Tree, Depth-First Search, Binary Tree | [`Solution1339_MaximumProductOfSplittedBinaryTree_Approach1.java`](./Solution1339_MaximumProductOfSplittedBinaryTree_Approach1.java) · [`Solution1339_MaximumProductOfSplittedBinaryTree_Approach2.java`](./Solution1339_MaximumProductOfSplittedBinaryTree_Approach2.java) · [`Solution1339_MaximumProductOfSplittedBinaryTree_Approach3.java`](./Solution1339_MaximumProductOfSplittedBinaryTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-product-of-splitted-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, split the binary tree into two subtrees by removing one edge such that the product of the sums of the subtrees is maximized.

Return _the maximum product of the sums of the two subtrees_. Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Note** that you need to maximize the answer before taking the mod and not after taking it.

**Example 1:**

![](./images/lc_1339_maximum_product_of_splitted_binary_tree_img1.png)
    
    
    **Input:** root = [1,2,3,4,5,6]
    **Output:** 110
    **Explanation:** Remove the red edge and get 2 binary trees with sum 11 and 10. Their product is 110 (11*10)
    

**Example 2:**

![](./images/lc_1339_maximum_product_of_splitted_binary_tree_img2.png)
    
    
    **Input:** root = [1,null,2,3,4,null,null,5,6]
    **Output:** 90
    **Explanation:** Remove the red edge and get 2 binary trees with sum 15 and 6.Their product is 90 (15*6)
    

**Constraints:**

  * The number of nodes in the tree is in the range `[2, 5 * 10^4]`.
  * `1 <= Node.val <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Total Minus SubtreeSum — [`Solution1339_MaximumProductOfSplittedBinaryTree_Approach1.java`](./Solution1339_MaximumProductOfSplittedBinaryTree_Approach1.java)

#### 📝 Explanation

**Maximum Product of Splitted Binary Tree**

**Intuition**

The problem asks us to remove one edge to split a binary tree into two separate subtrees such that the product of their sums is maximized.

If we know the total sum of all nodes in the tree (**S**) and the sum of any given subtree (**s**), then removing the edge connecting that subtree to its parent results in two trees with sums **s** and **(S − s)**.

Our goal is to find an edge where the product:

s *  (S - s)

is as large as possible.

> **Note:** Mathematically, for a constant sum **S**, the product
> \[ s(S - s)  \]
> is maximized when **s** is as close to **S / 2** as possible.

---

**Approach**

The solution follows a **two-pass approach** to efficiently calculate subtree sums and the maximum product.

---

**Phase 1: Calculate Subtree Sums (DFS)**

- We use **Depth First Search (DFS)** to traverse the tree.
- For each node, we calculate the sum of all values in its subtree (including itself).
- In the provided code, we **update `node.val` in-place** to store this sum.
  This avoids using extra hash maps.
- The value returned by the root after this DFS is the **total sum of the tree**.

---

**Phase 2: Find Maximum Product (BFS)**

- Once every node stores the sum of its subtree, we traverse the tree again using **Breadth First Search (BFS)**.
- For every node, we treat it as the root of one of the split subtrees.
- We compute the product:

\[ \text{Current Product} = \text{node.val} \times (\text{Total Sum} - \text{node.val}) \]

- We maintain a variable `ans` to keep track of the maximum product encountered.

---

**Phase 3: Modulo Operation**

- The problem requires the result modulo **\(10^9 + 7\)**.
- We apply the modulo **at the very end** to ensure the true maximum product is not affected during comparison.

---

**Complexity Analysis**

- **Time Complexity:**
  \[   O(n)   \]
  Each node is visited twice:
  - Once during DFS
  - Once during BFS

- **Space Complexity:**
  \[   O(n)   \]
  - DFS recursion stack can take \(O(n)\) in the worst case (skewed tree).
  - BFS queue can take \(O(n)\) in a balanced tree.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-splitted-binary-tree/solutions/7473681/)_

```java
import java.util.*;

public class Solution1339_MaximumProductOfSplittedBinaryTree_Approach1 {
    long MOD = 1000000007L;
    long ans = 0;

    private long dfs(TreeNode node) {
        if (node == null) return 0;

        node.val += dfs(node.left) + dfs(node.right);
        return node.val;
    }

    public int maxProduct(TreeNode root) {
        long total = dfs(root);

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            TreeNode node = q.poll();
            if (node == null) continue;

            long cur = (total - node.val) * node.val;
            ans = Math.max(ans, cur);

            if (node.left != null) q.add(node.left);
            if (node.right != null) q.add(node.right);
        }

        return (int)(ans % MOD);
    }
}
```

### 💡 Approach 2: Brute Force → Optimal | Postorder DFS 100% | · C++  Java · Python | Interview Insights — [`Solution1339_MaximumProductOfSplittedBinaryTree_Approach2.java`](./Solution1339_MaximumProductOfSplittedBinaryTree_Approach2.java)

#### 📝 Explanation

**🔹 Problem in Simple Words**

You are given a **binary tree** where every node has a **positive value**.

You must:

* **Remove exactly one edge** from the tree
* This splits the tree into **two separate subtrees**
* Compute the **sum of values** in each subtree
* Take the **product** of these two sums

goal is to **maximize this product**.

Because the result can be very large:

* First **maximize the product**
* Then return the result **modulo (10⁹ + 7)**

---

**🔹 Key Observations**

**Removing one edge = choosing one subtree**

If you cut an edge:

* One part becomes a **subtree**
* The other part contains **the rest of the tree**

So if:

* `totalSum` = sum of all nodes in the tree
* `subtreeSum` = sum of a subtree after cutting an edge

Then the two parts have sums:

The product is:

---

**Every node can be a cut point (except root)**

If you imagine **cutting the edge between a node and its parent**:

* That node becomes the root of a subtree
* So **every subtree sum is a possible candidate**

---

**So the real task becomes**

1. Compute the **total sum of the tree**
2. Compute the **sum of every subtree**
3. For each subtree sum `s`, compute:

4. Take the **maximum product**

---

**🔹 Why DFS (Postorder Traversal)?**

To compute subtree sums correctly:

* You must know the sums of **left and right children first**
* So you use **postorder DFS**

For a node:

Each time you compute a subtree sum, you:

* Try cutting **above this node**
* Update the maximum product

---

**🔹 Example 1 Explained**

**Input**

Tree:

**Step 1: Total sum**

**Step 2: Try all subtree cuts**

| Subtree Root | Subtree Sum | Other Part | Product |
| ------------ | ----------- | ---------- | ------- |
| 4            | 4           | 17         | 68      |
| 5            | 5           | 16         | 80      |
| 2            | 11          | 10         | 110   |
| 6            | 6           | 15         | 90      |
| 3            | 9           | 12         | 108     |

**Maximum product = **110**

---

**🔹 Important Constraints Insight**

* Nodes ≤ **50,000**
* Node values ≤ **10⁴**

So:

* Tree sum can be large → use `long long`

**Brute Force**

Try **every possible edge removal**, compute the two subtree sums, calculate their product, and take the maximum.

---

**🔹 Step-by-Step Brute Force Approach**

**Step 1: For **every node (except root)**

* Assume we **cut the edge between this node and its parent**
* That node becomes the **root of one subtree**

---

**Step 2: Compute subtree sum from that node**

Use DFS to calculate:

---

**Step 3: Compute the second subtree sum**

---

**Step 4: Compute product**

---

**Step 5: Track the maximum product**

---

**Why is this Brute Force?**

* For **each node** → run a **DFS**
* Number of nodes = `n`
* DFS cost = `O(n)`

⏱️ **Time Complexity**

 This will **TLE** for `n = 50,000`, but it is a valid brute-force solution.

---

**🔹 Brute Force Pseudocode**

---

**🔹 Implementation**

---

**🔹 Why This Passes Conceptually but Fails Practically**

| Aspect           | Value     |
| ---------------- | --------- |
| Correctness      | ✅ Yes     |
| Time Complexity  | ❌ O(n²)   |
| Space            | O(height) |
| LeetCode Verdict | ❌ TLE     |

---

**Brute Force**

* Every possible cut = every subtree
* Recomputing subtree sums repeatedly is wasteful
* **Optimized solution stores subtree sums in one DFS** → O(n)

---

**What We Can Optimize From Brute Force**

**Brute Force Issue**

* For **each node**, we recompute its subtree sum
* That causes **repeated DFS calls**

⏱ Time Complexity: **O(n²)**

---

**Optimization Idea (Key Insight)**

**Observation**

When you do **one postorder DFS**, you can:

* Compute **subtree sum of every node**
* Try cutting the edge **above that node**
* Update the answer **on the fly**

No need to recompute subtree sums again and again.

---

**Optimized Strategy**

**Step 1: Compute total sum of tree**

You need this to compute:

---

**Step 2: Postorder DFS**

At each node:

1. Get left subtree sum
2. Get right subtree sum
3. Compute current subtree sum
4. Try splitting at this node
5. Update maximum product

---

**Why Postorder?**

Because:

* Subtree sum depends on **children first**
* So: **Left → Right → Node**

---

**Time & Space Complexity**

| Type  | Complexity             |
| ----- | ---------------------- |
| Time  | **O(n)**               |
| Space | O(h) (recursion stack) |

---

**Optimized C++ Solution (Clean & Standard)**

---

**Dry Run**

Example:

* totalSum = 21
* subtreeSum at node 2 = 11 → 11 × 10 = 110
* maxProductVal updated accordingly

---

**Optimization Summary**

| Aspect            | Brute Force | Optimized |
| ----------------- | ----------- | --------- |
| DFS Calls         | n           | 1–2       |
| Time              | O(n²)       | **O(n)**  |
| Subtree Recompute | Yes      | No      |
| LeetCode          | TLE       | AC       |

---

**🏁 Final Takeaway**

> **Compute each subtree sum once.
> Try all splits during the same DFS.**

---

**🔹 Concept & Intuition**

**1. Why does removing one edge correspond to choosing a subtree?**
Removing an edge separates the tree into a subtree and the remaining nodes, so every cut uniquely maps to a subtree.

**2. Why do we skip the root when considering splits?**
The root has no parent edge, so it cannot form a valid split.

**3. What exactly are the two parts after a split?**
One part is the selected subtree, and the other is the rest of the tree.

**4. Why is the formula `subtreeSum × (totalSum − subtreeSum)` valid?**
Because the two resulting trees after a split contain exactly these two sums.

**5. What would happen if node values were zero or negative?**
The logic still works, but the maximum product might involve different split positions.

---

**🔹 Traversal & DFS**

**6. Why do we use postorder traversal instead of preorder or inorder?**
Subtree sums require children to be processed before the parent.

**7. Can you explain the recursion flow for one node?**
We compute left and right subtree sums, then combine them with the current node value.

**8. What information must be known before computing a subtree sum?**
The subtree sums of both left and right children.

**9. What is the recursion base case and why?**
When the node is null, return 0 because it contributes nothing to the sum.

**10. What is the maximum recursion depth in the worst case?**
O(n), when the tree is completely skewed.

---

**🔹 Optimization & Complexity**

**11. Why does the brute-force approach take O(n²)?**
Each node recomputes subtree sums using a full DFS.

**12. Where exactly is repeated work happening in brute force?**
Subtree sums are recalculated multiple times for the same nodes.

**13. How does the optimized solution reduce time to O(n)?**
Each subtree sum is computed once using a single DFS.

**14. Can we compute the answer in a single DFS?**
Yes, by storing subtree sums and updating the product during traversal.

**15. What is the space complexity and what contributes to it?**
O(h), due to the recursion stack where h is tree height.

---

**🔹 Math & Edge Cases**

**16. Why do we maximize the product before applying modulo?**
Modulo can change value ordering and break correctness if applied early.

**17. Why does the maximum product usually occur near half of total sum?**
The product of two numbers is maximized when they are as close as possible.

**18. What happens if the tree has only two nodes?**
Only one split is possible, so that product is the answer.

**19. How does the algorithm behave on a skewed tree?**
It still works correctly but recursion depth becomes O(n).

**20. Can integer overflow occur? How do you prevent it?**
Yes, so we use long / long long for sum and product calculations.

---

**🔹 Implementation Follow-Ups**

**21. Why do we use `long / long long` instead of `int`?**
Tree sums and products can exceed the 32-bit integer limit.

**22. Can we store all subtree sums in a list and process later?**
Yes, but it uses extra space without improving time complexity.

**23. How would you convert the recursive DFS to iterative?**
By using an explicit stack and simulating postorder traversal.

**24. What changes are needed for an N-ary tree?**
Sum over all children instead of just left and right.

**25. How would you handle very deep trees (stack overflow)?**
Use iterative DFS or increase recursion stack size.

---

**🔹 Variations & Twists**

**26. What if we could remove TWO edges instead of one?**
It becomes a multi-partition problem requiring DP on trees.

**27. What if we want the minimum product instead of maximum?**
Track the minimum instead of maximum during traversal.

**28. What if node values can be negative?**
We must consider negative products and track both min and max.

**29. What if the tree is not binary but a graph?**
We must prevent cycles using visited sets.

**30. What if we want to return the actual edge removed?**
Store the node where the maximum product occurs.

---

**🔹 Behavioral & Explanation**

**31. Explain your solution in 30 seconds.**
Compute total sum, then use postorder DFS to try all subtree splits and maximize product.

**32. Explain it as if I’m a beginner.**
Try cutting the tree at every node and keep the best multiplication of sums.

**33. Why is this approach better than dynamic programming on trees?**
This is already an optimized tree DP with minimal overhead.

**34. How would you test this solution?**
Test small trees, skewed trees, and trees with large values.

**35. What trade-offs does your solution make?**
It trades recursion stack space for optimal linear time.

---

**⭐ Final Interview One-Liner (Memorize This)**

> **“We compute the total tree sum, then use postorder DFS to calculate each subtree sum once and maximize `subtreeSum × (totalSum − subtreeSum)`.”**

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-splitted-binary-tree/solutions/7473726/)_

```java
import java.util.*;

public class Solution1339_MaximumProductOfSplittedBinaryTree_Approach2 {
    static final int MOD = 1_000_000_007;
    long maxProduct = 0;

    // Computes total sum of the entire tree
    long totalSum(TreeNode root) {
        if (root == null) return 0;
        return root.val 
             + totalSum(root.left) 
             + totalSum(root.right);
    }

    // Computes sum of subtree rooted at given node
    long subtreeSum(TreeNode root) {
        if (root == null) return 0;
        return root.val 
             + subtreeSum(root.left) 
             + subtreeSum(root.right);
    }

    // DFS to try cutting above every node
    void dfs(TreeNode node, TreeNode root, long total) {
        if (node == null) return;

        // We cannot cut above the root
        if (node != root) {
            long sub = subtreeSum(node);   // O(n) call
            long product = sub * (total - sub);
            maxProduct = Math.max(maxProduct, product);
        }

        dfs(node.left, root, total);
        dfs(node.right, root, total);
    }

    public int maxProduct(TreeNode root) {
        long total = totalSum(root);  // O(n)
        dfs(root, root, total);       // O(n²)
        return (int)(maxProduct % MOD);
    }
}
```

### 💡 Approach 3: Very Simple Intuitive Approach || C++ || Java || Python  — [`Solution1339_MaximumProductOfSplittedBinaryTree_Approach3.java`](./Solution1339_MaximumProductOfSplittedBinaryTree_Approach3.java)

#### 📝 Explanation

**Intuition**

Removing exactly one edge in the binary tree splits it into two subtrees.
If the sum of one subtree is `subSum`, then the sum of the remaining part is
`totalSum − subSum`.
The product formed by this split is:

`subSum × (totalSum − subSum)`

So, the goal is to consider every possible subtree as one part of the split and
maximize this product.

---

**Approach**

1. **Compute total sum**
   Perform a DFS traversal to calculate the sum of all nodes in the tree.

2. **Compute subtree sums and maximize product**
   Use a second DFS that:
   - Returns the sum of the current subtree.
   - At each node, treats the current subtree as one side of the split.
   - Computes the product `subSum × (totalSum − subSum)` and updates the maximum.

3. **Final answer**
   Return the maximum product modulo \(10^9 + 7\).

This approach avoids extra data structures and calculates everything efficiently
using recursion.

---

**Complexity**

- **Time complexity:**
  \(O(n)\), where \(n\) is the number of nodes in the tree.

- **Space complexity:**
  \(O(h)\), where \(h\) is the height of the tree (recursion stack).

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-splitted-binary-tree/solutions/7473689/)_

```java
import java.util.*;

public class Solution1339_MaximumProductOfSplittedBinaryTree_Approach3 {
    long totalSum = 0;
    long maxProd = 0;
    static final int MOD = 1_000_000_007;

    private void dfsTotal(TreeNode root) {
        if (root == null) return;
        totalSum += root.val;
        dfsTotal(root.left);
        dfsTotal(root.right);
    }

    private long dfs(TreeNode root) {
        if (root == null) return 0;

        long left = dfs(root.left);
        long right = dfs(root.right);

        long subSum = left + right + root.val;
        maxProd = Math.max(maxProd, subSum * (totalSum - subSum));

        return subSum;
    }

    public int maxProduct(TreeNode root) {
        dfsTotal(root);
        dfs(root);
        return (int)(maxProd % MOD);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1339_MaximumProductOfSplittedBinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1339_maximum_product_of_splitted_binary_tree/java/Solution1339_MaximumProductOfSplittedBinaryTree_Approach1Test.java)
- [`Solution1339_MaximumProductOfSplittedBinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1339_maximum_product_of_splitted_binary_tree/java/Solution1339_MaximumProductOfSplittedBinaryTree_Approach2Test.java)
- [`Solution1339_MaximumProductOfSplittedBinaryTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1339_maximum_product_of_splitted_binary_tree/java/Solution1339_MaximumProductOfSplittedBinaryTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
