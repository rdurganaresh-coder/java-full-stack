<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #828 — Count Unique Characters of All Substrings of a Given String

### *Dynamic Programming · Hash Table, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#828** | 🔴 Hard | Hash Table, String, Dynamic Programming | [`Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString.java`](./Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString.java) | [Open Problem](https://leetcode.com/problems/count-unique-characters-of-all-substrings-of-a-given-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Let's define a function `countUniqueChars(s)` that returns the number of unique characters in `s`.

  * For example, calling `countUniqueChars(s)` if `s = "LEETCODE"` then `"L"`, `"T"`, `"C"`, `"O"`, `"D"` are the unique characters since they appear only once in `s`, therefore `countUniqueChars(s) = 5`.



Given a string `s`, return the sum of `countUniqueChars(t)` where `t` is a substring of `s`. The test cases are generated such that the answer fits in a 32-bit integer.

Notice that some substrings can be repeated so in this case you have to count the repeated ones too.

**Example 1:**
    
    
    **Input:** s = "ABC"
    **Output:** 10
    **Explanation:** All possible substrings are: "A","B","C","AB","BC" and "ABC".
    Every substring is composed with only unique letters.
    Sum of lengths of all substrings is 1 + 1 + 1 + 2 + 2 + 3 = 10.
    

**Example 2:**
    
    
    **Input:** s = "ABA"
    **Output:** 8
    **Explanation:** The same as example 1, except countUniqueChars("ABA") = 1.
    

**Example 3:**
    
    
    **Input:** s = "LEETCODE"
    **Output:** 92
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of uppercase English letters only.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString.java`](./Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Foreword**

Quite similar to the question in [2262. Total Appeal of A String](https://leetcode.com/problems/total-appeal-of-a-string/discuss/1996390/),
which I think slightly simpler than this question.
I also suggest you practicing that first.
I have the similar intuition and approach for both questions.
<br>

**Intuition**

Let\'s think about how a character can be found as a unique character.

Think about string `"XAXAXXAX"` and focus on making the second `"A"` a unique character.
We can take `"XA(XAXX)AX"` and between `"()"` is our substring.
We can see here, to make the second "A" counted as a uniq character, we need to:
1. insert `"("` somewhere between the first and second `A`
2. insert `")"` somewhere between the second and third `A`

For step 1 we have `"A(XA"` and `"AX(A"`, 2 possibility.
For step 2 we have `"A)XXA"`, `"AX)XA"` and `"AXX)A"`, 3 possibilities.

So there are in total `2 * 3 = 6` ways to make the second `A` a unique character in a substring.
In other words, there are only 6 substring, in which this `A` contribute 1 point as unique string.

**Instead of** counting all unique characters and struggling with all possible substrings,
we can count for every char in S, how many ways to be found as a unique char.
We count and sum, and it will be out answer.
<br>

**Explanation**

1. `index[26][2]` record last two occurrence index for every upper characters.
2. Initialise all values in `index` to `-1`.
3. Loop on string S, for every character `c`, update its last two occurrence index to `index[c]`.
4. Count when loop. For example, if "A" appears twice at index 3, 6, 9 seperately, we need to count:
    * For the first "A": (6-3) * (3-(-1))"
    * For the second "A": (9-6) * (6-3)"
    * For the third "A": (N-9) * (9-6)"
<br>

**Complexity**

One pass, time complexity `O(N)`.
Space complexity `O(1)`.
<br>

**C++:**

**Java:**

**Python:**

_Explanation source: [original post](https://leetcode.com/problems/count-unique-characters-of-all-substrings-of-a-given-string/solutions/128952/)_

```java
import java.util.*;

public class Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString {
    public int uniqueLetterString(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenStringTest.java`](../../../../../../test/java/leetcode/dp/lc_0828_count_unique_characters_of_all_substrings_of_a_given_string/java/Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
