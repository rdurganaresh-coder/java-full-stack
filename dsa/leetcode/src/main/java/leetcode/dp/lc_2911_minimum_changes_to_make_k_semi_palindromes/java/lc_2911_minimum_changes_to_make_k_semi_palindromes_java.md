<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2911 — Minimum Changes to Make K Semi-palindromes

### *Dynamic Programming · Two Pointers, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2911** | 🔴 Hard | Two Pointers, String, Dynamic Programming | [`Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1.java`](./Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1.java) · [`Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2.java`](./Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2.java) · [`Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach3.java`](./Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-changes-to-make-k-semi-palindromes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` and an integer `k`, partition `s` into `k` **substrings** such that the letter changes needed to make each substring a **semi-palindrome** are minimized.

Return the _**minimum** number of letter changes_ required _._

A **semi-palindrome** is a special type of string that can be divided into **palindromes** based on a repeating pattern. To check if a string is a semi-palindrome:​

  1. Choose a positive divisor `d` of the string's length. `d` can range from `1` up to, but not including, the string's length. For a string of length `1`, it does not have a valid divisor as per this definition, since the only divisor is its length, which is not allowed.
  2. For a given divisor `d`, divide the string into groups where each group contains characters from the string that follow a repeating pattern of length `d`. Specifically, the first group consists of characters at positions `1`, `1 + d`, `1 + 2d`, and so on; the second group includes characters at positions `2`, `2 + d`, `2 + 2d`, etc.
  3. The string is considered a semi-palindrome if each of these groups forms a palindrome.



Consider the string `"abcabc"`:

  * The length of `"abcabc"` is `6`. Valid divisors are `1`, `2`, and `3`.
  * For `d = 1`: The entire string `"abcabc"` forms one group. Not a palindrome.
  * For `d = 2`: 
    * Group 1 (positions `1, 3, 5`): `"acb"`
    * Group 2 (positions `2, 4, 6`): `"bac"`
    * Neither group forms a palindrome.
  * For `d = 3`: 
    * Group 1 (positions `1, 4`): `"aa"`
    * Group 2 (positions `2, 5`): `"bb"`
    * Group 3 (positions `3, 6`): `"cc"`
    * All groups form palindromes. Therefore, `"abcabc"` is a semi-palindrome.



**Example 1:**

**Input:** s = "abcac", k = 2 

**Output:** 1 

**Explanation:** Divide `s` into `"ab"` and `"cac"`. `"cac"` is already semi-palindrome. Change `"ab"` to `"aa"`, it becomes semi-palindrome with `d = 1`.

**Example 2:**

**Input:** s = "abcdef", k = 2 

**Output:** 2 

**Explanation:** Divide `s` into substrings `"abc"` and `"def"`. Each needs one change to become semi-palindrome.

**Example 3:**

**Input:** s = "aabbaa", k = 3 

**Output:** 0 

**Explanation:** Divide `s` into substrings `"aa"`, `"bb"` and `"aa"`. All are already semi-palindromes.

**Constraints:**

  * `2 <= s.length <= 200`
  * `1 <= k <= s.length / 2`
  * `s` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1.java`](./Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1.java)

```java
import java.util.*;

public class Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1 {

    private int segmentCost(char[] s, int l, int m, List<Integer>[] factors) {
        int best = m;
        for (int d : factors[m]) {
            int groups = m / d; // Each group contains groups characters
            int changes = 0;
            for (int offset = 0; offset < d; offset++) {
                for (int t = 0; t < groups / 2; t++) {
                    // Pair characters from opposite ends of the group
                    if (
                        s[l + offset + t * d] !=
                        s[l + offset + (groups - 1 - t) * d]
                    ) {
                        changes++;
                    }
                }
            }
            best = Math.min(best, changes);
        }
        return best;
    }

    private int solve(int seg, int start, int n, int[][] cost, int[][] memo) {
        if (seg == 1) {
            // Only one segment remains
            return cost[start][n - 1];
        }
        if (memo[seg][start] != -1) {
            // Already computed
            return memo[seg][start];
        }
        int best = n;
        int limit = n - 1 - 2 * (seg - 1); // Leave room for seg-1 segments after the first segment
        for (int e = start + 1; e <= limit; e++) {
            best = Math.min(
                best,
                cost[start][e] + solve(seg - 1, e + 1, n, cost, memo)
            );
        }
        memo[seg][start] = best;
        return best;
    }

