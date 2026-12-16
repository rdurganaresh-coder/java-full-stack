<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3563 — Lexicographically Smallest String After Adjacent Removals

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3563** | 🔴 Hard | String, Dynamic Programming | [`Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1.java`](./Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1.java) · [`Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2.java`](./Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2.java) · [`Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach3.java`](./Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach3.java) | [Open Problem](https://leetcode.com/problems/lexicographically-smallest-string-after-adjacent-removals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of lowercase English letters.

You can perform the following operation any number of times (including zero):

  * Remove **any** pair of **adjacent** characters in the string that are **consecutive** in the alphabet, in either order (e.g., `'a'` and `'b'`, or `'b'` and `'a'`).
  * Shift the remaining characters to the left to fill the gap.



Return the **lexicographically smallest** string that can be obtained after performing the operations optimally.

**Note:** Consider the alphabet as circular, thus `'a'` and `'z'` are consecutive.

**Example 1:**

**Input:** s = "abc"

**Output:** "a"

**Explanation:**

  * Remove `"bc"` from the string, leaving `"a"` as the remaining string.
  * No further operations are possible. Thus, the lexicographically smallest string after all possible removals is `"a"`.



**Example 2:**

**Input:** s = "bcda"

**Output:** ""

**Explanation:**

  * **​​​​​​​** Remove `"cd"` from the string, leaving `"ba"` as the remaining string.
  * Remove `"ba"` from the string, leaving `""` as the remaining string.
  * No further operations are possible. Thus, the lexicographically smallest string after all possible removals is `""`.



**Example 3:**

**Input:** s = "zdce"

**Output:** "zdce"

**Explanation:**

  * Remove `"dc"` from the string, leaving `"ze"` as the remaining string.
  * No further operations are possible on `"ze"`.
  * However, since `"zdce"` is lexicographically smaller than `"ze"`, the smallest string after all possible removals is `"zdce"`.



**Constraints:**

  * `1 <= s.length <= 250`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Short Interval DP With Comments | TC: O(N^3.L) vs O(N^3) Boolean + Suffix DP | Java Py C++ JS Kt — [`Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1.java`](./Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1.java)

#### 📝 Explanation

**TL;DR**

Interval DP on strings: for every substring, either **keep** its first char or **delete it together with a matching partner** `s[k]` (everything between them must vanish first). My original solution stores the best **string** for every substring. Looking at it again, almost all of those strings are only ever compared with `""`, so they can be **booleans**, and only the suffixes need real strings.

| Approach | Time | Space | Idea | Measured (Java) |
|---|---|---|---|---|
| **1. My original: string table `dp[i][j]`** | **O(N^3 . L)**, L <= N | O(N^2 . L) | best string for every `s[i..j-1]` | 1821 ms |
| 2. Boolean table `rem[i][j]` + suffix DP `best[i]` | **O(N^3)** | O(N^2) bits + O(N) strings | strings only for suffixes | 321 ms |

I first posted the short Java version (plus a line-by-line commented copy) in 2025. This is a full rewrite: the same DP in 5 languages, why it is correct, the observation that turns it into approach 2, a trace, measured runtimes and the bugs that are easy to make.

---

**Intuition**

**1. Look at the first character.** In the final string, `s[i]` either survives or it was deleted. If it survives, it is the first char of the answer, and the rest is the best we can do with `s[i+1..j-1]`: `s[i] + dp[i+1][j]`.

**2. If `s[i]` is deleted, it was deleted together with some partner `s[k]`.** For `s[i]` and `s[k]` to become adjacent, everything between them, `s[i+1..k-1]`, must be deleted **completely** first. After the pair goes, what is left is the best we can do with `s[k+1..j-1]`: `dp[k+1][j]`. (Deleting the block `s[i..k]` never needs anything outside it, so the two parts are independent.)

**3. "Deleted completely" is the same as `dp[i+1][k] == ""`.** The empty string is the smallest string there is, so the best result for a range is `""` exactly when the whole range can vanish.

**4. Consecutive is circular.** `|a - b| == 1` or `|a - b| == 25` (`'a'` and `'z'`).

So:

and the answer is `dp[0][n]`. Fill it by increasing length, so every smaller range is ready.

**Why "deleting whenever you can" is wrong.** Example 3, `"zdce"`: we *can* delete `"dc"`, but that leaves `"ze"`, and `"zdce" < "ze"`. Every option has to be compared; that is why this is a DP and not a stack.

---

**Approach 1: my original string DP, O(N^3 . L)**

The Java tab is my original code, the same lines, with the comments from my "Code with comments" version shortened to one line each. The other languages are faithful ports with one small pruning: `k` steps by 2, because `s[i+1..k-1]` can only vanish if its length is even (every operation removes 2 chars).

---

**Approach 2: the strings are only needed for suffixes, O(N^3)**

Look at which strings approach 1 actually **reads**:

- `dp[i+1][j]` and `dp[k+1][j]`: the same right end `j`.
- `dp[i+1][k]`: only to ask "is it `""`?"

So for the final answer (`j = n`) we need real strings only for the **suffixes** `s[i..n-1]`. Every other range is only asked one yes/no question: **can it be deleted completely?** That gives two smaller DPs:

- `rem[i][j]` (boolean): `s[i..j-1]` can vanish iff `s[i]` pairs with some `s[k]` where `consecutive(s[i], s[k])`, `rem[i+1][k]` and `rem[k+1][j]`. Only even lengths; `rem[i][i] = true`.
- `best[i]` (string) = the answer for the suffix `s[i..]`: `min(s[i] + best[i+1], best[k+1] for every k with consecutive(s[i], s[k]) and rem[i+1][k])`.

Same recurrence as approach 1 with `j` fixed at `n`, plus a bit table instead of N^2 strings.

---

**Trace**

**`s = "bcda"` -> `""`.** Removable blocks (`rem`): `"bc"`, `"cd"`, `"bcda"` (`"cd"` vanishes, then `b`-`a` are adjacent and consecutive).

| i | s[i] | options for `best[i]` | best[i] |
|---|---|---|---|
| 3 | a | keep: `"a"` | `"a"` |
| 2 | d | keep: `"d" + "a"` (nothing to pair with: `d`-`a` are not consecutive) | `"da"` |
| 1 | c | keep: `"cda"`; delete `s[1..2]` = `"cd"`: `best[3]` = `"a"` | `"a"` |
| 0 | b | keep: `"ba"`; delete `s[0..1]` = `"bc"`: `best[2]` = `"da"`; delete `s[0..3]` = `"bcda"`: `best[4]` = `""` | **`""`** |

**`s = "zdce"` -> `"zdce"`.** The only removable block is `"dc"`. At `i = 1`: keep gives `"dce"`, deleting `"dc"` gives `"e"`, and `"dce" < "e"` (`'d' < 'e'`), so `best[1] = "dce"`: **keeping wins even though a deletion is possible**. At `i = 0`, `z` has no partner (`y` and `a` are absent), so `best[0] = "z" + "dce" = "zdce"`. Deleting greedily would give `"ze"`, which is larger.

---

**Complexity**

| | Time | Space |
|---|---|---|
| Approach 1 (string table) | O(N^2) ranges x O(N) partners x O(L) per string compare/concat = O(N^3 . L), L <= N | O(N^2 . L): N^2 strings |
| Approach 2 (`rem` + `best`) | O(N^3) bit checks for `rem` + O(N^2) string compares of O(N) = O(N^3) | O(N^2) booleans + O(N^2) chars for `best` |

With N <= 250, N^3 is about 1.6 * 10^7 simple steps: fine. The real cost of approach 1 is building and comparing N^2 strings.

---

**Measured runtimes (all 10 versions Accepted, 930/930)**

| Language | Approach 1: string table | Approach 2: boolean table + suffix DP |
|---|---|---|
| Java | 1821 ms (my original, `k` steps by 1) | **321 ms** |
| Python3 | 5693 ms | **1686 ms** |
| C++ | 1896 ms, **606 MB** | **200 ms, 35 MB** |
| JavaScript | 521 ms | **181 ms** |
| Kotlin | 618 ms | **235 ms** |

Approach 2 is 2.6x to 9x faster in every language. The C++ memory column tells the story: approach 1 keeps a full copy of up to 250 chars in each of ~31,000 table cells (C++ strings are values), approach 2 keeps 63,000 bytes of flags and 251 strings. Java/Kotlin/JS store references, so the table costs less memory there, but the time still goes into building strings that are only compared with `""`.

---

**Common bugs**

1. **Forgetting the wrap-around.** `'a'` and `'z'` are consecutive: check `diff == 1 || diff == 25`, not only `diff == 1`.
2. **Deleting greedily (stack style).** Deleting every pair you can is not optimal: `"zdce"` -> `"ze"` is worse than doing nothing. Compare all options.
3. **Pairing `s[i]` with a non-adjacent `s[k]` without clearing the middle.** `s[i]` and `s[k]` only meet if `s[i+1..k-1]` vanishes **completely** (`dp[i+1][k] == ""` / `rem[i+1][k]`). Don't forget the empty middle (`k = i + 1`).
4. **Parity.** Only even-length ranges can vanish, so `k - i` must be odd. Stepping `k` by 2 is a free 2x, but start at `i + 1`, not `i + 2`.
5. **Comparing by length first.** "Smallest" is lexicographic: `"ab" < "b"`. Use `compareTo` / `<` on strings, not shorter-is-better. (It does happen that `""` is the smallest of all, which is exactly why `dp == ""` works as the "fully removable" test.)
6. **Memory in C++.** An N x N table of `std::string` copies can approach the memory limit (606 MB measured); approach 2 avoids it.

---

**Follow-ups**

- **LC 1000 Minimum Cost to Merge Stones**, **LC 312 Burst Balloons**, **LC 546 Remove Boxes**: the same "what happens to the first/last element of the range" interval DP.
- **LC 1209 Remove All Adjacent Duplicates in String II**: here a greedy stack **is** optimal, because the result is unique; compare why it fails in this problem.
- **Return the sequence of operations**: store the chosen `k` for each `best[i]` and each `rem[i][j]` and walk them back.

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-string-after-adjacent-removals/solutions/6780876/)_

