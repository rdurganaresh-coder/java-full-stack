<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2573 — Find the String with LCP

### *Dynamic Programming · Array, String, Dynamic Programming, Greedy, Union-Find, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2573** | 🔴 Hard | Array, String, Dynamic Programming, Greedy, Union-Find, Matrix | [`Solution2573_FindTheStringWithLcp_Approach1.java`](./Solution2573_FindTheStringWithLcp_Approach1.java) · [`Solution2573_FindTheStringWithLcp_Approach2.java`](./Solution2573_FindTheStringWithLcp_Approach2.java) · [`Solution2573_FindTheStringWithLcp_Approach3.java`](./Solution2573_FindTheStringWithLcp_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-string-with-lcp/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We define the `lcp` matrix of any **0-indexed** string `word` of `n` lowercase English letters as an `n x n` grid such that:

  * `lcp[i][j]` is equal to the length of the **longest common prefix** between the substrings `word[i,n-1]` and `word[j,n-1]`.



Given an `n x n` matrix `lcp`, return the alphabetically smallest string `word` that corresponds to `lcp`. If there is no such string, return an empty string.

A string `a` is lexicographically smaller than a string `b` (of the same length) if in the first position where `a` and `b` differ, string `a` has a letter that appears earlier in the alphabet than the corresponding letter in `b`. For example, `"aabd"` is lexicographically smaller than `"aaca"` because the first position they differ is at the third letter, and `'b'` comes before `'c'`.

**Example 1:**
    
    
    **Input:** lcp = [[4,0,2,0],[0,3,0,1],[2,0,2,0],[0,1,0,1]]
    **Output:** "abab"
    **Explanation:** lcp corresponds to any 4 letter string with two alternating letters. The lexicographically smallest of them is "abab".
    

**Example 2:**
    
    
    **Input:** lcp = [[4,3,2,1],[3,3,2,1],[2,2,2,1],[1,1,1,1]]
    **Output:** "aaaa"
    **Explanation:** lcp corresponds to any 4 letter string with a single distinct letter. The lexicographically smallest of them is "aaaa". 
    

**Example 3:**
    
    
    **Input:** lcp = [[4,3,2,1],[3,3,2,1],[2,2,2,1],[1,1,1,3]]
    **Output:** ""
    **Explanation:** lcp[3][3] cannot be equal to 3 since word[3,...,3] consists of only a single letter; Thus, no answer exists.
    

**Constraints:**

  * `1 <= n == ``lcp.length == ``lcp[i].length` `<= 1000`
  * `0 <= lcp[i][j] <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2573_FindTheStringWithLcp_Approach1.java`](./Solution2573_FindTheStringWithLcp_Approach1.java)

```java
import java.util.*;

public class Solution2573_FindTheStringWithLcp_Approach1 {

    public String findTheString(int[][] lcp) {
        int n = lcp.length;
        char[] word = new char[n];
        char current = 'a';

        // construct the string starting from 'a' to 'z' sequentially
        for (int i = 0; i < n; i++) {
            if (word[i] == 0) {
                if (current > 'z') {
                    return "";
                }
                word[i] = current;
                for (int j = i + 1; j < n; j++) {
                    if (lcp[i][j] > 0) {
                        word[j] = word[i];
                    }
                }
                current++;
            }
        }

        // verify if the constructed string meets the LCP matrix requirements
        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                if (word[i] != word[j]) {
                    if (lcp[i][j] != 0) {
                        return "";
                    }
                } else {
                    if (i == n - 1 || j == n - 1) {
                        if (lcp[i][j] != 1) {
                            return "";
                        }
                    } else {
                        if (lcp[i][j] != lcp[i + 1][j + 1] + 1) {
                            return "";
                        }
                    }
                }
            }
        }

        return new String(word);
    }
}
```

### 💡 Approach 2: ⚡️Solution of the Day || 🎯97.68% Beats || ✅ Step by Step Explanation — [`Solution2573_FindTheStringWithLcp_Approach2.java`](./Solution2573_FindTheStringWithLcp_Approach2.java)

#### 📝 Explanation

**Intuition**

This is a classic **string reconstruction + consistency checking** problem. The key is to understand what the **LCP matrix** is forcing about the string.

