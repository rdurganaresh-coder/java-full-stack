<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #859 — Buddy Strings

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#859** | 🟢 Easy | Hash Table, String | [`Solution0859_BuddyStrings.java`](./Solution0859_BuddyStrings.java) | [Open Problem](https://leetcode.com/problems/buddy-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `s` and `goal`, return `true` _if you can swap two letters in_`s` _so the result is equal to_`goal` _, otherwise, return_`false` _._

Swapping letters is defined as taking two indices `i` and `j` (0-indexed) such that `i != j` and swapping the characters at `s[i]` and `s[j]`.

  * For example, swapping at indices `0` and `2` in `"abcd"` results in `"cbad"`.



**Example 1:**
    
    
    **Input:** s = "ab", goal = "ba"
    **Output:** true
    **Explanation:** You can swap s[0] = 'a' and s[1] = 'b' to get "ba", which is equal to goal.
    

**Example 2:**
    
    
    **Input:** s = "ab", goal = "ab"
    **Output:** false
    **Explanation:** The only letters you can swap are s[0] = 'a' and s[1] = 'b', which results in "ba" != goal.
    

**Example 3:**
    
    
    **Input:** s = "aa", goal = "aa"
    **Output:** true
    **Explanation:** You can swap s[0] = 'a' and s[1] = 'a' to get "aa", which is equal to goal.
    

**Constraints:**

  * `1 <= s.length, goal.length <= 2 * 10^4`
  * `s` and `goal` consist of lowercase letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0859_BuddyStrings.java`](./Solution0859_BuddyStrings.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The Intuition is to check if it is possible to swap two characters in string `s` to make it equal to string `goal`. It first handles the case where `s` and `goal` are identical by checking for duplicate characters. If they are not identical, it looks for the first pair of mismatched characters and tries swapping them to achieve equality. The code provides a solution by considering these two scenarios and returns `true` if swapping is successful, otherwise `false`.

**Explanation**

1. First, it checks if `s` is equal to `goal` using the `==` operator. If they are equal, it means the strings are identical.

2. If `s` is equal to `goal`, the code creates a temporary set called `temp` to store the unique characters present in `s`. It does this by converting the string `s` to a set of characters using the `set` constructor.

3. The code then returns the result of the comparison `temp.size() < goal.size()`. This comparison checks if the size of the set `temp` (number of unique characters in `s`) is less than the size of the string `goal`. If it is, it means there are duplicate characters in `s`, and swapping any two of them would result in `s` becoming equal to `goal`. In this case, the function returns `true`; otherwise, it returns `false`.

4. If `s` is not equal to `goal`, the code proceeds to find the indices `i` and `j` such that `s[i]` and `goal[i]` are the first pair of characters that are different from each other when scanning from the left, and `s[j]` and `goal[j]` are the first pair of characters that are different from each other when scanning from the right.
5. The code uses a `while` loop to increment the `i` index from left to right until it finds a mismatch between `s[i]` and `goal[i]`. Similarly, it uses another `while` loop to decrement the `j` index from right to left until it finds a mismatch between `s[j]` and `goal[j]`.
6. After finding the mismatched indices, the code checks if `i` is less than `j`. If it is, it means there is a pair of characters that can be swapped to make `s` equal to `goal`. In this case, the code uses the `swap` function to swap the characters `s[i]` and `s[j]`.

7. Finally, the code checks if `s` is equal to `goal` after the potential swap. If they are equal, it means we have successfully swapped two characters to make `s` equal to `goal`, and the function returns `true`. Otherwise, it returns `false`.

_Explanation source: [original post](https://leetcode.com/problems/buddy-strings/solutions/3710426/)_

```java
import java.util.*;

public class Solution0859_BuddyStrings {
    public boolean buddyStrings(String s, String goal) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0859_BuddyStringsTest.java`](../../../../../../test/java/leetcode/strings/lc_0859_buddy_strings/java/Solution0859_BuddyStringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
