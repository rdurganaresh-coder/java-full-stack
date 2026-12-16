<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1530 — Number of Good Leaf Nodes Pairs

### *Trees & Tries · Tree, Depth-First Search, Binary Tree, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1530** | 🟡 Medium | Tree, Depth-First Search, Binary Tree, DP on Trees | [`Solution1530_NumberOfGoodLeafNodesPairs_Approach1.java`](./Solution1530_NumberOfGoodLeafNodesPairs_Approach1.java) · [`Solution1530_NumberOfGoodLeafNodesPairs_Approach2.java`](./Solution1530_NumberOfGoodLeafNodesPairs_Approach2.java) · [`Solution1530_NumberOfGoodLeafNodesPairs_Approach3.java`](./Solution1530_NumberOfGoodLeafNodesPairs_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-good-leaf-nodes-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a binary tree and an integer `distance`. A pair of two different **leaf** nodes of a binary tree is said to be good if the length of **the shortest path** between them is less than or equal to `distance`.

Return _the number of good leaf node pairs_ in the tree.

**Example 1:**

![](./images/lc_1530_number_of_good_leaf_nodes_pairs_img1.jpg)
    
    
    **Input:** root = [1,2,3,null,4], distance = 3
    **Output:** 1
    **Explanation:** The leaf nodes of the tree are 3 and 4 and the length of the shortest path between them is 3. This is the only good pair.
    

**Example 2:**

![](./images/lc_1530_number_of_good_leaf_nodes_pairs_img2.jpg)
    
    
    **Input:** root = [1,2,3,4,5,6,7], distance = 3
    **Output:** 2
    **Explanation:** The good pairs are [4,5] and [6,7] with shortest path = 2. The pair [4,6] is not good because the length of ther shortest path between them is 4.
    

**Example 3:**
    
    
    **Input:** root = [7,1,4,6,null,5,3,null,null,null,null,null,2], distance = 3
    **Output:** 1
    **Explanation:** The only good pair is [2,5].
    

