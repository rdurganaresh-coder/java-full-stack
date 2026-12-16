<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2060 — Check if an Original String Exists Given Two Encoded Strings

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2060** | 🔴 Hard | String, Dynamic Programming | [`Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1.java`](./Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1.java) · [`Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2.java`](./Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2.java) · [`Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach3.java`](./Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An original string, consisting of lowercase English letters, can be encoded by the following steps:

  * Arbitrarily **split** it into a **sequence** of some number of **non-empty** substrings.
  * Arbitrarily choose some elements (possibly none) of the sequence, and **replace** each with **its length** (as a numeric string).
  * **Concatenate** the sequence as the encoded string.



For example, **one way** to encode an original string `"abcdefghijklmnop"` might be:

  * Split it as a sequence: `["ab", "cdefghijklmn", "o", "p"]`.
  * Choose the second and third elements to be replaced by their lengths, respectively. The sequence becomes `["ab", "12", "1", "p"]`.
  * Concatenate the elements of the sequence to get the encoded string: `"ab121p"`.



Given two encoded strings `s1` and `s2`, consisting of lowercase English letters and digits `1-9` (inclusive), return `true` _if there exists an original string that could be encoded as**both** _`s1` _and_`s2` _. Otherwise, return_`false`.

**Note** : The test cases are generated such that the number of consecutive digits in `s1` and `s2` does not exceed `3`.

**Example 1:**
    
    
    **Input:** s1 = "internationalization", s2 = "i18n"
    **Output:** true
    **Explanation:** It is possible that "internationalization" was the original string.
    - "internationalization" 
      -> Split:       ["internationalization"]
      -> Do not replace any element
      -> Concatenate:  "internationalization", which is s1.
    - "internationalization"
      -> Split:       ["i", "nternationalizatio", "n"]
      -> Replace:     ["i", "18",                 "n"]
      -> Concatenate:  "i18n", which is s2
    

**Example 2:**
    
    
    **Input:** s1 = "l123e", s2 = "44"
    **Output:** true
    **Explanation:** It is possible that "leetcode" was the original string.
    - "leetcode" 
      -> Split:      ["l", "e", "et", "cod", "e"]
      -> Replace:    ["l", "1", "2",  "3",   "e"]
      -> Concatenate: "l123e", which is s1.
    - "leetcode" 
      -> Split:      ["leet", "code"]
      -> Replace:    ["4",    "4"]
      -> Concatenate: "44", which is s2.
    

**Example 3:**
    
    
    **Input:** s1 = "a5b", s2 = "c5b"
    **Output:** false
    **Explanation:** It is impossible.
    - The original string encoded as s1 must start with the letter 'a'.
    - The original string encoded as s2 must start with the letter 'c'.
    

**Constraints:**

  * `1 <= s1.length, s2.length <= 40`
  * `s1` and `s2` consist of digits `1-9` (inclusive), and lowercase English letters only.
  * The number of consecutive digits in `s1` and `s2` does not exceed `3`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1.java`](./Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1.java)

```java
import java.util.*;

public class Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1 {

    private int[][][][] f;

    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length(),
            n = s2.length();
        f = new int[m + 1][n + 1][2][1000];
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                for (int k = 0; k < 2; k++) {
                    Arrays.fill(f[i][j][k], -1);
                }
            }
        }
        return dfs(0, 0, 0, 0, s1, s2);
    }

    private boolean dfs(
        int i,
        int j,
        int which,
        int rest,
        String s1,
        String s2
    ) {
        int m = s1.length(),
            n = s2.length();

        if (f[i][j][which][rest] != -1) {
            return f[i][j][which][rest] == 1;
        }

        boolean result = false;

        if (which == 0) {
            if (j == n) {
                result = i == m && rest == 0;
            } else if (Character.isLetter(s2.charAt(j))) {
                if (rest == 0 && i != m && Character.isLetter(s1.charAt(i))) {
                    result =
                        s1.charAt(i) == s2.charAt(j)
                            ? dfs(i + 1, j + 1, 0, 0, s1, s2)
                            : false;
                } else {
                    result =
                        rest >= 1
                            ? dfs(i, j + 1, 0, rest - 1, s1, s2)
                            : dfs(i, j + 1, 1, 1, s1, s2);
                }
            } else {
                int x = 0,
                    k = j;
                while (k < n && Character.isDigit(s2.charAt(k))) {
                    x = x * 10 + (s2.charAt(k) - '0');
                    if (
                        (rest >= x && dfs(i, k + 1, 0, rest - x, s1, s2)) ||
                        (rest < x && dfs(i, k + 1, 1, x - rest, s1, s2))
                    ) {
                        result = true;
                        break;
                    }
                    k++;
                }
            }
        } else {
            if (i == m) {
                result = j == n && rest == 0;
            } else if (Character.isLetter(s1.charAt(i))) {
                if (rest == 0 && j != n && Character.isLetter(s2.charAt(j))) {
                    result =
                        s1.charAt(i) == s2.charAt(j)
                            ? dfs(i + 1, j + 1, 0, 0, s1, s2)
                            : false;
                } else {
                    result =
                        rest >= 1
                            ? dfs(i + 1, j, 1, rest - 1, s1, s2)
                            : dfs(i + 1, j, 0, 1, s1, s2);
                }
            } else {
                int x = 0,
                    k = i;
                while (k < m && Character.isDigit(s1.charAt(k))) {
                    x = x * 10 + (s1.charAt(k) - '0');
                    if (
                        (rest >= x && dfs(k + 1, j, 1, rest - x, s1, s2)) ||
                        (rest < x && dfs(k + 1, j, 0, x - rest, s1, s2))
                    ) {
                        result = true;
                        break;
                    }
                    k++;
                }
            }
        }

        f[i][j][which][rest] = result ? 1 : 0;
        return result;
    }
}
```

### 💡 Approach 2: Check if an original string exists given two edcoded strings — [`Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2.java`](./Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/solutions/8493770/)_

```java
import java.util.*;

