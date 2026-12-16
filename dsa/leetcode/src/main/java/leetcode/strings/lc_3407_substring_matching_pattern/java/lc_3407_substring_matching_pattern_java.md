<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3407 — Substring Matching Pattern

### *Strings · String, String Matching*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3407** | 🟢 Easy | String, String Matching | [`Solution3407_SubstringMatchingPattern_Approach1.java`](./Solution3407_SubstringMatchingPattern_Approach1.java) · [`Solution3407_SubstringMatchingPattern_Approach2.java`](./Solution3407_SubstringMatchingPattern_Approach2.java) · [`Solution3407_SubstringMatchingPattern_Approach3.java`](./Solution3407_SubstringMatchingPattern_Approach3.java) | [Open Problem](https://leetcode.com/problems/substring-matching-pattern/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and a pattern string `p`, where `p` contains **exactly one** `'*'` character.

The `'*'` in `p` can be replaced with any sequence of zero or more characters.

Return `true` if `p` can be made a substring of `s`, and `false` otherwise.

**Example 1:**

**Input:** s = "leetcode", p = "ee*e"

**Output:** true

**Explanation:**

By replacing the `'*'` with `"tcod"`, the substring `"eetcode"` matches the pattern.

**Example 2:**

**Input:** s = "car", p = "c*v"

**Output:** false

**Explanation:**

There is no substring matching the pattern.

**Example 3:**

**Input:** s = "luck", p = "u*"

**Output:** true

**Explanation:**

The substrings `"u"`, `"uc"`, and `"uck"` match the pattern.

**Constraints:**

  * `1 <= s.length <= 50`
  * `1 <= p.length <= 50 `
  * `s` contains only lowercase English letters.
  * `p` contains only lowercase English letters and exactly one `'*'`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Java Solution Beats 100%  — [`Solution3407_SubstringMatchingPattern_Approach1.java`](./Solution3407_SubstringMatchingPattern_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
If we examine the string `p` closely, we can identify two parts : one before the `*` and one after the `*`. If both of these portions can be found in the string `s`, the result is true otherwise, it is false.

**Approach**

<!-- Describe your approach to solving the problem. -->
We can split the pattern `p` into two parts: the portion before the `*` and the portion after it. First, we locate these two parts in the string `s`. We search for the substring before the `*`, then look for the substring after the `*`, ensuring both parts appear in the correct order in `s`. If both portions are found, we return true. If either part is missing (i.e if `indexOf()` returns `-1`), we return false, as it indicates the portion doesn't exist in the string.

**Complexity**

- Time complexity : **O(n×m)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity : **O(1)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/substring-matching-pattern/solutions/6230068/)_

```java
import java.util.*;

public class Solution3407_SubstringMatchingPattern_Approach1 {
    public boolean hasMatch(String s, String p) {
        int index = p.indexOf('*');
        int firstpos = s.indexOf(p.substring(0, index)); 
// finding if the pre * pattern is present in the word , if not its -1
        int secondpos = s.indexOf(p.substring(index + 1), firstpos + index); 
// finding if the post * pattern is present in the word , if not its -1
        if (firstpos != -1 && secondpos != -1) {
// comparing if both the firstpos and secondpos are not -1 , if not then it means both patterns are present in the word
            return true;
        }
        return false;
    }
}
```

### 💡 Approach 2: Python3 || 4 lines, find, rfind  || T/S: 99% / 88% — [`Solution3407_SubstringMatchingPattern_Approach2.java`](./Solution3407_SubstringMatchingPattern_Approach2.java)

#### 📝 Explanation

Here's the plan:
1. We split `p` at `*` into `head` and `tail`.
1. We find `left`, the leftmost index of `head` and `rght`, the rightmost index of `tail` in `s`, if `head` and `rght` exist. (If not, we return `False`.)

1. If `head` is to the left of tail, we return `True`; if not we return `False`.

[https://leetcode.com/problems/substring-matching-pattern/submissions/1497670076/](https://leetcode.com/problems/substring-matching-pattern/submissions/1497670076/)

I could be wrong, but I think that time complexity is *O*(*MN*) and space complexity is *O*(*N*), in which *M* ~ `len(s)` and *N* ~ `len(p)`.

_Explanation source: [original post](https://leetcode.com/problems/substring-matching-pattern/solutions/6230891/)_

```java
import java.util.*;

public class Solution3407_SubstringMatchingPattern_Approach2 {
    public boolean hasMatch(String s, String p) {
 
        int starPos = p.indexOf('*');
        String head = p.substring(0, starPos);
        String tail = p.substring(starPos + 1);

        int left = s.indexOf(head);
        int rght = s.lastIndexOf(tail);

        if (left == -1 || rght == -1) return false;
        return left + head.length() <= rght;}
}
```

### 💡 Approach 3: Without Any Inbuilt Function | Beats 100% — [`Solution3407_SubstringMatchingPattern_Approach3.java`](./Solution3407_SubstringMatchingPattern_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/substring-matching-pattern/solutions/6230054/)_

```java
import java.util.*;

public class Solution3407_SubstringMatchingPattern_Approach3 {
    public boolean hasMatch(String s, String p) {
        int index = -1;
        for(int i = 0; i < p.length(); i++) {
            if(p.charAt(i) == '*') {
                index = i;
                break;
            }
        }
        int num1 = fun(s,p.substring(0,index));
        if(num1 == -1) return false;
        int num2 = fun(s.substring(num1), p.substring(index+1));
        return num2 != -1;
    }
    static int fun(String s, String k) {
        int n = s.length();
        int m = k.length();
        int j = 0;
        for(int i = 0; i <= n - m; i++) {
            for(j = 0; j < m; j++) {
                char ch1 = s.charAt(j + i);
                char ch2 = k.charAt(j);
                if(ch1 != ch2) break;
            }
            if(j == m) return i + j;
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3407_SubstringMatchingPattern_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3407_substring_matching_pattern/java/Solution3407_SubstringMatchingPattern_Approach1Test.java)
- [`Solution3407_SubstringMatchingPattern_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3407_substring_matching_pattern/java/Solution3407_SubstringMatchingPattern_Approach2Test.java)
- [`Solution3407_SubstringMatchingPattern_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3407_substring_matching_pattern/java/Solution3407_SubstringMatchingPattern_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
