<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #890 — Find and Replace Pattern

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#890** | 🟡 Medium | Array, Hash Table, String | [`Solution0890_FindAndReplacePattern.java`](./Solution0890_FindAndReplacePattern.java) | [Open Problem](https://leetcode.com/problems/find-and-replace-pattern/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a list of strings `words` and a string `pattern`, return _a list of_ `words[i]` _that match_ `pattern`. You may return the answer in **any order**.

A word matches the pattern if there exists a permutation of letters `p` so that after replacing every letter `x` in the pattern with `p(x)`, we get the desired word.

Recall that a permutation of letters is a bijection from letters to letters: every letter maps to another letter, and no two letters map to the same letter.

**Example 1:**
    
    
    **Input:** words = ["abc","deq","mee","aqq","dkd","ccc"], pattern = "abb"
    **Output:** ["mee","aqq"]
    **Explanation:** "mee" matches the pattern because there is a permutation {a -> m, b -> e, ...}. 
    "ccc" does not match the pattern because {a -> c, b -> c, ...} is not a permutation, since a and b map to the same letter.
    

**Example 2:**
    
    
    **Input:** words = ["a","b","c"], pattern = "a"
    **Output:** ["a","b","c"]
    

**Constraints:**

  * `1 <= pattern.length <= 20`
  * `1 <= words.length <= 50`
  * `words[i].length == pattern.length`
  * `pattern` and `words[i]` are lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0890_FindAndReplacePattern.java`](./Solution0890_FindAndReplacePattern.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

Right away, we can realize that if we can remap characters in an attempt to match the pattern, it doesn\'t actually matter which characters map to other characters, just that the locations are consistent.

At this point, then, the goal is to make the comparison as easy as possible. To do that, we can reimagine the words as an alphabetic sequence, where the first new character we come across is always **masked** to **"a"**, the second to **"b"**, and so on. If we apply this same process to the **pattern** first, then it should be much easier to compare the words to the **pattern**.

First, we can define a helper function to **translate** characters for us. We\'ll have to create a **map** or **array** structure (**codex**) to keep track of the character mapping for a given word. The **translate** function will then check to see if the character has already been mapped, and if so, **return** its mapped value. If not, it assigns it the next unused alphabetic value.

We can then easily **translate** the **pattern** into a **cipher** mask which we can then **compare** to each **word** in **words** using another helper function. The **compare** function will clear the **codex** for each **word**, then we can compare each character of **word** to the corresponding character in **cipher**. If at any time we fail to match, we can quickly **return** out of the comparison and continue with the next **word**. If the translated **word** fully matches **cipher**, it can be added to our answer array (**ans**).

Then we can **return ans** once we\'re done.

 - _**Time Complexity: O(N * M)** where **N** is the length of words and **M** is the length of each **word**/**pattern**_
 - _**Space Complexity: O(M)** for the **codex**_
    - _or **O(N + M)** if you count the space of the output (**ans**)_

---

**Javascript Code**

The best result for the code below is **76ms / 38.3MB** (beats 94% / 100%).

---

**Python Code**

The best result for the code below is **28ms / 14.1MB** (beats 85% / 95%).

---

**Java Code**

The best result for the code below is **1ms / 38.5MB** (beats 91% / 97%).

---

**C++ Code**

The best result for the code below is **0ms / 8.0MB** (beats 100% / 88%).
```c++
class Solution {
public:
    vector<string> findAndReplacePattern(vector<string>& words, string pattern) {
        ans.resize(0);
        codex.clear();
        cipher = pattern;
        for (int i = 0; i < pattern.size(); i++)
            cipher[i] = translate(cipher[i]);
        for (auto& word : words) compare(word);
        return ans;
    }
private:
    vector<string> ans;
    unordered_map<char, char> codex;
    string cipher;
    char translate(char& c) {
        if (codex.find(c) == codex.end())
            codex[c] = (char)(97 + codex.size());
        return codex[c];
    }
    void compare(string& word) {
        codex.clear();
        for (int i = 0; i < word.length(); i++)
            if (translate(word[i]) != cipher[i]) return;
        ans.push_back(word);
    }
};

_Explanation source: [original post](https://leetcode.com/problems/find-and-replace-pattern/solutions/1221188/)_

```java
import java.util.*;

public class Solution0890_FindAndReplacePattern {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0890_FindAndReplacePatternTest.java`](../../../../../../test/java/leetcode/strings/lc_0890_find_and_replace_pattern/java/Solution0890_FindAndReplacePatternTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
