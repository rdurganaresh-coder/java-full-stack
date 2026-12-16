<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #559 — Maximum Depth of N-ary Tree

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#559** | 🟢 Easy | Tree, Depth-First Search, Breadth-First Search | [`Solution0559_MaximumDepthOfNAryTree_Approach1.java`](./Solution0559_MaximumDepthOfNAryTree_Approach1.java) · [`Solution0559_MaximumDepthOfNAryTree_Approach2.java`](./Solution0559_MaximumDepthOfNAryTree_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-depth-of-n-ary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a n-ary tree, find its maximum depth.

The maximum depth is the number of nodes along the longest path from the root node down to the farthest leaf node.

_Nary-Tree input serialization is represented in their level order traversal, each group of children is separated by the null value (See examples)._

**Example 1:**

![](./images/lc_0559_maximum_depth_of_n_ary_tree_img1.png)
    
    
    **Input:** root = [1,null,3,2,4,null,5,6]
    **Output:** 3
    

**Example 2:**

![](./images/lc_0559_maximum_depth_of_n_ary_tree_img2.png)
    
    
    **Input:** root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
    **Output:** 5
    

**Constraints:**

  * The total number of nodes is in the range `[0, 10^4]`.
  * The depth of the n-ary tree is less than or equal to `1000`.

---

## ☕ Java Solutions

### 💡 Approach 1: 💢☠💫Easiest👾Faster✅💯 Lesser🧠 🎯 C++✅Python3🐍✅Java✅C✅Python🐍✅C#✅ — [`Solution0559_MaximumDepthOfNAryTree_Approach1.java`](./Solution0559_MaximumDepthOfNAryTree_Approach1.java)

#### 📝 Explanation

**Intuition**

***The Idea is Quite Simple, we need to find the maximum depth of n-ary tree. So we can break down this into some cases***
1. Let's suppose root itself is null. In that case no root, no depth. so simply return 0.
2. Second case will be if we have root but it's children's are null. In that case we need to return 1 because we only have root, so that itself is the maximum depth.
3. Otherwise we have a tree, in that case suppose we are at a node, so every node contribute 1 in that depth.
4. So if we are at any node, let's ensure to account that in depth and immediately move to it's child so that we can ensure to  move till every depth.
5. Finally answer contains our maximum answer.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
      O(N)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
      O(N)

_Explanation source: [original post](https://leetcode.com/problems/maximum-depth-of-n-ary-tree/solutions/5659919/)_

```java
import java.util.*;

//Java Code
/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

public class Solution0559_MaximumDepthOfNAryTree_Approach1 {
    public int maxDepth(Node root) {
        if(root == null)
            return 0;
        if(root.children.size() == 0)
            return 1;
        int ans = Integer.MIN_VALUE;
        for(Node node : root.children)
            ans = Math.max(ans, maxDepth(node) + 1);
        return ans;
    }
}
```

### 💡 Approach 2: Depth First Search | Easy Solution | Beats 100% | Python | Java | O(n) — [`Solution0559_MaximumDepthOfNAryTree_Approach2.java`](./Solution0559_MaximumDepthOfNAryTree_Approach2.java)

#### 📝 Explanation

**Intuition**

**The depth of an N-ary tree will be calculated as the depth of the root plus the depth of its deepest subtree. We calculate this by asking each child how deep it goes, take the max depth and increment it by 1 to account for the current node**

---

**Approach**

1. If the node is None we return 0
2. Initialize `maxx = 1` to account for the current node
3. For each child we recursively calculate `1 + maxDepth(child)`
4. Return the maximum depth across all children

---

**Complexity**

- Time complexity: $$O(n)$$ — every node is visited exactly once
- Space complexity: $$O(h)$$ where $$h$$ is the tree's height, from the recursion stack. Worst case $$O(n)$$ for a linked list like tree

---

**If this helped, please Upvote! 🙂**

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-depth-of-n-ary-tree/solutions/7954130/)_

```java
import java.util.*;

public class Solution0559_MaximumDepthOfNAryTree_Approach2 {
    public int maxDepth(Node root) {
        if (root == null)
            return 0;
        
        
        int maxx = 1;
        
        
        for (Node child : root.children)
            maxx = Math.max(maxx, 1 + maxDepth(child));
        
        
        return maxx;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0559_MaximumDepthOfNAryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0559_maximum_depth_of_n_ary_tree/java/Solution0559_MaximumDepthOfNAryTree_Approach1Test.java)
- [`Solution0559_MaximumDepthOfNAryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0559_maximum_depth_of_n_ary_tree/java/Solution0559_MaximumDepthOfNAryTree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
