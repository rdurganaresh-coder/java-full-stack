<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #894 — All Possible Full Binary Trees

### *Trees & Tries · Dynamic Programming, Tree, Recursion, Memoization, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#894** | 🟡 Medium | Dynamic Programming, Tree, Recursion, Memoization, Binary Tree | [`Solution0894_AllPossibleFullBinaryTrees_Approach1.java`](./Solution0894_AllPossibleFullBinaryTrees_Approach1.java) · [`Solution0894_AllPossibleFullBinaryTrees_Approach2.java`](./Solution0894_AllPossibleFullBinaryTrees_Approach2.java) · [`Solution0894_AllPossibleFullBinaryTrees_Approach3.java`](./Solution0894_AllPossibleFullBinaryTrees_Approach3.java) | [Open Problem](https://leetcode.com/problems/all-possible-full-binary-trees/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _a list of all possible**full binary trees** with_ `n` _nodes_. Each node of each tree in the answer must have `Node.val == 0`.

Each element of the answer is the root node of one possible tree. You may return the final list of trees in **any order**.

A **full binary tree** is a binary tree where each node has exactly `0` or `2` children.

**Example 1:**

![](./images/lc_0894_all_possible_full_binary_trees_img1.png)
    
    
    **Input:** n = 7
    **Output:** [[0,0,0,null,null,0,0,null,null,0,0],[0,0,0,null,null,0,0,0,0],[0,0,0,0,0,0,0],[0,0,0,0,0,null,null,null,null,0,0],[0,0,0,0,0,null,null,0,0]]
    

**Example 2:**
    
    
    **Input:** n = 3
    **Output:** [[0,0,0]]
    

**Constraints:**

  * `1 <= n <= 20`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0894_AllPossibleFullBinaryTrees_Approach1.java`](./Solution0894_AllPossibleFullBinaryTrees_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**TL;DR**

Details at the end.
**cpp**

**Recursive**

**Iterative with cache**

**Python**

**Recursive**

\t
**Iterative**

\t
**Java**

**Recursive**

**Iterative**

**c**

**Iterative**

**Details**

Similar to [unique binary search trees](https://leetcode.com/problems/unique-binary-search-trees-ii/discuss/167055/c++-recursive-and-iterative-solutions.-Beats-100-and-doesn\'t-create-Frankenstein-trees) I see a lot of peoples solutions either return a list of strange Frankenstein trees that are _connected_ to each other and sharing branches or just straight up leak memory all over the place.

Frankenstein trees are bad because you have this weird and I dare say unexpected list of trees that are actually linked to each other. The nightmare of deleting these trees is not something I would want to deal with.

Memory leaks are also obviously a bad thing.

My solutions deal with both of these problems in different ways, so I will describe that below and instead focus on the basic idea of my solution.

For starters a full BST must have an odd number of nodes. So any even _N_ is trivial empty return.

For the odd _N_ solution, I felt it is easier to imagine the nodes have actual values from 1 to _N_. To see why, consider the list of node values [1, 2, 3, 4, 5], if we pick a root node of _3_, then we can see things break down quickly. Because the left branch must be build from [1, 2] while the right must use [4, 5], but neither branch can be a full BST because there is an even number of nodes to use. If you follow this logic you can see that root node must be even, and further that each branch\'s root must also be even. Infact all internal nodes must be even, while all leaf nodes must be odd.

With this knowledge, we can see that all our example trees must either have _2_ or _4_ as the root node. Starting with _2_, that makes the left branch easy as there is only the _1_ node, while the right branch must use [3, 4, 5]. [3, 4, 5] is also easy since we know the _4_ must be the internal, right root, node. It follows that we can solve for _N_ if we know all the possible trees using from _1_ to _N - 2_ nodes. Hence the answer to _N_ can be built up by calculating the answers for all odd numbers less than _N_. We have something we can recurse on.

**Recursive solutions**

Rather that build up from 1 to _N_, to recurse we build up an answer by working backwards from _N_ to 1. The problem is that for any root there could be multiple ways of filling out the left branch and multiple ways of filling out the right branch, with each selection being a new unique tree. For example, if _N_ is 11 and we\'ve chosen the middle node as our root, there are 5 nodes to use on each branch. 5 nodes can form a full BST in two ways. We therefore have 2 possible left branches and 2 possible right branches or a total of 2 x 2 = 4 posibilites.

Each left branch posibility is used twice (one for each right branch choice), but we only have a single copy of it, so we can either doubly linked to it and end up with Frankenstein trees or clone it. The trick is that we don\'t want always clone it, because we will end up hanging copy that is never deallocated and hence memory leak. The solution is to clone for each use except the last one wheer we will actually use it.

**Iterative solutions**

When doing an iterative solution, I used a cache to hold all the trees for each valid _N_ value up to our target _N_. Since the cache was internal I actually embraced the Frankenstein linking, creating a new root and linking the left and right branches to existing trees.

When it comes time to actually create the return, I cloned the patterns generated and stored in the cache. Thus the returned trees will not be linked together.

**If this helps, please don\'t forget to leave a thumbs up**

**Why is the clone required?**

There seems to a bit of confusion as to why I consider the clone required to be a valid solution, even if Leetcode accepts solutions without the clone.

I wrote a simple cpp example to show why reusing branches results in unexpected results. It shows that modifying one of the returned trees has an unexpected result of modifying another tree. **The returned trees are not independent of each other.**

The output of which will be;

This also shows that the 4 returned trees all share the exact same children, not just value, but actualy memory location. As an added bonus for c and c++, safely and correctly freeing the memory allocted in he array of trees is non trivial and could be a Leetcode question in itself.

**This is not what a caller of the fuction would expect**

_Explanation source: [original post](https://leetcode.com/problems/all-possible-full-binary-trees/solutions/167402/)_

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
public class Solution0894_AllPossibleFullBinaryTrees_Approach1 {
    private Map<Integer, List<TreeNode>> memo = new HashMap<>();

    public List<TreeNode> allPossibleFBT(int n) {
        if (n % 2 == 0) {
            return new ArrayList<TreeNode>();
        }

        if (n == 1) {
            return Arrays.asList(new TreeNode());
        }

        if (memo.containsKey(n)) {
            return memo.get(n);
        }

        List<TreeNode> res = new ArrayList<TreeNode>();
        for (int i = 1; i < n; i += 2) {
            List<TreeNode> left = allPossibleFBT(i);
            List<TreeNode> right = allPossibleFBT(n - i - 1);

            for (TreeNode l : left) {
                for (TreeNode r : right) {
                    TreeNode root = new TreeNode(0, l, r);
                    res.add(root);
                }
            }
        }

        memo.put(n, res);
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0894_AllPossibleFullBinaryTrees_Approach2.java`](./Solution0894_AllPossibleFullBinaryTrees_Approach2.java)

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
public class Solution0894_AllPossibleFullBinaryTrees_Approach2 {
    public List<TreeNode> allPossibleFBT(int n) {
        if (n % 2 == 0) {
            return new ArrayList<>();
        }

        List<List<TreeNode>> dp = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            dp.add(new ArrayList<>());
        }
        
