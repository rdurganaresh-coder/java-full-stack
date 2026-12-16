<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #893 — Groups of Special-Equivalent Strings

### *Strings · Array, Hash Table, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#893** | 🟡 Medium | Array, Hash Table, String, Sorting | [`Solution0893_GroupsOfSpecialEquivalentStrings.java`](./Solution0893_GroupsOfSpecialEquivalentStrings.java) | [Open Problem](https://leetcode.com/problems/groups-of-special-equivalent-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings of the same length `words`.

In one **move** , you can swap any two even indexed characters or any two odd indexed characters of a string `words[i]`.

Two strings `words[i]` and `words[j]` are **special-equivalent** if after any number of moves, `words[i] == words[j]`.

  * For example, `words[i] = "zzxy"` and `words[j] = "xyzz"` are **special-equivalent** because we may make the moves `"zzxy" -> "xzzy" -> "xyzz"`.



A **group of special-equivalent strings** from `words` is a non-empty subset of words such that:

  * Every pair of strings in the group are special equivalent, and
  * The group is the largest size possible (i.e., there is not a string `words[i]` not in the group such that `words[i]` is special-equivalent to every string in the group).



Return _the number of**groups of special-equivalent strings** from _`words`.

**Example 1:**
    
    
    **Input:** words = ["abcd","cdab","cbad","xyzz","zzxy","zzyx"]
    **Output:** 3
    **Explanation:** 
    One group is ["abcd", "cdab", "cbad"], since they are all pairwise special equivalent, and none of the other strings is all pairwise special equivalent to these.
    The other two groups are ["xyzz", "zzxy"] and ["zzyx"].
    Note that in particular, "zzxy" is not special equivalent to "zzyx".
    

**Example 2:**
    
    
    **Input:** words = ["abc","acb","bac","bca","cab","cba"]
    **Output:** 3
    

**Constraints:**

  * `1 <= words.length <= 1000`
  * `1 <= words[i].length <= 20`
  * `words[i]` consist of lowercase English letters.
  * All the strings are of the same length.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0893_GroupsOfSpecialEquivalentStrings.java`](./Solution0893_GroupsOfSpecialEquivalentStrings.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The basic idea is putting the signature of each string to a set, then the size of set is the number of groups.
Since each string only contains lowercase letters, we can use two arrays  and  to represents the frequency of 26 lowercase letters on odd place and even place of a string repectively.
The signature of a string is apparently .
The code is as following:

_Explanation source: [original post](https://leetcode.com/problems/groups-of-special-equivalent-strings/solutions/271486/)_

```java
import java.util.*;

public class Solution0893_GroupsOfSpecialEquivalentStrings {
    public int numSpecialEquivGroups(String[] words) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0893_GroupsOfSpecialEquivalentStringsTest.java`](../../../../../../test/java/leetcode/strings/lc_0893_groups_of_special_equivalent_strings/java/Solution0893_GroupsOfSpecialEquivalentStringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
