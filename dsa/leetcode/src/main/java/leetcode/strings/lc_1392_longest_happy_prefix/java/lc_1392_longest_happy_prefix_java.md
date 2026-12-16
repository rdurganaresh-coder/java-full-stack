<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1392 — Longest Happy Prefix

### *Strings · String, Rolling Hash, String Matching, Hash Function, Z Algorithm, Knuth–Morris–Pratt Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1392** | 🔴 Hard | String, Rolling Hash, String Matching, Hash Function, Z Algorithm, Knuth–Morris–Pratt Algorithm | [`Solution1392_LongestHappyPrefix_Approach1.java`](./Solution1392_LongestHappyPrefix_Approach1.java) · [`Solution1392_LongestHappyPrefix_Approach2.java`](./Solution1392_LongestHappyPrefix_Approach2.java) · [`Solution1392_LongestHappyPrefix_Approach3.java`](./Solution1392_LongestHappyPrefix_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-happy-prefix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A string is called a **happy prefix** if it is a **non-empty** prefix which is also a suffix (excluding itself).

Given a string `s`, return _the**longest happy prefix** of_ `s`. Return an empty string `""` if no such prefix exists.

**Example 1:**
    
    
    **Input:** s = "level"
    **Output:** "l"
    **Explanation:** s contains 4 prefix excluding itself ("l", "le", "lev", "leve"), and suffix ("l", "el", "vel", "evel"). The largest prefix which is also suffix is given by "l".
    

**Example 2:**
    
    
    **Input:** s = "ababab"
    **Output:** "abab"
    **Explanation:** "abab" is the largest prefix which is also suffix. They can overlap in the original string.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Beginner Friendly 🔥|| Beats 100% || Notes++ || Java, C++, Python — [`Solution1392_LongestHappyPrefix_Approach1.java`](./Solution1392_LongestHappyPrefix_Approach1.java)

#### 📝 Explanation

**Intuition & Approach**

**Complexity**