**Constraints:**

  * The number of nodes in the `tree` is in the range `[1, 2^10].`
  * `1 <= Node.val <= 100`
  * `1 <= distance <= 10`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1530_NumberOfGoodLeafNodesPairs_Approach1.java`](./Solution1530_NumberOfGoodLeafNodesPairs_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Intuition:
The code is designed to count the number of pairs of leaf nodes in a binary tree that have a distance less than or equal to a given value. The distance between two leaf nodes is defined as the number of nodes in the shortest path between them.

---

**Approach**

The code uses a depth-first search (DFS) to traverse the binary tree and find all leaf nodes. It then uses a map to store the path from the root to each leaf node. For each pair of leaf nodes, it calculates the distance between them by comparing the paths stored in the map. If the distance is less than or equal to the given value, it increments the result.

---
There were some errors in previous time and space complexity which were addressed to me by `Jyoshnavi372`
**Time Complexity**

The time complexity is O(hN^2), where `h` is the height of the tree and `N` is the number of nodes.

The key points are:

1. The `findLeaves` function is called for each node, and it performs constant-time operations per node. Therefore, the time complexity of `findLeaves` is O(N).

2. The nested loops in the `countPairs` function iterate over the leaf nodes. In the worst case, the number of leaf nodes is proportional to the number of nodes, which is `N`. Additionally, the number of iterations in the inner loop is proportional to the height of the tree, `h`, as the length of the `list_i` and `list_j` lists is at most `h`. Therefore, the time complexity of the nested loops is O(hN^2).

The overall time complexity is the sum of the time complexities of these two operations, which is O(N) + O(hN^2) = O(hN^2).

---

**Space Complexity**

The space complexity is O(Nh), where `h` is the height of the tree and `N` is the number of nodes.

The key points are:

1. The `map` and `leaves` data structures store information about each node, and in the worst case, the size of these data structures is proportional to the number of nodes, which is `N`.

2. The recursive call stack in the `findLeaves` function has a depth proportional to the height of the tree, which is `h`.

Therefore, the overall space complexity is O(Nh).

In summary, the time complexity of the given code is O(hN^2), and the space complexity is O(Nh), where `h` is the height of the tree and `N` is the number of nodes.

   ---
**Step By Step Explanation**

Let\'s go through the step-by-step explanation using the binary tree `[1,2,3,null,4]`.

**`countPairs` Function**

1. **Initialization**:
   - `root` is the root of the binary tree: `1`.
   - `distance` is the maximum distance between two leaves: `3`.

2. **Finding Leaves**:
   - The `findLeaves` function is called to populate the `map` and `leaves` vectors.

**`findLeaves` Function**

1. **Initialization**:
   - `node` is the current node.
   - `trail` is the path from the root to the current node.
   - `leaves` is the vector to store all leaf nodes.
   - `map` is the unordered map to store the paths from each leaf node to the root.

2. **Base Case**:
   - If `node` is `nullptr`, return without doing anything.

3. **Recursive Step**:
   - Create a temporary `vector` `tmp` and initialize it with the `trail`.
   - Append the current `node` to the `tmp` vector.
   - If the current `node` is a leaf node (i.e., it has no left or right child), store the `tmp` vector in the `map` using the `node` as the key and add the `node` to the `leaves` vector.
   - If the current `node` is not a leaf node, recursively call `findLeaves` on the left and right children, passing the `tmp` vector as the trail.

**Example Steps**

1. **Initial Call**:
   - `findLeaves(1, {}, leaves, map)`

2. **Recursive Step 1**:
   - `findLeaves(2, {1}, leaves, map)`
   - `findLeaves(3, {1}, leaves, map)`

3. **Recursive Step 2**:
   - `findLeaves(4, {1, 3}, leaves, map)`

**Final Result**

- `map` contains the paths from each leaf node to the root:
  - `map = {{1, 2}}`
  - `map = {{1, 3}}`
  - `map = {{1, 3, 4}}`
- `leaves` contains all the leaf nodes:
  - `leaves = {2, 3, 4}`

**`countPairs` Function (Continued)**

1. **Initialization**:
   - `res` is initialized to 0.

2. **Pairwise Comparison**:
   - Iterate through all pairs of leaf nodes.
   - For each pair, find the common ancestor by iterating through the paths stored in the `map`.
   - Calculate the distance between the pair by summing the distances from each leaf node to the common ancestor.
   - If the distance is less than or equal to the given `distance`, increment the `res` variable.

**Example Steps (Continued)**

1. **Pairwise Comparison 1**:
   - `leaves = 2`
   - `leaves = 3`
   - The distance between 2 and 3 is 2, which is less than or equal to `distance = 3`, so `res` is incremented by 1.

2. **Pairwise Comparison 2**:
   - `leaves = 2`
   - `leaves = 4`
   - The distance between 2 and 4 is 3, which is less than or equal to `distance = 3`, so `res` is incremented by 1.

3. **Pairwise Comparison 3**:
   - `leaves = 3`
   - `leaves = 4`
   - The distance between 3 and 4 is 2, which is less than or equal to `distance = 3`, so `res` is incremented by 1.

**Final Result (Continued)**

- The final result is the count of valid pairs, which is 3.
---
Thank you for catching the typo `HimalayanLad` and `popivyurii
` . I\'ve corrected it in the updated explanation. Please let me know if there are any other issues.
---

---

---

_Explanation source: [original post](https://leetcode.com/problems/number-of-good-leaf-nodes-pairs/solutions/5493689/)_

```java
import java.util.*;

public class Solution1530_NumberOfGoodLeafNodesPairs_Approach1 {

    public int countPairs(TreeNode root, int distance) {
        Map<TreeNode, List<TreeNode>> graph = new HashMap<>();
        Set<TreeNode> leafNodes = new HashSet<>();

        traverseTree(root, null, graph, leafNodes);

        int ans = 0;

        for (TreeNode leaf : leafNodes) {
            Queue<TreeNode> bfsQueue = new LinkedList<>();
            Set<TreeNode> seen = new HashSet<>();
            bfsQueue.add(leaf);
            seen.add(leaf);
            // Go through all nodes that are within the given distance of
            // the current leaf node
            for (int i = 0; i <= distance; i++) {
                // Clear all nodes in the queue (distance i away from leaf node)
                // Add the nodes' neighbors (distance i+1 away from leaf node)
                int size = bfsQueue.size();
                for (int j = 0; j < size; j++) {
                    // If current node is a new leaf node, add the found pair to our count
                    TreeNode currNode = bfsQueue.remove();
                    if (leafNodes.contains(currNode) && currNode != leaf) {
                        ans++;
                    }
                    if (graph.containsKey(currNode)) {
                        for (TreeNode neighbor : graph.get(currNode)) {
                            if (!seen.contains(neighbor)) {
                                bfsQueue.add(neighbor);
                                seen.add(neighbor);
                            }
                        }
                    }
                }
            }
        }
        return ans / 2;
    }

