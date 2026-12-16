<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1062 — Longest Repeating Substring

### *Dynamic Programming · String, Binary Search, Dynamic Programming, Rolling Hash, Suffix Array, Hash Function, Suffix Automaton, Suffix Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1062** | 🟡 Medium | String, Binary Search, Dynamic Programming, Rolling Hash, Suffix Array, Hash Function, Suffix Automaton, Suffix Tree | [`Solution1062_LongestRepeatingSubstring_Approach1.java`](./Solution1062_LongestRepeatingSubstring_Approach1.java) · [`Solution1062_LongestRepeatingSubstring_Approach2.java`](./Solution1062_LongestRepeatingSubstring_Approach2.java) · [`Solution1062_LongestRepeatingSubstring_Approach3.java`](./Solution1062_LongestRepeatingSubstring_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-repeating-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/longest-repeating-substring/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1062_LongestRepeatingSubstring_Approach1.java`](./Solution1062_LongestRepeatingSubstring_Approach1.java)

```java
import java.util.*;

public class Solution1062_LongestRepeatingSubstring_Approach1 {

    public int longestRepeatingSubstring(String s) {
        Set<String> seenSubstrings = new HashSet<>();
        int maxLength = s.length() - 1;

        for (int start = 0; start <= s.length(); start++) {
            int end = start;
            // If the remaining substring is shorter than maxLength,
            // reset the loop
            if (end + maxLength > s.length()) {
                if (--maxLength == 0) break;
                start = -1;
                seenSubstrings.clear();
                continue;
            }
            // Extract substring of length maxLength
            String currentSubstring = s.substring(end, end + maxLength);
            // If the substring is already in the set,
            // it means we've found a repeating substring
            if (!seenSubstrings.add(currentSubstring)) {
                return maxLength;
            }
        }
        return maxLength;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1062_LongestRepeatingSubstring_Approach2.java`](./Solution1062_LongestRepeatingSubstring_Approach2.java)

```java
import java.util.*;

public class Solution1062_LongestRepeatingSubstring_Approach2 {

    public int longestRepeatingSubstring(String s) {
        int length = s.length(), maxLength = 0;
        Set<String> seenSubstrings = new HashSet<>();

        for (int start = 0; start < length; start++) {
            int end = start;
            // Stop if it's not possible to find a longer repeating substring
            if (end + maxLength >= length) {
                return maxLength;
            }
            // Generate substrings of length maxLength + 1
            String currentSubstring = s.substring(end, end + maxLength + 1);
            // If a repeating substring is found, increase maxLength and restart
            if (!seenSubstrings.add(currentSubstring)) {
                start = -1; // Restart search for new length
                seenSubstrings.clear();
                maxLength++;
            }
        }
        return maxLength;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1062_LongestRepeatingSubstring_Approach3.java`](./Solution1062_LongestRepeatingSubstring_Approach3.java)

```java
import java.util.*;

public class Solution1062_LongestRepeatingSubstring_Approach3 {

    public int longestRepeatingSubstring(String s) {
        int length = s.length();
        String[] suffixes = new String[length];

        // Create suffix array
        for (int i = 0; i < length; i++) {
            suffixes[i] = s.substring(i);
        }
        // Sort the suffixes
        Arrays.sort(suffixes);

        int maxLength = 0;
        // Find the longest common prefix between consecutive sorted suffixes
        for (int i = 1; i < length; i++) {
            int j = 0;
            while (
                j < Math.min(suffixes[i].length(), suffixes[i - 1].length()) &&
                suffixes[i].charAt(j) == suffixes[i - 1].charAt(j)
            ) {
                j++;
            }
            maxLength = Math.max(maxLength, j);
        }
        return maxLength;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1062_LongestRepeatingSubstring_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1062_longest_repeating_substring/java/Solution1062_LongestRepeatingSubstring_Approach1Test.java)
- [`Solution1062_LongestRepeatingSubstring_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1062_longest_repeating_substring/java/Solution1062_LongestRepeatingSubstring_Approach2Test.java)
- [`Solution1062_LongestRepeatingSubstring_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1062_longest_repeating_substring/java/Solution1062_LongestRepeatingSubstring_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
