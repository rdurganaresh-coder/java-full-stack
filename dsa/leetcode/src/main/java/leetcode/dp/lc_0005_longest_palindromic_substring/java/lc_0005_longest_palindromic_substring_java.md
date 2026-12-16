<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #5 — Longest Palindromic Substring

### *Dynamic Programming · Two Pointers, String, Dynamic Programming, Manacher*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#5** | 🟡 Medium | Two Pointers, String, Dynamic Programming, Manacher | [`Solution0005_LongestPalindromicSubstring_Approach1.java`](./Solution0005_LongestPalindromicSubstring_Approach1.java) · [`Solution0005_LongestPalindromicSubstring_Approach2.java`](./Solution0005_LongestPalindromicSubstring_Approach2.java) · [`Solution0005_LongestPalindromicSubstring_Approach3.java`](./Solution0005_LongestPalindromicSubstring_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-palindromic-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return _the longest_ _palindromic_ _substring_ in `s`.

**Example 1:**
    
    
    **Input:** s = "babad"
    **Output:** "bab"
    **Explanation:** "aba" is also a valid answer.
    

**Example 2:**
    
    
    **Input:** s = "cbbd"
    **Output:** "bb"
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consist of only digits and English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0005_LongestPalindromicSubstring_Approach1.java`](./Solution0005_LongestPalindromicSubstring_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**It takes a lot of efforts to write such long explanatinon, so please UpVote \u2B06\uFE0F if this helps you.**

**Approach 1: Brute Force**

**Intuition**

**The obvious brute force solution is to pick all possible starting and ending positions for a substring, and verify if it is a palindrome. There are a total of n^2 such substrings (excluding the trivial solution where a character itself is a palindrome). Since verifying each substring takes O(n) time, the run time complexity is O(n^3).**

**Algorithm**

1. Pick a starting index for the current substring which is every index from 0 to n-2.
2. Now, pick the ending index for the current substring which is every index from i+1 to n-1.
3. Check if the substring from ith index to jth index is a palindrome.
4. If step 3 is true and length of substring is greater than maximum length so far, update maximum length and maximum substring.
5. Print the maximum substring.

**Complexity Analysis**

- Time complexity : ***O(n^3)***. Assume that n is the length of the input string, there are a total of C(n, 2) = n(n-1)/2 substrings (excluding the trivial solution where a character itself is a palindrome). Since verifying each substring takes O(n) time, the run time complexity is O(n^3).

- Space complexity : ***O(1)***.

**Approach 2: Expand Around Center**

**Intuition**

**To enumerate all palindromic substrings of a given string, we first expand a given string at each possible starting position of a palindrome and also at each possible ending position of a palindrome and keep track of the length of the longest palindrome we found so far.**

**Approach**

1. We observe that a palindrome mirrors around its center. Therefore, a palindrome can be expanded from its center, and there are only 2n - 1 such centers.
2. You might be asking why there are 2n - 1 but not n centers? The reason is the center of a palindrome can be in between two letters. Such palindromes have even number of letters (such as "abba") and its center are between the two \'b\'s.\'
3. Since expanding a palindrome around its center could take O(n) time, the overall complexity is O(n^2).

**Algorithm**

1. At starting we have maz_str = s[0] and max_len = 1 as every single character is a palindrome.
2. Now, we will iterate over the string and for every character we will expand around its center.
3. For odd length palindrome, we will consider the current character as the center and expand around it.
4. For even length palindrome, we will consider the current character and the next character as the center and expand around it.
5. We will keep track of the maximum length and the maximum substring.
6. Print the maximum substring.

**Complexity Analysis**

- Time complexity : ***O(n^2)***. Since expanding a palindrome around its center could take O(n) time, the overall complexity is O(n^2).

- Space complexity : ***O(1)***.

**Approach 3: Dynamic Programming**

**Intuition**

**To improve over the brute force solution, we first observe how we can avoid unnecessary re-computation while validating palindromes. Consider the case "ababa". If we already knew that "bab" is a palindrome, it is obvious that "ababa" must be a palindrome since the two left and right end letters are the same.**

**Algorithm**

1. We initialize a boolean table dp and mark all the values as false.
2. We will use a variable max_len to keep track of the maximum length of the palindrome.
3. We will iterate over the string and mark the diagonal elements as true as every single character is a palindrome.
4. Now, we will iterate over the string and for every character we will expand around its center.
5. For odd length palindrome, we will consider the current character as the center and expand around it.
6. For even length palindrome, we will consider the current character and the next character as the center and expand around it.
7. We will keep track of the maximum length and the maximum substring.
8. Print the maximum substring.

**Complexity Analysis**

- Time complexity : ***O(n^2)***. This gives us a runtime complexity of O(n^2).

- Space complexity : ***O(n^2)***. It uses O(n^2) space to store the table.
**Approach 4: Manacher\'s Algorithm**

**Intuition**

**To avoid the unnecessary validation of palindromes, we can use Manacher\'s algorithm. The algorithm is explained brilliantly in this article. The idea is to use palindrome property to avoid unnecessary validations. We maintain a center and right boundary of a palindrome. We use previously calculated values to determine if we can expand around the center or not. If we can expand, we expand and update the center and right boundary. Otherwise, we move to the next character and repeat the process. We also maintain a variable max_len to keep track of the maximum length of the palindrome. We also maintain a variable max_str to keep track of the maximum substring.**

**Algorithm**

1. We initialize a boolean table dp and mark all the values as false.
2. We will use a variable max_len to keep track of the maximum length of the palindrome.
3. We will iterate over the string and mark the diagonal elements as true as every single character is a palindrome.
4. Now, we will iterate over the string and for every character we will expand around its center.
5. For odd length palindrome, we will consider the current character as the center and expand around it.
6. For even length palindrome, we will consider the current character and the next character as the center and expand around it.
7. We will keep track of the maximum length and the maximum substring.
8. Print the maximum substring.

**Complexity Analysis**

- Time complexity : ***O(n)***. Since expanding a palindrome around its center could take O(n) time, the overall complexity is O(n).

- Space complexity : ***O(n)***. It uses O(n) space to store the table.

**Approach 5: Recursive TLE(Time Limit Exceeded)**

**Intuition**

**The obvious brute force solution is to pick all possible starting and ending positions for a substring, and verify if it is a palindrome. There are a total of n^2 such substrings (excluding the trivial solution where a character itself is a palindrome). Since verifying each substring takes O(n) time, the run time complexity is O(n^3). But in this approach we will use recursion to solve the problem. We will check if the string is a palindrome or not. If it is a palindrome, we will return the string. Otherwise, we will recursively call the function for the string excluding the first character and for the string excluding the last character. We will check the length of the returned strings and return the string with the maximum length.**

**Algorithm**

1. If the string is a palindrome, we will return the string.
2. Otherwise, we will recursively call the function for the string excluding the first character and for the string excluding the last character.
3. We will check the length of the returned strings and return the string with the maximum length.

**Complexity Analysis**

- Time complexity : ***O(n^3)***. Assume that n is the length of the input string, there are a total of C(n, 2) = n(n-1)/2 substrings (excluding the trivial solution where a character itself is a palindrome). Since verifying each substring takes O(n) time, the run time complexity is O(n^3).

- Space complexity : ***O(n)***. The recursion stack may go up to n levels deep.

_Explanation source: [original post](https://leetcode.com/problems/longest-palindromic-substring/solutions/4212564/)_

```java
import java.util.*;