**Approach**

**Step 1: Build groups (Union-Find / DSU)**

If `lcp[i][j] > 0`, then:

So we:

- Treat each index as a node
- Union `i` and `j` if `lcp[i][j] > 0`

This forms equivalence groups → same characters.

---

**Step 2: Assign characters (greedy lexicographically smallest)**

- Each connected component gets one character
- Assign smallest possible `('a', 'b', 'c', …)`

---

**Step 3: Construct the string**

For each index:

`word[i] = assigned character of its group`

---
**Step 4: Validate the LCP matrix**

Now recompute LCP from the built string:

Efficient way:

Traverse from bottom-right.

If mismatch → return `""`

---
**Important Validations**

Before even building:

1. `lcp[i][i] == n - i`
1. `lcp[i][j] == lcp[j][i]`(symmetry)

---

>  Provided Solutions are belongs to LeetCode. Thank you LC !!.

---

**Complexity**

- Time complexity:
$$O(n²)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-string-with-lcp/solutions/7706197/)_

```java
import java.util.*;

public class Solution2573_FindTheStringWithLcp_Approach2 {
    public String findTheString(int[][] lcp) {
        int n = lcp.length;
        char[] word = new char[n];
        char current = 'a';

        for (int i = 0; i < n; i++) {
            if (word[i] == 0) {
                if (current > 'z') {
                    return "";
                }
                word[i] = current;
                for (int j = i + 1; j < n; j++) {
                    if (lcp[i][j] > 0) {
                        word[j] = word[i];
                    }
                }
                current++;
            }
        }

        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                if (word[i] != word[j]) {
                    if (lcp[i][j] != 0) {
                        return "";
                    }
                } else {
                    if (i == n - 1 || j == n - 1) {
                        if (lcp[i][j] != 1) {
                            return "";
                        }
                    } else {
                        if (lcp[i][j] != lcp[i + 1][j + 1] + 1) {
                            return "";
                        }
                    }
                }
            }
        }

        return new String(word);
    }
}
```

### 💡 Approach 3: 2 Approaches (DSU + Greedy) | Easiest Explanation | C++ / Java / Python — [`Solution2573_FindTheStringWithLcp_Approach3.java`](./Solution2573_FindTheStringWithLcp_Approach3.java)

#### 📝 Explanation

**Note:** The **DSU (Union-Find) approach** is a bit longer but usually easier to understand because it explicitly groups indices that must share the same character. If you prefer a **shorter and more direct solution**, you can skip to **Approach 2 (Greedy)** which builds the string in fewer lines while using the same LCP properties.

**Intuition**

We are given an `n × n` matrix `lcp`.
`lcp[i][j]` represents the **length of the longest common prefix between the suffixes**:

* `word[i ... n-1]`
* `word[j ... n-1]`

The string `word` itself is missing. Our task is to **reconstruct the lexicographically smallest string** that could produce this LCP matrix.

Important properties of any valid LCP matrix:

1. A suffix compared with itself matches completely:

2. If two suffixes share at least one prefix character:

then the first characters must be the same:

3. The LCP relationship follows this recurrence:

So the plan is:

1. Build a candidate string that respects equality relationships.
2. Recompute the LCP matrix from the string.
3. If it matches the given matrix, return the string. Otherwise return `""`.

---

**Approach 1 — DSU (Union-Find)**

**Idea**

If `lcp[i][j] > 0`, then the suffixes starting at `i` and `j` share at least one prefix character.
Therefore:

This means some indices of the string must have the **same character**.
We can group such indices using **Disjoint Set Union (DSU)**.

After grouping indices, we assign characters to each group.
Finally we verify whether the constructed string actually produces the given LCP matrix.

---

**Steps**

**1. Validate the diagonal**

For a valid LCP matrix:

If this condition fails, no string can generate this matrix.

---

**2. Group indices using DSU**

If

then `word[i]` and `word[j]` must be the same.
So we **union** these indices.

This creates groups of positions that must share a character.

---

**3. Assign characters to groups**

Each DSU group receives a character:

The first group gets `'a'`, the second `'b'`, etc.

This ensures the final string is **lexicographically smallest**.

