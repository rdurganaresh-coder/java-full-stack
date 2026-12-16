<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #500 — Keyboard Row

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#500** | 🟢 Easy | Array, Hash Table, String | [`Solution0500_KeyboardRow.java`](./Solution0500_KeyboardRow.java) | [Open Problem](https://leetcode.com/problems/keyboard-row/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of strings `words`, return _the words that can be typed using letters of the alphabet on only one row of American keyboard like the image below_.

**Note** that the strings are **case-insensitive** , both lowercased and uppercased of the same letter are treated as if they are at the same row.

In the **American keyboard** :

  * the first row consists of the characters `"qwertyuiop"`,
  * the second row consists of the characters `"asdfghjkl"`, and
  * the third row consists of the characters `"zxcvbnm"`.

![](./images/lc_0500_keyboard_row_img1.png)

**Example 1:**

**Input:** words = ["Hello","Alaska","Dad","Peace"]

**Output:** ["Alaska","Dad"]

**Explanation:**

Both `"a"` and `"A"` are in the 2nd row of the American keyboard due to case insensitivity.

**Example 2:**

**Input:** words = ["omk"]

**Output:** []

**Example 3:**

**Input:** words = ["adsdf","sfd"]

**Output:** ["adsdf","sfd"]

**Constraints:**

  * `1 <= words.length <= 20`
  * `1 <= words[i].length <= 100`
  * `words[i]` consists of English letters (both lowercase and uppercase).

---

## ☕ Java Solutions

### 💡 Approach 1: 100 Beats 👏  | Java 🎯 — [`Solution0500_KeyboardRow.java`](./Solution0500_KeyboardRow.java)

#### 📝 Explanation

**Approach**

The function checks if each word can be typed using letters from only one keyboard row by iterating through each word and verifying its characters.
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N⋅M) (where N is the number of words and M is the average length of a word).
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N) (for storing valid words in the ArrayList).
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/keyboard-row/solutions/6351581/)_

```java
import java.util.*;

public class Solution0500_KeyboardRow {
    public String[] findWords(String[] words) {
       ArrayList<String> ans=new ArrayList<>();
       String first = "qwertyuiop";
       String Secound ="asdfghjkl";
       String Third="zxcvbnm";
       for(String i : words){
        if(isinrow(i,first) || isinrow(i,Secound) || isinrow(i,Third))
         ans.add(i);
       } 
       return ans.toArray(new String[0]);
    }
    private boolean isinrow(String s,String row){
      for(char c:s.toCharArray()){
        if(row.indexOf(Character.toLowerCase(c))==-1){
            return false;
        }
      }
      return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0500_KeyboardRowTest.java`](../../../../../../test/java/leetcode/strings/lc_0500_keyboard_row/java/Solution0500_KeyboardRowTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
