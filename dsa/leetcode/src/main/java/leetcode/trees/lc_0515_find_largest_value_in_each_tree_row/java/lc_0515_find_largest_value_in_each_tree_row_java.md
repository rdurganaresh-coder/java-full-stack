<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #515 — Find Largest Value in Each Tree Row

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#515** | 🟡 Medium | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution0515_FindLargestValueInEachTreeRow_Approach1.java`](./Solution0515_FindLargestValueInEachTreeRow_Approach1.java) · [`Solution0515_FindLargestValueInEachTreeRow_Approach2.java`](./Solution0515_FindLargestValueInEachTreeRow_Approach2.java) · [`Solution0515_FindLargestValueInEachTreeRow_Approach3.java`](./Solution0515_FindLargestValueInEachTreeRow_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-largest-value-in-each-tree-row/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `root` of a binary tree, return _an array of the largest value in each row_ of the tree **(0-indexed)**.

**Example 1:**

![](./images/lc_0515_find_largest_value_in_each_tree_row_img1.jpg)
    
    
    **Input:** root = [1,3,2,5,3,null,9]
    **Output:** [1,3,9]
    

**Example 2:**
    
    
    **Input:** root = [1,2,3]
    **Output:** [1,3]
    

**Constraints:**

  * The number of nodes in the tree will be in the range `[0, 10^4]`.
  * `-2^31 <= Node.val <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0515_FindLargestValueInEachTreeRow_Approach1.java`](./Solution0515_FindLargestValueInEachTreeRow_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem Requirements**

Given a structured binary tree, the task is to return an array containing the largest value in each row.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

Example:

**Approach to Solve the Problem**

To solve this problem, we need to traverse the binary tree level by level and find the maximum value at each level. Breadth-First Search (BFS) is well-suited for this purpose because it processes nodes level by level.

The solution uses a queue to keep track of nodes at each level and iterates through them to find the maximum value. By maintaining a queue and calculating the maximum value for each level, we can efficiently solve the problem.

---

---

**Code Explanation**

**Logic**

1. **Check for Empty Tree**:
   - The `if not root:` condition ensures we handle the edge case where the tree is empty by returning an empty array.

2. **BFS Implementation**:
   - A `deque` is used to traverse the tree level by level.
   - `for _ in range(len(q)):` processes all nodes at the current level.

3. **Finding Maximum Value**:
   - For each level, the maximum value is tracked using `max_val`.
   - After processing a level, `max_val` is appended to the result list.

**Visualized Example**

Here is a visualization of how the code processes a binary tree:

**Efficiency**

- **Time Complexity**: Each node is visited exactly once, resulting in a time complexity of **O(n)**, where `n` is the number of nodes in the tree.
- **Space Complexity**: The maximum space required is determined by the largest number of nodes at any level of the tree, leading to a space complexity of **O(w)**, where `w` is the maximum width of the tree.

**Conclusion**

This solution efficiently finds the largest value in each row of a binary tree using a BFS approach. The use of a queue ensures that we process nodes level by level, making it easy to track the maximum value at each level. By visualizing the traversal process, it becomes clear how the algorithm works step by step.

---

**Bonus - DFS Solution**

---

Thank you for reading my post.

⭐️ previous video

_Explanation source: [original post](https://leetcode.com/problems/find-largest-value-in-each-tree-row/solutions/6269836/)_

```java
import java.util.*;

public class Solution0515_FindLargestValueInEachTreeRow_Approach1 {
    public List<Integer> largestValues(TreeNode root) {
        if (root == null) {
            return new ArrayList<Integer>();
        }
        
        List<Integer> ans = new ArrayList<Integer>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        
        while (!queue.isEmpty()) {
            int currentLength = queue.size();
            int currMax = Integer.MIN_VALUE;
            
            for (int i = 0; i < currentLength; i++) {
                TreeNode node = queue.remove();
                currMax = Math.max(currMax, node.val);
                
                if (node.left != null) {
                    queue.add(node.left);
                }
                
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            
            ans.add(currMax);
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0515_FindLargestValueInEachTreeRow_Approach2.java`](./Solution0515_FindLargestValueInEachTreeRow_Approach2.java)

```java
import java.util.*;

public class Solution0515_FindLargestValueInEachTreeRow_Approach2 {
    List<Integer> ans;
    
    public List<Integer> largestValues(TreeNode root) {
        ans = new ArrayList<Integer>();
        dfs(root, 0);
        return ans;
    }
    
    public void dfs(TreeNode node, int depth) {
        if (node == null) {
            return;
        }
        
        if (depth == ans.size()) {
            ans.add(node.val);
        } else {
            ans.set(depth, Math.max(ans.get(depth), node.val));
        }
        
        dfs(node.left, depth + 1);
        dfs(node.right, depth + 1);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0515_FindLargestValueInEachTreeRow_Approach3.java`](./Solution0515_FindLargestValueInEachTreeRow_Approach3.java)

```java
import java.util.*;

public class Solution0515_FindLargestValueInEachTreeRow_Approach3 {
    public List<Integer> largestValues(TreeNode root) {
        if (root == null) {
            return new ArrayList<Integer>();
        }
        
        List<Integer> ans = new ArrayList<>();
        Stack<Pair<TreeNode, Integer>> stack = new Stack<>();
        stack.push(new Pair<>(root, 0));
        
        while (!stack.isEmpty()) {
            Pair<TreeNode, Integer> pair = stack.pop();
            TreeNode node = pair.getKey();
            int depth = pair.getValue();
            
            if (depth == ans.size()) {
                ans.add(node.val);
            } else {
                ans.set(depth, Math.max(ans.get(depth), node.val));
            }
            
            if (node.left != null) {
                stack.push(new Pair<>(node.left, depth + 1));
            }
            
            if (node.right != null) {
                stack.push(new Pair<>(node.right, depth + 1));
            }
        }
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0515_FindLargestValueInEachTreeRow_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0515_find_largest_value_in_each_tree_row/java/Solution0515_FindLargestValueInEachTreeRow_Approach1Test.java)
- [`Solution0515_FindLargestValueInEachTreeRow_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0515_find_largest_value_in_each_tree_row/java/Solution0515_FindLargestValueInEachTreeRow_Approach2Test.java)
- [`Solution0515_FindLargestValueInEachTreeRow_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0515_find_largest_value_in_each_tree_row/java/Solution0515_FindLargestValueInEachTreeRow_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
