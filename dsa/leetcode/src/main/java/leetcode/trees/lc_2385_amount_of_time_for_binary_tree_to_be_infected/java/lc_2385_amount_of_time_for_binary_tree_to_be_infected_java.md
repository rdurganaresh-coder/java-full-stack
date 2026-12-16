<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2385 — Amount of Time for Binary Tree to Be Infected

### *Trees & Tries · Hash Table, Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2385** | 🟡 Medium | Hash Table, Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach1.java`](./Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach1.java) · [`Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2.java`](./Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2.java) · [`Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach3.java`](./Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach3.java) | [Open Problem](https://leetcode.com/problems/amount-of-time-for-binary-tree-to-be-infected/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a binary tree with **unique** values, and an integer `start`. At minute `0`, an **infection** starts from the node with value `start`.

Each minute, a node becomes infected if:

  * The node is currently uninfected.
  * The node is adjacent to an infected node.



Return _the number of minutes needed for the entire tree to be infected._

**Example 1:**

![](./images/lc_2385_amount_of_time_for_binary_tree_to_be_infected_img1.png)
    
    
    **Input:** root = [1,5,3,null,4,10,6,9,2], start = 3
    **Output:** 4
    **Explanation:** The following nodes are infected during:
    - Minute 0: Node 3
    - Minute 1: Nodes 1, 10 and 6
    - Minute 2: Node 5
    - Minute 3: Node 4
    - Minute 4: Nodes 9 and 2
    It takes 4 minutes for the whole tree to be infected so we return 4.
    

**Example 2:**

![](./images/lc_2385_amount_of_time_for_binary_tree_to_be_infected_img2.png)
    
    
    **Input:** root = [1], start = 1
    **Output:** 0
    **Explanation:** At minute 0, the only node in the tree is infected so we return 0.
    

**Constraints:**

  * The number of nodes in the tree is in the range `[1, 10^5]`.
  * `1 <= Node.val <= 10^5`
  * Each node has a **unique** value.
  * A node with a value of `start` exists in the tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach1.java`](./Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---

**Intution**

   - The key to solving this problem is to consider the binary tree as an undirected graph, where an edge exists between parent and child nodes.
   - Perform a breadth-first search (BFS) starting from the start node since BFS processes nodes level by level, which naturally aligns with the passage of minutes as the infection spreads.

**Approach**

<!-- Describe your approach to solving the problem. -->
- **Graph Construction:**
    - The solution creates a graph representation of the tree using a default dictionary `g` of lists in the `dfs` (Depth-First Search) function.

   - **Initialization:**
      - Initialize an empty set `vis` to keep track of visited nodes (infected nodes) and a queue `q` to maintain the BFS\'s order of node processing, with the start node as the initial node to be processed.

   - **BFS Algorithm:**
      - The solution sets up a while loop that continues until the queue `q` is empty, signifying that there are no more nodes to be infected.

      - Inside the loop, `ans` is incremented to count the minutes.
      - For each iteration of the while loop, it processes all nodes currently in the queue, which are the nodes that got infected in the previous minute.
      - It pops each node from the queue, adds it to the `vis` set, and then iterates over its adjacent nodes. If any adjacent node has not been visited (infected), it is added to the queue to be processed in the next minute.

   - **Return Value:**
      - By the end of the BFS loop, `ans` holds the number of minutes it took to infect the entire tree since each loop iteration represents one minute of infection time passing.
      - The return value `ans` represents the required number of minutes for the infection to spread through the entire tree, as determined by our BFS algorithm.

**Complexity**

- Time complexity: The time complexity of the provided code is O(N) where N is the number of nodes in the tree
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: The space complexity of the code is also O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/amount-of-time-for-binary-tree-to-be-infected/solutions/4537896/)_

```java
import java.util.*;

public class Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach1 {
    public void convert(TreeNode current, int parent, Map<Integer, Set<Integer>> map){
        if (current == null) {
            return;
        } 
        if (!map.containsKey(current.val)) {
            map.put(current.val, new HashSet<>());
        } 
        Set<Integer> adjacentList = map.get(current.val);
        if (parent != 0) {
            adjacentList.add(parent);
        } 
        if (current.left != null) {
            adjacentList.add(current.left.val);
        } 
        if (current.right != null) {
            adjacentList.add(current.right.val);
        } 
        convert(current.left, current.val, map);
        convert(current.right, current.val, map);
        }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2.java`](./Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2.java)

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
public class Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2 {

    public int amountOfTime(TreeNode root, int start) {
        Map<Integer, Set<Integer>> map = new HashMap<>();
        convert(root, 0, map);
        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);
        int minute = 0;
        Set<Integer> visited = new HashSet<>();
        visited.add(start);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            while (levelSize > 0) {
                int current = queue.poll();
                for (int num : map.get(current)) {
                    if (!visited.contains(num)) {
                        visited.add(num);
                        queue.add(num);
                    }
                }
                levelSize--;
            }
            minute++;
        }
        return minute - 1;
    }

    public void convert(
        TreeNode current,
        int parent,
        Map<Integer, Set<Integer>> map
    ) {
        if (current == null) {
            return;
        }
        if (!map.containsKey(current.val)) {
            map.put(current.val, new HashSet<>());
        }
        Set<Integer> adjacentList = map.get(current.val);
        if (parent != 0) {
            adjacentList.add(parent);
        }
        if (current.left != null) {
            adjacentList.add(current.left.val);
        }
        if (current.right != null) {
            adjacentList.add(current.right.val);
        }
        convert(current.left, current.val, map);
        convert(current.right, current.val, map);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach3.java`](./Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach3.java)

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
public class Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach3 {

    private int maxDistance = 0;

    public int amountOfTime(TreeNode root, int start) {
        traverse(root, start);
        return maxDistance;
    }

    public int traverse(TreeNode root, int start) {
        int depth = 0;
        if (root == null) {
            return depth;
        }

        int leftDepth = traverse(root.left, start);
        int rightDepth = traverse(root.right, start);

        if (root.val == start) {
            maxDistance = Math.max(leftDepth, rightDepth);
            depth = -1;
        } else if (leftDepth >= 0 && rightDepth >= 0) {
            depth = Math.max(leftDepth, rightDepth) + 1;
        } else {
            int distance = Math.abs(leftDepth) + Math.abs(rightDepth);
            maxDistance = Math.max(maxDistance, distance);
            depth = Math.min(leftDepth, rightDepth) - 1;
        }

        return depth;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2385_amount_of_time_for_binary_tree_to_be_infected/java/Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach1Test.java)
- [`Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2385_amount_of_time_for_binary_tree_to_be_infected/java/Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach2Test.java)
- [`Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2385_amount_of_time_for_binary_tree_to_be_infected/java/Solution2385_AmountOfTimeForBinaryTreeToBeInfected_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
