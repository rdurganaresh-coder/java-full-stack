<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3503 — Longest Palindrome After Substring Concatenation I

### *Dynamic Programming · Two Pointers, String, Dynamic Programming, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3503** | 🟡 Medium | Two Pointers, String, Dynamic Programming, Enumeration | [`Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach1.java`](./Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach1.java) · [`Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2.java`](./Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2.java) · [`Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach3.java`](./Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-i/) |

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

  * `1 <= s.length, t.length <= 30`
  * `s` and `t` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Python3 ||  iterate over all substrings      || T/S: 94% / 83% — [`Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach1.java`](./Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach1.java)

#### 📝 Explanation

https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-i/submissions/1591449153/

I could be wrong, but I think that time complexity is *O*(*M* ^3 * *N* + *N* ^3 * *M*) and space complexity is  *O*(*M* + *N*), in which *M,N* ~ `m,n`.

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-i/solutions/6597844/)_

```java
import java.util.*;

public class Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach1 {
    private int palinSize(String word) {
        int w = word.length(), res = 1;

        for (int wordLen = 0; wordLen < 2 * w - 1; wordLen++) {
            int idxLeft = wordLen / 2;
            int idxRght = idxLeft + wordLen % 2;

            if (word.charAt(idxLeft) == word.charAt(idxRght)) {
                while (idxLeft > 0 && idxRght < w - 1) {
                    if (word.charAt(idxLeft - 1) != word.charAt(idxRght + 1)) break;
                    idxLeft--;
                    idxRght++;}
                res = Math.max(res, idxRght - idxLeft + 1);} }
        return res;}

    public int longestPalindrome(String s, String t) {
        int m = s.length(), n = t.length(), ans = 1;

        for (int sRght = 0; sRght <= m; sRght++) {
            for (int tLeft = 0; tLeft <= n; tLeft++) {
                if (sRght + n - tLeft <= ans) continue;
                String word = s.substring(0, sRght) + t.substring(tLeft);
                ans = Math.max(ans, palinSize(word)); } }

        if (m > ans) ans = Math.max(ans, palinSize(s));
        if (n > ans) ans = Math.max(ans, palinSize(t));

        return ans;}
}
```

### 💡 Approach 2: Simple Soluiton — [`Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2.java`](./Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-i/solutions/6594515/)_

```java
import java.util.*;

public class Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2 {
    public int longestPalindrome(String s, String t) {
        List<String> list1 = new ArrayList<>();
        List<String> list2 = new ArrayList<>();
        fun(s, list1);
        fun(t, list2);
        String sb = "";
        for(int i = 0; i < list1.size(); i++) {
            for(int j = 0; j < list2.size(); j++) {
                String s1 = list1.get(i);
                String s2 = list2.get(j);
                String k = s1 + s2;
                if(isPali(s1) && sb.length() < s1.length()) sb = s1;
                if(isPali(s2) && sb.length() < s2.length()) sb = s2;
                if(isPali(k) && sb.length() < k.length()) sb = k;
            }
        }
        return sb.length();
    }
    static boolean isPali(String s) {
        int start = 0;
        int end = s.length() - 1;
        while(start < end) {
            if(s.charAt(start) != s.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
    static void fun(String s, List<String> list) {
        for(int i = 0; i < s.length(); i++) {
            StringBuilder sb = new StringBuilder();
            for(int j = i; j < s.length(); j++) {
                sb.append(s.charAt(j));
                list.add(sb.toString());
            }
        }
    }
}
```

### 💡 Approach 3: Brute Force and easy to understand solution  — [`Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach3.java`](./Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach3.java)

#### 📝 Explanation

**Intuition**

This problem requires finding the longest palindrome that can be formed by concatenating substrings from two given strings, `s` and `t`. The brute-force approach involves iterating over all possible substrings of both strings and checking if their concatenation results in a palindrome.

**Approach**

1. Generate all possible substrings of `s`.
2. Generate all possible substrings of `t`.
3. Concatenate each substring of `s` with each substring of `t`.
4. Check if the concatenated string is a palindrome.
5. Keep track of the maximum length of such palindromes.

This approach ensures that all valid combinations are considered, though it is not the most optimal solution.

**Complexity**

- **Time complexity:**
  - Generating all substrings of `s` takes $$O(n^2)$$.
  - Generating all substrings of `t` takes $$O(m^2)$$.
  - Checking if a string is a palindrome takes $$O(k)$$ in the worst case.
  - Hence, the overall complexity is **$$O(n^2 * m^2 * k)$$**, where `n` and `m` are the lengths of `s` and `t`, and `k` is the length of the concatenated string.

- **Space complexity:**
  - The algorithm mainly uses constant extra space (apart from substring storage), so it is **$$O(1)$$**.

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-after-substring-concatenation-i/solutions/6594584/)_

```java
import java.util.*;

public class Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach3 {
    public int longestPalindrome(String s, String t) {
        int maxLen = 0;
        int lenS = s.length();
        int lenT = t.length();

        // Iterate over all possible substrings of 's'
        for (int i = 0; i <= lenS; i++) {
            for (int j = i; j <= lenS; j++) {
                String sSub = s.substring(i, j); // Extract substring from 's'
                
                // Iterate over all possible substrings of 't'
                for (int k = 0; k <= lenT; k++) {
                    for (int l = k; l <= lenT; l++) {
                        String tSub = t.substring(k, l); // Extract substring from 't'
                        
                        // Concatenate substrings from 's' and 't'
                        String candidate = sSub + tSub;
                        
                        // Check if the concatenated string is a palindrome
                        if (isPalindrome(candidate)) {
                            maxLen = Math.max(maxLen, candidate.length());
                        }
                    }
                }
            }
        }
        return maxLen; // Return the maximum length of palindrome found
    }
    
    // Helper method to check if a given string is a palindrome
    private boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false; // Not a palindrome if characters don't match
            }
            left++;
            right--;
        }
        return true; // Return true if it is a palindrome
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3503_longest_palindrome_after_substring_concatenation_i/java/Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach1Test.java)
- [`Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3503_longest_palindrome_after_substring_concatenation_i/java/Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach2Test.java)
- [`Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3503_longest_palindrome_after_substring_concatenation_i/java/Solution3503_LongestPalindromeAfterSubstringConcatenationI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
