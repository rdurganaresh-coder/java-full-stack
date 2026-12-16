<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1261 — Find Elements in a Contaminated Binary Tree

### *Trees & Tries · Hash Table, Tree, Depth-First Search, Breadth-First Search, Design, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1261** | 🟡 Medium | Hash Table, Tree, Depth-First Search, Breadth-First Search, Design, Binary Tree | [`Solution1261_FindElementsInAContaminatedBinaryTree_Approach1.java`](./Solution1261_FindElementsInAContaminatedBinaryTree_Approach1.java) · [`Solution1261_FindElementsInAContaminatedBinaryTree_Approach2.java`](./Solution1261_FindElementsInAContaminatedBinaryTree_Approach2.java) · [`Solution1261_FindElementsInAContaminatedBinaryTree_Approach3.java`](./Solution1261_FindElementsInAContaminatedBinaryTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-elements-in-a-contaminated-binary-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary tree with the following rules:

  1. `root.val == 0`
  2. For any `treeNode`: 
     1. If `treeNode.val` has a value `x` and `treeNode.left != null`, then `treeNode.left.val == 2 * x + 1`
     2. If `treeNode.val` has a value `x` and `treeNode.right != null`, then `treeNode.right.val == 2 * x + 2`



Now the binary tree is contaminated, which means all `treeNode.val` have been changed to `-1`.

Implement the `FindElements` class:

  * `FindElements(TreeNode* root)` Initializes the object with a contaminated binary tree and recovers it.
  * `bool find(int target)` Returns `true` if the `target` value exists in the recovered binary tree.



**Example 1:**

![](./images/lc_1261_find_elements_in_a_contaminated_binary_tree_img1.jpg)
    
    
    **Input**
    ["FindElements","find","find"]
    [[[-1,null,-1]],[1],[2]]
    **Output**
    [null,false,true]
    **Explanation**
    FindElements findElements = new FindElements([-1,null,-1]); 
    findElements.find(1); // return False 
    findElements.find(2); // return True 

**Example 2:**

![](./images/lc_1261_find_elements_in_a_contaminated_binary_tree_img2.jpg)
    
    
    **Input**
    ["FindElements","find","find","find"]
    [[[-1,-1,-1,-1,-1]],[1],[3],[5]]
    **Output**
    [null,true,true,false]
    **Explanation**
    FindElements findElements = new FindElements([-1,-1,-1,-1,-1]);
    findElements.find(1); // return True
    findElements.find(3); // return True
    findElements.find(5); // return False

**Example 3:**

![](./images/lc_1261_find_elements_in_a_contaminated_binary_tree_img3.jpg)
    
    
    **Input**
    ["FindElements","find","find","find","find"]
    [[[-1,null,-1,-1,null,-1]],[2],[3],[4],[5]]
    **Output**
    [null,true,false,false,true]
    **Explanation**
    FindElements findElements = new FindElements([-1,null,-1,-1,null,-1]);
    findElements.find(2); // return True
    findElements.find(3); // return False
    findElements.find(4); // return False
    findElements.find(5); // return True
    

**Constraints:**

  * `TreeNode.val == -1`
  * The height of the binary tree is less than or equal to `20`
  * The total number of nodes is between `[1, 10^4]`
  * Total calls of `find()` is between `[1, 10^4]`
  * `0 <= target <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1261_FindElementsInAContaminatedBinaryTree_Approach1.java`](./Solution1261_FindElementsInAContaminatedBinaryTree_Approach1.java)

