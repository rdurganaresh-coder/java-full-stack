<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1257 — Smallest Common Region

### *Trees & Tries · Array, Hash Table, String, Tree, Depth-First Search, Breadth-First Search, Binary Lifting, Lowest Common Ancestor*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1257** | 🟡 Medium | Array, Hash Table, String, Tree, Depth-First Search, Breadth-First Search, Binary Lifting, Lowest Common Ancestor | [`Solution1257_SmallestCommonRegion.java`](./Solution1257_SmallestCommonRegion.java) | [Open Problem](https://leetcode.com/problems/smallest-common-region/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/smallest-common-region/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1257_SmallestCommonRegion.java`](./Solution1257_SmallestCommonRegion.java)

```java
import java.util.*;

public class Solution1257_SmallestCommonRegion {

    // Function to return a list representing the path from the root node
    // to the current node.
    private List<String> fetchPathForRegion(
        String currNode,
        Map<String, String> childParentMap
    ) {
        List<String> path = new ArrayList<>();
        // Start by adding the current node to the path.
        path.add(currNode);

        // Traverse upwards through the tree by finding the parent of the
        // current node. Continue until the root node is reached.
        while (childParentMap.containsKey(currNode)) {
            String parentNode = childParentMap.get(currNode);
            path.add(parentNode);
            currNode = parentNode;
        }
        // Reverse the path so that it starts from the root and
        // ends at the given current node.
        Collections.reverse(path);
        return path;
    }

    public String findSmallestRegion(
        List<List<String>> regions,
        String region1,
        String region2
    ) {
        // Map to store (child -> parent) relationships for each region.
        Map<String, String> childParentMap = new HashMap<>();

        // Populate the 'childParentMap' using the provided 'regions' list.
        for (List<String> regionArray : regions) {
            String parentNode = regionArray.get(0);
            for (int i = 1; i < regionArray.size(); i++) {
                childParentMap.put(regionArray.get(i), parentNode);
            }
        }

        // Store the paths from the root node to 'region1' and 'region2'
        // nodes in their respective lists.
        List<String> path1 = fetchPathForRegion(region1, childParentMap);
        List<String> path2 = fetchPathForRegion(region2, childParentMap);

        int i = 0, j = 0;
        String lowestCommonAncestor = "";
        // Traverse both paths simultaneously until the paths diverge.
        // The last common node is the lowest common ancestor.
        while (
            i < path1.size() &&
            j < path2.size() &&
            path1.get(i).equals(path2.get(j))
        ) {
            lowestCommonAncestor = path1.get(i);
            i++;
            j++;
        }

        // Return the lowest common ancestor of 'region1' and 'region2'.
        return lowestCommonAncestor;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1257_SmallestCommonRegionTest.java`](../../../../../../test/java/leetcode/trees/lc_1257_smallest_common_region/java/Solution1257_SmallestCommonRegionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