```java
import java.util.*;

public class Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1 {
    private boolean isConsec(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;               // circular: 'a' and 'z' are consecutive
    }

    public String lexicographicallySmallestString(String s) {
        int n = s.length();
        String[][] dp = new String[n + 1][n + 1];     // dp[i][j] = smallest result for s[i..j-1]
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= n; j++) {
                dp[i][j] = "";
            }
        }
        for (int len = 1; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                int j = i + len;
                String res = s.charAt(i) + dp[i + 1][j];                 // option 1: keep s[i]
                for (int k = i + 1; k < j; k++) {                        // option 2: pair s[i] with s[k]
                    if (isConsec(s.charAt(i), s.charAt(k)) && dp[i + 1][k].equals("")) {
                        if (dp[k + 1][j].compareTo(res) < 0) {
                            res = dp[k + 1][j];
                        }
                    }
                }
                dp[i][j] = res;
            }
        }
        return dp[0][n];
    }
}
```

### 💡 Approach 2: Simple Solution - Java | 92ms | Beats 100% — [`Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2.java`](./Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2.java)

#### 📝 Explanation

**Intuition**

We aim to obtain the lexicographically smallest string possible after repeatedly deleting specific “reducible” prefixes.
A prefix is reducible if it can be fully removed by repeatedly deleting adjacent pairs of characters whose letters are consecutive in a cyclic sense — that is, the absolute difference of their ASCII values is `1` or `25` (treating `'a'` and `'z'` as neighbors).

