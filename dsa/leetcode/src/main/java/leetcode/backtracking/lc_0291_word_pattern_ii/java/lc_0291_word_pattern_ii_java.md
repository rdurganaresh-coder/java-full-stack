<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #291 — Word Pattern II

### *Backtracking · Hash Table, String, Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#291** | 🟡 Medium | Hash Table, String, Backtracking | [`Solution0291_WordPatternIi_Approach1.java`](./Solution0291_WordPatternIi_Approach1.java) · [`Solution0291_WordPatternIi_Approach2.java`](./Solution0291_WordPatternIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/word-pattern-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/word-pattern-ii/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0291_WordPatternIi_Approach1.java`](./Solution0291_WordPatternIi_Approach1.java)

```java
import java.util.*;

public class Solution0291_WordPatternIi_Approach1 {
    public boolean wordPatternMatch(String pattern, String s) {
        Map<Character, String> symbolMap = new HashMap<>();
        Set<String> wordSet = new HashSet<>();

        return isMatch(s, 0, pattern, 0, symbolMap, wordSet);
    }

    private boolean isMatch(String s, int sIndex, String pattern, int pIndex, Map<Character, String> symbolMap,
            Set<String> wordSet) {
        // Base case: reached end of pattern
        if (pIndex == pattern.length()) {
            return sIndex == s.length(); // True iff also reached end of s
        }

        // Get current pattern character
        char symbol = pattern.charAt(pIndex);

        // This symbol already has an associated word
        if (symbolMap.containsKey(symbol)) {
            String word = symbolMap.get(symbol);
            // Check if we can use it to match s[sIndex...sIndex + word.length()]
            if (!s.startsWith(word, sIndex)) {
                return false;
            }
            // If it matches continue to match the rest
            return isMatch(s, sIndex + word.length(), pattern, pIndex + 1, symbolMap, wordSet);
        }

        // This symbol does not exist in the map
        for (int k = sIndex + 1; k <= s.length(); k++) {
            String newWord = s.substring(sIndex, k);
            if (wordSet.contains(newWord)) {
                continue;
            }
            // Create or update it
            symbolMap.put(symbol, newWord);
            wordSet.add(newWord);
            // Continue to match the rest
            if (isMatch(s, k, pattern, pIndex + 1, symbolMap, wordSet)) {
                return true;
            }
            // Backtracking
            symbolMap.remove(symbol);
            wordSet.remove(newWord);
        }
        // No mappings were valid
        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0291_WordPatternIi_Approach2.java`](./Solution0291_WordPatternIi_Approach2.java)

```java
import java.util.*;

public class Solution0291_WordPatternIi_Approach2 {
    public boolean wordPatternMatch(String pattern, String s) {
        String[] symbols = new String[26];
        Arrays.fill(symbols, "");
        Set<String> wordSet = new HashSet<>();

        return isMatch(s, 0, pattern, 0, symbols, wordSet);
    }

    private boolean isMatch(String s, int sIndex, String pattern, int pIndex,
            String[] symbols, Set<String> wordSet) {
        // Base case: reached end of pattern
        if (pIndex == pattern.length()) {
            return sIndex == s.length(); // True if and only if also reached end of s
        }

        // Get current pattern character
        char symbol = pattern.charAt(pIndex);

        // This symbol already has an associated word
        if (!symbols[symbol - 'a'].equals("")) {
            String word = symbols[symbol - 'a'];
            // Check if we can use it to match s[sIndex...sIndex + word.length()]
            if (!s.startsWith(word, sIndex)) {
                return false;
            }
            // If it matches continue to match the rest
            return isMatch(s, sIndex + word.length(), pattern, pIndex + 1, symbols, wordSet);
        }

        // Count the number of spots the remaining symbols in the pattern take
        int filledSpots = 0;
        for (int i = pIndex + 1; i < pattern.length(); i++) {
            char p = pattern.charAt(i);
            filledSpots += symbols[p - 'a'].equals("") ? 1 : symbols[p - 'a'].length();
        }

        // This symbol does not have an associated word
        for (int k = sIndex + 1; k <= s.length() - filledSpots; k++) {
            String newWord = s.substring(sIndex, k);
            if (wordSet.contains(newWord))
                continue;
            // Create or update it
            symbols[symbol - 'a'] = newWord;
            wordSet.add(newWord);
            // Continue to match the rest
            if (isMatch(s, k, pattern, pIndex + 1, symbols, wordSet)) {
                return true;
            }
            // Backtracking
            symbols[symbol - 'a'] = "";
            wordSet.remove(newWord);
        }
        // No mappings were valid
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0291_WordPatternIi_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0291_word_pattern_ii/java/Solution0291_WordPatternIi_Approach1Test.java)
- [`Solution0291_WordPatternIi_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0291_word_pattern_ii/java/Solution0291_WordPatternIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
