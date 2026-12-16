<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2246 — Longest Path With Different Adjacent Characters

### *Trees & Tries · Array, String, Tree, Depth-First Search, Graph Theory, Topological Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2246** | 🔴 Hard | Array, String, Tree, Depth-First Search, Graph Theory, Topological Sort | [`Solution2246_LongestPathWithDifferentAdjacentCharacters.java`](./Solution2246_LongestPathWithDifferentAdjacentCharacters.java) | [Open Problem](https://leetcode.com/problems/longest-path-with-different-adjacent-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **tree** (i.e. a connected, undirected graph that has no cycles) **rooted** at node `0` consisting of `n` nodes numbered from `0` to `n - 1`. The tree is represented by a **0-indexed** array `parent` of size `n`, where `parent[i]` is the parent of node `i`. Since node `0` is the root, `parent[0] == -1`.

You are also given a string `s` of length `n`, where `s[i]` is the character assigned to node `i`.

Return _the length of the**longest path** in the tree such that no pair of **adjacent** nodes on the path have the same character assigned to them._

**Example 1:**

![](./images/lc_2246_longest_path_with_different_adjacent_characters_img1.png)
    
    
    **Input:** parent = [-1,0,0,1,1,2], s = "abacbe"
    **Output:** 3
    **Explanation:** The longest path where each two adjacent nodes have different characters in the tree is the path: 0 -> 1 -> 3. The length of this path is 3, so 3 is returned.
    It can be proven that there is no longer path that satisfies the conditions. 
    

**Example 2:**

![](./images/lc_2246_longest_path_with_different_adjacent_characters_img2.png)
    
    
    **Input:** parent = [-1,0,0,0], s = "aabc"
    **Output:** 3
    **Explanation:** The longest path where each two adjacent nodes have different characters is the path: 2 -> 0 -> 3. The length of this path is 3, so 3 is returned.
    

**Constraints:**

  * `n == parent.length == s.length`
  * `1 <= n <= 10^5`
  * `0 <= parent[i] <= n - 1` for all `i >= 1`
  * `parent[0] == -1`
  * `parent` represents a valid tree.
  * `s` consists of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2246_LongestPathWithDifferentAdjacentCharacters.java`](./Solution2246_LongestPathWithDifferentAdjacentCharacters.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Classic dfs problem on the tree.
<br>

**Explanation**

`dfs(i)` return the the longest path starting at the node `i`.

`dfs` on each node `i`, and for each node `i`,
we iterate on all its children,
and find all the path startint at the node `i`.
The 2 longest path can make up the longest path in subtree of node `i`,
we update the global result `res`,
and return the longest path length as result for `dfs`.
<br>

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python3**

_Explanation source: [original post](https://leetcode.com/problems/longest-path-with-different-adjacent-characters/solutions/1955433/)_

```java
import java.util.*;

public class Solution2246_LongestPathWithDifferentAdjacentCharacters {
    public int longestPath(int[] parent, String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2246_LongestPathWithDifferentAdjacentCharactersTest.java`](../../../../../../test/java/leetcode/trees/lc_2246_longest_path_with_different_adjacent_characters/java/Solution2246_LongestPathWithDifferentAdjacentCharactersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