Thus, at any index `i`, we have two possible choices:

1. **Keep** `s[i]` and continue with the next position.
2. **Delete** a valid reducible prefix starting at `i` and continue from the end of that prefix.

We choose the lexicographically smaller string between all such possibilities.

---

**Approach**

1. Define `dp[i]` as the lexicographically smallest string obtainable from index `i` onward.
2. Define `startIndices[i]` as the set of indices that can be reached after deleting a valid reducible prefix starting at `i`.
3. Iterate backwards from the end of the string:

   * **Base case:**
     `dp[n] = ""` and `startIndices[n] = { n }`.
   * **Transition:**
     For each index `i`, we scan all `j > i` (in steps of 2 for even-length substrings).

     * Check if `(arr[i], arr[j])` form a valid removable pair:
       `|arr[j] - arr[i]| == 1` or `25`.
     * If `j` is a valid closing index and `j ∈ startIndices[i + 1]`, add all `startIndices[j + 1]` to `startIndices[i]`.
   * Initialize `dp[i]` with `arr[i] + dp[i + 1]` (the case of keeping `s[i]`).
   * Compare with every `dp[k]` for all `k ∈ startIndices[i]` to find the lexicographically smallest one.
   * Add `i` to `startIndices[i]` for future propagation.

---

**Complexity**

