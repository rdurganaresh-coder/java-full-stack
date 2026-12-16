<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #943 — Find the Shortest Superstring

### *Dynamic Programming · Array, String, Dynamic Programming, Bit Manipulation, Bitmask, Hamiltonian Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#943** | 🔴 Hard | Array, String, Dynamic Programming, Bit Manipulation, Bitmask, Hamiltonian Path | [`Solution0943_FindTheShortestSuperstring.java`](./Solution0943_FindTheShortestSuperstring.java) | [Open Problem](https://leetcode.com/problems/find-the-shortest-superstring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of strings `words`, return _the smallest string that contains each string in_ `words` _as a substring_. If there are multiple valid strings of the smallest length, return **any of them**.

You may assume that no string in `words` is a substring of another string in `words`.

**Example 1:**
    
    
    **Input:** words = ["alex","loves","leetcode"]
    **Output:** "alexlovesleetcode"
    **Explanation:** All permutations of "alex","loves","leetcode" would also be accepted.
    

**Example 2:**
    
    
    **Input:** words = ["catg","ctaagt","gcta","ttca","atgcatc"]
    **Output:** "gctaagttcatgcatc"
    

**Constraints:**

  * `1 <= words.length <= 12`
  * `1 <= words[i].length <= 20`
  * `words[i]` consists of lowercase English letters.
  * All the strings of `words` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0943_FindTheShortestSuperstring.java`](./Solution0943_FindTheShortestSuperstring.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

If you cannot understand this method, look at lc 847 and lc 743
lc 847 will tell you what the state means in this problem
lc 743 will tell you how to use PriorityQueue to find shortest path in graph with weights

"We may assume that no string in A is substring of another string in A"
Which means in Path A-B-C-D\uFF0Cthe dependence of D to C\uFF0Cis independent of A,B,C
So the cost to add D behind C, is the same as the cost of adding D to shortestSuperstring(ABC)
We build the graph according to this clue

The problem can be transformed into:
1. Starting from each single node in A, visit the other nodes in A for one time, calculate the total cost.
   By Dijkstra, we know using a PriorityQueue can lead to the shortest path start from this single node.
2. Find the min cost in N total costs in step 1.

T:O(N*2^N)
S:O(N*2^N)

If you find this helpful, please vote up so that more people can see.

_Explanation source: [original post](https://leetcode.com/problems/find-the-shortest-superstring/solutions/752108/)_

```java
import java.util.*;

public class Solution0943_FindTheShortestSuperstring {
    public String shortestSuperstring(String[] A) {
        int N = A.length;

        // Populate overlaps
        int[][] overlaps = new int[N][N];
        for (int i = 0; i < N; ++i)
            for (int j = 0; j < N; ++j) if (i != j) {
                int m = Math.min(A[i].length(), A[j].length());
                for (int k = m; k >= 0; --k)
                    if (A[i].endsWith(A[j].substring(0, k))) {
                        overlaps[i][j] = k;
                        break;
                    }
            }

        // dp[mask][i] = most overlap with mask, ending with ith element
        int[][] dp = new int[1<<N][N];
        int[][] parent = new int[1<<N][N];
        for (int mask = 0; mask < (1<<N); ++mask) {
            Arrays.fill(parent[mask], -1);

            for (int bit = 0; bit < N; ++bit) if (((mask >> bit) & 1) > 0) {
                // Let's try to find dp[mask][bit].  Previously, we had
                // a collection of items represented by pmask.
                int pmask = mask ^ (1 << bit);
                if (pmask == 0) continue;
                for (int i = 0; i < N; ++i) if (((pmask >> i) & 1) > 0) {
                    // For each bit i in pmask, calculate the value
                    // if we ended with word i, then added word 'bit'.
                    int val = dp[pmask][i] + overlaps[i][bit];
                    if (val > dp[mask][bit]) {
                        dp[mask][bit] = val;
                        parent[mask][bit] = i;
                    }
                }
            }
        }

        // # Answer will have length sum(len(A[i]) for i) - max(dp[-1])
        // Reconstruct answer, first as a sequence 'perm' representing
        // the indices of each word from left to right.

        int[] perm = new int[N];
        boolean[] seen = new boolean[N];
        int t = 0;
        int mask = (1 << N) - 1;

        // p: the last element of perm (last word written left to right)
        int p = 0;
        for (int j = 0; j < N; ++j)
            if (dp[(1<<N) - 1][j] > dp[(1<<N) - 1][p])
                p = j;

        // Follow parents down backwards path that retains maximum overlap
        while (p != -1) {
            perm[t++] = p;
            seen[p] = true;
            int p2 = parent[mask][p];
            mask ^= 1 << p;
            p = p2;
        }

        // Reverse perm
        for (int i = 0; i < t/2; ++i) {
            int v = perm[i];
            perm[i] = perm[t-1-i];
            perm[t-1-i] = v;
        }

        // Fill in remaining words not yet added
        for (int i = 0; i < N; ++i) if (!seen[i])
            perm[t++] = i;

        // Reconstruct final answer given perm
        StringBuilder ans = new StringBuilder(A[perm[0]]);
        for (int i = 1; i < N; ++i) {
            int overlap = overlaps[perm[i-1]][perm[i]];
            ans.append(A[perm[i]].substring(overlap));
        }

        return ans.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0943_FindTheShortestSuperstringTest.java`](../../../../../../test/java/leetcode/dp/lc_0943_find_the_shortest_superstring/java/Solution0943_FindTheShortestSuperstringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