        dp.get(1).add(new TreeNode(0));
        for (int count = 3; count <= n; count += 2) {
            for (int i = 1; i < count - 1; i += 2) {
                int j = count - 1 - i;
                for (TreeNode left : dp.get(i)) {
                    for (TreeNode right : dp.get(j)) {
                        TreeNode root = new TreeNode(0, left, right);
                        dp.get(count).add(root);
                    }
                }
            }
        }
        
        return dp.get(n);
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0894_AllPossibleFullBinaryTrees_Approach3.java`](./Solution0894_AllPossibleFullBinaryTrees_Approach3.java)

```java
import java.util.*;

public class Solution0894_AllPossibleFullBinaryTrees_Approach3 {
    HashMap<Integer, List<TreeNode>> memo = new HashMap<>();
    public List<TreeNode> allPossibleFBT(int n) {
        if(n == 0)
            return new ArrayList<TreeNode>();
        if(n == 1)
            return new ArrayList<TreeNode>(Arrays.asList(new TreeNode(0)));
        if(memo.containsKey(n))
            return memo.get(n);

        List<TreeNode> res = new ArrayList<>();
        for(int l = 0; l < n; l++){
            int r = n-1-l;
            List<TreeNode> leftTree = allPossibleFBT(l);
            List<TreeNode> rightTree = allPossibleFBT(r);

            for(TreeNode t1 : leftTree){
                for(TreeNode t2 : rightTree){
                    res.add(new TreeNode(0, t1, t2));
                }
            }
        }
        memo.put(n, res);
        return res;            
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0894_AllPossibleFullBinaryTrees_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0894_all_possible_full_binary_trees/java/Solution0894_AllPossibleFullBinaryTrees_Approach1Test.java)
- [`Solution0894_AllPossibleFullBinaryTrees_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0894_all_possible_full_binary_trees/java/Solution0894_AllPossibleFullBinaryTrees_Approach2Test.java)
- [`Solution0894_AllPossibleFullBinaryTrees_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0894_all_possible_full_binary_trees/java/Solution0894_AllPossibleFullBinaryTrees_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
