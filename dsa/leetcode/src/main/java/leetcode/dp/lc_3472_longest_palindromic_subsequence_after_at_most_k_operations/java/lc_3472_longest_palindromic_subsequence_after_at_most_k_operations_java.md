<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3472 — Longest Palindromic Subsequence After at Most K Operations

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3472** | 🟡 Medium | String, Dynamic Programming | [`Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1.java`](./Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1.java) · [`Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2.java`](./Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2.java) · [`Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach3.java`](./Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-palindromic-subsequence-after-at-most-k-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and an integer `k`.

In one operation, you can replace the character at any position with the next or previous letter in the alphabet (wrapping around so that `'a'` is after `'z'`). For example, replacing `'a'` with the next letter results in `'b'`, and replacing `'a'` with the previous letter results in `'z'`. Similarly, replacing `'z'` with the next letter results in `'a'`, and replacing `'z'` with the previous letter results in `'y'`.

Return the length of the **longest palindromic subsequence** of `s` that can be obtained after performing **at most** `k` operations.

**Example 1:**

**Input:** s = "abced", k = 2

**Output:** 3

**Explanation:**

  * Replace `s[1]` with the next letter, and `s` becomes `"acced"`.
  * Replace `s[4]` with the previous letter, and `s` becomes `"accec"`.



The subsequence `"ccc"` forms a palindrome of length 3, which is the maximum.

**Example 2:**

**Input:** s = "aaazzz", k = 4

**Output:** 6

**Explanation:**

  * Replace `s[0]` with the previous letter, and `s` becomes `"zaazzz"`.
  * Replace `s[4]` with the next letter, and `s` becomes `"zaazaz"`.
  * Replace `s[3]` with the next letter, and `s` becomes `"zaaaaz"`.



The entire string forms a palindrome of length 6.

**Constraints:**

  * `1 <= s.length <= 200`
  * `1 <= k <= 200`
  * `s` consists of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Solution — [`Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1.java`](./Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/longest-palindromic-subsequence-after-at-most-k-operations/solutions/6483984/)_

```java
import java.util.*;

public class Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1 {
    public int longestPalindromicSubsequence(String s, int k) {
        int n = s.length();
        int[][] arr = new int[26][26];
        for (int i = 0; i < 26; i++) {
            for (int j = 0; j < 26; j++) {
                arr[i][j] = Math.min(Math.abs(i - j), 26 - Math.abs(i - j));
            }
        }
        int[][][] dp = new int[n][n][k + 1];
        for (int i = 0; i < n; i++) {
            for (int it = 0; it <= k; it++) {
                dp[i][i][it] = 1;
            }
        }
        for (int length = 2; length <= n; length++) {
            for (int i = 0; i <= n - length; i++) {
                int j = i + length - 1;
                for (int it = 0; it <= k; it++) {
                    if (s.charAt(i) == s.charAt(j)) {
                        dp[i][j][it] = 2 + dp[i + 1][j - 1][it];
                    } else {
                        int num1 = dp[i + 1][j][it];
                        int num2 = dp[i][j - 1][it];
                        int c = arr[s.charAt(i) - 'a'][s.charAt(j) - 'a'];
                        int num3 = (it >= c) ? 2 + dp[i + 1][j - 1][it - c] : 0;
                        dp[i][j][it] = Math.max(Math.max(num1, num2), num3);
                    }
                }
            }
        }
        return dp[0][n - 1][k];
    }
}
```

### 💡 Approach 2: Easy explanation || 3D DP table || simple intuition || recursion | 100% beats — [`Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2.java`](./Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem requires us to find the longest palindromic subsequence (LPS) that can be obtained by modifying at most k characters. A subsequence is a sequence derived by deleting some characters (without reordering). Since we can change characters within a budget, our approach needs to consider both modifications and subsequence selection to maximize the palindrome length.

Dynamic Programming (DP) is an effective approach because:

The problem exhibits optimal substructure (the solution to a larger problem depends on solutions to smaller subproblems).
It has overlapping subproblems (substrings are reused in multiple calculations).

**Approach**

calcost function calculates the minimum cost required to modify 2 character in circular fashion .

dp[i][j][k] stores longest palaidrome between i to j index and atmost k modifications.

calculating the base cases that string of length 1 is always palandrome no cost is required , and string of length 2 will be palandrome if we are able to modify both to same

        vector<vector<vector<int>>> dp(n, vector<vector<int>>(n, vector<int>(total + 1, 0)));
        // Base case: A single character is always a palindrome of length 1
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= total; j++) {
                dp[i][i][j] = 1;
            }
        }

        // Base case: Two consecutive characters
        for (int i = 0; i < n - 1; i++) {
            int cost = calcost(s[i], s[i + 1]);
            for (int j = 0; j <= total; j++) {
                if (j >= cost)
                    dp[i][i + 1][j] = 2;  // We can make them equal
                else
                    dp[i][i + 1][j] = 1;  // Otherwise, the best we can do is 1 character as palindrome
            }
        }
 now we will calculate for every length what could be the maximum length of palindrome at most j modification by using our previous results .

    for (int len = 3; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int start = i, end = i + len - 1;
                int cost = calcost(s[start], s[end]);

                for (int j = 0; j <= total; j++) {
                    // If we can make s[start] == s[end], consider two possibilities:
                    // 1. Use `cost` operations to make them equal and take the middle palindrome
                    // 2. Do not modify them and just take the middle palindrome
                    if (j >= cost) {
                        dp[start][end][j] = max(2 + dp[start + 1][end - 1][j - cost], dp[start + 1][end - 1][j]);
                    }

                    // Always maximize with cases where we ignore one of the ends
                    dp[start][end][j] = max({dp[start][end][j], dp[start][end - 1][j], dp[start + 1][end][j]});
                }
            }
        }