_Explanation source: [original post](https://leetcode.com/problems/longest-happy-prefix/solutions/6586824/)_

```java
import java.util.*;

public class Solution1392_LongestHappyPrefix_Approach1 {
    public String longestPrefix(String s) {
        int[] dp = new int[s.length()];
        int len = 0, i = 1;
        while(i < s.length()){
            if(s.charAt(i) == s.charAt(len)){
                dp[i] = ++len;
                i++;
            }
            else{
                if(len>0){
                    len = dp[len-1];
                }
                else{
                    dp[i] = 0;
                    i++;
                }
            }
        }
        return s.substring(0,dp[dp.length-1]);
    }
}
```

### 💡 Approach 2: Using KMP Algorithm — [`Solution1392_LongestHappyPrefix_Approach2.java`](./Solution1392_LongestHappyPrefix_Approach2.java)

#### 📝 Explanation

**Intuition**

You are given a string s. You need to find the longest proper prefix which is also a suffix.
1.A prefix is a substring that starts from the beginning and not the complete string.
2.A suffix is a substring that starts from end not the complete string.
A proper prefix/suffix cannot be the entire string.
for eg = "abab"
for "a" : no prefix/suffix
for "ab": prefix "a" and suffix "b"
for"aba": prefix "a", "ab" and suffix "a", "ba"
for"abab": prefix "a", "ab", "aba" and suffix "b", "ab", "bab"
and longest prefix suffix becomes "ab".

**Approach**

This is a classic KMP (Knuth-Morris-Pratt) pattern matching use case.
The idea is:
If a pattern has a prefix that matches a suffix, we can precompute it and reuse that info.We'll build the LPS (Longest Prefix which is also Suffix) array for the string.

**Complexity**

- Time complexity:O(N)

- Space complexity:O(N)

_Explanation source: [original post](https://leetcode.com/problems/longest-happy-prefix/solutions/7057399/)_

```java
import java.util.*;

public class Solution1392_LongestHappyPrefix_Approach2 {
    public String longestPrefix(String s) {
        int n = s.length();
        int[] lps = new int[n];
        lps[0] = 0;
        int i=1; 
        int len = 0;
        while(i < s.length()){
            if(s.charAt(i) == s.charAt(len)){
                len++;
                lps[i] = len;
                i++;
            }else{
                if(len != 0) len = lps[len-1];
                else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        int end = lps[n-1];
        return s.substring(0,end);
    }
}
```

### 💡 Approach 3: 🚀 O(n) KMP Algorithm | Beats 95% | LPS Array with Visual Trace — [`Solution1392_LongestHappyPrefix_Approach3.java`](./Solution1392_LongestHappyPrefix_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem asks us to find the longest prefix of a string that is also a suffix (but not the entire string itself).

**The Key Insight**

- This is a classic application of the **KMP (Knuth-Morris-Pratt) algorithm's LPS (Longest Prefix Suffix) array**
- The LPS array tells us, for each position, the length of the longest proper prefix that is also a suffix
- The last value in the LPS array gives us the length of the longest prefix-suffix match for the entire string
- This is exactly what we need!

**Understanding the Pattern**

Consider the string: `s = "ababab"`

**Building LPS array**:
- Position 0: `"a"` → LPS[0] = 0 (no proper prefix)
- Position 1: `"ab"` → LPS[1] = 0 (no match)
- Position 2: `"aba"` → LPS[2] = 1 (`"a"` matches)
- Position 3: `"abab"` → LPS[3] = 2 (`"ab"` matches)
- Position 4: `"ababa"` → LPS[4] = 3 (`"aba"` matches)
- Position 5: `"ababab"` → LPS[5] = 4 (`"abab"` matches)

**Result**: LPS[5] = 4, so the longest prefix-suffix is `"abab"` (length 4)

**Why LPS Array Works?**

- **LPS[i]** = length of longest proper prefix of `s[0...i]` that is also a suffix
- **LPS[n-1]** = length of longest prefix of entire string that is also a suffix
- This directly answers our question!

**Approach**

**Algorithm Steps**

**1. Build LPS Array using KMP Algorithm**

- Initialize `lps[]` array of size n
- Use two pointers: `i` (tracks prefix) and `j` (scans the string)
- Start with `i = 0, j = 1`

**2. Fill LPS Array**

While `j < length`:

**Case 1: Characters match (`arr[i] == arr[j]`)**
- Extend the current match
- Set `lps[j] = ++i` (increment i, then assign)
- Move to next position: `j++`

**Case 2: Characters don't match (`arr[i] != arr[j]`)**
- **If `i == 0`**: No prefix to fall back to
  - Set `lps[j] = 0`
  - Move forward: `j++`
- **If `i > 0`**: Fall back to previous match
  - Set `i = lps[i-1]` (use previous LPS value)
  - Don't increment j (try matching again)

**3. Extract Result**

- If `lps[n-1] == 0`: No prefix-suffix match, return empty string
- Otherwise: Extract substring from position `(n - lps[n-1])` to end
- This gives us the suffix, which is also the prefix

**Visual Example: s = "ababab"**

**Building LPS array step-by-step**:

| j | i | arr[i] | arr[j] | Match? | Action | lps[j] | LPS Array |
|---|---|--------|--------|--------|--------|--------|-----------|
| 1 | 0 | a | b | ✗ | i==0, set 0, j++ | 0 | [0,0] |
| 2 | 0 | a | a | ✓ | ++i, j++ | 1 | [0,0,1] |
| 3 | 1 | b | b | ✓ | ++i, j++ | 2 | [0,0,1,2] |
| 4 | 2 | a | a | ✓ | ++i, j++ | 3 | [0,0,1,2,3] |
| 5 | 3 | b | b | ✓ | ++i, j++ | 4 | [0,0,1,2,3,4] |

**Final LPS**: `[0, 0, 1, 2, 3, 4]`

**Extract result**:
- `lps[5] = 4` (length of longest prefix-suffix)
- Start position = `6 - 4 = 2`
- Result = `s.substring(2, 6)` = `"abab"`

**Another Example: s = "level"**

**Building LPS array**:

| j | i | s[i] | s[j] | Match? | Action | lps[j] | LPS Array |
|---|---|------|------|--------|--------|--------|-----------|
| 1 | 0 | l | e | ✗ | i==0, set 0, j++ | 0 | [0,0] |
| 2 | 0 | l | v | ✗ | i==0, set 0, j++ | 0 | [0,0,0] |
| 3 | 0 | l | e | ✗ | i==0, set 0, j++ | 0 | [0,0,0,0] |
| 4 | 0 | l | l | ✓ | ++i, j++ | 1 | [0,0,0,0,1] |

**Final LPS**: `[0, 0, 0, 0, 1]`

**Extract result**:
- `lps[4] = 1` (length of longest prefix-suffix)
- Start position = `5 - 1 = 4`
- Result = `s.substring(4, 5)` = `"l"` ✓

**Why This Works**

- **KMP preprocessing**: Efficiently finds pattern matches
- **LPS array**: Captures the exact information we need
- **O(n) time**: Single pass through the string
- **Optimal**: Can't be solved faster than O(n)

**Edge Cases Handled**

- **No match**: `lps[n-1] == 0` → return empty string
- **Entire string**: Problem states prefix ≠ entire string, so we return proper prefix only
- **Single character**: `lps[0] = 0` → correct
- **Palindrome**: Works correctly (e.g., "level" → "l")

**Complexity**

- Time complexity: $$O(n)$$
  - Building LPS array: O(n) - each position visited at most twice
  - Extracting substring: O(k) where k = length of result ≤ n
  - Overall: O(n) where n = length of string

- Space complexity: $$O(n)$$
  - LPS array: O(n)
  - Character array: O(n)
  - Overall: O(n)

_Explanation source: [original post](https://leetcode.com/problems/longest-happy-prefix/solutions/7444616/)_

```java
import java.util.*;

public class Solution1392_LongestHappyPrefix_Approach3 {
    public String longestPrefix(String s) {
        char[] arr = s.toCharArray();
        int[] lps = new int[s.length()];  // LPS (Longest Prefix Suffix) array
        
        int i = 0;  // Length of previous longest prefix suffix
        int j = 1;  // Current position in string
        
        // Build LPS array using KMP algorithm
        while (j < arr.length) {
            if (arr[i] == arr[j]) {
                // Characters match: extend current prefix-suffix
                lps[j] = ++i;
                j++;
            } else {
                // Characters don't match
                if (i == 0) {
                    // No prefix to fall back to
                    lps[j++] = 0;
                } else {
                    // Fall back to previous LPS value
                    i = lps[i - 1];
                }
            }
        }
        
        // If no prefix-suffix match, return empty string
        if (lps[arr.length - 1] == 0)
            return "";
        
        // Extract the prefix-suffix from the end
        int start = arr.length - lps[arr.length - 1];
        return s.substring(start, arr.length);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1392_LongestHappyPrefix_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1392_longest_happy_prefix/java/Solution1392_LongestHappyPrefix_Approach1Test.java)
- [`Solution1392_LongestHappyPrefix_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1392_longest_happy_prefix/java/Solution1392_LongestHappyPrefix_Approach2Test.java)
- [`Solution1392_LongestHappyPrefix_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1392_longest_happy_prefix/java/Solution1392_LongestHappyPrefix_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
