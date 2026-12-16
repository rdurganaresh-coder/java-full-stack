<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #521 — Longest Uncommon Subsequence I

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#521** | 🟢 Easy | String | [`Solution0521_LongestUncommonSubsequenceI_Approach1.java`](./Solution0521_LongestUncommonSubsequenceI_Approach1.java) · [`Solution0521_LongestUncommonSubsequenceI_Approach2.java`](./Solution0521_LongestUncommonSubsequenceI_Approach2.java) · [`Solution0521_LongestUncommonSubsequenceI_Approach3.java`](./Solution0521_LongestUncommonSubsequenceI_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-uncommon-subsequence-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `a` and `b`, return _the length of the**longest uncommon subsequence** between _`a` _and_ `b`. _If no such uncommon subsequence exists, return_ `-1` _._

An **uncommon subsequence** between two strings is a string that is a **subsequence of exactly one of them**.

**Example 1:**
    
    
    **Input:** a = "aba", b = "cdc"
    **Output:** 3
    **Explanation:** One longest uncommon subsequence is "aba" because "aba" is a subsequence of "aba" but not "cdc".
    Note that "cdc" is also a longest uncommon subsequence.
    

**Example 2:**
    
    
    **Input:** a = "aaa", b = "bbb"
    **Output:** 3
    **Explanation:** The longest uncommon subsequences are "aaa" and "bbb".
    

**Example 3:**
    
    
    **Input:** a = "aaa", b = "aaa"
    **Output:** -1
    **Explanation:** Every subsequence of string a is also a subsequence of string b. Similarly, every subsequence of string b is also a subsequence of string a. So the answer would be -1.
    

**Constraints:**

  * `1 <= a.length, b.length <= 100`
  * `a` and `b` consist of lower-case English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0521_LongestUncommonSubsequenceI_Approach1.java`](./Solution0521_LongestUncommonSubsequenceI_Approach1.java)

```java
import java.util.*;

public class Solution0521_LongestUncommonSubsequenceI_Approach1 {
    public int findLUSlength(String a, String b) {
        if (a.equals(b)) {
            return -1;
        } else {
            return Math.max(a.length(), b.length());
        }  
    }
}
```

### 💡 Approach 2: EASY SOLUTION IN JAVA AND CPP BEATING 100% — [`Solution0521_LongestUncommonSubsequenceI_Approach2.java`](./Solution0521_LongestUncommonSubsequenceI_Approach2.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**IN JAVA**

**IN CPP**

_Explanation source: [original post](https://leetcode.com/problems/longest-uncommon-subsequence-i/solutions/6347238/)_

```java
import java.util.*;

public class Solution0521_LongestUncommonSubsequenceI_Approach2 {
    public int findLUSlength(String a, String b) {
        return a.equals(b) ? -1 : Math.max(a.length(), b.length());
    }
}
```

### 💡 Approach 3: easy solution for ques 521 — [`Solution0521_LongestUncommonSubsequenceI_Approach3.java`](./Solution0521_LongestUncommonSubsequenceI_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/longest-uncommon-subsequence-i/solutions/7387944/)_

```java
import java.util.*;

public class Solution0521_LongestUncommonSubsequenceI_Approach3 {
    public int findLUSlength(String a, String b) {
        if (a.equals(b))
            return -1;
        return Math.max(a.length(), b.length());
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0521_LongestUncommonSubsequenceI_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0521_longest_uncommon_subsequence_i/java/Solution0521_LongestUncommonSubsequenceI_Approach1Test.java)
- [`Solution0521_LongestUncommonSubsequenceI_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0521_longest_uncommon_subsequence_i/java/Solution0521_LongestUncommonSubsequenceI_Approach2Test.java)
- [`Solution0521_LongestUncommonSubsequenceI_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0521_longest_uncommon_subsequence_i/java/Solution0521_LongestUncommonSubsequenceI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
