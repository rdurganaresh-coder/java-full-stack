<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #680 — Valid Palindrome II

### *Sliding Window & Two Pointers · Two Pointers, String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#680** | 🟢 Easy | Two Pointers, String, Greedy | [`Solution0680_ValidPalindromeIi_Approach1.java`](./Solution0680_ValidPalindromeIi_Approach1.java) · [`Solution0680_ValidPalindromeIi_Approach2.java`](./Solution0680_ValidPalindromeIi_Approach2.java) · [`Solution0680_ValidPalindromeIi_Approach3.java`](./Solution0680_ValidPalindromeIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/valid-palindrome-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return `true` _if the_`s` _can be palindrome after deleting**at most one** character from it_.

**Example 1:**
    
    
    **Input:** s = "aba"
    **Output:** true
    

**Example 2:**
    
    
    **Input:** s = "abca"
    **Output:** true
    **Explanation:** You could delete the character 'c'.
    

**Example 3:**
    
    
    **Input:** s = "abc"
    **Output:** false
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: CPP / JAVA / PYTHON ||🫅GREEDY ||👍100% BEATS ||😊EASY TO UNDERSTAND  — [`Solution0680_ValidPalindromeIi_Approach1.java`](./Solution0680_ValidPalindromeIi_Approach1.java)

#### 📝 Explanation

**Intuition**

To determine whether a string can be converted into a palindrome by removing at most one character, we can simulate checking for a palindrome while allowing one chance to skip a mismatched character.

Our first thought is to use a two-pointer technique to compare characters from both ends of the string. If a mismatch is found, we attempt to skip either the left or the right character and check if the remaining substring is a palindrome.

---
**Approach**

1. Use two pointers: `left` starting from the beginning and `right` from the end of the string.
2. While the characters at `left` and `right` are equal, move both pointers inward.
3. If a mismatch occurs:
   - Try skipping the character at `left` and check if the substring is a palindrome.
   - Or try skipping the character at `right` and check again.
4. If either of the two substrings is a palindrome, return `true`. Otherwise, return `false`.

Helper function `val(s, left, right)` checks whether the substring `s[left:right+1]` is a palindrome.

---
**Complexity**

- **Time complexity**:
  $$O(n)$$
  - We traverse the string at most twice: once for the main loop and possibly again when checking substrings.

- **Space complexity**:
  $$O(1)$$
  - We do not use any additional space apart from a few variables.

---

_Explanation source: [original post](https://leetcode.com/problems/valid-palindrome-ii/solutions/6828871/)_

```java
import java.util.*;

public class Solution0680_ValidPalindromeIi_Approach1 {
    public boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    public boolean validPalindrome(String s) {
        int left = 0, right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return isPalindrome(s, left + 1, right) || isPalindrome(s, left, right - 1);
            }
            left++;
            right--;
        }

        return true;
    }
}
```

### 💡 Approach 2: Beats 100%✅| Two-Pointer Approach🚀| JAVA/C++/Python/JS/Go | Easy & Beginner's Friendly Solution — [`Solution0680_ValidPalindromeIi_Approach2.java`](./Solution0680_ValidPalindromeIi_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

- A palindrome reads the same forward and backward. If we are allowed to delete at most one character, we can use two pointers from the start and end of the string. Whenever characters match, we move inward. At the first mismatch, we have the option to skip either the left or the right character to try forming a palindrome.

---

**🚀 Approach**

1. Initialize two pointers: `left = 0` and `right = s.length() - 1`.
2. While `left < right`:
   - If `s[left] == s[right]`, move `left++` and `right--`.
   - If `s[left] != s[right]`, check if skipping **left** (`s[left+1..right]`) or **right** (`s[left..right-1]`) results in a palindrome using a helper function.
3. If either skip works or no mismatches occur, return `true`; otherwise, return `false`.

Helper function `isPalindrome(s, left, right)`:
- Checks if substring `s[left..right]` is a palindrome by moving two pointers inward.

---

**⏱️ Complexity**

- Time complexity:  $$O(n)$$
 — each character is visited at most twice (once in main loop, once in helper)

- Space complexity:  $$O(1)$$
 — only pointers and loop variables are used

_Explanation source: [original post](https://leetcode.com/problems/valid-palindrome-ii/solutions/7727008/)_

```java
import java.util.*;

public class Solution0680_ValidPalindromeIi_Approach2 {
    public boolean validPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
            } else {
                return isPalindrome(s, left + 1, right) || isPalindrome(s, left, right - 1);
            }
        }
        return true;
    }  
    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) return false;
        }
        return true;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution0680_ValidPalindromeIi_Approach3.java`](./Solution0680_ValidPalindromeIi_Approach3.java)

#### 📝 Explanation

---

---

**🚀 Intuition**

We need to determine whether a given string `s` can be converted into a **palindrome** by removing **at most one character**.

A **palindrome** is a string that reads the same forward and backward, like **"madam"** or **"racecar"**.

To solve this problem, we can use the **two-pointer technique**:
1. Compare characters from the **left** and **right** ends of the string.
2. If they match, continue moving inward.
3. If a mismatch occurs, we have **one chance** to remove a character (either from the left or the right).

---

**💡 Approach**

**🔹 Two-Pointer Method with Skip Check 🔹**

- Use two pointers, `left` and `right`, starting at the beginning and end of the string.
- If characters at `left` and `right` match, move inward.
- If a mismatch occurs, check **two cases**:
  - **Skip the left character** and check if the remaining string is a palindrome.
  - **Skip the right character** and check if the remaining string is a palindrome.
- If either case returns `true`, the string is a **valid palindrome** after removing one character.
- If both fail, return `false`.

---

**📝 Complexity Analysis**

- **Time Complexity:** **O(n)** → We traverse the string at most twice.
- **Space Complexity:** **O(1)** → We use only a few extra variables.

---
**💻 Code Implementations in Multiple Languages 🚀**

---

**✨ Summary Table**

| Language   | Time Complexity | Space Complexity |
|------------|---------------|----------------|
| **Dart**   | **O(n)**      | **O(1)** |
| **Java**   | **O(n)**      | **O(1)** |
| **Python** | **O(n)**      | **O(1)** |
| **C++**    | **O(n)**      | **O(1)** |
| **JS**     | **O(n)**      | **O(1)** |

---

**🔥 Why This Solution is the Best?**

✅ **Beats 100% in Speed** → **O(n) time** complexity.
✅ **Simple Two-Pointer Approach** → Efficient and easy to understand.
✅ **Handles Edge Cases** → Works for **empty strings**, **single-character strings**, and **already palindromic strings**.
✅ **Optimized Space Usage** → Uses **O(1)** extra space.

🚀 **Hope this helps! Happy Coding!** 🚀

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/valid-palindrome-ii/solutions/6445414/)_

```java
import java.util.*;

public class Solution0680_ValidPalindromeIi_Approach3 {
    public boolean validPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return isPalindrome(s, left + 1, right) || isPalindrome(s, left, right - 1);
            }
            left++;
            right--;
        }
        return true;
    }
    
    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0680_ValidPalindromeIi_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0680_valid_palindrome_ii/java/Solution0680_ValidPalindromeIi_Approach1Test.java)
- [`Solution0680_ValidPalindromeIi_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0680_valid_palindrome_ii/java/Solution0680_ValidPalindromeIi_Approach2Test.java)
- [`Solution0680_ValidPalindromeIi_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0680_valid_palindrome_ii/java/Solution0680_ValidPalindromeIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