public class Solution0005_LongestPalindromicSubstring_Approach1 {
    public String longestPalindrome(String s) {
        for (int length = s.length(); length > 0; length--) {
            for (int start = 0; start <= s.length() - length; start++) {
                if (check(start, start + length, s)) {
                    return s.substring(start, start + length);
                }
            }
        }

        return "";
    }

    private boolean check(int i, int j, String s) {
        int left = i;
        int right = j - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0005_LongestPalindromicSubstring_Approach2.java`](./Solution0005_LongestPalindromicSubstring_Approach2.java)

```java
import java.util.*;

public class Solution0005_LongestPalindromicSubstring_Approach2 {
    public String longestPalindrome(String s) {
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        int[] ans = new int[] { 0, 0 };

        for (int i = 0; i < n; i++) {
            dp[i][i] = true;
        }

        for (int i = 0; i < n - 1; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) {
                dp[i][i + 1] = true;
                ans[0] = i;
                ans[1] = i + 1;
            }
        }

        for (int diff = 2; diff < n; diff++) {
            for (int i = 0; i < n - diff; i++) {
                int j = i + diff;
                if (s.charAt(i) == s.charAt(j) && dp[i + 1][j - 1]) {
                    dp[i][j] = true;
                    ans[0] = i;
                    ans[1] = j;
                }
            }
        }

        int i = ans[0];
        int j = ans[1];
        return s.substring(i, j + 1);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0005_LongestPalindromicSubstring_Approach3.java`](./Solution0005_LongestPalindromicSubstring_Approach3.java)

```java
import java.util.*;

public class Solution0005_LongestPalindromicSubstring_Approach3 {
    public String longestPalindrome(String s) {
        int[] ans = new int[] { 0, 0 };

        for (int i = 0; i < s.length(); i++) {
            int oddLength = expand(i, i, s);
            if (oddLength > ans[1] - ans[0] + 1) {
                int dist = oddLength / 2;
                ans[0] = i - dist;
                ans[1] = i + dist;
            }

            int evenLength = expand(i, i + 1, s);
            if (evenLength > ans[1] - ans[0] + 1) {
                int dist = (evenLength / 2) - 1;
                ans[0] = i - dist;
                ans[1] = i + 1 + dist;
            }
        }

        int i = ans[0];
        int j = ans[1];
        return s.substring(i, j + 1);
    }

    private int expand(int i, int j, String s) {
        int left = i;
        int right = j;

        while (
            left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)
        ) {
            left--;
            right++;
        }

        return right - left - 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0005_LongestPalindromicSubstring_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0005_longest_palindromic_substring/java/Solution0005_LongestPalindromicSubstring_Approach1Test.java)
- [`Solution0005_LongestPalindromicSubstring_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0005_longest_palindromic_substring/java/Solution0005_LongestPalindromicSubstring_Approach2Test.java)
- [`Solution0005_LongestPalindromicSubstring_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0005_longest_palindromic_substring/java/Solution0005_LongestPalindromicSubstring_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
