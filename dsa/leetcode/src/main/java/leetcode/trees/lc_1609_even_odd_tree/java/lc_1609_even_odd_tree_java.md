<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1609 — Even Odd Tree

### *Trees & Tries · Tree, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1609** | 🟡 Medium | Tree, Breadth-First Search, Binary Tree | [`Solution1609_EvenOddTree_Approach1.java`](./Solution1609_EvenOddTree_Approach1.java) · [`Solution1609_EvenOddTree_Approach2.java`](./Solution1609_EvenOddTree_Approach2.java) · [`Solution1609_EvenOddTree_Approach3.java`](./Solution1609_EvenOddTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/even-odd-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A binary tree is named **Even-Odd** if it meets the following conditions:

  * The root of the binary tree is at level index `0`, its children are at level index `1`, their children are at level index `2`, etc.
  * For every **even-indexed** level, all nodes at the level have **odd** integer values in **strictly increasing** order (from left to right).
  * For every **odd-indexed** level, all nodes at the level have **even** integer values in **strictly decreasing** order (from left to right).



Given the `root` of a binary tree, _return_`true` _if the binary tree is**Even-Odd** , otherwise return _`false` _._

**Example 1:**

![](./images/lc_1609_even_odd_tree_img1.png)
    
    
    **Input:** root = [1,10,4,3,null,7,9,12,8,6,null,null,2]
    **Output:** true
    **Explanation:** The node values on each level are:
    Level 0: [1]
    Level 1: [10,4]
    Level 2: [3,7,9]
    Level 3: [12,8,6,2]
    Since levels 0 and 2 are all odd and increasing and levels 1 and 3 are all even and decreasing, the tree is Even-Odd.
    

**Example 2:**

![](./images/lc_1609_even_odd_tree_img2.png)
    
    
    **Input:** root = [5,4,2,3,3,7]
    **Output:** false
    **Explanation:** The node values on each level are:
    Level 0: [5]
    Level 1: [4,2]
    Level 2: [3,3,7]
    Node values in level 2 must be in strictly increasing order, so the tree is not Even-Odd.
    

**Example 3:**

![](./images/lc_1609_even_odd_tree_img3.png)
    
    
    **Input:** root = [5,9,1,3,5,7]
    **Output:** false
    **Explanation:** Node values in the level 1 should be even integers.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^5]`.
  * `1 <= Node.val <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1609_EvenOddTree_Approach1.java`](./Solution1609_EvenOddTree_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
First thought that came in mind by seeing tree questions are bfs or dfs .Then as we have to checke a strictly increasing or decreasing order in levels so breadth first search would be a good approach to start .After that make an approach and implement it.

**Approach**

<!-- Describe your approach to solving the problem. -->
Here\'s the explanation of the code:

1-Breadth-First Search (BFS): The code uses BFS to traverse the tree level by level. It utilizes a queue to keep track of the nodes at each level.

  2-  Flag for Alternating Levels: It uses a boolean flag flag to determine whether the current level should have odd or even values.

3-Conditions Checking: Inside the BFS loop, the code checks the following conditions for each node:

4-        If the current level is odd (flag is true), then the node value should be odd, and it should be strictly greater than the previous node\'s value.

5-      If the current level is even (flag is false), then the node value should be even, and it should be strictly less than the previous node\'s value.

6-   If any of these conditions are not met, the function returns false immediately.

 7-  Updating Queue: The code enqueues the left and right children of each node (if they exist) into the queue for the next level.

8- Updating Previous Value: The variable prev is updated with the value of the current node, ensuring it\'s used in the next iteration for comparison.

  9- Alternating Levels: After processing each level, the flag is toggled to switch between odd and even levels.

  10-  Returning Result: If the BFS completes without encountering any violation of conditions, the function returns true, indicating that the tree is an Even-Odd Tree.

**Complexity**

- Time complexity:0(n) because each node traversed once
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:0(n)because of queue
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/even-odd-tree/solutions/4797189/)_

```java
import java.util.*;

public class Solution1609_EvenOddTree_Approach1 {
    private List<Integer> prev = new ArrayList<>();