**Complexity**

- Time complexity:
 The algorithm iterates over all substrings `(O(n^2))` and for each, it iterates over all possible modifications `(O(k))`.
                        `(O(n*n*k))`

- Space complexity:
 The 3D DP table requires` O(n^2 * k)` space.
This can be optimized to `O(n^2`) using a rolling DP array.

_Explanation source: [original post](https://leetcode.com/problems/longest-palindromic-subsequence-after-at-most-k-operations/solutions/6484988/)_

```java
import java.util.*;

public class Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2 {
    // Function to calculate the cost of changing character 'c' to 'b'
    private int calcost(char c, char b) {
        return Math.min(Math.abs(c - b), 26 - Math.abs(c - b)); // Considering wrap-around distance
    }

    public int longestPalindromicSubsequence(String s, int k) {
        int n = s.length();

        // 3D DP array: dp[i][j][m] stores the longest palindromic subsequence in s[i..j]
        // using at most m modifications.
        int[][][] dp = new int[n][n][k + 1];

        // Base case: A single character is always a palindrome of length 1
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= k; j++) {
                dp[i][i][j] = 1;
            }
        }

        // Base case: Two consecutive characters
        for (int i = 0; i < n - 1; i++) {
            int cost = calcost(s.charAt(i), s.charAt(i + 1));
            for (int j = 0; j <= k; j++) {
                if (j >= cost) 
                    dp[i][i + 1][j] = 2;  // We can make them equal
                else 
                    dp[i][i + 1][j] = 1;  // Otherwise, the best we can do is 1 character as palindrome
            }
        }

        // DP transition: Expanding for substrings of length 3 to n
        for (int len = 3; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int start = i, end = i + len - 1;
                int cost = calcost(s.charAt(start), s.charAt(end));

                for (int j = 0; j <= k; j++) {
                    // If we can make s[start] == s[end], consider two possibilities:
                    // 1. Use `cost` operations to make them equal and take the middle palindrome
                    // 2. Do not modify them and just take the middle palindrome
                    if (j >= cost) {
                        dp[start][end][j] = Math.max(2 + dp[start + 1][end - 1][j - cost], dp[start + 1][end - 1][j]);
                    }

                    // Always maximize with cases where we ignore one of the ends
                    dp[start][end][j] = Math.max(dp[start][end][j], Math.max(dp[start][end - 1][j], dp[start + 1][end][j]));
                }
            }
        }

        return dp[0][n - 1][k];
    }
}
```

### 💡 Approach 3: Easy to understand || Top Down Approach || Recursion || Memoization || DP || Java — [`Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach3.java`](./Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach3.java)

#### 📝 Explanation

**Intuition**

It is a follow-up of [Longest Palindromic Subsequence](https://leetcode.com/problems/longest-palindromic-subsequence/description/)

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(n*n*k)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n*n*k)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-palindromic-subsequence-after-at-most-k-operations/solutions/6484222/)_

```java
import java.util.*;

public class Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach3 {

    int[][][] dp;
    public int longestPalindromicSubsequence(String s, int k) {
        dp = new int[s.length() + 1][s.length() + 1][k + 1];

        for(int[][] d: dp){
            for(int[] p: d){
                Arrays.fill(p, -1);
            }
        }

        return solve(0, s.length() - 1, k, s);
    }

    public int solve(int i, int j, int k, String s){

        if(i > j){
            return 0;
        }

        if(i == j){
            return 1;
        }

        if(dp[i][j][k] != -1){
            return dp[i][j][k];
        }

        int ans = 0;
        if(s.charAt(i) == s.charAt(j)){
            ans = solve(i + 1, j - 1, k, s) + 2;
        }else{

            ans = Math.max(solve(i + 1, j, k, s), solve(i, j - 1, k, s));

            int diff = getDiff(s.charAt(i), s.charAt(j));
            if(k >= diff){
                ans = Math.max(ans, solve(i + 1, j - 1, k - diff, s) + 2);
            }
        }

        return dp[i][j][k] = ans;
    }

    public int getDiff(char ch1, char ch2){
        int d = Math.abs(ch1 - ch2);
        return Math.min(d, 26 - d);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3472_longest_palindromic_subsequence_after_at_most_k_operations/java/Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach1Test.java)
- [`Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3472_longest_palindromic_subsequence_after_at_most_k_operations/java/Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach2Test.java)
- [`Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3472_longest_palindromic_subsequence_after_at_most_k_operations/java/Solution3472_LongestPalindromicSubsequenceAfterAtMostKOperations_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
