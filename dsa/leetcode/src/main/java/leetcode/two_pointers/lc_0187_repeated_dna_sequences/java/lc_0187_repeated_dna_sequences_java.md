<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #187 — Repeated DNA Sequences

### *Sliding Window & Two Pointers · Hash Table, String, Bit Manipulation, Sliding Window, Rolling Hash, Hash Function, Z Algorithm, Boyer–Moore String-Search Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#187** | 🟡 Medium | Hash Table, String, Bit Manipulation, Sliding Window, Rolling Hash, Hash Function, Z Algorithm, Boyer–Moore String-Search Algorithm | [`Solution0187_RepeatedDnaSequences.java`](./Solution0187_RepeatedDnaSequences.java) | [Open Problem](https://leetcode.com/problems/repeated-dna-sequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **DNA sequence** is composed of a series of nucleotides abbreviated as `'A'`, `'C'`, `'G'`, and `'T'`.

  * For example, `"ACGAATTCCG"` is a **DNA sequence**.



When studying **DNA** , it is useful to identify repeated sequences within the DNA.

Given a string `s` that represents a **DNA sequence** , return all the **`10`-letter-long** sequences (substrings) that occur more than once in a DNA molecule. You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"
    **Output:** ["AAAAACCCCC","CCCCCAAAAA"]
    

**Example 2:**
    
    
    **Input:** s = "AAAAAAAAAAAAA"
    **Output:** ["AAAAAAAAAA"]
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'A'`, `'C'`, `'G'`, or `'T'`.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0187_RepeatedDnaSequences.java`](./Solution0187_RepeatedDnaSequences.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

public List<String> findRepeatedDnaSequences(String s) {
        Set seen = new HashSet(), repeated = new HashSet();
        for (int i = 0; i + 9 < s.length(); i++) {
            String ten = s.substring(i, i + 10);
            if (!seen.add(ten))
                repeated.add(ten);
        }
        return new ArrayList(repeated);
    }

_Explanation source: [original post](https://leetcode.com/problems/repeated-dna-sequences/solutions/53855/)_

```java
import java.util.*;

public class Solution0187_RepeatedDnaSequences {

    public List<String> findRepeatedDnaSequences(String s) {
        HashSet<String> set = new HashSet<>();
        int start = 0;
        HashSet<String> ans = new HashSet<>();
        for (int end = 10; end <= s.length(); end++) {
            if (set.contains(s.substring(start, end))) ans.add(
                s.substring(start, end)
            );
            set.add(s.substring(start, end));
            start++;
        }
        List<String> list = new ArrayList<>(ans);
        return list;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0187_RepeatedDnaSequencesTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_0187_repeated_dna_sequences/java/Solution0187_RepeatedDnaSequencesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
