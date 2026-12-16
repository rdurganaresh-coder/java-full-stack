<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1032 — Stream of Characters

### *Trees & Tries · Array, String, Design, Trie, Data Stream, Aho–Corasick Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1032** | 🔴 Hard | Array, String, Design, Trie, Data Stream, Aho–Corasick Algorithm | [`Solution1032_StreamOfCharacters.java`](./Solution1032_StreamOfCharacters.java) | [Open Problem](https://leetcode.com/problems/stream-of-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design an algorithm that accepts a stream of characters and checks if a suffix of these characters is a string of a given array of strings `words`.

For example, if `words = ["abc", "xyz"]` and the stream added the four characters (one by one) `'a'`, `'x'`, `'y'`, and `'z'`, your algorithm should detect that the suffix `"xyz"` of the characters `"axyz"` matches `"xyz"` from `words`.

Implement the `StreamChecker` class:

  * `StreamChecker(String[] words)` Initializes the object with the strings array `words`.
  * `boolean query(char letter)` Accepts a new character from the stream and returns `true` if any non-empty suffix from the stream forms a word that is in `words`.



**Example 1:**
    
    
    **Input**
    ["StreamChecker", "query", "query", "query", "query", "query", "query", "query", "query", "query", "query", "query", "query"]
    [[["cd", "f", "kl"]], ["a"], ["b"], ["c"], ["d"], ["e"], ["f"], ["g"], ["h"], ["i"], ["j"], ["k"], ["l"]]
    **Output**
    [null, false, false, false, true, false, true, false, false, false, false, false, true]
    
    **Explanation**
    StreamChecker streamChecker = new StreamChecker(["cd", "f", "kl"]);
    streamChecker.query("a"); // return False
    streamChecker.query("b"); // return False
    streamChecker.query("c"); // return False
    streamChecker.query("d"); // return True, because 'cd' is in the wordlist
    streamChecker.query("e"); // return False
    streamChecker.query("f"); // return True, because 'f' is in the wordlist
    streamChecker.query("g"); // return False
    streamChecker.query("h"); // return False
    streamChecker.query("i"); // return False
    streamChecker.query("j"); // return False
    streamChecker.query("k"); // return False
    streamChecker.query("l"); // return True, because 'kl' is in the wordlist
    

**Constraints:**

  * `1 <= words.length <= 2000`
  * `1 <= words[i].length <= 200`
  * `words[i]` consists of lowercase English letters.
  * `letter` is a lowercase English letter.
  * At most `4 * 10^4` calls will be made to query.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1032_StreamOfCharacters.java`](./Solution1032_StreamOfCharacters.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intution:** We gonna use trie data structure to store the given words for easy searching. So firstly store all the given words in Trie but the catch here is that store every word in **reverse order** because you have to search for prefix every time so u don\'t have to search full trie from starting to just find last few characters.
After filling trie now using query function read the next coming letter and append it to your StringBuilder and check for the current String/stream if it is present in trie or not.
** One more important thing here is that Don\'t just keep adding letters in your StringBuilder....find the **maxLength** from given words array and don\'t let the size of StringBuider increase more than that...otherwise it will give you TLE due to memory out of space problem as StringBuilder will keep growing otherwise.

I hope this helped u in uderstanding this question...Thanks!!

_Explanation source: [original post](https://leetcode.com/problems/stream-of-characters/solutions/1610403/)_

```java
import java.util.*;

public class Solution1032_StreamOfCharacters {
    class StreamChecker {
    
        public StreamChecker(String[] words) {
            
        }
        
        public boolean query(char letter) {
            
        }
    }
    
    /**
     * Your StreamChecker object will be instantiated and called as such:
     * StreamChecker obj = new StreamChecker(words);
     * boolean param_1 = obj.query(letter);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1032_StreamOfCharactersTest.java`](../../../../../../test/java/leetcode/trees/lc_1032_stream_of_characters/java/Solution1032_StreamOfCharactersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
