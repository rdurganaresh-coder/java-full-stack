<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3504 — Longest Palindrome After Substring Concatenation II

### *Dynamic Programming · Two Pointers, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3504** | 🔴 Hard | Two Pointers, String, Dynamic Programming | [`Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1.java`](./Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1.java) · [`Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach2.java`](./Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach2.java) · [`Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach3.java`](./Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings, `s` and `t`.

You can create a new string by selecting a substring from `s` (possibly empty) and a substring from `t` (possibly empty), then concatenating them **in order**.

Return the length of the **longest** palindrome that can be formed this way.

**Example 1:**

**Input:** s = "a", t = "a"

**Output:** 2

**Explanation:**

Concatenating `"a"` from `s` and `"a"` from `t` results in `"aa"`, which is a palindrome of length 2.

**Example 2:**

**Input:** s = "abc", t = "def"

**Output:** 1

**Explanation:**

Since all characters are different, the longest palindrome is any single character, so the answer is 1.

**Example 3:**

**Input:** s = "b", t = "aaaa"

**Output:** 4

**Explanation:**

Selecting "`aaaa`" from `t` is the longest palindrome, so the answer is 4.

**Example 4:**

**Input:** s = "abcde", t = "ecdba"

**Output:** 5

**Explanation:**

Concatenating `"abc"` from `s` and `"ba"` from `t` results in `"abcba"`, which is a palindrome of length 5.

**Constraints:**

  * `1 <= s.length, t.length <= 1000`
  * `s` and `t` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Recursion + Memo || O(n^2) || Pre-compute LCS from ith idx || 3D DP || Well explained || Must check — [`Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1.java`](./Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1.java)

#### 📝 Explanation

**Approach**

- Simple Dp,
since we have to select a substr from string 1 and from string 2

---

- so we have to 2 option either start or remain unstarted(more specifically we have not started taking consideration of substr from string 1 or string 1) if we have not started our substring.

---

---

`this what states that if we have not started our check by taking sybstrings into conideration then, keep moving further bcz still i dont want to take start substr,`

---

---

- here it states that if we found equal ele from both array then we can start our substr check, and if started then if we ever found arr1[i] != arr2[j], then we can return longest palindromic substring from i to some i + k.... or from j to some j - k.....

- ex : str1 = "he", str2 = "kjkehl"

- here ans = "hekjkeh" as length of the longest palindrome that can be formed.

- clearly see, from str1 we took "he" and from str2 = "kjkeh"
still common palindromic substr from both strings were "he" & "eh" but before "eh" from substr 2 "kjk" is also longest palindromic substr, so take that also for maximizing our ans.

---

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n^2)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n^2)$$

---

**Memoization (Top-down approach)**

---

**Tabulation (Bottom-up approach)**

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-ii/solutions/6596143/)_

```java
import java.util.*;

public class Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1 {
     static public int longestPalindrome(String s, String t) {
        char[] arr1 = s.toCharArray();
        char[] arr2 = t.toCharArray();
        int n1 = arr1.length, n2 = arr2.length;
        max = 0;

        int[][] dp = new int[n1][n1];
        int[] LCS1 = longestPalindromeSubstring(arr1, dp, n1);

        dp = new int[n2][n2];
        char[] temp = Arrays.copyOf(arr2, n2);

        reverse(temp);
        int[] LCS2 = longestPalindromeSubstring(temp, dp, n2);
        reverse(LCS2);
        
        Integer[][][] dp2 = new Integer[n1][n2][2];
        int ans = solve(0, n2 - 1, 0, arr1, arr2, LCS1, LCS2, dp2);
        return Math.max(ans, max);
    }

    static int max = 0;

    static int solve(int i, int j, int started, char[] arr1, char[] arr2, int[] LCS1, int[] LCS2, Integer[][][] dp) {
        if (i == arr1.length || j < 0) {
            int a = 0;
            if (i < arr1.length) a = LCS1[i];
            if (j >= 0) a = Math.max(a, LCS2[j]);
            return a;
        }
        if (dp[i][j][started] != null) return dp[i][j][started];

        int a = 0, b = 0, c = 0;
        if (started == 0) {
            b = solve(i, j - 1, 0, arr1, arr2, LCS1, LCS2, dp);
            a = solve(i + 1, j, 0, arr1, arr2, LCS1, LCS2, dp);
        }

        if (arr1[i] == arr2[j]) {
            c = 2 + solve(i + 1, j - 1, 1, arr1, arr2, LCS1, LCS2, dp);
        } else {
            c = Math.max(LCS1[i], LCS2[j]);
        }
        return dp[i][j][started] = Math.max(a, Math.max(c, b));
    }

    static int[] longestPalindromeSubstring(char[] arr, int[][] dp, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (arr[i] == arr[j]) dp[i][j] = 1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            for (int j = n - 1; j >= 1; j--) {
                if (dp[i][j] == 1) dp[i][j] += dp[i + 1][j - 1];
            }
        }

        int[] LCS1 = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = i, x = 0; j < n; j++, x++) {
                if (Math.abs(dp[i][j] - dp[i + x][j - x]) == x) {
                    LCS1[i] = Math.max(LCS1[i], x + 1);
                    max = Math.max(max, x + 1);
                }
            }
        }
        return LCS1;
    }

    static void reverse(int[] arr) {
        int i = 0, j = arr.length - 1;
        while (i < j) {
            int swap = arr[i];
            arr[i] = arr[j];
            arr[j] = swap;
            i++;
            j--;
        }
    }

    static void reverse(char[] arr) {
        int i = 0, j = arr.length - 1;
        while (i < j) {
            char swap = arr[i];
            arr[i] = arr[j];
            arr[j] = swap;
            i++;
            j--;
        }
    }
}
```

