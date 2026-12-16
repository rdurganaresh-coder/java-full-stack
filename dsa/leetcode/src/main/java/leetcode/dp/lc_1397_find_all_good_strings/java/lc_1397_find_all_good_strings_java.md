<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1397 — Find All Good Strings

### *Dynamic Programming · String, Dynamic Programming, String Matching*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1397** | 🔴 Hard | String, Dynamic Programming, String Matching | [`Solution1397_FindAllGoodStrings_Approach1.java`](./Solution1397_FindAllGoodStrings_Approach1.java) · [`Solution1397_FindAllGoodStrings_Approach2.java`](./Solution1397_FindAllGoodStrings_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-all-good-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the strings `s1` and `s2` of size `n` and the string `evil`, return _the number of**good** strings_.

A **good** string has size `n`, it is alphabetically greater than or equal to `s1`, it is alphabetically smaller than or equal to `s2`, and it does not contain the string `evil` as a substring. Since the answer can be a huge number, return this **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 2, s1 = "aa", s2 = "da", evil = "b"
    **Output:** 51 
    **Explanation:** There are 25 good strings starting with 'a': "aa","ac","ad",...,"az". Then there are 25 good strings starting with 'c': "ca","cc","cd",...,"cz" and finally there is one good string starting with 'd': "da". 
    

**Example 2:**
    
    
    **Input:** n = 8, s1 = "leetcode", s2 = "leetgoes", evil = "leet"
    **Output:** 0 
    **Explanation:** All strings greater than or equal to s1 and smaller than or equal to s2 start with the prefix "leet", therefore, there is not any good string.
    

**Example 3:**
    
    
    **Input:** n = 2, s1 = "gx", s2 = "gz", evil = "x"
    **Output:** 2
    

**Constraints:**

  * `s1.length == n`
  * `s2.length == n`
  * `s1 <= s2`
  * `1 <= n <= 500`
  * `1 <= evil.length <= 50`
  * All strings consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Character DP + KMP preprocessing (C++/Java) — [`Solution1397_FindAllGoodStrings_Approach1.java`](./Solution1397_FindAllGoodStrings_Approach1.java)

#### 📝 Explanation

**Intuition**

The overall approach is similar to digit DP problems. Here, we have 4 states - position, tight wrt s1, tight wrt s2 and matched characters in evil.

To efficiently calculate matched characters, you can use KMP preprocessing where nextMatch[ i ][ c ] represents the number of matching characters in evil (from the start) if you have already matched i characters and place the character c here.

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
O(N . M)

- Space complexity:
O(N . M)

_Explanation source: [original post](https://leetcode.com/problems/find-all-good-strings/solutions/7686871/)_

```java
import java.util.*;

public class Solution1397_FindAllGoodStrings_Approach1 {
    private static final int mod = 1_000_000_007;

    private long[][][][] memo;

    private long dfs(String s1, String s2, int n, int pos, int tightLow, int tightHigh, int matched,
            int[][] nextMatch) {
        if (matched == n)
            return 0L;

        if (pos == s1.length())
            return 1L;

        if (memo[pos][tightLow][tightHigh][matched] != -1)
            return memo[pos][tightLow][tightHigh][matched];

        long res = 0;

        for (char c = 'a'; c <= 'z'; c++) {
            if ((tightLow == 1 && c < s1.charAt(pos)) || (tightHigh == 1 && c > s2.charAt(pos)))
                continue;

            int nextTightLow = tightLow * (c == s1.charAt(pos) ? 1 : 0);
            int nextTightHigh = tightHigh * (c == s2.charAt(pos) ? 1 : 0);
            int nextMatched = nextMatch[matched][c - 'a'];

            res = (res + dfs(s1, s2, n, pos + 1, nextTightLow, nextTightHigh, nextMatched, nextMatch)) % mod;
        }

        memo[pos][tightLow][tightHigh][matched] = res;

        return res;
    }

    private int[][] buildTable(String evil) {
        int n = evil.length();
        int[] lps = buildLPS(evil);
        int[][] nextMatch = new int[n][26];

        for (int i = 0; i < n; i++)
            for (char c = 'a'; c <= 'z'; c++) {
                int j = i;

                while (j > 0 && evil.charAt(j) != c)
                    j = lps[j - 1];

                if (evil.charAt(j) == c)
                    j++;

                nextMatch[i][c - 'a'] = j;
            }

        return nextMatch;
    }

    private int[] buildLPS(String s) {
        int n = s.length(), len = 0;
        int[] lps = new int[n];

        for (int i = 1; i < n;) {
            if (s.charAt(i) == s.charAt(len))
                lps[i++] = ++len;

            else {
                if (len != 0)
                    len = lps[len - 1];

                else
                    lps[i++] = 0;
            }
        }

        return lps;
    }

    public int findGoodStrings(int n, String s1, String s2, String evil) {
        memo = new long[501][2][2][51];

        for (long[][][] a : memo)
            for (long[][] b : a)
                for (long[] c : b)
                    Arrays.fill(c, -1);

        int[][] nextMatch = buildTable(evil);

        return (int) dfs(s1, s2, evil.length(), 0, 1, 1, 0, nextMatch);
    }
}
```

### 💡 Approach 2: KMP + DFS + Memoization (DP) solution in Java — [`Solution1397_FindAllGoodStrings_Approach2.java`](./Solution1397_FindAllGoodStrings_Approach2.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
- Use KMP Algorithm for string matching with <i>evil</i>.
- Use DFS to traverse through all possible substrings.
- Use Memoization (DP) to avoid redundant recursion (DFS) calls.

**Complexity**

- Time complexity: <b>O(N*M)</b>
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: <b>O(N*M)</b>
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-all-good-strings/solutions/7052739/)_

