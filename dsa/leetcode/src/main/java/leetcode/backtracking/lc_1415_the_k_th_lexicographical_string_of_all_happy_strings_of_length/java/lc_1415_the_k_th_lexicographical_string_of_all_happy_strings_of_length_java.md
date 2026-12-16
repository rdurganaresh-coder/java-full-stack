<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #1415 — The k-th Lexicographical String of All Happy Strings of Length n

### *Backtracking · String, Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1415** | 🟡 Medium | String, Backtracking | [`Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach1.java`](./Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach1.java) · [`Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach2.java`](./Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach2.java) · [`Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3.java`](./Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3.java) | [Open Problem](https://leetcode.com/problems/the-k-th-lexicographical-string-of-all-happy-strings-of-length-n/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **happy string** is a string that:

  * consists only of letters of the set `['a', 'b', 'c']`.
  * `s[i] != s[i + 1]` for all values of `i` from `1` to `s.length - 1` (string is 1-indexed).



For example, strings **"abc", "ac", "b"** and **"abcbabcbcb"** are all happy strings and strings **"aa", "baa"** and **"ababbc"** are not happy strings.

Given two integers `n` and `k`, consider a list of all happy strings of length `n` sorted in lexicographical order.

Return _the kth string_ of this list or return an **empty string** if there are less than `k` happy strings of length `n`.

**Example 1:**
    
    
    **Input:** n = 1, k = 3
    **Output:** "c"
    **Explanation:** The list ["a", "b", "c"] contains all happy strings of length 1. The third string is "c".
    

**Example 2:**
    
    
    **Input:** n = 1, k = 4
    **Output:** ""
    **Explanation:** There are only 3 happy strings of length 1.
    

**Example 3:**
    
    
    **Input:** n = 3, k = 9
    **Output:** "cab"
    **Explanation:** There are 12 different happy string of length 3 ["aba", "abc", "aca", "acb", "bab", "bac", "bca", "bcb", "cab", "cac", "cba", "cbc"]. You will find the 9^th string = "cab"
    

**Constraints:**

  * `1 <= n <= 10`
  * `1 <= k <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach1.java`](./Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Youtube**

---

**🚀 **🚀 Beats 100% | Algorithm: Depth-First Search (DFS) for K-th Happy String | Explanation with Video 🔍**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

A **Happy String** consists of letters from the set `['a', 'b', 'c']` and must not contain consecutive identical characters. Given two integers `n` and `k`, the task is to return the k-th lexicographically smallest happy string of length `n`. If no such string exists, return an empty string.

---

**Approach Overview (Algorithm: Depth-First Search (DFS))**

The solution uses **DFS (Depth-First Search)** to generate all possible happy strings and return the k-th smallest:

1. **DFS Traversal:** Explore all combinations of happy strings recursively.
2. **Lexicographical Order:** The search starts from `'a'`, `'b'`, and `'c'` to ensure order.
3. **String Construction:** The search avoids consecutive same characters.
4. **Efficient Search Pruning:** The count of valid strings at each step is calculated using powers of 2. Pruning is done based on the remaining `k`.

DFS is preferred over backtracking as it eliminates unnecessary exploration by counting valid strings at each level.

---

**📝 Code Implementations**

---

**🔵 Java Solution**

---

**🟢 C++ Solution**

---

**🟣 Python Solution**

---

**🟡 C Solution**

---

**🔴 JavaScript Solution**

---

**⚡ Complexity Analysis**

- **Time Complexity:** `O(3^n)` — Without pruning, all combinations would be generated. However, pruning reduces the effective search.
- **Space Complexity:** `O(n)` — Space is used by the recursion stack and the prefix string.

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/the-k-th-lexicographical-string-of-all-happy-strings-of-length-n/solutions/6440413/)_

```java
import java.util.*;

public class Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach1 {

    List<String> happyStrings = new ArrayList<>();

    public String getHappyString(int n, int k) {
        String currentString = "";
        // Generate all happy strings of length n
        generateHappyStrings(n, currentString);

        // Check if there are at least k happy strings
        if (happyStrings.size() < k) return "";

        return happyStrings.get(k - 1);
    }

    protected void generateHappyStrings(int n, String currentString) {
        // If the current string has reached the desired length, add it to the
        // list
        if (currentString.length() == n) {
            happyStrings.add(currentString);
            return;
        }

        // Try adding each character ('a', 'b', 'c') to the current string
        for (char currentChar = 'a'; currentChar <= 'c'; currentChar++) {
            // Skip if the current character is the same as the last character
            if (
                currentString.length() > 0 &&
                currentString.charAt(currentString.length() - 1) == currentChar
            ) continue;

            // Recursively generate the next character
            generateHappyStrings(n, currentString + currentChar);
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach2.java`](./Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach2.java)

```java
import java.util.*;

public class Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach2 {

    private void generateHappyStrings(
        int n,
        int k,
        StringBuilder currentString,
        int[] indexInSortedList,
        String[] result
    ) {
        // If the current string has reached the desired length
        if (currentString.length() == n) {
            indexInSortedList[0]++; // Increment the count of generated strings

            // If this is the k-th string, store it in the result
            if (indexInSortedList[0] == k) result[0] = currentString.toString();
            return;
        }

        // Try adding each character ('a', 'b', 'c') to the current string
        for (char currentChar = 'a'; currentChar <= 'c'; currentChar++) {
            // Skip if the current character is the same as the last one
            if (
                currentString.length() > 0 &&
                currentString.charAt(currentString.length() - 1) == currentChar
            ) continue;

            currentString.append(currentChar);

            // Recursively generate the next character
            generateHappyStrings(
                n,
                k,
                currentString,
                indexInSortedList,
                result
            );

            // If the result is found, stop further processing
            if (result[0] != null) return;

            // Backtrack by removing the last character
            currentString.deleteCharAt(currentString.length() - 1);
        }
    }

    public String getHappyString(int n, int k) {
        StringBuilder currentString = new StringBuilder();
        String[] result = new String[1];
        int[] indexInSortedList = new int[1];

        // Generate happy strings and track the k-th string
        generateHappyStrings(n, k, currentString, indexInSortedList, result);
        return result[0] == null ? "" : result[0];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3.java`](./Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3.java)

```java
import java.util.*;

public class Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3 {

    public String getHappyString(int n, int k) {
        Stack<String> stringsStack = new Stack<>();
        int indexInSortedList = 0;
        stringsStack.push(""); // Start with an empty string

        while (stringsStack.size() > 0) {
            String currentString = stringsStack.pop();

            // If we have built a string of length n, count it
            if (currentString.length() == n) {
                indexInSortedList++;
                // If we reach the k-th happy string, return it
                if (indexInSortedList == k) {
                    return currentString;
                }
                continue;
            }

            // Expand the current string by adding 'a', 'b', or 'c'
            // Ensuring lexicographic order by pushing in reverse
            for (char currentChar = 'c'; currentChar >= 'a'; currentChar--) {
                // Avoid consecutive identical characters
                if (
                    currentString.length() == 0 ||
                    currentString.charAt(currentString.length() - 1) !=
                    currentChar
                ) {
                    stringsStack.push(currentString + currentChar);
                }
            }
        }
        return "";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1415_the_k_th_lexicographical_string_of_all_happy_strings_of_length/java/Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach1Test.java)
- [`Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1415_the_k_th_lexicographical_string_of_all_happy_strings_of_length/java/Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach2Test.java)
- [`Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1415_the_k_th_lexicographical_string_of_all_happy_strings_of_length/java/Solution1415_TheKThLexicographicalStringOfAllHappyStringsOfLengthN_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