---

**4. Check zero constraints**

If

then the first characters of the suffixes differ, so:

If our constructed string violates this, the matrix is invalid.

---

**5. Recompute LCP using DP**

We compute the LCP matrix for the constructed string using the recurrence rule.

If the computed matrix equals the given matrix, we return the string.

Otherwise, return an empty string.

---

**Complexity**

Time Complexity

* DSU grouping: `O(n²)`
* LCP verification: `O(n²)`

Space Complexity

for storing the computed LCP matrix.

---

**Code (DSU Approach)**

---

**Approach 2 — Greedy Construction**

**Idea**

The LCP matrix already tells us which indices must share characters.

Instead of using DSU, we can assign characters **directly while scanning the string**.

If

then

So when we assign a character to `word[i]`, we can propagate the same character to all `j` where `lcp[i][j] > 0`.

---

**Steps**

**1. Check diagonal validity**

Again we ensure:

If this fails, return `""`.

---

**2. Construct the string greedily**

We process indices from left to right.

If `word[i]` is not assigned:

* assign the next available letter (`a`, `b`, `c`, ...)
* for all `j > i` where `lcp[i][j] > 0`, assign the same letter to `word[j]`

This directly enforces the equality constraints.

---

**3. Recompute the LCP matrix**

We compute the LCP matrix using the DP recurrence.

---

**4. Compare matrices**

If the computed matrix equals the input matrix, return the string.
Otherwise return `""`.

---

**Complexity**

Time Complexity

Space Complexity

---

**Code (Greedy Approach)**

_Explanation source: [original post](https://leetcode.com/problems/find-the-string-with-lcp/solutions/7705959/)_

```java
import java.util.*;

public class Solution2573_FindTheStringWithLcp_Approach3 {

    class DSU {
        int[] parent;
        int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for(int i = 0; i < n; i++) parent[i] = i;
        }

        int findPar(int x) {
            if(parent[x] == x) return x;
            return parent[x] = findPar(parent[x]);
        }

        void unite(int x, int y) {
            int px = findPar(x);
            int py = findPar(y);

            if(px == py) return;

            if(rank[px] < rank[py]) parent[px] = py;
            else if(rank[px] > rank[py]) parent[py] = px;
            else {
                parent[px] = py;
                rank[py]++;
            }
        }
    }

    void compute(String word, int[][] dp) {
        int n = word.length();
        for(int i = n - 1; i >= 0; i--) {
            for(int j = n - 1; j >= 0; j--) {
                if(word.charAt(i) == word.charAt(j)) {
                    if(i + 1 < n && j + 1 < n)
                        dp[i][j] = 1 + dp[i + 1][j + 1];
                    else
                        dp[i][j] = 1;
                } else {
                    dp[i][j] = 0;
                }
            }
        }
    }

    public String findTheString(int[][] lcp) {
        int n = lcp.length;
        DSU dsu = new DSU(n);

        for(int i = 0; i < n; i++) {
            if(lcp[i][i] != n - i) return "";
        }

        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {
                if(lcp[i][j] > 0)
                    dsu.unite(i, j);
            }
        }

        char[] grp = new char[n];
        char[] word = new char[n];
        char c = 'a';

        for(int i = 0; i < n; i++) {
            int p = dsu.findPar(i);
            if(grp[p] == 0) {
                if(c > 'z') return "";
                grp[p] = c++;
            }
            word[i] = grp[p];
        }

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(lcp[i][j] == 0 && word[i] == word[j])
                    return "";
            }
        }

        int[][] dp = new int[n][n];
        compute(new String(word), dp);

        if(java.util.Arrays.deepEquals(dp, lcp))
            return new String(word);

        return "";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2573_FindTheStringWithLcp_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2573_find_the_string_with_lcp/java/Solution2573_FindTheStringWithLcp_Approach1Test.java)
- [`Solution2573_FindTheStringWithLcp_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2573_find_the_string_with_lcp/java/Solution2573_FindTheStringWithLcp_Approach2Test.java)
- [`Solution2573_FindTheStringWithLcp_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2573_find_the_string_with_lcp/java/Solution2573_FindTheStringWithLcp_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
