<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2977 — Minimum Cost to Convert String II

### *Trees & Tries · Array, String, Dynamic Programming, Graph Theory, Trie, Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2977** | 🔴 Hard | Array, String, Dynamic Programming, Graph Theory, Trie, Shortest Path | [`Solution2977_MinimumCostToConvertStringIi_Approach1.java`](./Solution2977_MinimumCostToConvertStringIi_Approach1.java) · [`Solution2977_MinimumCostToConvertStringIi_Approach2.java`](./Solution2977_MinimumCostToConvertStringIi_Approach2.java) · [`Solution2977_MinimumCostToConvertStringIi_Approach3.java`](./Solution2977_MinimumCostToConvertStringIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-convert-string-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** strings `source` and `target`, both of length `n` and consisting of **lowercase** English characters. You are also given two **0-indexed** string arrays `original` and `changed`, and an integer array `cost`, where `cost[i]` represents the cost of converting the string `original[i]` to the string `changed[i]`.

You start with the string `source`. In one operation, you can pick a **substring** `x` from the string, and change it to `y` at a cost of `z` **if** there exists **any** index `j` such that `cost[j] == z`, `original[j] == x`, and `changed[j] == y`. You are allowed to do **any** number of operations, but any pair of operations must satisfy **either** of these two conditions:

  * The substrings picked in the operations are `source[a..b]` and `source[c..d]` with either `b < c` **or** `d < a`. In other words, the indices picked in both operations are **disjoint**.
  * The substrings picked in the operations are `source[a..b]` and `source[c..d]` with `a == c` **and** `b == d`. In other words, the indices picked in both operations are **identical**.



Return _the**minimum** cost to convert the string _`source` _to the string_`target` _using**any** number of operations_. _If it is impossible to convert_ `source` _to_ `target`,_return_ `-1`.

**Note** that there may exist indices `i`, `j` such that `original[j] == original[i]` and `changed[j] == changed[i]`.

**Example 1:**
    
    
    **Input:** source = "abcd", target = "acbe", original = ["a","b","c","c","e","d"], changed = ["b","c","b","e","b","e"], cost = [2,5,5,1,2,20]
    **Output:** 28
    **Explanation:** To convert "abcd" to "acbe", do the following operations:
    - Change substring source[1..1] from "b" to "c" at a cost of 5.
    - Change substring source[2..2] from "c" to "e" at a cost of 1.
    - Change substring source[2..2] from "e" to "b" at a cost of 2.
    - Change substring source[3..3] from "d" to "e" at a cost of 20.
    The total cost incurred is 5 + 1 + 2 + 20 = 28. 
    It can be shown that this is the minimum possible cost.
    

**Example 2:**
    
    
    **Input:** source = "abcdefgh", target = "acdeeghh", original = ["bcd","fgh","thh"], changed = ["cde","thh","ghh"], cost = [1,3,5]
    **Output:** 9
    **Explanation:** To convert "abcdefgh" to "acdeeghh", do the following operations:
    - Change substring source[1..3] from "bcd" to "cde" at a cost of 1.
    - Change substring source[5..7] from "fgh" to "thh" at a cost of 3. We can do this operation because indices [5,7] are disjoint with indices picked in the first operation.
    - Change substring source[5..7] from "thh" to "ghh" at a cost of 5. We can do this operation because indices [5,7] are disjoint with indices picked in the first operation, and identical with indices picked in the second operation.
    The total cost incurred is 1 + 3 + 5 = 9.
    It can be shown that this is the minimum possible cost.
    

**Example 3:**
    
    
    **Input:** source = "abcdefgh", target = "addddddd", original = ["bcd","defgh"], changed = ["ddd","ddddd"], cost = [100,1578]
    **Output:** -1
    **Explanation:** It is impossible to convert "abcdefgh" to "addddddd".
    If you select substring source[1..3] as the first operation to change "abcdefgh" to "adddefgh", you cannot select substring source[3..7] as the second operation because it has a common index, 3, with the first operation.
    If you select substring source[3..7] as the first operation to change "abcdefgh" to "abcddddd", you cannot select substring source[1..3] as the second operation because it has a common index, 3, with the first operation.
    

