<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #676 — Implement Magic Dictionary

### *Trees & Tries · Hash Table, String, Depth-First Search, Design, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#676** | 🟡 Medium | Hash Table, String, Depth-First Search, Design, Trie | [`Solution0676_ImplementMagicDictionary.java`](./Solution0676_ImplementMagicDictionary.java) | [Open Problem](https://leetcode.com/problems/implement-magic-dictionary/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design a data structure that is initialized with a list of **different** words. Provided a string, you should determine if you can change exactly one character in this string to match any word in the data structure.

Implement the `MagicDictionary` class:

  * `MagicDictionary()` Initializes the object.
  * `void buildDict(String[] dictionary)` Sets the data structure with an array of distinct strings `dictionary`.
  * `bool search(String searchWord)` Returns `true` if you can change **exactly one character** in `searchWord` to match any string in the data structure, otherwise returns `false`.



**Example 1:**
    
    
    **Input**
    ["MagicDictionary", "buildDict", "search", "search", "search", "search"]
    [[], [["hello", "leetcode"]], ["hello"], ["hhllo"], ["hell"], ["leetcoded"]]
    **Output**
    [null, null, false, true, false, false]
    
    **Explanation**
    MagicDictionary magicDictionary = new MagicDictionary();
    magicDictionary.buildDict(["hello", "leetcode"]);
    magicDictionary.search("hello"); // return False
    magicDictionary.search("hhllo"); // We can change the second 'h' to 'e' to match "hello" so we return True
    magicDictionary.search("hell"); // return False
    magicDictionary.search("leetcoded"); // return False
    

**Constraints:**

  * `1 <= dictionary.length <= 100`
  * `1 <= dictionary[i].length <= 100`
  * `dictionary[i]` consists of only lower-case English letters.
  * All the strings in `dictionary` are **distinct**.
  * `1 <= searchWord.length <= 100`
  * `searchWord` consists of only lower-case English letters.
  * `buildDict` will be called only once before `search`.
  * At most `100` calls will be made to `search`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0676_ImplementMagicDictionary.java`](./Solution0676_ImplementMagicDictionary.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Below is my accepted java code.
First build a trie tree, and in search(String word) function, we just edit every character from 'a' to 'z' and search the new string.
 (This process is like "word ladder")

`

_Explanation source: [original post](https://leetcode.com/problems/implement-magic-dictionary/solutions/107453/)_

```java
import java.util.*;

public class Solution0676_ImplementMagicDictionary {
    class MagicDictionary {
    
        public MagicDictionary() {
            
        }
        
        public void buildDict(String[] dictionary) {
            
        }
        
        public boolean search(String searchWord) {
            
        }
    }
    
    /**
     * Your MagicDictionary object will be instantiated and called as such:
     * MagicDictionary obj = new MagicDictionary();
     * obj.buildDict(dictionary);
     * boolean param_2 = obj.search(searchWord);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0676_ImplementMagicDictionaryTest.java`](../../../../../../test/java/leetcode/trees/lc_0676_implement_magic_dictionary/java/Solution0676_ImplementMagicDictionaryTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
