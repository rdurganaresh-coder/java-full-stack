<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1897 — Redistribute Characters to Make All Strings Equal

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1897** | 🟢 Easy | Hash Table, String, Counting | [`Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1.java`](./Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1.java) · [`Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2.java`](./Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2.java) · [`Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach3.java`](./Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach3.java) | [Open Problem](https://leetcode.com/problems/redistribute-characters-to-make-all-strings-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `words` (**0-indexed**).

In one operation, pick two **distinct** indices `i` and `j`, where `words[i]` is a non-empty string, and move **any** character from `words[i]` to **any** position in `words[j]`.

Return `true` _if you can make**every** string in _`words` _**equal** using **any** number of operations_,_and_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** words = ["abc","aabc","bc"]
    **Output:** true
    **Explanation:** Move the first 'a' in words[1] to the front of words[2],
    to make words[1] = "abc" and words[2] = "abc".
    All the strings are now equal to "abc", so return true.
    

**Example 2:**
    
    
    **Input:** words = ["ab","a"]
    **Output:** false
    **Explanation:** It is impossible to make all the strings equal using the operation.
    

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 100`
  * `words[i]` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1.java`](./Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---
**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem is asking whether it is possible to make all strings in the given array equal by performing specific operations. The operations allow moving characters from one string to another.

**Approach**

<!-- Describe your approach to solving the problem. -->
- First, we check if the length of the array is 1. If it is, all strings are already equal, so we return true.
- Calculate the total character count across all strings.
- If the total character count is not divisible by the number of strings, it is impossible to make them equal, so return false.
- Initialize an array `myMap` to count the occurrences of each character.
- Traverse all strings and update the character count in `myMap`.
- Check if each character count is divisible evenly by the number of strings. If any character count is not divisible, return false.
- If all checks pass, return true.

**Complexity**

- Time complexity: The time complexity is O(N * M), where N is the number of strings and M is the average length of the strings. This is because we traverse each character in each string.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: The space complexity is O(1) since the character count array has a constant size of 26 (assuming lowercase English letters).
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/redistribute-characters-to-make-all-strings-equal/solutions/4476317/)_

```java
import java.util.*;

public class Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1 {
    public boolean makeEqual(String[] words) {
        Map<Character, Integer> counts = new HashMap();
        for (String word : words) {
            for (char c : word.toCharArray()) {
                counts.put(c, counts.getOrDefault(c, 0) + 1);
            }
        }
        
        int n = words.length;
        for (Character c : counts.keySet()) {
            int val = counts.get(c);
            if (val % n != 0) {
                return false;
            }
        }
        
        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2.java`](./Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2.java)

```java
import java.util.*;

public class Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2 {
    public boolean makeEqual(String[] words) {
        int[] counts = new int[26];
        for (String word : words) {
            for (char c : word.toCharArray()) {
                counts[c - 'a']++;
            }
        }
        
        int n = words.length;
        for (int val : counts) {
            if (val % n != 0) {
                return false;
            }
        }
        
        return true;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach3.java`](./Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach3.java)

```java
import java.util.*;

public class Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach3 {
    public boolean makeEqual(String[] words) {
        Map<Character, Integer> map = new HashMap<>();

        for(String s: words){
            for(char c: s.toCharArray()){
                map.put(c, map.getOrDefault(c, 0) + 1);
            }
        }
        int n = words.length;
        for(char c: map.keySet()){
            if(map.get(c) % n != 0)
                return false;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1897_redistribute_characters_to_make_all_strings_equal/java/Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach1Test.java)
- [`Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1897_redistribute_characters_to_make_all_strings_equal/java/Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach2Test.java)
- [`Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1897_redistribute_characters_to_make_all_strings_equal/java/Solution1897_RedistributeCharactersToMakeAllStringsEqual_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