public class Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2 {
    private boolean[][][] visited;
    private char[] s1, s2;
    
    public boolean possiblyEquals(String s1Str, String s2Str) {
        this.s1 = s1Str.toCharArray();
        this.s2 = s2Str.toCharArray();
        
        // diff ranges strictly between [-999, 999]. 
        // Adding 1000 guarantees a non-negative index up to 2000.
        visited = new boolean[s1.length + 1][s2.length + 1][2001];
        
        return dfs(0, 0, 0);
    }
    
    private boolean dfs(int i, int j, int diff) {
        // Base condition: both strings are fully processed and perfectly aligned
        if (i == s1.length && j == s2.length) {
            return diff == 0;
        }
        
        // If this state has already been evaluated and failed, skip
        if (visited[i][j][diff + 1000]) {
            return false;
        }
        visited[i][j][diff + 1000] = true;
        
        // Case 1: Process numeric wildcard characters in s1
        if (i < s1.length && Character.isDigit(s1[i])) {
            int val = 0;
            // Parse up to 3 consecutive digits
            for (int k = i; k < Math.min(i + 3, s1.length) && Character.isDigit(s1[k]); k++) {
                val = val * 10 + (s1[k] - '0');
                if (dfs(k + 1, j, diff + val)) {
                    return true;
                }
            }
        } 
        // Case 2: Process numeric wildcard characters in s2
        else if (j < s2.length && Character.isDigit(s2[j])) {
            int val = 0;
            for (int k = j; k < Math.min(j + 3, s2.length) && Character.isDigit(s2[k]); k++) {
                val = val * 10 + (s2[k] - '0');
                if (dfs(i, k + 1, diff - val)) {
                    return true;
                }
            }
        } 
        // Case 3: Process literal character matching
        else {
            // s1 is artificially longer, consume an s2 character wildcard
            if (diff > 0 && j < s2.length && Character.isLetter(s2[j])) {
                if (dfs(i, j + 1, diff - 1)) return true;
            } 
            // s2 is artificially longer, consume an s1 character wildcard
            else if (diff < 0 && i < s1.length && Character.isLetter(s1[i])) {
                if (dfs(i + 1, j, diff + 1)) return true;
            } 
            // Both are strictly aligned, literal characters must match perfectly
            else if (diff == 0 && i < s1.length && j < s2.length && s1[i] == s2[j]) {
                if (dfs(i + 1, j + 1, 0)) return true;
            }
        }
        
        return false;
    }
}
```

### 💡 Approach 3: ☕ Java solution — [`Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach3.java`](./Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach3.java)

```java
import java.util.*;

public class Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach3 {
    public boolean possiblyEquals(String s1, String s2) {
        int[][][] dp = new int[41][41][2000];
        for (int[][] arr2d : dp) {
            for (int[] arr1d : arr2d) {
                Arrays.fill(arr1d, -1);
            }
        }
        return solve(s1, s2, 0, 0, 0, dp);
    }

    private boolean solve(String s1, String s2, int i, int j, int d, int[][][] dp) {
        if (i == s1.length() && j == s2.length()) return d == 0;
        if (dp[i][j][d + 999] != -1) return dp[i][j][d + 999] == 1;

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int p = i; p < s1.length() && p < i + 3; p++) {
                if (Character.isDigit(s1.charAt(p))) {
                    val = val * 10 + (s1.charAt(p) - '0');
                    if (solve(s1, s2, p + 1, j, d + val, dp)) {
                        dp[i][j][d + 999] = 1;
                        return true;
                    }
                } else break;
            }
            dp[i][j][d + 999] = 0;
            return false;
        }

        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int p = j; p < s2.length() && p < j + 3; p++) {
                if (Character.isDigit(s2.charAt(p))) {
                    val = val * 10 + (s2.charAt(p) - '0');
                    if (solve(s1, s2, i, p + 1, d - val, dp)) {
                        dp[i][j][d + 999] = 1;
                        return true;
                    }
                } else break;
            }
            dp[i][j][d + 999] = 0;
            return false;
        }

        if (d > 0) {
            boolean res = j < s2.length() && solve(s1, s2, i, j + 1, d - 1, dp);
            dp[i][j][d + 999] = res ? 1 : 0;
            return res;
        }
        if (d < 0) {
            boolean res = i < s1.length() && solve(s1, s2, i + 1, j, d + 1, dp);
            dp[i][j][d + 999] = res ? 1 : 0;
            return res;
        }
        if (i < s1.length() && j < s2.length() && s1.charAt(i) == s2.charAt(j)) {
            boolean res = solve(s1, s2, i + 1, j + 1, d, dp);
            dp[i][j][d + 999] = res ? 1 : 0;
            return res;
        }
        dp[i][j][d + 999] = 0;
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2060_check_if_an_original_string_exists_given_two_encoded_strings/java/Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach1Test.java)
- [`Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2060_check_if_an_original_string_exists_given_two_encoded_strings/java/Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach2Test.java)
- [`Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2060_check_if_an_original_string_exists_given_two_encoded_strings/java/Solution2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