**Constraints:**

  * `1 <= source.length == target.length <= 1000`
  * `source`, `target` consist only of lowercase English characters.
  * `1 <= cost.length == original.length == changed.length <= 100`
  * `1 <= original[i].length == changed[i].length <= source.length`
  * `original[i]`, `changed[i]` consist only of lowercase English characters.
  * `original[i] != changed[i]`
  * `1 <= cost[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2977_MinimumCostToConvertStringIi_Approach1.java`](./Solution2977_MinimumCostToConvertStringIi_Approach1.java)

```java
import java.util.*;

class Trie {

    Trie[] child = new Trie[26];
    int id = -1;
}

public class Solution2977_MinimumCostToConvertStringIi_Approach1 {

    private static final int INF = Integer.MAX_VALUE / 2;

    private int add(Trie node, String word, int[] index) {
        for (char ch : word.toCharArray()) {
            int i = ch - 'a';
            if (node.child[i] == null) {
                node.child[i] = new Trie();
            }
            node = node.child[i];
        }
        if (node.id == -1) {
            node.id = ++index[0];
        }
        return node.id;
    }

    private void update(long[] x, long y) {
        if (x[0] == -1 || y < x[0]) {
            x[0] = y;
        }
    }

    public long minimumCost(
        String source,
        String target,
        String[] original,
        String[] changed,
        int[] cost
    ) {
        int n = source.length();
        int m = original.length;
        Trie root = new Trie();

        int[] p = { -1 };
        int[][] G = new int[m * 2][m * 2];

        for (int i = 0; i < m * 2; i++) {
            Arrays.fill(G[i], INF);
            G[i][i] = 0;
        }

        for (int i = 0; i < m; i++) {
            int x = add(root, original[i], p);
            int y = add(root, changed[i], p);
            G[x][y] = Math.min(G[x][y], cost[i]);
        }

        int size = p[0] + 1;
        for (int k = 0; k < size; k++) {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    G[i][j] = Math.min(G[i][j], G[i][k] + G[k][j]);
                }
            }
        }

        long[] f = new long[n];
        Arrays.fill(f, -1);
        for (int j = 0; j < n; j++) {
            if (j > 0 && f[j - 1] == -1) {
                continue;
            }
            long base = (j == 0 ? 0 : f[j - 1]);
            if (source.charAt(j) == target.charAt(j)) {
                f[j] = f[j] == -1 ? base : Math.min(f[j], base);
            }

            Trie u = root;
            Trie v = root;
            for (int i = j; i < n; i++) {
                u = u.child[source.charAt(i) - 'a'];
                v = v.child[target.charAt(i) - 'a'];
                if (u == null || v == null) {
                    break;
                }
                if (u.id != -1 && v.id != -1 && G[u.id][v.id] != INF) {
                    long newVal = base + G[u.id][v.id];
                    if (f[i] == -1 || newVal < f[i]) {
                        f[i] = newVal;
                    }
                }
            }
        }

        return f[n - 1];
    }
}
```

### 💡 Approach 2: 🌟186ms | Beats 95.40% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution2977_MinimumCostToConvertStringIi_Approach2.java`](./Solution2977_MinimumCostToConvertStringIi_Approach2.java)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

**Step 1: Treat each unique substring as a graph node**

* Every string in `original` and `changed` becomes a **node**
* Each operation is a **directed edge**

  * `original[i] → changed[i]` with weight `cost[i]`
* Multiple edges may exist → keep the **minimum cost**

---

**Step 2: Floyd Warshall on substring graph**

* I run Floyd Warshall to compute:

  * minimum cost to convert **any substring A → any substring B**
* This allows chaining operations on the **same interval**
* This is the **core fix** compared to wrong approaches

---

**Step 3: DP on the source string**

