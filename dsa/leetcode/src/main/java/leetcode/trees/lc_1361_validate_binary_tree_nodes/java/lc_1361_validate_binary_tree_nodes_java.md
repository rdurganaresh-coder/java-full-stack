<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1361 — Validate Binary Tree Nodes

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Union-Find, Graph Theory, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1361** | 🟡 Medium | Tree, Depth-First Search, Breadth-First Search, Union-Find, Graph Theory, Binary Tree | [`Solution1361_ValidateBinaryTreeNodes_Approach1.java`](./Solution1361_ValidateBinaryTreeNodes_Approach1.java) · [`Solution1361_ValidateBinaryTreeNodes_Approach2.java`](./Solution1361_ValidateBinaryTreeNodes_Approach2.java) · [`Solution1361_ValidateBinaryTreeNodes_Approach3.java`](./Solution1361_ValidateBinaryTreeNodes_Approach3.java) | [Open Problem](https://leetcode.com/problems/validate-binary-tree-nodes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have `n` binary tree nodes numbered from `0` to `n - 1` where node `i` has two children `leftChild[i]` and `rightChild[i]`, return `true` if and only if **all** the given nodes form **exactly one** valid binary tree.

If node `i` has no left child then `leftChild[i]` will equal `-1`, similarly for the right child.

Note that the nodes have no values and that we only use the node numbers in this problem.

**Example 1:**

![](./images/lc_1361_validate_binary_tree_nodes_img1.png)
    
    
    **Input:** n = 4, leftChild = [1,-1,3,-1], rightChild = [2,-1,-1,-1]
    **Output:** true
    

**Example 2:**

![](./images/lc_1361_validate_binary_tree_nodes_img2.png)
    
    
    **Input:** n = 4, leftChild = [1,-1,3,-1], rightChild = [2,3,-1,-1]
    **Output:** false
    

**Example 3:**

![](./images/lc_1361_validate_binary_tree_nodes_img3.png)
    
    
    **Input:** n = 2, leftChild = [1,0], rightChild = [-1,-1]
    **Output:** false
    

**Constraints:**

  * `n == leftChild.length == rightChild.length`
  * `1 <= n <= 10^4`
  * `-1 <= leftChild[i], rightChild[i] <= n - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1361_ValidateBinaryTreeNodes_Approach1.java`](./Solution1361_ValidateBinaryTreeNodes_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Porblem Description**

Given `n` binary tree nodes numbered from `0` to `n - 1`, represented by arrays `leftChild` and `rightChild` where each element corresponds to the `left` and `right` child of a node respectively, **determine** if the provided nodes **form** exactly one **valid** binary tree.
A node with **no left** child is represented by `-1` in the `leftChild` array, and **similarly** for a node with **no right** child in the `rightChild` array.
The **goal** is to verify if the given nodes, identified solely by their numbers, constitute a **valid** binary tree structure.

- **Constraints:**
    - `n == leftChild.length == rightChild.length`
    - `1 <= n <= 10e4`
    - `-1 <= leftChild[i], rightChild[i] <= n - 1`

---

**Intuition**

Hi there, \uD83D\uDE03

Let\'s deep dive\uD83E\uDD3F in our today\'s Interesting problem.
The goal in our ptoblem is to **validate** if a given nodes can form a **valid Binary Tree Structure**\uD83C\uDF32.

But what is the structure of a binary tree\u2753
- Simply:
    - Each node has only **one parent** (Except for the root).
    - There is only **one root**.
    - Each node has at most **2 children** (leaf nodes have no children).
    - There is **no Cycle**.\uD83D\uDEB4\u200D\u2640\uFE0F

Seems Valid \u2714
Let\'s take a look at these trees\uD83C\uDF32\uD83C\uDF33.

This is **invalid** Binary Tree, Why?\uD83E\uDD14
node `4` have `2` parents which is invalid.

This is also **invalid** Binary Tree, Why?\uD83E\uDD14
There are `2` roots which are `0` and `5`.

For sure, this is not a Binary Tree\uD83D\uDE20, Why?
It has a **cycle**\uD83D\uDEB4\u200D\u2640\uFE0F, 1 -> 4 -> 5 -> 1 -> 4 .....

This is a strange tree, or two trees ?\uD83E\uDD28
This graph has **multiple components** and **multiple roots**.

**Multiple components** is when the graph has more than one piece like the last example.

This also strang \u2049\uD83E\uDD2F
This graph has **multiple components** but has only **one root**.
which means that we must check for multiple **components** and multiple **root** **seperately**.

I think we have a full picture \uD83D\uDDBC now about what will we do now.
- Since we have **two arrays** indicating `left` and `right` children for each node then:
    - We will iterate over them to see if a node has **two parents**.
    - Search for the **root** that has no parents and if there are **multiple roots** then return `false`.
    - Check for **cycles**.
    - Check for **multiple components**.

But how to check for cycles and multiple components?\uD83E\uDD14
We want to traverse the graph to check that But any known traverse algorithms?\uD83E\uDD14
YES, our today\'s heros\uD83E\uDDB8\u200D\u2642\uFE0F **BFS** and **DFS**.

We can use any algorithm of them and while using them we maintain `visited` array to mark nodes that were visited before and if we visited them again then we are sure there is a **cycle**.\uD83D\uDEB4\u200D\u2640\uFE0F
But how to check for multiple componenets.\uD83E\uDD28
Simply, if we started **BFS** or **DFS** from the root and the given graph is a tree with only one connected component then for sure all nodes in visited array are **true** otherwise there will  be some `true elements and false elements`.
These are the **full** steps to solve todays problem.

And this is the solution for our today\'S problem I hope that you understood it\uD83D\uDE80\uD83D\uDE80

---

**Proposed Approach**

**BFS or DFS**

1. Create an array called `childCount` of size `n` to **track** child which nodes **have** parents.
2. **Update Child Count**:
   - Iterate through the `leftChild` array and For each left child:
       - If the left child exists (not -1), **mark** it as having a parent by setting `childCount[child]` to **true**.
   - Iterate through the `rightChild` array and For each right child:
       - If the right child exists (not -1), **mark** it as having a parent by setting `childCount[child]` to **true**.
       - If `childCount[child]` is **true**. Then there\'s `multiple parents for this child`.
3. **Determine Root Node**:
   - Initialize a variable `root` to -1 (indicating no root found yet).
   - Iterate through the `childCount` array and For each node:
       - If the node has no parent (childCount[node] is **false**):
         - If `root` is -1 (no root assigned yet), set `root` to the current node.
         - If `root` is not -1 (`root already assigned`):
           - Return **false**, indicating multiple roots found.
4. After that, If `root` is still -1 (`no root found`):
     - Return **false**, indicating no root found (`not a valid binary tree`).
5. **Breadth-First Search for Valid Binary Tree (isBinaryTreeValid)**:
   - Initialize a `visited` array to **track** visited nodes and `queue` for BFS traversal.
   - Mark the **root** node as **visited** and **enqueue** it.
   - While the `queue` is not empty:
     - **Dequeue** a node and mark it as the current node.
     - Check the **left** child of the current node:
       - If it exists and is already **visited**, return **false** (`cycle detected`).
       - **Enqueue** the **left** child and mark it as **visited**.
     - Check the **right** child of the current node:
       - If it exists and is already **visited**, return **false** (`cycle detected`).
       - Enqueue the right child and mark it as visited.
   - **After** BFS, check if all nodes were visited:
     - If any node is **unvisited**, return **false**, indicating there\'s `multiple components`.
   - Return **true**, indicating a `valid binary tree`.
5. **Depth-First Search for Valid Binary Tree (isBinaryTreeValid)**
    - It has the same steps like BFS but we will traverse through the tree recursively.

**Complexity**

- **Time complexity:** $O(N)$
Since we are Check for parents in `leftChild` array with cost `N` then Check for parents in `rightChild` array with cost `N` then search for `root` with cost `N` then doing `BFS` or `DFS` and we will traverse at most all nodes with cost `N` then we check for `multiple compenets` with cost `N`.
The total cost is `5 * N` which is `O(N)`.
- **Space complexity:** $O(N)$
Since we are storing if child has parent with cost `N` and `visited` array with cost `N` and the `queue` at most can have `N` nodes with cost `N`.
The total cost is `3 * N` which is `O(N)`.

---

**1. BFS**

---

**2. DFS**

_Explanation source: [original post](https://leetcode.com/problems/validate-binary-tree-nodes/solutions/4176918/)_

```java
import java.util.*;

public class Solution1361_ValidateBinaryTreeNodes_Approach1 {
    public int findRoot(int n, int[] left, int[] right) {
        Set<Integer> children = new HashSet<>();
        for (int node : left) {
            children.add(node);
        }
        
        for (int node : right) {
            children.add(node);
        }
        
        for (int i = 0; i < n; i++) {
            if (!children.contains(i)) {
                return i;
            }
        }
        
        return -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1361_ValidateBinaryTreeNodes_Approach2.java`](./Solution1361_ValidateBinaryTreeNodes_Approach2.java)

```java
import java.util.*;

public class Solution1361_ValidateBinaryTreeNodes_Approach2 {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        int root = findRoot(n, leftChild, rightChild);
        if (root == -1) {
            return false;
        }
        
        Set<Integer> seen = new HashSet<>();
        Stack<Integer> stack = new Stack<>();
        seen.add(root);
        stack.push(root);
        
        while (!stack.isEmpty()) {
            int node = stack.pop();
            int[] children = {leftChild[node], rightChild[node]};
            
            for (int child : children) {
                if (child != -1) {
                    if (seen.contains(child)) {
                        return false;
                    }
                    
                    stack.push(child);
                    seen.add(child);
                }
            }
            
        }
        
        return seen.size() == n;
    }
    
    public int findRoot(int n, int[] left, int[] right) {
        Set<Integer> children = new HashSet<>();
        for (int node : left) {
            children.add(node);
        }
        
        for (int node : right) {
            children.add(node);
        }
        
        for (int i = 0; i < n; i++) {
            if (!children.contains(i)) {
                return i;
            }
        }
        
        return -1;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1361_ValidateBinaryTreeNodes_Approach3.java`](./Solution1361_ValidateBinaryTreeNodes_Approach3.java)

