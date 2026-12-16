<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2531 — Make Number of Distinct Characters Equal

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2531** | 🟡 Medium | Hash Table, String, Counting | [`Solution2531_MakeNumberOfDistinctCharactersEqual.java`](./Solution2531_MakeNumberOfDistinctCharactersEqual.java) | [Open Problem](https://leetcode.com/problems/make-number-of-distinct-characters-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** strings `word1` and `word2`.

A **move** consists of choosing two indices `i` and `j` such that `0 <= i < word1.length` and `0 <= j < word2.length` and swapping `word1[i]` with `word2[j]`.

Return `true` _if it is possible to get the number of distinct characters in_ `word1` _and_ `word2` _to be equal with**exactly one** move. _Return `false` _otherwise_.

**Example 1:**
    
    
    **Input:** word1 = "ac", word2 = "b"
    **Output:** false
    **Explanation:** Any pair of swaps would yield two distinct characters in the first string, and one in the second string.
    

**Example 2:**
    
    
    **Input:** word1 = "abcc", word2 = "aab"
    **Output:** true
    **Explanation:** We swap index 2 of the first string with index 0 of the second string. The resulting strings are word1 = "abac" and word2 = "cab", which both have 3 distinct characters.
    

**Example 3:**
    
    
    **Input:** word1 = "abcde", word2 = "fghij"
    **Output:** true
    **Explanation:** Both resulting strings will have 5 distinct characters, regardless of which indices we swap.
    

**Constraints:**

  * `1 <= word1.length, word2.length <= 10^5`
  * `word1` and `word2` consist of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2531_MakeNumberOfDistinctCharactersEqual.java`](./Solution2531_MakeNumberOfDistinctCharactersEqual.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intution:**
Since we can choose **any** indices from both strings to swap and at the end we just need both to have same number of distinct characters. The only thing that matters is which alphabet (\'a\',\'b\', \'c\',...) we choose from word1 and which alphabet (\'a\',\'b\', \'c\',...) we choose from word2 to swap. Since, only lowercase(26 alphabets) are there. We can try swapping all possible alphabet pairs between the two.

**Method:**

1. Create two maps to store frequency of characters of the strings.
2. Try swapping all possible pairs of alphabets between word1 and word2.

\tHow do we try swapping all possible pairs of alphabets between word1 and word2?
\t\t2.1 Create two for loops iterating c1: \'a\' to \'z\', c2: \'a\' to \'z\'
\t\t2.2 When char c1 is in word1 and char c2 is in word2
\t\t2.3 Remove c1 and put c2 in word1\'s map
\t\t2.4 Remove c2 and put c1 in word2\'s map
\t\t
3. Now check the sizes of maps. If the maps\' sizes are same means both words now have equal distinct characters. So, return true
4. If map sizes are not same then reset the maps back.

\tHow do we reset the maps?
\t\t4.1 Remove c2 and put back c1 in word1\'s map  (opposite of 2.3)
\t\t4.2 Remove c1 and put back c2 in word2\'s map  (opposite of 2.4)

<br>

Since we have are doing frequent insertion and removal from map. A helper function has been made to make the code simpler and concise.

It takes 3 arguments. First is the map (unordered_map, HashMap, dictionary) which stores the char frequency of the word  . Second is the character to insert and Third is the character to remove.

**IMP to Note:**
Whenever a character is removed from word i.e. when we substract map value by 1. In that case, if map value reaches 0 then we have to remove that key too from map

<br>

**C++:**

**Java:**

**Python:**

**Complexity Analysis:**
Time: O(N+M+26\\*26) i.e. O(N+M) : where N is the size of word1 and M is the size of word2 . We iterated both strings once, and a fixed 26\\*26 for loop (This 26*26 is constant, doesn\'t depend on input variables i.e. string sizes N or M)
Space: O(26) i.e O(1) : Since word1 and word2 consist of only lowercase English letters, so both map can have 26 elements only at max

_Explanation source: [original post](https://leetcode.com/problems/make-number-of-distinct-characters-equal/solutions/3016751/)_

```java
import java.util.*;

public class Solution2531_MakeNumberOfDistinctCharactersEqual {
    public boolean isItPossible(String word1, String word2) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2531_MakeNumberOfDistinctCharactersEqualTest.java`](../../../../../../test/java/leetcode/strings/lc_2531_make_number_of_distinct_characters_equal/java/Solution2531_MakeNumberOfDistinctCharactersEqualTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