```java
import java.util.*;

public class Solution1397_FindAllGoodStrings_Approach2 {
    private int MOD = (int)1e9 + 7;
    private String s1, s2, evil;
    private int n, m;
    private int[] computeLPS(String evil) {
        int[] lps = new int[m];
        int len = 0;
        for (int i=1; i<m; i++) {
            while (len>0 && evil.charAt(i)!=evil.charAt(len)) {
                len = lps[len-1];
            }
            if (evil.charAt(i)==evil.charAt(len)) len += 1;
            lps[i] = len;
        }
        return lps;
    }
    private int dfs(int strIdx, int evilIdx, boolean prefixS1, boolean prefixS2, int[] lps, int[][][][] dp) {
        if (evilIdx==m) return 0;
        if (strIdx==n) return 1;
        int p1 = (prefixS1) ? 1 : 0;
        int p2 = (prefixS2) ? 1 : 0;
        if (dp[strIdx][evilIdx][p1][p2]>0) return dp[strIdx][evilIdx][p1][p2];
        char from = (prefixS1) ? s1.charAt(strIdx) : 'a';
        char to = (prefixS2) ? s2.charAt(strIdx) : 'z';
        int count = 0;
        for (char c=from; c<=to; c++) {
            int nextEvilIdx = evilIdx;
            while (nextEvilIdx>0 && evil.charAt(nextEvilIdx)!=c) {
                nextEvilIdx = lps[nextEvilIdx-1];
            }
            if (evil.charAt(nextEvilIdx)==c) nextEvilIdx += 1;
            boolean nextPrefixS1 = prefixS1 && c==s1.charAt(strIdx);
            boolean nextPrefixS2 = prefixS2 && c==s2.charAt(strIdx);
            count = (count + dfs(strIdx+1, nextEvilIdx, nextPrefixS1, nextPrefixS2, lps, dp)) % MOD;
        }
        dp[strIdx][evilIdx][p1][p2] = count;
        return count;
    }
    public int findGoodStrings(int n, String s1, String s2, String evil) {
        this.n = n;
        this.s1 = s1;
        this.s2 = s2;
        this.evil = evil;
        this.m = evil.length();
        int[] lps = computeLPS(evil);
        int[][][][] dp = new int[n+1][m+1][2][2]; // n - s1/s2, m - evil, 2 - prefix1, 2 - prefix2
        return dfs(0, 0, true, true, lps, dp);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1397_FindAllGoodStrings_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1397_find_all_good_strings/java/Solution1397_FindAllGoodStrings_Approach1Test.java)
- [`Solution1397_FindAllGoodStrings_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1397_find_all_good_strings/java/Solution1397_FindAllGoodStrings_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