    private void traverseTree(
        TreeNode currNode,
        TreeNode prevNode,
        Map<TreeNode, List<TreeNode>> graph,
        Set<TreeNode> leafNodes
    ) {
        if (currNode == null) {
            return;
        }
        if (currNode.left == null && currNode.right == null) {
            leafNodes.add(currNode);
        }
        if (prevNode != null) {
            graph.computeIfAbsent(prevNode, k -> new ArrayList<TreeNode>());
            graph.get(prevNode).add(currNode);
            graph.computeIfAbsent(currNode, k -> new ArrayList<TreeNode>());
            graph.get(currNode).add(prevNode);
        }
        traverseTree(currNode.left, currNode, graph, leafNodes);
        traverseTree(currNode.right, currNode, graph, leafNodes);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1530_NumberOfGoodLeafNodesPairs_Approach2.java`](./Solution1530_NumberOfGoodLeafNodesPairs_Approach2.java)

```java
import java.util.*;

public class Solution1530_NumberOfGoodLeafNodesPairs_Approach2 {

    public int countPairs(TreeNode root, int distance) {
        return postOrder(root, distance)[11];
    }

    private int[] postOrder(TreeNode currentNode, int distance) {
        if (currentNode == null) return new int[12];
        else if (currentNode.left == null && currentNode.right == null) {
            int[] current = new int[12];
            // Leaf node's distance from itself is 0
            current[0] = 1;
            return current;
        }

        // Leaf node count for a given distance i
        int[] left = postOrder(currentNode.left, distance);
        int[] right = postOrder(currentNode.right, distance);

        int[] current = new int[12];

        // Combine the counts from the left and right subtree and shift by
        // +1 distance
        for (int i = 0; i < 10; i++) {
            current[i + 1] += left[i] + right[i];
        }

        // Initialize to total number of good leaf nodes pairs from left and right subtrees.
        current[11] += left[11] + right[11];

        // Iterate through possible leaf node distance pairs
        for (int d1 = 0; d1 <= distance; d1++) {
            for (int d2 = 0; d2 <= distance; d2++) {
                if (2 + d1 + d2 <= distance) {
                    // If the total path distance is less than the given distance limit,
                    // then add to the total number of good pairs
                    current[11] += left[d1] * right[d2];
                }
            }
        }

        return current;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1530_NumberOfGoodLeafNodesPairs_Approach3.java`](./Solution1530_NumberOfGoodLeafNodesPairs_Approach3.java)

```java
import java.util.*;

public class Solution1530_NumberOfGoodLeafNodesPairs_Approach3 {

    public int countPairs(TreeNode root, int distance) {
        return postOrder(root, distance)[11];
    }

    private int[] postOrder(TreeNode currentNode, int distance) {
        if (currentNode == null) return new int[12];
        else if (currentNode.left == null && currentNode.right == null) {
            int[] current = new int[12];
            // Leaf node's distance from itself is 0
            current[0] = 1;
            return current;
        }

        // Leaf node count for a given distance i
        int[] left = postOrder(currentNode.left, distance);
        int[] right = postOrder(currentNode.right, distance);

        int[] current = new int[12];

        // Combine the counts from the left and right subtree and shift by
        // +1 distance
        for (int i = 0; i < 10; i++) {
            current[i + 1] += left[i] + right[i];
        }

        // Initialize to total number of good leaf nodes pairs from left and right subtrees.
        current[11] += left[11] + right[11];

        // Count all good leaf node distance pairs
        int prefixSum = 0;
        int i = 0;
        for (int d2 = distance - 2; d2 >= 0; d2--) {
            prefixSum += left[i++];
            current[11] += prefixSum * right[d2];
        }

        return current;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1530_NumberOfGoodLeafNodesPairs_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1530_number_of_good_leaf_nodes_pairs/java/Solution1530_NumberOfGoodLeafNodesPairs_Approach1Test.java)
- [`Solution1530_NumberOfGoodLeafNodesPairs_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1530_number_of_good_leaf_nodes_pairs/java/Solution1530_NumberOfGoodLeafNodesPairs_Approach2Test.java)
- [`Solution1530_NumberOfGoodLeafNodesPairs_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1530_number_of_good_leaf_nodes_pairs/java/Solution1530_NumberOfGoodLeafNodesPairs_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
