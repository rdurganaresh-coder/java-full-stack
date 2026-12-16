<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1181 — Before and After Puzzle

### *Strings · Array, Hash Table, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1181** | 🟡 Medium | Array, Hash Table, String, Sorting | [`Solution1181_BeforeAndAfterPuzzle.java`](./Solution1181_BeforeAndAfterPuzzle.java) | [Open Problem](https://leetcode.com/problems/before-and-after-puzzle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/before-and-after-puzzle/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1181_BeforeAndAfterPuzzle.java`](./Solution1181_BeforeAndAfterPuzzle.java)

```java
import java.util.*;

public class Solution1181_BeforeAndAfterPuzzle {

    public List<String> beforeAndAfterPuzzles(String[] phrases) {
        int n = phrases.length;
        String[][] sp = new String[n][2];
        for (int i = 0; i < n; i++) {
            String[] words = phrases[i].split(" ");
            sp[i][0] = words[0];
            sp[i][1] = words[words.length - 1];
        }

        Set<String> m = new HashSet<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) continue;
                if (sp[i][0].equals(sp[j][1])) {
                    String combined =
                        phrases[j] + phrases[i].substring(sp[i][0].length());
                    m.add(combined);
                }
            }
        }

        List<String> ret = new ArrayList<>(m);
        Collections.sort(ret);
        return ret;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1181_BeforeAndAfterPuzzleTest.java`](../../../../../../test/java/leetcode/strings/lc_1181_before_and_after_puzzle/java/Solution1181_BeforeAndAfterPuzzleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