### 💡 Approach 2: DP optimal solution 112 ms — [`Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach2.java`](./Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach2.java)

#### 📝 Explanation

**Intuition**

Check out the "longest palindrome substring" problem's dp solution first. https://leetcode.com/problems/longest-palindromic-substring/ The solution uses the same logic. Using those dp arrays, we compute the longest palindrome lengths for each index, starting at each index.

We'll use the logic that X+palindrome+X is also a palindrome where X is any non-empty string.

We'll also compute the common substrings between s and reversed t.

Then, the length of the longest palindrome is equal to "length of common substring" * 2 + longest palindrome starting after the common part ends. We'll pick longest palindrome in s and tReversed, so for each common text in s and tReversed we'll check 2 possibilities: longest palindrome starting at the ending point of the common string in s, and longest palindrome starting at the ending point of the common string in tReversed.

"common part" + "longer palindrome" + "common part" is also a palindrome.

Finding the common parts in s and tReversed is a little bit cumbersome but the solution is really simple otherwise.

Finally, we also check maximal palindrome lengths in individual strings, in case one of the substrings selected is an empty string. Like in the test case m="b", n="aaaa"

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n^2)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-ii/solutions/6600636/)_

```java
import java.util.*;

public class Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach2 {
    public int longestPalindrome(String s, String t) {
        String tReversed = new StringBuilder(t).reverse().toString();

        List<int[]> sameSections = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            int k = i;
            for (int j = 0; j < tReversed.length(); j++) {
                if (k < s.length() && tReversed.charAt(j) == s.charAt(k)) k++;
                else {
                    if (k > i) sameSections.add(new int[]{i, j - (k - i), k - i});
                    k = i;
                    if (tReversed.charAt(j) == s.charAt(k)) k++;
                }
            }
            if (k > i) sameSections.add(new int[]{i, tReversed.length() - (k - i), k - i});
        }

        boolean[][] dpS = new boolean[s.length()][s.length()];
        boolean[][] dpT = new boolean[tReversed.length()][tReversed.length()];
        fillPalindromeDp(dpS, s);
        fillPalindromeDp(dpT, tReversed);
        int[] longestPalS = new int[s.length()];
        int[] longestPalT = new int[tReversed.length()];

        for (int i = 0; i < dpS.length; i++) {
            if (dpS[i][dpS.length - 1]) longestPalS[i] = dpS.length - i;
            else {
                for (int j = i; j < dpS.length; j++) {
                    if (dpS[i][j]) {
                        longestPalS[i] = j - i + 1;
                    }
                }
            }
        }

        for (int i = 0; i < dpT.length; i++) {
            if (dpT[i][dpT.length - 1]) longestPalT[i] = dpT.length - i;
            else {
                for (int j = i; j < dpT.length; j++) {
                    if (dpT[i][j]) {
                        longestPalT[i] = j - i + 1;
                    }
                }
            }
        }

        int ans = 0;
        for (int[] section : sameSections) {
            int start1 = section[0];
            int start2 = section[1];
            int len = section[2];

            int lenPalAfterS = start1 + len >= longestPalS.length ? 0 : longestPalS[start1 + len];
            int lenPalAfterT = start2 + len >= longestPalT.length ? 0 : longestPalT[start2 + len];

            ans = Math.max(ans, Math.max(lenPalAfterS, lenPalAfterT) + len * 2);
        }

        for (int i = 0; i < longestPalS.length; i++) ans = Math.max(ans, longestPalS[i]);
        for (int i = 0; i < longestPalT.length; i++) ans = Math.max(ans, longestPalT[i]);

        return ans;
    }

    void fillPalindromeDp(boolean[][] dp, String s) {
        for (int i = 0; i < s.length(); i++) dp[i][i] = true;
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) dp[i][i + 1] = true;
        }

        for (int diff = 2; diff < s.length(); diff++) {
            for (int i = 0; i + diff < s.length(); i++) {
                if (s.charAt(i) == s.charAt(i + diff) && dp[i + 1][i + diff - 1]) {
                    dp[i][i + diff] = true;
                }
            }
        }
    }
}
```

