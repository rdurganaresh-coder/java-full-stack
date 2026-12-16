<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #437 — Path Sum III

### *Trees & Tries · Tree, Depth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#437** | 🟡 Medium | Tree, Depth-First Search, Binary Tree | [`Solution0437_PathSumIii_Approach1.java`](./Solution0437_PathSumIii_Approach1.java) · [`Solution0437_PathSumIii_Approach2.java`](./Solution0437_PathSumIii_Approach2.java) · [`Solution0437_PathSumIii_Approach3.java`](./Solution0437_PathSumIii_Approach3.java) | [Open Problem](https://leetcode.com/problems/path-sum-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree and an integer `targetSum`, return _the number of paths where the sum of the values along the path equals_ `targetSum`.

The path does not need to start or end at the root or a leaf, but it must go downwards (i.e., traveling only from parent nodes to child nodes).

**Example 1:**

![](./images/lc_0437_path_sum_iii_img1.jpg)
    
    
    **Input:** root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8
    **Output:** 3
    **Explanation:** The paths that sum to 8 are shown.
    

**Example 2:**
    
    
    **Input:** root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
    **Output:** 3
    

**Constraints:**

  * The number of nodes in the tree is in the range `[0, 1000]`.
  * `-10^9 <= Node.val <= 10^9`
  * `-1000 <= targetSum <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Prefix Sum + HashMap Complete Guide | O(n) | C++ ✔️ — [`Solution0437_PathSumIii_Approach1.java`](./Solution0437_PathSumIii_Approach1.java)

#### 📝 Explanation

**What's the problem asking?**

We’re given:
- A binary tree root.
- An integer `targetSum`.

We need to count all downward paths (parent → child → ...), such that the sum of values on that path equals `targetSum`.

Note that:
 - Path can start anywhere (not just root).
 - Path must go downward (can’t go back upward).
 - Path can end anywhere (doesn’t have to be a leaf).

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

The task is to find the number of downward paths in a binary tree whose values sum to a given `targetSum`. A direct brute force way is to start a DFS from every node and check all paths, but that can be slow ($$𝑂(𝑛^2)$$ in skewed trees).

A better approach is to notice that **any path sum can be expressed as a difference of prefix sums**:

**Approach**

So if at some node we have a cumulative `currSum`, then the number of valid paths ending here is equal to the number of times we’ve seen `currSum - targetSum` earlier.

This is exactly what we can track using a **hash map of prefix sums**.

We do a DFS traversal:
1. Maintain `currSum` = running sum from root to current node.
2. For each node:
    - Check if `currSum - targetSum` exists in the map. If yes, add its frequency to our count.
    - Add `currSum` to the map (since future nodes may use it).
3. Recurse into left and right children.
4. Backtrack: remove the current `currSum` before returning (to avoid polluting other branches).

**Visual Tree Example**

**The Magic of Prefix Sums**

Think of it this way - as we traverse down any path, we keep track of:
1. **Current running sum** from root to current node
2. **All previous running sums** we've seen on this path
3. For each node, check: `currSum - target` exists in our "memory"?

**Flow Chart**

**Step-by-Step Walkthrough**

Let's trace through our example tree with `target = 8`:

**Why This Works?**

**Complexity**

- **Time complexity**: $$O(n)$$ because each node is processed once.

- **Space complexity**: $$O(h + n)$$, where `h` is recursion depth and `n` from prefix map in worst case.

**Test Cases**

**Test Case 1: Basic Example**

**Test Case 2: Negative Numbers**

**Test Case 3: Single Node**

_Explanation source: [original post](https://leetcode.com/problems/path-sum-iii/solutions/7182200/)_

```java
import java.util.*;

class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int x) { val = x; }
}

