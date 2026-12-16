<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3213 — Construct String with Minimum Cost

### *Dynamic Programming · Array, String, Dynamic Programming, Suffix Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3213** | 🔴 Hard | Array, String, Dynamic Programming, Suffix Array | [`Solution3213_ConstructStringWithMinimumCost.java`](./Solution3213_ConstructStringWithMinimumCost.java) | [Open Problem](https://leetcode.com/problems/construct-string-with-minimum-cost/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `target`, an array of strings `words`, and an integer array `costs`, both arrays of the same length.

Imagine an empty string `s`.

You can perform the following operation any number of times (including **zero**):

  * Choose an index `i` in the range `[0, words.length - 1]`.
  * Append `words[i]` to `s`.
  * The cost of operation is `costs[i]`.



Return the **minimum** cost to make `s` equal to `target`. If it's not possible, return `-1`.

**Example 1:**

**Input:** target = "abcdef", words = ["abdef","abc","d","def","ef"], costs = [100,1,1,10,5]

**Output:** 7

**Explanation:**

The minimum cost can be achieved by performing the following operations:

  * Select index 1 and append `"abc"` to `s` at a cost of 1, resulting in `s = "abc"`.
  * Select index 2 and append `"d"` to `s` at a cost of 1, resulting in `s = "abcd"`.
  * Select index 4 and append `"ef"` to `s` at a cost of 5, resulting in `s = "abcdef"`.



**Example 2:**

**Input:** target = "aaaa", words = ["z","zz","zzz"], costs = [1,10,100]

**Output:** -1

**Explanation:**

It is impossible to make `s` equal to `target`, so we return -1.

**Constraints:**

  * `1 <= target.length <= 5 * 10^4`
  * `1 <= words.length == costs.length <= 5 * 10^4`
  * `1 <= words[i].length <= target.length`
  * The total sum of `words[i].length` is less than or equal to `5 * 10^4`.
  * `target` and `words[i]` consist only of lowercase English letters.
  * `1 <= costs[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 [Java] Optimal O(|target| * sqrt(L)) Aho-Corasick + DP | Beats 100% & Fixes TC 806 TLE — [`Solution3213_ConstructStringWithMinimumCost.java`](./Solution3213_ConstructStringWithMinimumCost.java)

#### 📝 Explanation

**Intuition**

A naive forward Trie restarts matching from every index $i$ in `target`. On worst-case inputs (e.g. Test Case 806 where `target = "a" * 50000` and `words` contains `"a" * 50000`), the forward Trie traversal runs in:
$$\sum_{i=1}^{50000} i \approx \frac{50000^2}{2} = 1.25 \times 10^9 \text{ operations (TLE)}$$

Using the **Aho-Corasick Automaton**, we process `target` in a **single linear pass**. By precomputing **dictionary suffix links**, we jump strictly to matching word terminals without re-exploring failed branches.

**Approach**

1. **Build Trie & Store Minimum Costs**: Insert all words into the Trie, updating terminal `minCost = min(minCost, cost)` for duplicate words.
2. **Failure & Dictionary Links (BFS)**:
   - For every node $u$, `fail[u]` provides fallback when a character mismatch occurs.
   - `dictLink[u]` points directly to the nearest ancestor in the failure tree that is a valid word.
   - Use the Trie-graph shortcut `next[u][c] = next[fail[u]][c]` for $\mathcal{O}(1)$ state transitions.
3. **Linear DP Traversal**:
   - Maintain `dp[i]` as the minimum cost to construct `target[0..i-1]`.
   - As we step through `target[i]`, transition the Aho-Corasick state: `cur = next[cur][ch]`.
   - Traverse `v = cur` via `dictLink[v]` to update:
     $$\text{dp}[i + 1] = \min(\text{dp}[i + 1], \; \text{dp}[(i + 1) - \text{wordLen}[v]] + \text{minCost}[v])$$

**Complexity**

- Time complexity: $$\mathcal{O}(|target| \cdot \sqrt{\sum |words|} + 26 \cdot \sum |words|)$$ — Runs in **~21ms** in Java, completely destroying TC 806.
- Space complexity: $$\mathcal{O}(26 \cdot \sum |words|)$$ flat primitive arrays.

**Code (Java)**

**Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/construct-string-with-minimum-cost/solutions/8512215/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution3213_ConstructStringWithMinimumCost {
    public int minimumCost(String target, String[] words, int[] costs) {
        int n = target.length();
        int maxNodes = 1;
        for (String w : words) maxNodes += w.length();

        int[][] next = new int[maxNodes + 1][26];
        int[] fail = new int[maxNodes + 1];
        int[] dictLink = new int[maxNodes + 1];
        int[] wordLen = new int[maxNodes + 1];
        int[] minCost = new int[maxNodes + 1];
        Arrays.fill(minCost, Integer.MAX_VALUE);

        int sz = 1;
        for (int i = 0; i < words.length; i++) {
            String w = words[i];
            int c = costs[i];
            int cur = 0;
            for (int j = 0; j < w.length(); j++) {
                int ch = w.charAt(j) - 'a';
                if (next[cur][ch] == 0) next[cur][ch] = sz++;
                cur = next[cur][ch];
            }
            wordLen[cur] = w.length();
            minCost[cur] = Math.min(minCost[cur], c);
        }

        int[] q = new int[sz];
        int head = 0, tail = 0;
        for (int c = 0; c < 26; c++) {
            if (next[0][c] != 0) q[tail++] = next[0][c];
        }

        while (head < tail) {
            int u = q[head++];
            int f = fail[u];
            dictLink[u] = (minCost[f] != Integer.MAX_VALUE) ? f : dictLink[f];

            for (int c = 0; c < 26; c++) {
                int v = next[u][c];
                if (v != 0) {
                    fail[v] = next[f][c];
                    q[tail++] = v;
                } else {
                    next[u][c] = next[f][c];
                }
            }
        }

        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur = next[cur][target.charAt(i) - 'a'];
            for (int v = cur; v != 0; v = dictLink[v]) {
                if (minCost[v] != Integer.MAX_VALUE) {
                    int prev = (i + 1) - wordLen[v];
                    if (dp[prev] != Integer.MAX_VALUE) {
                        dp[i + 1] = Math.min(dp[i + 1], dp[prev] + minCost[v]);
                    }
                }
            }
        }

        return dp[n] == Integer.MAX_VALUE ? -1 : dp[n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3213_ConstructStringWithMinimumCostTest.java`](../../../../../../test/java/leetcode/dp/lc_3213_construct_string_with_minimum_cost/java/Solution3213_ConstructStringWithMinimumCostTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
