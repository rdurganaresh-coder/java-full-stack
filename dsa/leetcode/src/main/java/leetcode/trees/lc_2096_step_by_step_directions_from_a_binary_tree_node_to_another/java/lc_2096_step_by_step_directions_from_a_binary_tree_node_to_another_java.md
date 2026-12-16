<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2096 — Step-By-Step Directions From a Binary Tree Node to Another

### *Trees & Tries · String, Tree, Depth-First Search, Binary Tree, Binary Lifting, Lowest Common Ancestor*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2096** | 🟡 Medium | String, Tree, Depth-First Search, Binary Tree, Binary Lifting, Lowest Common Ancestor | [`Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach1.java`](./Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach1.java) · [`Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach2.java`](./Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach2.java) · [`Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach3.java`](./Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach3.java) | [Open Problem](https://leetcode.com/problems/step-by-step-directions-from-a-binary-tree-node-to-another/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `root` of a **binary tree** with `n` nodes. Each node is uniquely assigned a value from `1` to `n`. You are also given an integer `startValue` representing the value of the start node `s`, and a different integer `destValue` representing the value of the destination node `t`.

Find the **shortest path** starting from node `s` and ending at node `t`. Generate step-by-step directions of such path as a string consisting of only the **uppercase** letters `'L'`, `'R'`, and `'U'`. Each letter indicates a specific direction:

  * `'L'` means to go from a node to its **left child** node.
  * `'R'` means to go from a node to its **right child** node.
  * `'U'` means to go from a node to its **parent** node.



Return _the step-by-step directions of the**shortest path** from node _`s` _to node_ `t`.

**Example 1:**

![](./images/lc_2096_step_by_step_directions_from_a_binary_tree_node_to_another_img1.png)
    
    
    **Input:** root = [5,1,2,3,null,6,4], startValue = 3, destValue = 6
    **Output:** "UURL"
    **Explanation:** The shortest path is: 3 → 1 → 5 → 2 → 6.
    

**Example 2:**

![](./images/lc_2096_step_by_step_directions_from_a_binary_tree_node_to_another_img2.png)
    
    
    **Input:** root = [2,1], startValue = 2, destValue = 1
    **Output:** "L"
    **Explanation:** The shortest path is: 2 → 1.
    

**Constraints:**

  * The number of nodes in the tree is `n`.
  * `2 <= n <= 10^5`
  * `1 <= Node.val <= n`
  * All the values in the tree are **unique**.
  * `1 <= startValue, destValue <= n`
  * `startValue != destValue`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach1.java`](./Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. Build directions for both start and destination from the root.
\t- Say we get "LLRRL" and "LRR".
2. Remove common prefix path.
\t- We remove "L", and now start direction is "LRRL", and destination - "RR"
3. Replace all steps in the start direction to "U" and add destination direction.
\t- The result is "UUUU" + "RR".

**C++**
Here, we build path in the reverse order to avoid creating new strings.

**Java**

**Python 3**
Lists in Python are mutable and passed by a reference.

_Explanation source: [original post](https://leetcode.com/problems/step-by-step-directions-from-a-binary-tree-node-to-another/solutions/1612105/)_

```java
import java.util.*;

public class Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach1 {

    public String getDirections(TreeNode root, int startValue, int destValue) {
        // Map to store parent nodes
        Map<Integer, TreeNode> parentMap = new HashMap<>();

        // Find the start node and populate parent map
        TreeNode startNode = findStartNode(root, startValue);
        populateParentMap(root, parentMap);

        // Perform BFS to find the path
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(startNode);
        Set<TreeNode> visitedNodes = new HashSet<>();
        // Key: next node, Value: <current node, direction>
        Map<TreeNode, Pair<TreeNode, String>> pathTracker = new HashMap<>();
        visitedNodes.add(startNode);

        while (!queue.isEmpty()) {
            TreeNode currentNode = queue.poll();

            // If destination is reached, return the path
            if (currentNode.val == destValue) {
                return backtrackPath(currentNode, pathTracker);
            }

            // Check and add parent node
            if (parentMap.containsKey(currentNode.val)) {
                TreeNode parentNode = parentMap.get(currentNode.val);
                if (!visitedNodes.contains(parentNode)) {
                    queue.add(parentNode);
                    pathTracker.put(parentNode, new Pair(currentNode, "U"));
                    visitedNodes.add(parentNode);
                }
            }

            // Check and add left child
            if (
                currentNode.left != null &&
                !visitedNodes.contains(currentNode.left)
            ) {
                queue.add(currentNode.left);
                pathTracker.put(currentNode.left, new Pair(currentNode, "L"));
                visitedNodes.add(currentNode.left);
            }

            // Check and add right child
            if (
                currentNode.right != null &&
                !visitedNodes.contains(currentNode.right)
            ) {
                queue.add(currentNode.right);
                pathTracker.put(currentNode.right, new Pair(currentNode, "R"));
                visitedNodes.add(currentNode.right);
            }
        }

        // This line should never be reached if the tree is valid
        return "";
    }

