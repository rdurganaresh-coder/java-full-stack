<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3324 — Find the Sequence of Strings Appeared on the Screen

### *Strings · String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3324** | 🟡 Medium | String, Simulation | [`Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen.java`](./Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen.java) | [Open Problem](https://leetcode.com/problems/find-the-sequence-of-strings-appeared-on-the-screen/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `target`.

Alice is going to type `target` on her computer using a special keyboard that has **only two** keys:

  * Key 1 appends the character `"a"` to the string on the screen.
  * Key 2 changes the **last** character of the string on the screen to its **next** character in the English alphabet. For example, `"c"` changes to `"d"` and `"z"` changes to `"a"`.



**Note** that initially there is an _empty_ string `""` on the screen, so she can **only** press key 1.

Return a list of _all_ strings that appear on the screen as Alice types `target`, in the order they appear, using the **minimum** key presses.

**Example 1:**

**Input:** target = "abc"

**Output:** ["a","aa","ab","aba","abb","abc"]

**Explanation:**

The sequence of key presses done by Alice are:

  * Press key 1, and the string on the screen becomes `"a"`.
  * Press key 1, and the string on the screen becomes `"aa"`.
  * Press key 2, and the string on the screen becomes `"ab"`.
  * Press key 1, and the string on the screen becomes `"aba"`.
  * Press key 2, and the string on the screen becomes `"abb"`.
  * Press key 2, and the string on the screen becomes `"abc"`.



**Example 2:**

**Input:** target = "he"

**Output:** ["a","b","c","d","e","f","g","h","ha","hb","hc","hd","he"]

**Constraints:**

  * `1 <= target.length <= 400`
  * `target` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Find the Sequence of Strings Appeared on the Screen !!! — [`Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen.java`](./Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

**We want to find the minimum key presses required to generate the string t. To achieve this**

- Key 1 is always needed to add new characters (which initially start as \'a\').
- Key 2 is used to incrementally change the last character until it matches the target character at that position.

**Thus, for every character in the target string**

- First, append an \'a\'.
- Then, if necessary, press Key 2 enough times to turn the last \'a\' into the desired character.

**Approach**

1. **Initialization :**
- We start with an empty string s and an empty list v to store the sequence of strings that will appear on the screen.

2. **Loop through each character in t :**
- For each character c in the target string t, we first append an \'a\' (this is the initial character using Key 1) to the string s.

3. **Adjust the last character :**
- Once an \'a\' is added, we check if the last character matches the target character at that position (c). If not, we repeatedly press Key 2 to increment the last character until it matches c.

4. **Save each step :**
- Every time a change is made (whether by adding an \'a\' or by changing it using Key 2), the current string is saved in the list v.

5. **Return the result :**
- Finally, after processing all characters in t, we return the list v, which contains the sequence of strings Alice types.

**Example Walkthrough**

**Let\u2019s walk through the example target = "abc".**

**1. **Initialization**

- s = ""
- v = [  ]

**2. **First character \'a\'**

- Append \'a\' using Key 1: s = "a".
- Save "a": v = ["a"].

**3. Second character \'b\'**

- Append \'a\' using Key 1: s = "aa".
- Save "aa": v = ["a", "aa"].
- Now, change the last \'a\' to \'b\' using Key 2: s = "ab".
- Save "ab": v = ["a", "aa", "ab"].

**4. Third character \'c\'**

- Append \'a\' using Key 1: s = "aba".
- Save "aba": v = ["a", "aa", "ab", "aba"].
- Change the last \'a\' to \'b\' using Key 2: s = "abb".
- Save "abb": v = ["a", "aa", "ab", "aba", "abb"].
- Change the last \'b\' to \'c\' using Key 2: s = "abc".
- Save "abc": v = ["a", "aa", "ab", "aba", "abb", "abc"].

_Explanation source: [original post](https://leetcode.com/problems/find-the-sequence-of-strings-appeared-on-the-screen/solutions/5939790/)_

```java
import java.util.*;

public class Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen {
    public List<String> stringSequence(String target) {
       List<String> list=new ArrayList<>();
       String s="";
       for(int i=0;i<target.length();i++){
        char c=target.charAt(i);
            for(char ch='a';ch<=c;ch++){
                list.add(s+""+ch);
            }
            s=s+""+c;
        }
        return list;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3324_FindTheSequenceOfStringsAppearedOnTheScreenTest.java`](../../../../../../test/java/leetcode/strings/lc_3324_find_the_sequence_of_strings_appeared_on_the_screen/java/Solution3324_FindTheSequenceOfStringsAppearedOnTheScreenTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