```java
import java.util.*;

public class Solution1361_ValidateBinaryTreeNodes_Approach3 {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        int root = findRoot(n, leftChild, rightChild);
        if (root == -1) {
            return false;
        }
        
        Set<Integer> seen = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        seen.add(root);
        queue.add(root);
        
        while (!queue.isEmpty()) {
            int node = queue.remove();
            int[] children = {leftChild[node], rightChild[node]};
            
            for (int child : children) {
                if (child != -1) {
                    if (seen.contains(child)) {
                        return false;
                    }
                    
                    queue.add(child);
                    seen.add(child);
                }
            }
            
        }
        
        return seen.size() == n;
    }
    
    public int findRoot(int n, int[] left, int[] right) {
        Set<Integer> children = new HashSet<>();
        for (int node : left) {
            children.add(node);
        }
        
        for (int node : right) {
            children.add(node);
        }
        
        for (int i = 0; i < n; i++) {
            if (!children.contains(i)) {
                return i;
            }
        }
        
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1361_ValidateBinaryTreeNodes_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1361_validate_binary_tree_nodes/java/Solution1361_ValidateBinaryTreeNodes_Approach1Test.java)
- [`Solution1361_ValidateBinaryTreeNodes_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1361_validate_binary_tree_nodes/java/Solution1361_ValidateBinaryTreeNodes_Approach2Test.java)
- [`Solution1361_ValidateBinaryTreeNodes_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1361_validate_binary_tree_nodes/java/Solution1361_ValidateBinaryTreeNodes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
