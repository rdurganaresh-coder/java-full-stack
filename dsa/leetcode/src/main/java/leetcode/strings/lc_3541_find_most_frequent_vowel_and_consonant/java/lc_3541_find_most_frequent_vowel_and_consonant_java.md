<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3541 — Find Most Frequent Vowel and Consonant

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3541** | 🟢 Easy | Hash Table, String, Counting | [`Solution3541_FindMostFrequentVowelAndConsonant_Approach1.java`](./Solution3541_FindMostFrequentVowelAndConsonant_Approach1.java) · [`Solution3541_FindMostFrequentVowelAndConsonant_Approach2.java`](./Solution3541_FindMostFrequentVowelAndConsonant_Approach2.java) · [`Solution3541_FindMostFrequentVowelAndConsonant_Approach3.java`](./Solution3541_FindMostFrequentVowelAndConsonant_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-most-frequent-vowel-and-consonant/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of lowercase English letters (`'a'` to `'z'`). 

Your task is to:

  * Find the vowel (one of `'a'`, `'e'`, `'i'`, `'o'`, or `'u'`) with the **maximum** frequency.
  * Find the consonant (all other letters excluding vowels) with the **maximum** frequency.



Return the sum of the two frequencies.

**Note** : If multiple vowels or consonants have the same maximum frequency, you may choose any one of them. If there are no vowels or no consonants in the string, consider their frequency as 0.

The **frequency** of a letter `x` is the number of times it occurs in the string. 

**Example 1:**

**Input:** s = "successes"

**Output:** 6

**Explanation:**

  * The vowels are: `'u'` (frequency 1), `'e'` (frequency 2). The maximum frequency is 2.
  * The consonants are: `'s'` (frequency 4), `'c'` (frequency 2). The maximum frequency is 4.
  * The output is `2 + 4 = 6`.



**Example 2:**

**Input:** s = "aeiaeia"

**Output:** 3

**Explanation:**

  * The vowels are: `'a'` (frequency 3), `'e'` ( frequency 2), `'i'` (frequency 2). The maximum frequency is 3.
  * There are no consonants in `s`. Hence, maximum consonant frequency = 0.
  * The output is `3 + 0 = 3`.



**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of lowercase English letters only.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3541_FindMostFrequentVowelAndConsonant_Approach1.java`](./Solution3541_FindMostFrequentVowelAndConsonant_Approach1.java)

```java
import java.util.*;

public class Solution3541_FindMostFrequentVowelAndConsonant_Approach1 {

    public int maxFreqSum(String s) {
        Map<Character, Integer> mp = new HashMap<>();
        for (char ch : s.toCharArray()) {
            mp.put(ch, mp.getOrDefault(ch, 0) + 1);
        }
        int vowel = 0;
        int consonant = 0;
        for (char ch = 'a'; ch <= 'z'; ch++) {
            if (isVowel(ch)) {
                vowel = Math.max(vowel, mp.getOrDefault(ch, 0));
            } else {
                consonant = Math.max(consonant, mp.getOrDefault(ch, 0));
            }
        }
        return vowel + consonant;
    }

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}
```

### 💡 Approach 2: ✅Clean Explanation & Implementation |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution3541_FindMostFrequentVowelAndConsonant_Approach2.java`](./Solution3541_FindMostFrequentVowelAndConsonant_Approach2.java)

#### 📝 Explanation

**🚀 Using Frequency List**

- The problem wants us to return the value of the $$Most \ frequent \ vowel \ + \ Most \ frequent \ consonant$$.
- So we can maintain a **frequency map** of size **26** (as there are 26 alphabets) inorder to store the frequencies.
- We maintain a running `maxVowel` and `maxConso` to track the **most** **frequent ones** for both respectively.
---
**🚶‍♂️Example Walkthrough**

- Let's say for a string = `babc`, this is how the implementation goes :
1. At `b`,

2. At `a`,

3. At `b`,

4. At `c` we end the loop at get the answer,

---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/find-most-frequent-vowel-and-consonant/solutions/7183852/)_

```java
import java.util.*;

public class Solution3541_FindMostFrequentVowelAndConsonant_Approach2 {
    public int maxFreqSum(String s) {
        int[] freq = new int[26];
        int maxVowel = 0, maxConso = 0;
        for (char c : s.toCharArray()) {
            int i = c - 'a';
            freq[i]++;
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
                maxVowel = Math.max(maxVowel, freq[i]);
            else
                maxConso = Math.max(maxConso, freq[i]);
        }
        return maxVowel + maxConso;
    }
}
```

### 💡 Approach 3: Simple & Clean ✨ | 100% Beats 🎵 | Easy Explanation 📘 | Beginner-Friendly 👶 | Efficient  — [`Solution3541_FindMostFrequentVowelAndConsonant_Approach3.java`](./Solution3541_FindMostFrequentVowelAndConsonant_Approach3.java)

#### 📝 Explanation

**Intuition**

This problem asks us to find the sum of the maximum frequency among vowels and the maximum frequency among consonants in a string. We need to separate characters into vowels and consonants, find the highest frequency in each category, then sum these maximum values.

**Approach**

We'll use character categorization with frequency analysis:
1. **Character deduplication**: Use a set to get unique characters and avoid redundant counting
2. **Category separation**: For each unique character, determine if it's a vowel or consonant
3. **Frequency tracking**: Count occurrences of each character in the original string
4. **Maximum detection**: Track the highest frequency within each category separately
5. **Sum calculation**: Add the maximum vowel frequency to the maximum consonant frequency

This approach efficiently processes each unique character once while maintaining separate maximums for the two categories.

**Complexity**

- Time complexity: $$O(n \times k)$$
  Where n is string length and k is the number of unique characters, due to the `count()` operation for each unique character.

- Space complexity: $$O(k)$$
  Where k is the number of unique characters, for storing the character set.

_Explanation source: [original post](https://leetcode.com/problems/find-most-frequent-vowel-and-consonant/solutions/7183835/)_

```java
import java.util.*;

public class Solution3541_FindMostFrequentVowelAndConsonant_Approach3 {
    public int maxFreqSum(String s) {
        Map<Character, Integer> freq = new HashMap<>();
        int con = 0, vow = 0;
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            char ch = entry.getKey();
            int count = entry.getValue();
            if ("aeiou".indexOf(ch) >= 0)
                vow = Math.max(vow, count);
            else
                con = Math.max(con, count);
        }
        return con + vow;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3541_FindMostFrequentVowelAndConsonant_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3541_find_most_frequent_vowel_and_consonant/java/Solution3541_FindMostFrequentVowelAndConsonant_Approach1Test.java)
- [`Solution3541_FindMostFrequentVowelAndConsonant_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3541_find_most_frequent_vowel_and_consonant/java/Solution3541_FindMostFrequentVowelAndConsonant_Approach2Test.java)
- [`Solution3541_FindMostFrequentVowelAndConsonant_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3541_find_most_frequent_vowel_and_consonant/java/Solution3541_FindMostFrequentVowelAndConsonant_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
