<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1641 — Count Sorted Vowel Strings

### *Dynamic Programming · Math, Dynamic Programming, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1641** | 🟡 Medium | Math, Dynamic Programming, Combinatorics | [`Solution1641_CountSortedVowelStrings.java`](./Solution1641_CountSortedVowelStrings.java) | [Open Problem](https://leetcode.com/problems/count-sorted-vowel-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _the number of strings of length_`n` _that consist only of vowels (_`a` _,_`e` _,_`i` _,_`o` _,_`u` _) and are**lexicographically sorted**._

A string `s` is **lexicographically sorted** if for all valid `i`, `s[i]` is the same as or comes before `s[i+1]` in the alphabet.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** 5
    **Explanation:** The 5 sorted strings that consist of vowels only are ["a","e","i","o","u"].
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** 15
    **Explanation:** The 15 sorted strings that consist of vowels only are
    ["aa","ae","ai","ao","au","ee","ei","eo","eu","ii","io","iu","oo","ou","uu"].
    Note that "ea" is not a valid string since 'e' comes after 'a' in the alphabet.
    

**Example 3:**
    
    
    **Input:** n = 33
    **Output:** 66045
    

**Constraints:**

  * `1 <= n <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1641_CountSortedVowelStrings.java`](./Solution1641_CountSortedVowelStrings.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

- Here we can observe a pattern to this problem.

- If we observe from last there will be only 1 element which will start with u. Every other element will have the count of previous count + next element count. As example
in n=2, i will be previous i(1) + count of next element, o(2) \u2192 3
in n=3, e will be previous e(4) + count of next element, i(6) \u2192 10

**Approach 01**

1. Using ***5 variables.***
1. Initialize variables a, e, i, o, and u to 1, representing the count of strings ending with each vowel.
2. Iterate from n-1 to 0 using a loop, updating the count for each vowel as follows:
   - Increment the count of strings ending with \'o\' (o += u).
   - Increment the count of strings ending with \'i\' (i += o).
   - Increment the count of strings ending with \'e\' (e += i).
   - Increment the count of strings ending with \'a\' (a += e).
3. After the loop, the sum of counts for all vowels (a+e+i+o+u) represents the total count of strings of length n that consist only of vowels and are lexicographically sorted.

**Complexity**

- Time complexity: The time complexity of this solution is O(n), where algorithm iterates through the loop n times, and each iteration involves constant time operations.

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: The space complexity is O(1) since we use a constant amount of space for variables regardless of the input size.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Approach  02**

1. Using ***Dynamic Programing(dp).***
2. Initialize a vector dp of size 5 (representing the vowels) with all elements set to 1. This vector will store the count of strings ending with each vowel.
3. Iterate n-1 times (since we already have the count for n=1).
4. In each iteration, update the count in the dp vector by summing up the counts of strings ending with each vowel from right to left. This step corresponds to extending the strings by adding one more character.
5. After the iterations, the sum of counts in the dp vector represents the total number of strings of length n that can be formed using vowels.
6. Return the sum as the result.

**Complexity**

- Time complexity: The time complexity of this solution is O(3n) - The algorithm iterates n-1 times, and each iteration involves updating the vector in constant time.

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: The space complexity is O(1) since we use a constant amount of space for variables regardless of the input size.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-sorted-vowel-strings/solutions/2027503/)_

```java
import java.util.*;

public class Solution1641_CountSortedVowelStrings {
    public int countVowelStrings(int n) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1641_CountSortedVowelStringsTest.java`](../../../../../../test/java/leetcode/dp/lc_1641_count_sorted_vowel_strings/java/Solution1641_CountSortedVowelStringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