    public boolean isEvenOddTree(TreeNode root) {
        TreeNode current = root;
        return dfs(current, 0);
    }

    private boolean dfs(TreeNode current, int level) {
        // Base case, an empty tree is Even-Odd
        if (current == null) {
            return true;
        }

        // Compare the parity of current and level
        if (current.val % 2 == level % 2) {
            return false;
        }

        // Add a new level to prev if we've reached a new level
        while (prev.size() <= level) {
            prev.add(0);
        }

        // If there are previous nodes on this level, check increasing/decreasing
        // If on an even level, check that current's value is greater than the previous on this level
        // If on an odd level, check that current's value is less than the previous on this level
        if (prev.get(level) != 0 && 
                ((level % 2 == 0 && current.val <= prev.get(level)) || 
                 (level % 2 == 1 && current.val >= prev.get(level)))) {
            return false;
        }

        // Add current value to prev at index level
        prev.set(level, current.val);

        // Recursively call DFS on the left and right children
        return dfs(current.left, level + 1) && dfs(current.right, level + 1);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1609_EvenOddTree_Approach2.java`](./Solution1609_EvenOddTree_Approach2.java)

```java
import java.util.*;

public class Solution1609_EvenOddTree_Approach2 {
    public boolean isEvenOddTree(TreeNode root) {
        // Create a queue for nodes that need to be visited and add the root
        Queue<TreeNode> queue = new LinkedList<>();
        TreeNode current = root;
        queue.add(current);

        // Keeps track of whether we are on an even level
        boolean even = true;

        // While there are more nodes in the queue
        // Determine the size of the level and handle the nodes
        while (!queue.isEmpty()) {
            int size = queue.size();

            // Prev holds the value of the previous node in this level
            int prev = Integer.MAX_VALUE;
            if (even) {
                prev = Integer.MIN_VALUE;
            }

            // While there are more nodes in this level
            // Remove a node, check whether it satisfies the conditions
            // Add its children to the queue
            while (size > 0) {
                current = queue.poll();

                // If on an even level, check that the node's value is odd and greater than prev
                // If on an odd level, check that the node's value is even and less than prev
                if ((even && (current.val % 2 == 0 || current.val <= prev)) ||
                        (!even && (current.val % 2 == 1 || current.val >= prev))) {
                    return false;
                }

                prev = current.val;
                if (current.left != null) {
                    queue.add(current.left);
                }
                if (current.right != null) {
                    queue.add(current.right);
                }
                // Decrement size, we have handled a node on this level
                size--;
            }
            // Flip the value of even, the next level will be opposite
            even = !even;
        }
        // If every node meets the conditions, the tree is Even-Odd
        return true;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1609_EvenOddTree_Approach3.java`](./Solution1609_EvenOddTree_Approach3.java)

```java
import java.util.*;

/*_____________________________
  Time Complexity: O(n)
  Space Complexity: O(n)
_______________________________*/

public class Solution1609_EvenOddTree_Approach3 {
    public boolean isEvenOddTree(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        boolean evenLevel = true;

        while(!q.isEmpty()){
            int prev = (evenLevel)? Integer.MIN_VALUE: Integer.MAX_VALUE;
            int sz = q.size();

            for(int i = 0; i < sz; i++){
                TreeNode curr = q.poll();
                int nodeVal = curr.val;

                if((evenLevel && nodeVal % 2 == 0) || (!evenLevel && nodeVal % 2 != 0))
                    return false;
                if((evenLevel && nodeVal <= prev) || (!evenLevel && nodeVal >= prev))
                    return false;

                prev = nodeVal;    

                if(curr.left != null)
                    q.add(curr.left);
                if(curr.right != null)
                    q.add(curr.right);        
            }
            evenLevel = !evenLevel;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1609_EvenOddTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1609_even_odd_tree/java/Solution1609_EvenOddTree_Approach1Test.java)
- [`Solution1609_EvenOddTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1609_even_odd_tree/java/Solution1609_EvenOddTree_Approach2Test.java)
- [`Solution1609_EvenOddTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1609_even_odd_tree/java/Solution1609_EvenOddTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