### 💡 Approach 3: Simple solution with detailed comments — [`Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach3.java`](./Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach3.java)

#### 📝 Explanation

Okay, so this hard problem came in the weekly contest 443.
It took a long time to come up with this working solution.
Even ChatGPT couldn't solve it xD

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Preprocessing for s: O(n^3)
Preprocessing for t: O(m^3)
Filling the DP Table: O(n×m)

**Total Time Complexity: O(n^3)+O(m^3)+O(n×m)**

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Preprocessing for s: O(n)
Preprocessing for t: O(m)
Filling the DP Table: O(n×m)

**Total Space Complexity:O(n×m)+O(n)+O(m)**

**Can this be improved?**

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-ii/solutions/6596446/)_

```java
import java.util.*;

public class Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach3 {
    public int longestPalindrome(String s, String t) {
        int n = s.length();  
        int m = t.length();  
        int maxLength = 0;   // Ans to be returned
        
        // dp[i][j] will represent the length of the longest palindromic subsequence
        // that starts at s[i] and ends at t[j-1].
        int[][] dp = new int[n+1][m+1];

        // Preprocessing for string s: 
        // p[i] stores the length of the longest palindrome starting at index i in string s.
        int[] p = new int[n+1];
        for (int i = 0; i < n; i++) {
            for(int j = n-1; j >= 0; j--) {
                if(isPal(s, i, j)) {  // If substring s[i..j] is a palindrome
                    p[i] = j - i + 1;  // Store the length of the palindrome starting at i
                    break;
                }
            }
        }

        // Preprocessing for string t:
        // q[i+1] stores the length of the longest palindrome ending at index i in string t.
        int[] q = new int[m+1];
        for (int i = 0; i < m; i++) {
            for(int j = 0; j <= i; j++) {
                if(isPal(t, j, i)) {  // If substring t[j..i] is a palindrome
                    q[i+1] = i - j + 1;  // Store the length of the palindrome ending at i
                    break;
                }
            }
        }

        // dp[n][0] = 0 for the case when no element is taken from s or t

        // dp[n][i] means no elements are taken from string s but elements are taken from string t
        for (int i = 1; i <= m; i++) {
            dp[n][i] = q[i];  // Initialize the last row of dp using precomputed values from q
        }

        // dp[i][0] means no elements are taken from string t but elements are taken from string s
        for (int i = 0; i < n; i++) {
            dp[i][0] = p[i];  // Initialize the first column of dp using precomputed values from p
        }

        // Fill the dp table: 
        // Move in the left direction for s and right direction for t
        for (int i = n - 1; i >= 0; i--) {
            for (int j = 1; j <= m; j++) {
                if (s.charAt(i) == t.charAt(j - 1)) {
                    dp[i][j] = Math.max(p[i], q[j]);
                    dp[i][j] = Math.max(dp[i][j], 2 + dp[i + 1][j - 1]);
                } else {
                    dp[i][j] = Math.max(p[i], q[j]);
                }
                
                // Keep track of the maximum palindrome length found so far
                maxLength = Math.max(maxLength, dp[i][j]);
            }
        }
        return maxLength;
    }

    // Helper method to check if a substring from index i to j in string s is a palindrome
    private boolean isPal(String s, int i, int j) {
        while (i <= j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3504_longest_palindrome_after_substring_concatenation_ii/java/Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach1Test.java)
- [`Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3504_longest_palindrome_after_substring_concatenation_ii/java/Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach2Test.java)
- [`Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3504_longest_palindrome_after_substring_concatenation_ii/java/Solution3504_LongestPalindromeAfterSubstringConcatenationIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