* **Time Complexity:**
  In the worst case, each index can inspect `O(n)` pairs and perform unions/comparisons of `O(n)` elements, resulting in `O(n³)` in theory.
  However, pruning through valid pairs and early string comparisons often keeps it close to `O(n²)` in practice.

* **Space Complexity:**
  `O(n²)` — for storing all reachable start indices and `dp` strings.

---

**Performance**

✅ **Runtime:** 92 ms
⚡ **Beats 100% of Java submissions**

---

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-string-after-adjacent-removals/solutions/7371389/)_

```java
import java.util.*;

public class Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2 {
    public String lexicographicallySmallestString(String s) {
        int n = s.length();
        char[] arr = s.toCharArray(); // For Faster Lookup
        String[] dp = new String[n + 1]; // dp[i] is Lexicographically Smallest Possible String from index i
        Set<Integer>[] startIndices = new Set[n + 1]; // startIndices[i] are the starting indices from index i after excluding the removable prefixes

        // Base Conditions
        dp[n] = "";
        startIndices[n] = Set.of(n);

        for (int i = n - 1; i >= 0; i--) {
            startIndices[i] = new HashSet<>();

            // Add possible start indices for index i to startIndices[i], by finding removable prefixes
            for (int j = i + 1; j < n; j += 2) {
                int abs = Math.abs(arr[j] - arr[i]);
                if ((abs == 1 || abs == 25) && startIndices[i + 1].contains(j)) {
                    startIndices[i].addAll(startIndices[j + 1]);
                }
            }

            dp[i] = arr[i] + dp[i + 1]; // Lexicographically Smallest String if ith character is included.

            // Find Lexicographically smallest string by comparing the dp values of all startIndices.
            for (int startIndex : startIndices[i]) {
                if (dp[i].compareTo(dp[startIndex]) > 0) {
                    dp[i] = dp[startIndex];
                }
            }

            startIndices[i].add(i); // Adding for future comparison.
        }

        return dp[0];
    }
}
```

### 💡 Approach 3: Top down dp solution — [`Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach3.java`](./Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(n^3)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n^2)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-string-after-adjacent-removals/solutions/6782354/)_

```java
import java.util.*;

public class Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach3 {
    public String lexicographicallySmallestString(String s) {
        int n = s.length();
        StringBuilder[][] dp = new StringBuilder[n][n];

        return findSmallestString(0, n-1, s, dp).toString();
    }

    private StringBuilder findSmallestString(int l, int r, String s, StringBuilder[][] dp) {
        if (l == r){
            new StringBuilder().append(s.charAt(l));
        }
        if (l > r){
            return new StringBuilder();
        }
        if (dp[l][r] != null){
            return dp[l][r];
        }
        StringBuilder result = new StringBuilder().append(s.charAt(l));
        result.append(findSmallestString(l+1, r, s, dp));
        char ch1 = s.charAt(l);
        for(int j=l+1; j<= r; j++){
            char ch2 = s.charAt(j);
            boolean condition = ((ch1-'a')-(ch2-'a')+26)%26 == 1 || ((ch1-'a')-(ch2-'a')+26)%26 == 25;
            if (condition && findSmallestString(l+1, j-1, s, dp).length() == 0){
                StringBuilder temp = findSmallestString(j+1, r, s, dp);
                if (temp.compareTo(result) < 0){
                    result = temp;
                }
            }
        }
        return dp[l][r] = result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3563_lexicographically_smallest_string_after_adjacent_removals/java/Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach1Test.java)
- [`Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3563_lexicographically_smallest_string_after_adjacent_removals/java/Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2Test.java)
- [`Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3563_lexicographically_smallest_string_after_adjacent_removals/java/Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