public class Solution0437_PathSumIii_Approach1 {
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> prefix = new HashMap<>();
        prefix.put(0L, 1); // base
        return dfs(root, 0L, targetSum, prefix);
    }

    private int dfs(TreeNode node, long currSum, int target,
                    Map<Long, Integer> prefix) {
        if (node == null) return 0;
        currSum += node.val;
        int count = prefix.getOrDefault(currSum - target, 0);
        prefix.put(currSum, prefix.getOrDefault(currSum, 0) + 1);
        count += dfs(node.left, currSum, target, prefix);
        count += dfs(node.right, currSum, target, prefix);
        prefix.put(currSum, prefix.get(currSum) - 1); // backtrack
        return count;
    }
}
```

### 💡 Approach 2: 🌳 From DFS at Every Node to Optimal Prefix Sum on Trees | Beats 100% | O(N²) → O(N) | C++ — [`Solution0437_PathSumIii_Approach2.java`](./Solution0437_PathSumIii_Approach2.java)

#### 📝 Explanation

**Intuition**

My first accepted solution was very straightforward.

Instead of trying to find all valid paths at once, I treated **every node as a possible starting node**.

For each node,

- Start a DFS.
- Maintain the running path sum.
- If the running sum becomes `targetSum`, increment the answer.

Since every downward path has a unique starting node, this correctly counts every valid path.

It works perfectly, but the same subtrees are explored again and again.

That gives an **O(N²)** solution.

Then I noticed something interesting...

> **Every root-to-current path behaves exactly like an array.**

That immediately reminded me of **560. Subarray Sum Equals K**.

Instead of restarting DFS from every node, can we count valid paths while traversing the tree only once?

Turns out... yes.

---

**Approach 1 : Start DFS From Every Node (O(N²))**

Suppose the tree is

The idea is simple.

Treat every node as the beginning of a path.

Then

Then

Every downward path is visited exactly once.

Although simple, many subtrees are traversed repeatedly.

---

**Brute Code**

---

**Can we do better?**

The expensive part is obvious.

The same subtree gets explored multiple times.

So I asked myself,

> **Why am I restarting DFS from every node?**

Then I realized...

The current root-to-node path is nothing but an array.

Suppose we're here.

The current path is

Exactly like

And for arrays, we already know how to count subarrays with a given sum...

**Prefix Sum + HashMap (LeetCode 560).**

---

**Approach 2 : Prefix Sum + HashMap (O(N))**

Recall the classic prefix sum identity.

Rearrange it.

Exactly the same idea works on trees.

Instead of storing prefix sums of an array,

we store prefix sums of the **current root-to-node path**.

---

**Dry Run**

Tree

Target

Initially

---

Visit **10**

Need

Not found.

Insert

---

Visit **5**

Need

Not found.

Insert

---

Visit **3**

Need

Found!

because

which corresponds to the path

---

**Why Backtracking?**

Unlike arrays,

trees branch.

Suppose we've finished exploring

Those prefix sums should **not** be visible while exploring

Otherwise we'd incorrectly count paths across two different branches.

So every insertion

must eventually be paired with

This guarantees the hashmap always contains prefix sums **only for the current root-to-node path**.

---

**🚀 Approach 2 : Prefix Sum + HashMap (Optimal) Code**

---

**Complexity**

**Approach 1**

- Time : **O(N²)**
- Space : **O(H)**

where `H` is the height of the tree.

---

**Approach 2**

- Time : **O(N)**
- Space : **O(H)**

Each node is

- visited exactly once,
- inserted into the hashmap once,
- removed once while backtracking.

The hashmap stores prefix sums only along the **current DFS path**.

---

**🌟 Takeaway**

My first instinct was to restart DFS from every node.

That already gives a correct solution.

The optimization came from recognizing a familiar pattern.

Instead of viewing the tree as a collection of paths, I viewed **every root-to-current path as an array**.

That immediately transforms the problem into **LeetCode 560 — Subarray Sum Equals K**.

The only extra ingredient needed for trees is **backtracking**, so that the prefix sum hashmap always represents the current DFS path and nothing else.

Once I made that connection, the solution naturally dropped from **O(N²)** to **O(N)**.

_Explanation source: [original post](https://leetcode.com/problems/path-sum-iii/solutions/8398456/)_

```java
import java.util.*;

public class Solution0437_PathSumIii_Approach2 {

    int ans = 0;

    // Counts all valid paths starting from the current node.
    private void dfs(TreeNode root, long sum, int target) {

        if (root == null)
            return;

        sum += root.val;

        if (sum == target)
            ans++;

        dfs(root.left, sum, target);
        dfs(root.right, sum, target);
    }

