<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #290 — Word Pattern

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#290** | 🟢 Easy | Hash Table, String | [`Solution0290_WordPattern_Approach1.java`](./Solution0290_WordPattern_Approach1.java) · [`Solution0290_WordPattern_Approach2.java`](./Solution0290_WordPattern_Approach2.java) · [`Solution0290_WordPattern_Approach3.java`](./Solution0290_WordPattern_Approach3.java) | [Open Problem](https://leetcode.com/problems/word-pattern/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a `pattern` and a string `s`, find if `s` follows the same pattern.

Here **follow** means a full match, such that there is a bijection between a letter in `pattern` and a **non-empty** word in `s`. Specifically:

  * Each letter in `pattern` maps to **exactly** one unique word in `s`.
  * Each unique word in `s` maps to **exactly** one letter in `pattern`.
  * No two letters map to the same word, and no two words map to the same letter.



**Example 1:**

**Input:** pattern = "abba", s = "dog cat cat dog"

**Output:** true

**Explanation:**

The bijection can be established as:

  * `'a'` maps to `"dog"`.
  * `'b'` maps to `"cat"`.



**Example 2:**

**Input:** pattern = "abba", s = "dog cat cat fish"

**Output:** false

**Example 3:**

**Input:** pattern = "aaaa", s = "dog cat cat dog"

**Output:** false

**Constraints:**

  * `1 <= pattern.length <= 300`
  * `pattern` contains only lower-case English letters.
  * `1 <= s.length <= 3000`
  * `s` contains only lowercase English letters and spaces `' '`.
  * `s` **does not contain** any leading or trailing spaces.
  * All the words in `s` are separated by a **single space**.

---

## ☕ Java Solutions

### 💡 Approach 1: Python 3    ||    2 lines, w/ explanation    ||     T/S:  99%  /  84% — [`Solution0290_WordPattern_Approach1.java`](./Solution0290_WordPattern_Approach1.java)

#### 📝 Explanation

A *bijection* is both *onto* and *one-to-one*. The figure below illustrates:
-

These conditions for bijectivity are satisfied if and only if the following condition is true:
- *The count of domain elements (orange dots), the count of range elements (green dots) and the count of distinct mappings (arrows) are all equal.*

We can count the first two using `len(set())` and the third one by `len(set(zip_longest()))`.

[https://leetcode.com/problems/word-pattern/submissions/1960377510/](https://leetcode.com/problems/word-pattern/submissions/1960377510/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ `len(s)`.

_Explanation source: [original post](https://leetcode.com/problems/word-pattern/solutions/2977027/)_

```java
import java.util.*;

public class Solution0290_WordPattern_Approach1 {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        
        if (pattern.length() != words.length) {
            return false;}

        HashMap<Character, String> charToWord = new HashMap<>();
        HashSet<String> seenWords = new HashSet<>();

        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String w = words[i];

            if (charToWord.containsKey(c)) {
                if (!charToWord.get(c).equals(w)) {
                    return false;}
            } else {
                if (seenWords.contains(w)) {
                    return false;}
                charToWord.put(c, w);
                seenWords.add(w);}}
        return true;
    }
}
```

### 💡 Approach 2: simple solution — [`Solution0290_WordPattern_Approach2.java`](./Solution0290_WordPattern_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to determine if a pattern string follows the same structure as a sequence of space-separated words in a given string s.

Each character in the pattern should uniquely map to a word in s. If a character is repeated in the pattern, it must map to the same word each time. Also, no two different characters can map to the same word

**Approach**

<!-- Describe your approach to solving the problem. -->
Split the input string s by spaces to extract individual words.

 we will Use a hash map to store the mapping from pattern characters to words.

we have to ensure no two characters map to the same word.

Iterate through the pattern and words simultaneously

here we do have two conditions possible:-
---

----
If the current character is already mapped:

Check if the mapped word matches the current word. If not, return false.

---
If the character is not yet mapped:

Check if the current word is already used. If yes, return false.

Otherwise, map the character to the word and mark the word as used.

If all checks pass, return true.
**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/word-pattern/solutions/7150954/)_

```java
import java.util.*;

public class Solution0290_WordPattern_Approach2 {
    public boolean wordPattern(String pattern, String s) {
        HashMap<Character, String> hm = new HashMap<>();
        String arr[] = s.trim().split("\\s+");
        if (pattern.length() != arr.length) return false;
        for (int i = 0; i < pattern.length(); i++) {
            char ch = pattern.charAt(i);
            if (hm.containsKey(ch)) {
                if (!hm.get(ch).equals(arr[i])) {
                    return false;
                }
            }
            else {
                if (hm.containsValue(arr[i])) 
                    return false;

                hm.put(ch, arr[i]);
            }
        }
        return true;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0290_WordPattern_Approach3.java`](./Solution0290_WordPattern_Approach3.java)

```java
import java.util.*;

public class Solution0290_WordPattern_Approach3 {
    public boolean wordPattern(String pattern, String s) {
        String[] sArray = s.split("\s");
        if(sArray.length != pattern.length()) {
            return false;
        }
        
        HashMap<Character,String> charToWord = new HashMap<>();
        HashMap<String,Character> wordToChar = new HashMap<>();
        
        for (int i = 0; i < pattern.length(); i++) {
        
            if(charToWord.containsKey(pattern.charAt(i)) && !charToWord.get(pattern.charAt(i)).equals(sArray[i])) {
                return false;
            }
            
            if(wordToChar.containsKey(sArray[i]) && !wordToChar.get(sArray[i]).equals(pattern.charAt(i))) {
                return false;
            }
            
            charToWord.put(pattern.charAt(i),sArray[i]);
            wordToChar.put(sArray[i],pattern.charAt(i));
        }
        return true;    
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0290_WordPattern_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0290_word_pattern/java/Solution0290_WordPattern_Approach1Test.java)
- [`Solution0290_WordPattern_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0290_word_pattern/java/Solution0290_WordPattern_Approach2Test.java)
- [`Solution0290_WordPattern_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0290_word_pattern/java/Solution0290_WordPattern_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