    public int minimumChanges(String s, int k) {
        int n = s.length();
        char[] ch = s.toCharArray();
        List<Integer>[] factors = new ArrayList[n + 1];
        Arrays.setAll(factors, x -> new ArrayList<>());
        // Precompute the proper divisors of each number
        for (int d = 1; d <= n / 2; d++) {
            for (int m = d * 2; m <= n; m += d) {
                factors[m].add(d);
            }
        }
        int[][] cost = new int[n][n];
        for (int l = 0; l + 1 < n; l++) {
            for (int r = l + 1; r < n; r++) {
                // Each substring must have length at least 2
                cost[l][r] = segmentCost(ch, l, r - l + 1, factors);
            }
        }
        int[][] memo = new int[k + 1][n];
        for (int seg = 0; seg <= k; seg++) {
            Arrays.fill(memo[seg], -1);
        }
        return solve(k, 0, n, cost, memo);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2.java`](./Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2.java)

```java
import java.util.*;

public class Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2 {

    private int segmentCost(char[] s, int l, int m, List<Integer>[] factors) {
        int best = m;
        for (int d : factors[m]) {
            int groups = m / d; // Each group contains groups characters
            int changes = 0;
            for (int offset = 0; offset < d; offset++) {
                for (int t = 0; t < groups / 2; t++) {
                    // Pair characters from opposite ends of the group
                    if (
                        s[l + offset + t * d] !=
                        s[l + offset + (groups - 1 - t) * d]
                    ) {
                        changes++;
                    }
                }
            }
            best = Math.min(best, changes);
        }
        return best;
    }

    public int minimumChanges(String s, int k) {
        int n = s.length();
        char[] ch = s.toCharArray();
        List<Integer>[] factors = new ArrayList[n + 1];
        Arrays.setAll(factors, x -> new ArrayList<>());
        // Precompute the proper divisors of each number
        for (int d = 1; d <= n / 2; d++) {
            for (int m = d * 2; m <= n; m += d) {
                factors[m].add(d);
            }
        }
        int[][] cost = new int[n][n];
        for (int l = 0; l + 1 < n; l++) {
            for (int r = l + 1; r < n; r++) {
                // Each substring must have length at least 2
                cost[l][r] = segmentCost(ch, l, r - l + 1, factors);
            }
        }
        int[] prev = new int[n];
        for (int start = 0; start < n; start++) {
            // The case seg = 1
            prev[start] = cost[start][n - 1];
        }
        for (int seg = 2; seg <= k; seg++) {
            // Increase the number of segments from 2 to k
            int[] cur = new int[n];
            Arrays.fill(cur, n);
            int limit = n - 1 - 2 * (seg - 1);
            for (int start = 0; start + 2 * seg <= n; start++) {
                // Leave at least 2*seg characters
                for (int e = start + 1; e <= limit; e++) {
                    cur[start] = Math.min(
                        cur[start],
                        cost[start][e] + prev[e + 1]
                    );
                }
            }
            prev = cur;
        }
        return prev[0];
    }
}
```

### 💡 Approach 3: ✅ Think in Blocks, Not Groups | Peel Pairs, Cut in Rounds | Beats 100% — [`Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach3.java`](./Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach3.java)

#### 📝 Explanation

**What We Need to Do**

Cut  into exactly  pieces, then change as few letters as possible so that every piece becomes a semi-palindrome. That's two separate questions:
1. How many changes does one piece need?
2. Where should the cuts go so that the total is smallest?

**The Cost of One Piece**

**Semi-palindromes in blocks.**
Pick a  that divides the piece's length, with , and cut the piece into blocks of . Every group (every -th letter) has one letter in each block. So a group's first letter is in the first block and its last letter is in the last block. All groups are palindromes exactly when the first block matches the last block letter by letter, the second block matches the second-to-last, and so on:

**Peel the outer pair of blocks, then repeat inside.**
Zero blocks or one block left costs nothing.

**List the valid  once.**
The valid  depend only on the length, so each  goes to every multiple from  on, which keeps :

**A piece takes its best .**
A single letter gets an empty list, so every piece needs at least 2 letters.

**Cutting into k Pieces**

Keep , the fewest changes for  cut into the pieces placed so far. Before the first piece only the empty prefix exists, at no cost: .

**Every piece needs 2 letters.**
The pieces placed so far need at least  letters, and the  still to come need 2 each after the cut:

These limits also make the extremes cheap:  is a single , and  leaves exactly one spot for every cut.

**Place the pieces one by one.**
Each new piece  starts at an old cut  and gets at least 2 letters:

**The last piece ends at .**
After  pieces every cut is at most , so any of them can start it.

**Complexity**

**Time** $$O(n^3)$$: the block comparisons over all pieces and divisors add up to at most about $$n^3 / 10$$ letters, and each of the  rounds tries at most $$(n - 2k + 1)^2$$ pairs of a cut and an end.
**Space** $$O(n^2 \log n)$$ for the cached  values.

**Bonus: Every Start at Once | Beats 100%**

[63ms](https://leetcode.com/problems/minimum-changes-to-make-k-semi-palindromes/submissions/2197502563/) vs [295ms](https://leetcode.com/problems/minimum-changes-to-make-k-semi-palindromes/submissions/2197503017/) main, both beat 100%

**Every start at once.**
The pieces and the rounds stay the same. Each step now handles every start of one length together, so the loops run inside  in C.

**Outer pairs from prefix counts.**
The outer pair of blocks compares letters  apart. Count the mismatches at every distance once, as prefix sums, and each outer pair becomes one subtraction:

**Peel from the inside out.**
Start from the free middle, nothing or a single block, and wrap one more pair of blocks at each step. Every length keeps its best :

**Rounds by length.**
For one length, the old cuts are one slice of , and their ends are the same slice shifted by that length. Lengths stop at : the longest piece leaves 2 letters for each of the others.

**One piece needs no table.**
With  compare  with its blocks in reverse order. Every mismatched pair shows up twice:

**Complexity**

**Time** $$O(n^3)$$ at worst: $$O(n^2 \log n)$$ for the table and $$O(k \cdot (n - 2k)^2)$$ for the rounds, but only $$O(n^2)$$ steps in Python.
**Space** $$O(n^2)$$ for the prefix counts and the cost table.

_Explanation source: [original post](https://leetcode.com/problems/minimum-changes-to-make-k-semi-palindromes/solutions/8615226/)_

```java
import java.util.*;

public class Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach3 {
    public int minimumChanges(String s, int k) {
        int n = s.length(), inf = Integer.MAX_VALUE / 2;
        int[][] cost = new int[n + 1][n + 1];  // cost[i][j]: changes to make s[i:j] a semi-palindrome
        for (int[] row : cost)
            Arrays.fill(row, inf);
        for (int d = 1; 2 * d <= n; d++)
            for (int length = 2 * d; length <= n; length += d)  // every length that d divides, with d < length
                for (int i = 0, j = length; j <= n; i++, j++)
                    cost[i][j] = Math.min(cost[i][j], peel(s, i, j, d));

        int[] best = new int[n + 1];  // best[j]: the fewest changes for s[:j] cut into the pieces placed so far
        Arrays.fill(best, inf);
        best[0] = 0;
        for (int pieces = 1; pieces < k; pieces++) {  // every piece but the last
            int[] next = new int[n + 1];
            Arrays.fill(next, inf);
            for (int j = 2 * pieces; j <= n - 2 * (k - pieces); j++)  // 2 letters for each piece, placed or still to come
                next[j] = extend(best, cost, j);
            best = next;
        }
        return extend(best, cost, n);  // the last piece ends at n
    }

    private int peel(String s, int i, int j, int d) {  // s[i:j] in blocks of d: the outer pair of blocks, then the inside
        int changes = 0;
        for (; j - i > d; i += d, j -= d)
            for (int t = 0; t < d; t++)
                if (s.charAt(i + t) != s.charAt(j - d + t))
                    changes++;
        return changes;
    }

    private int extend(int[] best, int[][] cost, int j) {  // the newest piece s[i:j] starts at an old cut i and gets at least 2 letters
        return IntStream.rangeClosed(0, j - 2).map(i -> best[i] + cost[i][j]).min().getAsInt();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2911_minimum_changes_to_make_k_semi_palindromes/java/Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach1Test.java)
- [`Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2911_minimum_changes_to_make_k_semi_palindromes/java/Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach2Test.java)
- [`Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2911_minimum_changes_to_make_k_semi_palindromes/java/Solution2911_MinimumChangesToMakeKSemiPalindromes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