    public int pathSum(TreeNode root, int targetSum) {

        if (root == null)
            return 0;

        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {

            TreeNode node = stack.pop();

            dfs(node, 0, targetSum);

            if (node.left != null)
                stack.push(node.left);

            if (node.right != null)
                stack.push(node.right);
        }

        return ans;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 | 2 APPROACH |EASY & TRICKY👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0437_PathSumIii_Approach3.java`](./Solution0437_PathSumIii_Approach3.java)

#### 📝 Explanation

---

----

**Intuition**

The problem requires counting the number of paths in a binary tree whose sum equals a given target. The **brute force approach** of checking all possible paths from each node would be **O(n²)** in complexity. Instead, we can **optimize** this using **prefix sum** and a **hash map**.

**Key Idea**

- At each node, we maintain a **running prefix sum** (sum of all node values from the root to the current node).
- If a previous prefix sum `prefixSum[x]` exists such that
  \[
  \text{currentSum} - \text{targetSum} = x
  \]
  then there exists a **valid path** from that node to the current node.

- We use a **hash map (dictionary)** to store these prefix sums efficiently.

---

**Approach (1) TRCIKY**

1. **Use a Hash Map (`prefixSumCount`)**:
   - Store **prefix sums** and their counts to track the number of times each sum has appeared.

2. **Depth-First Search (DFS) Traversal**:
   - Start at the root and maintain a `currentSum` (prefix sum).
   - Check how many times `currentSum - targetSum` has occurred → This gives the count of valid paths ending at the current node.
   - Add `currentSum` to the hash map.
   - Recur for **left and right subtrees**.
   - **Backtrack**: Remove `currentSum` when returning to the previous node to maintain correctness.

---

**Complexity Analysis**

- **Time Complexity**:
  - **O(n)** → Each node is visited once.
- **Space Complexity**:
  - **O(n)** in the worst case (skewed tree) due to recursion stack and hash map storage.

---

---
---

**Intuition**

The problem requires us to find the number of **paths** in a binary tree where the sum of node values **equals** a given target sum.

A **path** can start **from any node** and must move **downward** (parent to child).

To solve this, we need an efficient way to **check all possible paths** ending at each node while avoiding redundant calculations.

---

**Approach (2) EASY**

1. **Use a recursive depth-first search (DFS)**
   - Traverse the tree using DFS.
   - Maintain a **list of node values** from the root to the current node.

2. **Check all subarrays (prefix sums) that end at the current node**
   - Iterate **backward** through the list and compute the sum.
   - If the sum matches the `targetSum`, increment the count.

3. **Backtracking**
   - Since we modify the list during recursion, remove the last node after exploring both left and right subtrees.

---

**Complexity Analysis**

- **Time Complexity:**
  - Each node is visited **once** → **O(n)**.
  - For each node, we check all ancestor sums → **O(n)** (in worst case, when the tree is a linked list).
  - **Total: O(n²) in the worst case**, but **O(n log n) on average for balanced trees**.

- **Space Complexity:**
  - **O(n)** for recursion depth in a skewed tree.
  - **O(log n)** for a balanced tree.

---

---

**Summary**

| Language  | Time Complexity | Space Complexity |
|-----------|----------------|----------------|
| **Dart**  | **O(n²) worst case, O(n log n) average** | **O(n)** |
| **Java**  | **O(n²) worst case, O(n log n) average** | **O(n)** |
| **Python** | **O(n²) worst case, O(n log n) average** | **O(n)** |
| **C++**   | **O(n²) worst case, O(n log n) average** | **O(n)** |
| **JavaScript** | **O(n²) worst case, O(n log n) average** | **O(n)** |

The approach efficiently finds all paths that sum to `targetSum` using **prefix sum checking** and **backtracking**. 🚀

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/path-sum-iii/solutions/6403530/)_

```java
import java.util.*;

import java.util.HashMap;

class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) { this.val = val; }
}

public class Solution0437_PathSumIii_Approach3 {
    public int pathSum(TreeNode root, int targetSum) {
        HashMap<Integer, Integer> prefixSumCount = new HashMap<>();
        prefixSumCount.put(0, 1); // To handle cases where entire path matches targetSum
        return dfs(root, 0, targetSum, prefixSumCount);
    }

    private int dfs(TreeNode node, int currentSum, int targetSum, HashMap<Integer, Integer> prefixSumCount) {
        if (node == null) return 0;
        
        currentSum += node.val;
        int count = prefixSumCount.getOrDefault(currentSum - targetSum, 0);
        
        prefixSumCount.put(currentSum, prefixSumCount.getOrDefault(currentSum, 0) + 1);
        
        count += dfs(node.left, currentSum, targetSum, prefixSumCount);
        count += dfs(node.right, currentSum, targetSum, prefixSumCount);
        
        prefixSumCount.put(currentSum, prefixSumCount.get(currentSum) - 1);
        if (prefixSumCount.get(currentSum) == 0) {
            prefixSumCount.remove(currentSum);
        }
        
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0437_PathSumIii_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0437_path_sum_iii/java/Solution0437_PathSumIii_Approach1Test.java)
- [`Solution0437_PathSumIii_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0437_path_sum_iii/java/Solution0437_PathSumIii_Approach2Test.java)
- [`Solution0437_PathSumIii_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0437_path_sum_iii/java/Solution0437_PathSumIii_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