Let
`dp[i] = minimum cost to convert source[0..i-1] → target[0..i-1]`

Transition:

1. **Single character match**

   * If `source[i] == target[i]`
   * I can move forward freely
     `dp[i+1] = min(dp[i+1], dp[i])`

2. **Try all valid substring lengths**

   * Only lengths that appear in `original`
   * For length `L`:

     * `s = source[i .. i+L-1]`
     * `t = target[i .. i+L-1]`
     * If both exist in graph and `dist[s][t]` is finite:

---

**Step 4: Final answer**

* If `dp[n]` is still infinity → return `-1`
* Else return `dp[n]`

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-convert-string-ii/solutions/7535589/)_

```java
import java.util.*;

public class Solution2977_MinimumCostToConvertStringIi_Approach2 {
    static final long INF = Long.MAX_VALUE;
    public long minimumCost(String source, String target,
                            String[] original, String[] changed, int[] cost) {

        Map<String, Integer> id = new HashMap<>();
        Set<Integer> lens = new HashSet<>();

        int sz = 0;
        int m = original.length;
        int n = source.length();

        long[][] dist = new long[201][201];
        for (long[] row : dist) Arrays.fill(row, INF);

        for (int i = 0; i < m; i++) {
            if (!id.containsKey(original[i])) {
                id.put(original[i], sz++);
                lens.add(original[i].length());
            }
            if (!id.containsKey(changed[i])) {
                id.put(changed[i], sz++);
            }
            int u = id.get(original[i]);
            int v = id.get(changed[i]);
            dist[u][v] = Math.min(dist[u][v], cost[i]);
        }

        for (int i = 0; i < sz; i++) dist[i][i] = 0;

        for (int k = 0; k < sz; k++)
            for (int i = 0; i < sz; i++)
                if (dist[i][k] != INF)
                    for (int j = 0; j < sz; j++)
                        if (dist[k][j] != INF)
                            dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);

        long[] dp = new long[n + 1];
        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int i = 0; i < n; i++) {
            if (dp[i] == INF) continue;

            if (source.charAt(i) == target.charAt(i))
                dp[i + 1] = Math.min(dp[i + 1], dp[i]);

            for (int L : lens) {
                if (i + L > n) continue;

                String s = source.substring(i, i + L);
                String t = target.substring(i, i + L);

                if (id.containsKey(s) && id.containsKey(t)) {
                    long d = dist[id.get(s)][id.get(t)];
                    if (d != INF)
                        dp[i + L] = Math.min(dp[i + L], dp[i] + d);
                }
            }
        }

        return dp[n] == INF ? -1 : dp[n];
    }
}
```

### 💡 Approach 3: ✅✅Djikstra + DP || Fully Explained || C++ || Java || Python — [`Solution2977_MinimumCostToConvertStringIi_Approach3.java`](./Solution2977_MinimumCostToConvertStringIi_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem asks for the **minimum cost** to convert `source` into `target`.

Key observations:

- Operations must be applied on **disjoint or identical indices**, so we can process the string **left to right**.
- At each index, we either:
  - Do nothing if characters already match, or
  - Apply a transformation on a substring.
- Since transformations can be **chained** (e.g., `A → B → C`), we must know the **minimum cost** to convert any string to any other string.

This naturally leads to:
- **Graph shortest paths** for transformations
- **Dynamic Programming** for building the result string

---

**Approach**

**1. Map Strings to IDs**

- The number of unique strings in `original` and `changed` is small (≤ 200).
- Map each unique string to an integer ID.
- This allows us to build a compact graph using an adjacency matrix.

---

**2. Shortest Path (Floyd–Warshall)**

- Treat each string as a node in a **directed weighted graph**.
- An edge `original[i] → changed[i]` has weight `cost[i]`.
- Use **Floyd–Warshall** to compute the minimum cost between all pairs of strings.

---

**3. Dynamic Programming**

Define:

- `dp[i]` = minimum cost to convert `source[0...i-1]` to `target[0...i-1]`