    private String backtrackPath(
        TreeNode node,
        Map<TreeNode, Pair<TreeNode, String>> pathTracker
    ) {
        StringBuilder path = new StringBuilder();

        // Construct the path
        while (pathTracker.containsKey(node)) {
            // Add the directions in reverse order and move on to the previous node
            path.append(pathTracker.get(node).getValue());
            node = pathTracker.get(node).getKey();
        }

        // Reverse the path
        path.reverse();

        return path.toString();
    }

    private void populateParentMap(
        TreeNode node,
        Map<Integer, TreeNode> parentMap
    ) {
        if (node == null) return;

        // Add children to the map and recurse further
        if (node.left != null) {
            parentMap.put(node.left.val, node);
            populateParentMap(node.left, parentMap);
        }

        if (node.right != null) {
            parentMap.put(node.right.val, node);
            populateParentMap(node.right, parentMap);
        }
    }

    private TreeNode findStartNode(TreeNode node, int startValue) {
        if (node == null) return null;

        if (node.val == startValue) return node;

        TreeNode leftResult = findStartNode(node.left, startValue);

        // If left subtree returns a node, it must be StartNode. Return it
        // Otherwise, return whatever is returned by right subtree.
        if (leftResult != null) return leftResult;
        return findStartNode(node.right, startValue);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach2.java`](./Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach2.java)

```java
import java.util.*;

public class Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach2 {

    public String getDirections(TreeNode root, int startValue, int destValue) {
        // Find the Lowest Common Ancestor (LCA) of start and destination nodes
        TreeNode lowestCommonAncestor = findLowestCommonAncestor(
            root,
            startValue,
            destValue
        );

        StringBuilder pathToStart = new StringBuilder();
        StringBuilder pathToDest = new StringBuilder();

        // Find paths from LCA to start and destination nodes
        findPath(lowestCommonAncestor, startValue, pathToStart);
        findPath(lowestCommonAncestor, destValue, pathToDest);

        StringBuilder directions = new StringBuilder();

        // Add "U" for each step to go up from start to LCA
        directions.append("U".repeat(pathToStart.length()));

        // Append the path from LCA to destination
        directions.append(pathToDest);

        return directions.toString();
    }

    private TreeNode findLowestCommonAncestor(
        TreeNode node,
        int value1,
        int value2
    ) {
        if (node == null) return null;

        if (node.val == value1 || node.val == value2) return node;

        TreeNode leftLCA = findLowestCommonAncestor(node.left, value1, value2);
        TreeNode rightLCA = findLowestCommonAncestor(
            node.right,
            value1,
            value2
        );

        if (leftLCA == null) return rightLCA;
        else if (rightLCA == null) return leftLCA;
        else return node; // Both values found, this is the LCA
    }

    private boolean findPath(
        TreeNode node,
        int targetValue,
        StringBuilder path
    ) {
        if (node == null) return false;

        if (node.val == targetValue) return true;

        // Try left subtree
        path.append("L");
        if (findPath(node.left, targetValue, path)) {
            return true;
        }
        path.setLength(path.length() - 1); // Remove last character

        // Try right subtree
        path.append("R");
        if (findPath(node.right, targetValue, path)) {
            return true;
        }
        path.setLength(path.length() - 1); // Remove last character

        return false;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach3.java`](./Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach3.java)

```java
import java.util.*;

public class Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach3 {

    public String getDirections(TreeNode root, int startValue, int destValue) {
        StringBuilder startPath = new StringBuilder();
        StringBuilder destPath = new StringBuilder();

        // Find paths from root to start and destination nodes
        findPath(root, startValue, startPath);
        findPath(root, destValue, destPath);

        StringBuilder directions = new StringBuilder();
        int commonPathLength = 0;

        // Find the length of the common path
        while (
            commonPathLength < startPath.length() &&
            commonPathLength < destPath.length() &&
            startPath.charAt(commonPathLength) ==
            destPath.charAt(commonPathLength)
        ) {
            commonPathLength++;
        }

        // Add "U" for each step to go up from start to common ancestor
        for (int i = 0; i < startPath.length() - commonPathLength; i++) {
            directions.append("U");
        }

        // Add directions from common ancestor to destination
        for (int i = commonPathLength; i < destPath.length(); i++) {
            directions.append(destPath.charAt(i));
        }

        return directions.toString();
    }

    private boolean findPath(TreeNode node, int target, StringBuilder path) {
        if (node == null) {
            return false;
        }

        if (node.val == target) {
            return true;
        }

        // Try left subtree
        path.append("L");
        if (findPath(node.left, target, path)) {
            return true;
        }
        path.deleteCharAt(path.length() - 1); // Remove last character

        // Try right subtree
        path.append("R");
        if (findPath(node.right, target, path)) {
            return true;
        }
        path.deleteCharAt(path.length() - 1); // Remove last character

        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2096_step_by_step_directions_from_a_binary_tree_node_to_another/java/Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach1Test.java)
- [`Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2096_step_by_step_directions_from_a_binary_tree_node_to_another/java/Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach2Test.java)
- [`Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2096_step_by_step_directions_from_a_binary_tree_node_to_another/java/Solution2096_StepByStepDirectionsFromABinaryTreeNodeToAnother_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
