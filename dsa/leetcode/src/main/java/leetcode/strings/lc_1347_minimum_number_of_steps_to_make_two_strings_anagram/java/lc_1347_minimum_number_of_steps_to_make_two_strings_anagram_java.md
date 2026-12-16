<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1347 — Minimum Number of Steps to Make Two Strings Anagram

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1347** | 🟡 Medium | Hash Table, String, Counting | [`Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach1.java`](./Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach1.java) · [`Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach2.java`](./Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-steps-to-make-two-strings-anagram/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings of the same length `s` and `t`. In one step you can choose **any character** of `t` and replace it with **another character**.

Return _the minimum number of steps_ to make `t` an anagram of `s`.

An **Anagram** of a string is a string that contains the same characters with a different (or the same) ordering.

**Example 1:**
    
    
    **Input:** s = "bab", t = "aba"
    **Output:** 1
    **Explanation:** Replace the first 'a' in t with b, t = "bba" which is anagram of s.
    

**Example 2:**
    
    
    **Input:** s = "leetcode", t = "practice"
    **Output:** 5
    **Explanation:** Replace 'p', 'r', 'a', 'i' and 'c' from t with proper characters to make t anagram of s.
    

**Example 3:**
    
    
    **Input:** s = "anagram", t = "mangaar"
    **Output:** 0
    **Explanation:** "anagram" and "mangaar" are anagrams. 
    

**Constraints:**

  * `1 <= s.length <= 5 * 10^4`
  * `s.length == t.length`
  * `s` and `t` consist of lowercase English letters only.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach1.java`](./Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

**The idea is to compare the character counts in both strings to determine the number of steps required to make them anagrams. We can achieve this by counting the occurrences of each character in both strings and then calculating the absolute differences in counts.**

---
**Approach**

**1. Initialize two arrays `count_s` and `count_t` of size 26 to represent the count of each character in the alphabet for both strings `s` and `t`.**

**2. Iterate through each character in string `s` and increment the corresponding count in `count_s`.**

**3. Iterate through each character in string `t` and increment the corresponding count in `count_t`.**

**4. Calculate the absolute differences in counts for each character and sum them up to get the total number of steps.**

**5. Return the total number of steps divided by 2 since each step involves changing one character, and we count each change twice.**

---

**Complexity**

- ## Time complexity:
**$$O(n)$$, where `n` is the length of the input strings `s` and `t`. We iterate through each character in both strings once.**

- ## Space complexity:
**$$O(1)$$, since the size of the arrays `count_s` and `count_t` is constant (26 characters).**

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-steps-to-make-two-strings-anagram/solutions/4555349/)_

```java
import java.util.*;

public class Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach1 {
    public int minSteps(String s, String t) {
        int[] count = new int[26];
        // Storing the difference of frequencies of characters in t and s.
        for (int i = 0; i < s.length(); i++) {
            count[t.charAt(i) - 'a']++;
            count[s.charAt(i) - 'a']--;
        }

        int ans = 0;
        // Adding the difference where string t has more instances than s.
        // Ignoring where t has fewer instances as they are redundant and
        // can be covered by the first case.
        for (int i = 0; i < 26; i++) {
            ans += Math.max(0, count[i]);
        }

        return ans;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach2.java`](./Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach2.java)

```java
import java.util.*;

/*-------------------------------
  Time Complexity: O(n)
  Space Complexity: O(n)
--------------------------------*/  
public class Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach2 {
    public int minSteps(String s, String t) {
        Map<Character, Integer> map1 = new HashMap<>();
        for(char c: s.toCharArray())
            map1.put(c, map1.getOrDefault(c, 0) + 1);

        int res = 0;
        for(char c: t.toCharArray()){
            if(map1.containsKey(c) && map1.get(c) > 0){
                map1.put(c, map1.get(c)-1);
            }
            else{
                res++;
            }
        }    
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1347_minimum_number_of_steps_to_make_two_strings_anagram/java/Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach1Test.java)
- [`Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1347_minimum_number_of_steps_to_make_two_strings_anagram/java/Solution1347_MinimumNumberOfStepsToMakeTwoStringsAnagram_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