**Base Case**

- `dp[0] = 0`

**Transitions**

1. **Characters Match**

2. **Substring Transformation**

For every unique transformation length `L`:
- `subS = source[i...i+L-1]`
- `subT = target[i...i+L-1]`

If a path exists from `subS → subT`:
`dp[i+L] = min(dp[i+L], dp[i] + cost(subS → subT))`

**4. Result**

- If `dp[n]` is still infinity → return `-1`
- Otherwise → return `dp[n]`

**Complexity Analysis**

**Time Complexity**

$$O(M³ + N · L · S)$$

Where:
- `M` = number of unique strings (≤ 200) → Floyd–Warshall
- `N` = length of source (≤ 1000)
- `L` = number of unique transformation lengths
- `S` = substring slicing/comparison cost

**Space Complexity**

- `M²` for the distance matrix
- `N` for the DP array

---

**C++ Implementation**

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-convert-string-ii/solutions/7535629/)_

```java
import java.util.*;

public class Solution2977_MinimumCostToConvertStringIi_Approach3 {
    public long minimumCost(String source, String target, String[] original, String[] changed, int[] cost) {
        int n = source.length();
        Map<String, Integer> strToId = new HashMap<>();
        int idCounter = 0;

        for (String s : original) if (!strToId.containsKey(s)) strToId.put(s, idCounter++);
        for (String s : changed) if (!strToId.containsKey(s)) strToId.put(s, idCounter++);

        long INF = 1_000_000_000_000_000L;
        long[][] dist = new long[idCounter][idCounter];
        for (int i = 0; i < idCounter; i++) {
            Arrays.fill(dist[i], INF);
            dist[i][i] = 0;
        }

        for (int i = 0; i < original.length; i++) {
            int u = strToId.get(original[i]);
            int v = strToId.get(changed[i]);
            dist[u][v] = Math.min(dist[u][v], (long) cost[i]);
        }

        // Floyd-Warshall
        for (int k = 0; k < idCounter; k++) {
            for (int i = 0; i < idCounter; i++) {
                for (int j = 0; j < idCounter; j++) {
                    if (dist[i][k] < INF && dist[k][j] < INF) {
                        dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                    }
                }
            }
        }

        long[] dp = new long[n + 1];
        Arrays.fill(dp, INF);
        dp[0] = 0;

        Set<Integer> uniqueLens = new HashSet<>();
        for (String s : original) uniqueLens.add(s.length());
        Integer[] lens = uniqueLens.toArray(new Integer[0]);

        for (int i = 0; i < n; i++) {
            if (dp[i] == INF) continue;

            if (source.charAt(i) == target.charAt(i)) {
                dp[i + 1] = Math.min(dp[i + 1], dp[i]);
            }

            for (int len : lens) {
                if (i + len <= n) {
                    String subS = source.substring(i, i + len);
                    String subT = target.substring(i, i + len);

                    if (subS.equals(subT)) {
                        dp[i + len] = Math.min(dp[i + len], dp[i]);
                    } else if (strToId.containsKey(subS) && strToId.containsKey(subT)) {
                        int u = strToId.get(subS);
                        int v = strToId.get(subT);
                        if (dist[u][v] < INF) {
                            dp[i + len] = Math.min(dp[i + len], dp[i] + dist[u][v]);
                        }
                    }
                }
            }
        }

        return dp[n] >= INF ? -1 : dp[n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2977_MinimumCostToConvertStringIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2977_minimum_cost_to_convert_string_ii/java/Solution2977_MinimumCostToConvertStringIi_Approach1Test.java)
- [`Solution2977_MinimumCostToConvertStringIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2977_minimum_cost_to_convert_string_ii/java/Solution2977_MinimumCostToConvertStringIi_Approach2Test.java)
- [`Solution2977_MinimumCostToConvertStringIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2977_minimum_cost_to_convert_string_ii/java/Solution2977_MinimumCostToConvertStringIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
