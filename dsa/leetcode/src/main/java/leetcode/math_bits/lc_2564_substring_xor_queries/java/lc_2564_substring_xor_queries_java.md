<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2564 — Substring XOR Queries

### *Bit Manipulation & Math · Array, Hash Table, String, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2564** | 🟡 Medium | Array, Hash Table, String, Bit Manipulation | [`Solution2564_SubstringXorQueries.java`](./Solution2564_SubstringXorQueries.java) | [Open Problem](https://leetcode.com/problems/substring-xor-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **binary string** `s`, and a **2D** integer array `queries` where `queries[i] = [first_i, second_i]`.

For the `i^th` query, find the **shortest substring** of `s` whose **decimal value** , `val`, yields `second_i` when **bitwise XORed** with `first_i`. In other words, `val ^ first_i == second_i`.

The answer to the `i^th` query is the endpoints (**0-indexed**) of the substring `[left_i, right_i]` or `[-1, -1]` if no such substring exists. If there are multiple answers, choose the one with the **minimum** `left_i`.

_Return an array_ `ans` _where_ `ans[i] = [left_i, right_i]` _is the answer to the_ `i^th` _query._

A **substring** is a contiguous non-empty sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "101101", queries = [[0,5],[1,2]]
    **Output:** [[0,2],[2,3]]
    **Explanation:** For the first query the substring in range [0,2] is **"101"** which has a decimal value of **5** , and **5 ^ 0 = 5** , hence the answer to the first query is [0,2]. In the second query, the substring in range [2,3] is **"11",** and has a decimal value of **3** , and **3 ^ 1 = 2**. So, [2,3] is returned for the second query. 
    
    

**Example 2:**
    
    
    **Input:** s = "0101", queries = [[12,8]]
    **Output:** [[-1,-1]]
    **Explanation:** In this example there is no substring that answers the query, hence [-1,-1] is returned.
    

**Example 3:**
    
    
    **Input:** s = "1", queries = [[4,5]]
    **Output:** [[0,0]]
    **Explanation:** For this example, the substring in range [0,0] has a decimal value of **1** , and **1 ^ 4 = 5**. So, the answer is [0,0].
    

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s[i]` is either `'0'` or `'1'`.
  * `1 <= queries.length <= 10^5`
  * `0 <= first_i, second_i <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 🔥 Bitwise Brilliance: XOR + Substrings = Magic! 🧠⚡ — [`Solution2564_SubstringXorQueries.java`](./Solution2564_SubstringXorQueries.java)

#### 📝 Explanation

**🧠 Intuition**

We need to quickly answer multiple XOR queries on a binary string. Observing that the maximum value of XOR for integers ≤ $10^9$ can be represented in 30 bits, we can **precompute all substrings up to 30 bits** and store the **first occurrence** of each number in a map.

---

**🔍 Approach**

* Iterate through the string and for every position `l`, try to create numbers from substrings ending at most 30 positions away.
* Skip substrings starting with `'0'` after the first occurrence of 0.
* Store the value and its `[start, end]` index in a hashmap if not already present.
* For each query `[a, b]`, compute `target = a ^ b`.

  * If `target` is found in the hashmap, return its corresponding index range.
  * Else return `[-1, -1]`.

---

**⏱️ Complexity**

* **Time complexity:** $O(n ⋅ 30 + q)$
  For every index in the string, we consider only up to 30 characters, and each query is answered in $O(1)$.

* **Space complexity:** $O(n)$
  A map is used to store substrings and their corresponding positions.

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/substring-xor-queries/solutions/6985981/)_

```java
import java.util.*;

public class Solution2564_SubstringXorQueries {
    public List<List<Integer>> substringXorQueries(String s, int[][] queries) {
        Map<Integer, int[]> map = new HashMap<>();
        int n = s.length();

        for (int l = 0; l < n; l++) {
            if (s.charAt(l) == '0') {
                map.putIfAbsent(0, new int[]{l, l});
                continue;
            }

            int num = 0;
            for (int r = l; r < n && r - l < 30; r++) {
                num = (num << 1) | (s.charAt(r) - '0');
                map.putIfAbsent(num, new int[]{l, r});
            }
        }

        List<List<Integer>> res = new ArrayList<>();
        for (int[] query : queries) {
            int target = query[0] ^ query[1];
            if (map.containsKey(target)) {
                int[] pos = map.get(target);
                res.add(Arrays.asList(pos[0], pos[1]));
            } else {
                res.add(Arrays.asList(-1, -1));
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2564_SubstringXorQueriesTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2564_substring_xor_queries/java/Solution2564_SubstringXorQueriesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
