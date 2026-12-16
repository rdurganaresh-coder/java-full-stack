<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #320 — Generalized Abbreviation

### *Backtracking · String, Backtracking, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#320** | 🟡 Medium | String, Backtracking, Bit Manipulation | [`Solution0320_GeneralizedAbbreviation_Approach1.java`](./Solution0320_GeneralizedAbbreviation_Approach1.java) · [`Solution0320_GeneralizedAbbreviation_Approach2.java`](./Solution0320_GeneralizedAbbreviation_Approach2.java) | [Open Problem](https://leetcode.com/problems/generalized-abbreviation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/generalized-abbreviation/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0320_GeneralizedAbbreviation_Approach1.java`](./Solution0320_GeneralizedAbbreviation_Approach1.java)

```java
import java.util.*;

public class Solution0320_GeneralizedAbbreviation_Approach1 {

    private void storeAbbreviations(
        List<String> abbreviations,
        String word,
        StringBuilder currWord,
        int index,
        int abbreviatedCount
    ) {
        if (index == word.length()) {
            // If the length of the last abbreviated substring is 0, add an empty string.
            if (abbreviatedCount > 0) {
                currWord.append(abbreviatedCount);
            }
            abbreviations.add(currWord.toString());
            return;
        }
        int currWordLength = currWord.length();
        // Option 1: Keep the current character.
        if (abbreviatedCount > 0) {
            currWord.append(abbreviatedCount);
        }
        currWord.append(word.charAt(index));
        storeAbbreviations(abbreviations, word, currWord, index + 1, 0);
        currWord.setLength(currWordLength); // Backtrack
        // Option 2: Abbreviate the current character.
        storeAbbreviations(
            abbreviations,
            word,
            currWord,
            index + 1,
            abbreviatedCount + 1
        );
    }

    public List<String> generateAbbreviations(String word) {
        List<String> abbreviations = new ArrayList<>();
        storeAbbreviations(abbreviations, word, new StringBuilder(), 0, 0);
        return abbreviations;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0320_GeneralizedAbbreviation_Approach2.java`](./Solution0320_GeneralizedAbbreviation_Approach2.java)

```java
import java.util.*;

public class Solution0320_GeneralizedAbbreviation_Approach2 {

    public List<String> generateAbbreviations(String word) {
        int N = word.length();
        List<String> abbreviations = new ArrayList<>();

        for (int mask = 0; mask < (1 << N); mask++) {
            StringBuilder currWord = new StringBuilder();
            int abbreviatedCount = 0;

            for (int index = 0; index < N; index++) {
                // If the bit at position index is 1, increment the abbreviated substring.
                if ((mask & (1 << index)) != 0) {
                    abbreviatedCount++;
                } else {
                    // Append the last substring and then the current character.
                    if (abbreviatedCount > 0) {
                        currWord.append(abbreviatedCount);
                        abbreviatedCount = 0;
                    }
                    currWord.append(word.charAt(index));
                }
            }

            if (abbreviatedCount > 0) {
                currWord.append(abbreviatedCount);
            }
            abbreviations.add(currWord.toString());
        }

        return abbreviations;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0320_GeneralizedAbbreviation_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0320_generalized_abbreviation/java/Solution0320_GeneralizedAbbreviation_Approach1Test.java)
- [`Solution0320_GeneralizedAbbreviation_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0320_generalized_abbreviation/java/Solution0320_GeneralizedAbbreviation_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