```java
import java.util.*;

public class Solution1261_FindElementsInAContaminatedBinaryTree_Approach1 {
    class FindElements {
    
        HashSet<Integer> seen;
    
        public FindElements(TreeNode root) {
            seen = new HashSet<>();
            dfs(root, 0);
        }
    
        public boolean find(int target) {
            return seen.contains(target);
        }
    
        private void dfs(TreeNode currentNode, int currentValue) {
            if (currentNode == null) return;
            // visit current node by adding its value to seen
            seen.add(currentValue);
            dfs(currentNode.left, currentValue * 2 + 1);
            dfs(currentNode.right, currentValue * 2 + 2);
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1261_FindElementsInAContaminatedBinaryTree_Approach2.java`](./Solution1261_FindElementsInAContaminatedBinaryTree_Approach2.java)

```java
import java.util.*;

public class Solution1261_FindElementsInAContaminatedBinaryTree_Approach2 {
    class FindElements {
    
        HashSet<Integer> seen;
    
        public FindElements(TreeNode root) {
            seen = new HashSet<>();
            bfs(root);
        }
    
        public boolean find(int target) {
            return seen.contains(target);
        }
    
        private void bfs(TreeNode root) {
            Queue<TreeNode> queue = new LinkedList<>();
            root.val = 0;
            queue.add(root);
    
            while (!queue.isEmpty()) {
                TreeNode currentNode = queue.remove();
                // visit currentNode by adding its recovered value to the set
                seen.add(currentNode.val);
                if (currentNode.left != null) {
                    currentNode.left.val = currentNode.val * 2 + 1;
                    queue.add(currentNode.left);
                }
                if (currentNode.right != null) {
                    currentNode.right.val = currentNode.val * 2 + 2;
                    queue.add(currentNode.right);
                }
            }
        }
    }
}
```

### 💡 Approach 3: [Java/Python 3] DFS, BFS and Bit Manipulation clean codes w/ analysis. — [`Solution1261_FindElementsInAContaminatedBinaryTree_Approach3.java`](./Solution1261_FindElementsInAContaminatedBinaryTree_Approach3.java)

#### 📝 Explanation

**DFS**

----

**BFS** - inspired by **@MichaelZ**.

**Analysis:**
HashSet cost space `O(N)`, *dfs()* cost space `O(H)` and time `O(N)`, *bfs()*  cost time and space `O(N)`, therefore

*FindElements() (dfs() and bfs()) cost*
time & space: `O(N)`.

*find() cost*
time & space: `O(1)` excluding the space of HashSet.

Where `N` is the total number of nodes in the tree, `H` is the height of the binary tree.

----

**Bit Manipulation**

**Analysis:**
*dfs()* cost space `O(H)` and time `O(N)`, therefore

*FindElements() (dfs()) cost*
time: `O(N)`, space `O(H)`.

*find() cost:*
time: `O(log(target))`, space: `O(1)`.

Where `N` is the total number of nodes in the tree, `H` is the height of the binary tree.

_Explanation source: [original post](https://leetcode.com/problems/find-elements-in-a-contaminated-binary-tree/solutions/431107/)_

```java
import java.util.*;

public class Solution1261_FindElementsInAContaminatedBinaryTree_Approach3 {
    private Set<Integer> seen = new HashSet<>();
        
        public FindElements(TreeNode root) {
            dfs(root, 0);
        }
        private void dfs(TreeNode n, int v) {
            if (n == null) return;
            seen.add(v);
            n.val = v;
            dfs(n.left, 2 * v + 1);
            dfs(n.right, 2 * v + 2);
        }
        
        public boolean find(int target) {
            return seen.contains(target);
        }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1261_FindElementsInAContaminatedBinaryTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1261_find_elements_in_a_contaminated_binary_tree/java/Solution1261_FindElementsInAContaminatedBinaryTree_Approach1Test.java)
- [`Solution1261_FindElementsInAContaminatedBinaryTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1261_find_elements_in_a_contaminated_binary_tree/java/Solution1261_FindElementsInAContaminatedBinaryTree_Approach2Test.java)
- [`Solution1261_FindElementsInAContaminatedBinaryTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_1261_find_elements_in_a_contaminated_binary_tree/java/Solution1261_FindElementsInAContaminatedBinaryTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
