<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #886 — Possible Bipartition

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Union-Find, Graph Theory, Graph Coloring, Bipartite Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#886** | 🟡 Medium | Depth-First Search, Breadth-First Search, Union-Find, Graph Theory, Graph Coloring, Bipartite Graph | [`Solution0886_PossibleBipartition.java`](./Solution0886_PossibleBipartition.java) | [Open Problem](https://leetcode.com/problems/possible-bipartition/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We want to split a group of `n` people (labeled from `1` to `n`) into two groups of **any size**. Each person may dislike some other people, and they should not go into the same group.

Given the integer `n` and the array `dislikes` where `dislikes[i] = [a_i, b_i]` indicates that the person labeled `a_i` does not like the person labeled `b_i`, return `true` _if it is possible to split everyone into two groups in this way_.

**Example 1:**
    
    
    **Input:** n = 4, dislikes = [[1,2],[1,3],[2,4]]
    **Output:** true
    **Explanation:** The first group has [1,4], and the second group has [2,3].
    

**Example 2:**
    
    
    **Input:** n = 3, dislikes = [[1,2],[1,3],[2,3]]
    **Output:** false
    **Explanation:** We need at least 3 groups to divide them. We cannot put them in two groups.
    

**Constraints:**

  * `1 <= n <= 2000`
  * `0 <= dislikes.length <= 10^4`
  * `dislikes[i].length == 2`
  * `1 <= a_i < b_i <= n`
  * All the pairs of `dislikes` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0886_PossibleBipartition.java`](./Solution0886_PossibleBipartition.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Sol by DFS and coloring.

---

**Hint**:

Think of **graph**, **node coloring**, and **DFS**.

Abstract model transformation:

**Person** <-> **Node**

P1 **dislikes P2** <-> Node 1 and Node 2 **share one edge**, and they should be **drawed with different two colors** (i.e., for dislike relation)

If we can **draw each dislike pair** with **different two colors**, and **keep the dislike relationship always**, then there exists at least one possible **bipartition**.

---

**Illustration** and **Visualization**:

---

---

**Implementation** by DFS and coloring:

**Special thanks to @ezpzm9\'s contribution** in discussion.

---

Share equivalent BFS implementation

---

Supplement material:

---

Reference:

[1] [Wiki: Bipartite graph](https://en.wikipedia.org/wiki/Bipartite_graph)

_Explanation source: [original post](https://leetcode.com/problems/possible-bipartition/solutions/654955/)_

```java
import java.util.*;

public class Solution0886_PossibleBipartition {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0886_PossibleBipartitionTest.java`](../../../../../../test/java/leetcode/arrays/lc_0886_possible_bipartition/java/Solution0886_PossibleBipartitionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
