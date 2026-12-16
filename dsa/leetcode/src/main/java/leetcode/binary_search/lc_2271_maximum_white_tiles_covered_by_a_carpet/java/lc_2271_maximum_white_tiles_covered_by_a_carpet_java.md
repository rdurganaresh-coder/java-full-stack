<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2271 — Maximum White Tiles Covered by a Carpet

### *Binary Search · Array, Binary Search, Greedy, Sliding Window, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2271** | 🟡 Medium | Array, Binary Search, Greedy, Sliding Window, Sorting, Prefix Sum | [`Solution2271_MaximumWhiteTilesCoveredByACarpet.java`](./Solution2271_MaximumWhiteTilesCoveredByACarpet.java) | [Open Problem](https://leetcode.com/problems/maximum-white-tiles-covered-by-a-carpet/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `tiles` where `tiles[i] = [l_i, r_i]` represents that every tile `j` in the range `l_i <= j <= r_i` is colored white.

You are also given an integer `carpetLen`, the length of a single carpet that can be placed **anywhere**.

Return _the**maximum** number of white tiles that can be covered by the carpet_.

**Example 1:**

![](./images/lc_2271_maximum_white_tiles_covered_by_a_carpet_img1.png)
    
    
    **Input:** tiles = [[1,5],[10,11],[12,18],[20,25],[30,32]], carpetLen = 10
    **Output:** 9
    **Explanation:** Place the carpet starting on tile 10. 
    It covers 9 white tiles, so we return 9.
    Note that there may be other places where the carpet covers 9 white tiles.
    It can be shown that the carpet cannot cover more than 9 white tiles.
    

**Example 2:**

![](./images/lc_2271_maximum_white_tiles_covered_by_a_carpet_img2.png)
    
    
    **Input:** tiles = [[10,11],[1,1]], carpetLen = 2
    **Output:** 2
    **Explanation:** Place the carpet starting on tile 10. 
    It covers 2 white tiles, so we return 2.
    

**Constraints:**

  * `1 <= tiles.length <= 5 * 10^4`
  * `tiles[i].length == 2`
  * `1 <= l_i <= r_i <= 10^9`
  * `1 <= carpetLen <= 10^9`
  * The `tiles` are **non-overlapping**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2271_MaximumWhiteTilesCoveredByACarpet.java`](./Solution2271_MaximumWhiteTilesCoveredByACarpet.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

I have to say this is not a straight forward problem using Binary Search. At first, the problem looks like it is a Sliding Window problems. Yet the range of l and r is huge, which make it impossible for a normal sliding window, in which we just increase and decrease the size of the window.

To be able to come up with a Binary Search solution, once need to observe that we always need to start at any tiles[i][0]. I think that is the key to know that we can use Binary Search

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n*log(n))

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-white-tiles-covered-by-a-carpet/solutions/2743658/)_

```java
import java.util.*;

public class Solution2271_MaximumWhiteTilesCoveredByACarpet {
    public int maximumWhiteTiles(int[][] tiles, int carpetLen) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2271_MaximumWhiteTilesCoveredByACarpetTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2271_maximum_white_tiles_covered_by_a_carpet/java/Solution2271_MaximumWhiteTilesCoveredByACarpetTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
