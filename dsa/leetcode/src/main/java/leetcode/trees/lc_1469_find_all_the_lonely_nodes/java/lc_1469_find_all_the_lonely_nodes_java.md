<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1469 — Find All The Lonely Nodes

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Binary Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1469** | 🟢 Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | [`Solution1469_FindAllTheLonelyNodes_Approach1.java`](./Solution1469_FindAllTheLonelyNodes_Approach1.java) · [`Solution1469_FindAllTheLonelyNodes_Approach2.java`](./Solution1469_FindAllTheLonelyNodes_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-all-the-lonely-nodes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/find-all-the-lonely-nodes/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1469_FindAllTheLonelyNodes_Approach1.java`](./Solution1469_FindAllTheLonelyNodes_Approach1.java)

```java
import java.util.*;

public class Solution1469_FindAllTheLonelyNodes_Approach1 {
    void DFS(TreeNode root, boolean isLonely, List<Integer> ans) {
        if (root == null) {
            return;
        }
        
        if (isLonely) {
            ans.add(root.val);
        }
        
        DFS(root.left, root.right == null, ans);
        DFS(root.right, root.left == null, ans);
    }
    
    public List<Integer> getLonelyNodes(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        DFS(root, false, ans);

        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1469_FindAllTheLonelyNodes_Approach2.java`](./Solution1469_FindAllTheLonelyNodes_Approach2.java)

```java
import java.util.*;

public class Solution1469_FindAllTheLonelyNodes_Approach2 {
    public List<Integer> getLonelyNodes(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        
        Queue<Pair<TreeNode, Boolean>> q = new LinkedList<>();
        q.add(new Pair(root, false));

        while (!q.isEmpty()) {
            Pair<TreeNode, Boolean> qFront = q.remove();
            
            TreeNode currNode = qFront.getKey();
            Boolean isLonely = qFront.getValue();

            if (isLonely) {
                ans.add(currNode.val);
            }
            
            if (currNode.right != null) {
                q.add(new Pair(currNode.right, currNode.left == null));
            }

            if (currNode.left != null) {
                q.add(new Pair(currNode.left, currNode.right == null));
            }
        }
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1469_FindAllTheLonelyNodes_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1469_find_all_the_lonely_nodes/java/Solution1469_FindAllTheLonelyNodes_Approach1Test.java)
- [`Solution1469_FindAllTheLonelyNodes_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1469_find_all_the_lonely_nodes/java/Solution1469_FindAllTheLonelyNodes_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
