<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3456 — Find Special Substring of Length K

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3456** | 🟢 Easy | String | [`Solution3456_FindSpecialSubstringOfLengthK_Approach1.java`](./Solution3456_FindSpecialSubstringOfLengthK_Approach1.java) · [`Solution3456_FindSpecialSubstringOfLengthK_Approach2.java`](./Solution3456_FindSpecialSubstringOfLengthK_Approach2.java) · [`Solution3456_FindSpecialSubstringOfLengthK_Approach3.java`](./Solution3456_FindSpecialSubstringOfLengthK_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-special-substring-of-length-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and an integer `k`.

Determine if there exists a substring of length **exactly** `k` in `s` that satisfies the following conditions:

  1. The substring consists of **only one distinct character** (e.g., `"aaa"` or `"bbb"`).
  2. If there is a character **immediately before** the substring, it must be different from the character in the substring.
  3. If there is a character **immediately after** the substring, it must also be different from the character in the substring.



Return `true` if such a substring exists. Otherwise, return `false`.

**Example 1:**

**Input:** s = "aaabaaa", k = 3

**Output:** true

**Explanation:**

The substring `s[4..6] == "aaa"` satisfies the conditions.

  * It has a length of 3.
  * All characters are the same.
  * The character before `"aaa"` is `'b'`, which is different from `'a'`.
  * There is no character after `"aaa"`.



**Example 2:**

**Input:** s = "abc", k = 2

**Output:** false

**Explanation:**

There is no substring of length 2 that consists of one distinct character and satisfies the conditions.

**Constraints:**

  * `1 <= k <= s.length <= 100`
  * `s` consists of lowercase English letters only.

---

## ☕ Java Solutions

### 💡 Approach 1: Sliding Window. O(n). Clean Code.  — [`Solution3456_FindSpecialSubstringOfLengthK_Approach1.java`](./Solution3456_FindSpecialSubstringOfLengthK_Approach1.java)

#### 📝 Explanation

**Intuition**

Using a sliding window to find all substrings of identical characters.

**Approach**

Using `i` and `j` to represent the start index and end index of the sliding window:

- If `s[j] == s[i]`, expand the window.
- If `s[j] != s[i]`, it means we've reached the end of a contiguous sequence. Return true if the window size is exactly `k`. Otherwise, reset `i` to start a new window.
- After the loop, we perform a final check for the last window.

**Complexity**

- Time complexity: O(N)

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/find-special-substring-of-length-k/solutions/6427941/)_

```java
import java.util.*;

public class Solution3456_FindSpecialSubstringOfLengthK_Approach1 {
    public boolean hasSpecialSubstring(String s, int k) {
        int n = s.length();
        int i = 0;

        for (int j = 0; j < n; j++) {
            if (s.charAt(j) == s.charAt(i)) continue;
            if (j - i == k) return true;
            i = j;
        }

        return (n - i) == k;
    }
}
```

### 💡 Approach 2: Super Simple Approch ✅ 🚀 | 100% Beats 🔥 | C++ | Java | Python | JS — [`Solution3456_FindSpecialSubstringOfLengthK_Approach2.java`](./Solution3456_FindSpecialSubstringOfLengthK_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

We need to determine if there exists a substring of length `k` where all characters are the same, and this substring is not part of a larger group of identical characters.

**🔍 Approach**

1. Traverse the string and check all possible substrings of length `k`.
2. For each substring, ensure that all characters are the same.
3. Additionally, check that it is not part of a larger sequence by verifying its left and right neighbors.
4. If a valid substring is found, return `true`; otherwise, return `false`.

**⏱️ Complexity**

- **Time Complexity:** 🕒 \(O(n)\) - We iterate through the string once and perform constant-time checks for each substring.
- **Space Complexity:** 💾 \(O(1)\) - We use only a few extra variables, so space usage is constant.

_Explanation source: [original post](https://leetcode.com/problems/find-special-substring-of-length-k/solutions/6427687/)_

```java
import java.util.*;

public class Solution3456_FindSpecialSubstringOfLengthK_Approach2 {
    public boolean hasSpecialSubstring(String s, int k) {
        if (s.length() < k) return false; // 🚫 If string is smaller than k, no valid substring exists

        for (int i = 0; i <= s.length() - k; i++) { // 🔍 Iterate through all possible substrings of length k
            int count = 1; // 🧮 Count consecutive identical characters

            // ✅ Check if all k characters in the substring are the same
            for (int j = i; j < i + k - 1; j++) {
                if (s.charAt(j) == s.charAt(j + 1)) {
                    count++; // ➕ Increase count if consecutive characters are the same
                } else {
                    break; // ❌ Break if mismatch occurs
                }
            }

            // 🔎 Ensure the substring is not part of a larger group
            if (count == k && (i == 0 || s.charAt(i - 1) != s.charAt(i)) && 
                (i + k == s.length() || s.charAt(i + k) != s.charAt(i))) {
                return true; // 🎯 Found a valid special substring
            }
        }

        return false; // ❌ No valid substring found
    }
}

};
```

### 💡 Approach 3: 🚀  Easy Approach |  Beats 100% | Unlock the Secret: Two-Pointer Approach💯 — [`Solution3456_FindSpecialSubstringOfLengthK_Approach3.java`](./Solution3456_FindSpecialSubstringOfLengthK_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to check whether there exists a substring of length k in the given string s such that all characters in that substring are the same. Additionally, this substring must be either at the start or end of the string, or have different characters immediately before and after it.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. We use two pointers, i and j, to traverse the string.
2. i marks the start of a potential special substring, while j expands the window to find a substring where all characters are the same.
3. When we find a substring of length k with the same character:
    - We check if it is at the start (i == 0) or end (j == n).
    - If not, we ensure that the character before i and after j is different from the substring character.
4. If we find such a substring, we return true, otherwise, we continue scanning until the end of the string.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    - The two-pointer approach ensures that each character is processed at most twice, making the traversal linear.

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    - We only use a few integer variables (i, j, n) for tracking positions, so no extra space is needed apart from the input string.

_Explanation source: [original post](https://leetcode.com/problems/find-special-substring-of-length-k/solutions/6427792/)_

```java
import java.util.*;

public class Solution3456_FindSpecialSubstringOfLengthK_Approach3 {
    public boolean hasSpecialSubstring(String s, int k) {
        int i = 0, j = 0;
        int n = s.length() - 1;
        
        while (j < s.length()) {
            if (s.charAt(j) == s.charAt(i)) {
                if (j - i + 1 == k) {
                    if (i == 0) {
                        if (j == n) {
                            return true;
                        } else if (j < n && s.charAt(j) != s.charAt(j + 1)) {
                            return true;
                        }
                    } else if (i > 0 && s.charAt(i - 1) != s.charAt(i)) {
                        if (j == n) {
                            return true;
                        } else if (j < n && s.charAt(j) != s.charAt(j + 1)) {
                            return true;
                        }
                    }
                    j++;
                    i = j;
                } else {
                    j++;
                }
            } else {
                i = j;
                j = i + 1;
            }
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3456_FindSpecialSubstringOfLengthK_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3456_find_special_substring_of_length_k/java/Solution3456_FindSpecialSubstringOfLengthK_Approach1Test.java)
- [`Solution3456_FindSpecialSubstringOfLengthK_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3456_find_special_substring_of_length_k/java/Solution3456_FindSpecialSubstringOfLengthK_Approach2Test.java)
- [`Solution3456_FindSpecialSubstringOfLengthK_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3456_find_special_substring_of_length_k/java/Solution3456_FindSpecialSubstringOfLengthK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
