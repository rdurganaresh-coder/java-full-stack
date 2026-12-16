<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #839 — Similar String Groups

### *Strings · Array, Hash Table, String, Depth-First Search, Breadth-First Search, Union-Find*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#839** | 🔴 Hard | Array, Hash Table, String, Depth-First Search, Breadth-First Search, Union-Find | [`Solution0839_SimilarStringGroups.java`](./Solution0839_SimilarStringGroups.java) | [Open Problem](https://leetcode.com/problems/similar-string-groups/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Two strings, `X` and `Y`, are considered similar if either they are identical or we can make them equivalent by swapping at most two letters (in distinct positions) within the string `X`.

For example, `"tars"` and `"rats"` are similar (swapping at positions `0` and `2`), and `"rats"` and `"arts"` are similar, but `"star"` is not similar to `"tars"`, `"rats"`, or `"arts"`.

Together, these form two connected groups by similarity: `{"tars", "rats", "arts"}` and `{"star"}`. Notice that `"tars"` and `"arts"` are in the same group even though they are not similar. Formally, each group is such that a word is in the group if and only if it is similar to at least one other word in the group.

We are given a list `strs` of strings where every string in `strs` is an anagram of every other string in `strs`. How many groups are there?

**Example 1:**
    
    
    **Input:** strs = ["tars","rats","arts","star"]
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** strs = ["omv","ovm"]
    **Output:** 1
    

**Constraints:**

  * `1 <= strs.length <= 300`
  * `1 <= strs[i].length <= 300`
  * `strs[i]` consists of lowercase letters only.
  * All words in `strs` have the same length and are anagrams of each other.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0839_SimilarStringGroups.java`](./Solution0839_SimilarStringGroups.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Video Solution (`Aryan Mittal`) - Link in LeetCode Profile**

`Similar String Groups` by `Aryan Mittal`

**Approach & Intution**

_Explanation source: [original post](https://leetcode.com/problems/similar-string-groups/solutions/3462133/)_

```java
import java.util.*;

public class Solution0839_SimilarStringGroups {
    public int numSimilarGroups(String[] strs) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0839_SimilarStringGroupsTest.java`](../../../../../../test/java/leetcode/strings/lc_0839_similar_string_groups/java/Solution0839_SimilarStringGroupsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
