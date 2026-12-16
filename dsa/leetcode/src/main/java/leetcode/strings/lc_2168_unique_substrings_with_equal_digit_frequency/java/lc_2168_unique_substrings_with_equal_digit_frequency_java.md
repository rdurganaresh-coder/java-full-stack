<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2168 — Unique Substrings With Equal Digit Frequency

### *Strings · Hash Table, String, Rolling Hash, Counting, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2168** | 🟡 Medium | Hash Table, String, Rolling Hash, Counting, Hash Function | [`Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach1.java`](./Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach1.java) · [`Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach2.java`](./Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach2.java) · [`Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach3.java`](./Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach3.java) | [Open Problem](https://leetcode.com/problems/unique-substrings-with-equal-digit-frequency/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/unique-substrings-with-equal-digit-frequency/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach1.java`](./Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach1.java)

```java
import java.util.*;

public class Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach1 {

    public int equalDigitFrequency(String s) {
        int n = s.length();
        // Set to store unique substrings with equal digit frequency
        Set<String> validSubstrings = new HashSet<>();

        // Iterate over each possible starting position of a substring
        for (int start = 0; start < n; start++) {
            // Frequency array for digits 0-9
            int[] digitFrequency = new int[10];

            // Extend the substring from 'start' to different end positions
            for (int end = start; end < n; end++) {
                digitFrequency[s.charAt(end) - '0']++;

                // Variable to store the frequency all digits must match
                int commonFrequency = 0;
                boolean isValid = true;

                for (int i = 0; i < digitFrequency.length; i++) {
                    if (digitFrequency[i] == 0) continue; // Skip digits not in the substring
                    if (commonFrequency == 0) {
                        // First digit found, set commonFrequency
                        commonFrequency = digitFrequency[i];
                    }
                    if (commonFrequency != digitFrequency[i]) {
                        // Mismatch in frequency, mark as invalid
                        isValid = false;
                        break;
                    }
                }

                // If the substring is valid, add it to the set
                if (isValid) {
                    String substring = s.substring(start, end + 1);
                    validSubstrings.add(substring);
                }
            }
        }

        // Return the number of unique valid substrings
        return validSubstrings.size();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach2.java`](./Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach2.java)

```java
import java.util.*;

public class Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach2 {

    public int equalDigitFrequency(String s) {
        int n = s.length();
        int prime = 31; // Prime base for the rolling hash
        long mod = 1000000000L;
        Set<Long> validSubstringHashes = new HashSet<>();

        for (int start = 0; start < n; start++) {
            int[] digitFrequency = new int[10]; // Frequency array for digits 0-9
            int uniqueDigitsCount = 0; // Track number of unique digits in the substring
            long substringHash = 0; // Rolling hash for the current substring
            int maxDigitFrequency = 0; // Maximum frequency of any digit in the substring

            // Extend the substring from 'start' to different end positions
            for (int end = start; end < n; end++) {
                int currentDigit = s.charAt(end) - '0';

                // This digit appears for the first time
                if (digitFrequency[currentDigit] == 0) {
                    uniqueDigitsCount++;
                }

                digitFrequency[currentDigit]++;
                maxDigitFrequency = Math.max(
                    maxDigitFrequency,
                    digitFrequency[currentDigit]
                );

                // Update rolling hash
                substringHash =
                    (prime * substringHash + currentDigit + 1) % mod;

                // Check if all digits in the substring have the same frequency
                if (maxDigitFrequency * uniqueDigitsCount == end - start + 1) {
                    validSubstringHashes.add(substringHash); // Insert unique hash
                }
            }
        }

        return validSubstringHashes.size();
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach3.java`](./Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach3.java)

```java
import java.util.*;

public class Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach3 {

    public int equalDigitFrequency(String s) {
        TrieNode root = new TrieNode(); // Initialize the Trie root
        int totalValidSubstrings = 0;

        // Iterate through all starting indices of substrings
        for (int start = 0; start < s.length(); start++) {
            TrieNode currentNode = root;
            int[] digitFrequency = new int[10];
            int uniqueDigitsCount = 0;
            int maxDigitFrequency = 0;

            // Extend the substring from 'start' to different end positions
            for (int end = start; end < s.length(); end++) {
                int currentDigit = s.charAt(end) - '0';

                // Update digit frequency and unique digits count
                if (digitFrequency[currentDigit]++ == 0) {
                    uniqueDigitsCount++;
                }
                maxDigitFrequency = Math.max(
                    maxDigitFrequency,
                    digitFrequency[currentDigit]
                );

                // Traverse or create a new node in the Trie
                if (currentNode.children[currentDigit] == null) {
                    currentNode.children[currentDigit] = new TrieNode(); // Add new node for the digit
                }
                currentNode = currentNode.children[currentDigit]; // Move to the child node

                // Check if the substring is valid
                if (
                    uniqueDigitsCount * maxDigitFrequency == end - start + 1 &&
                    !currentNode.isVisited
                ) {
                    totalValidSubstrings++; // Increment count of valid substrings
                    currentNode.isVisited = true; // Mark this substring as seen
                }
            }
        }
        return totalValidSubstrings;
    }

    class TrieNode {

        TrieNode[] children = new TrieNode[10]; // For digits 0-9
        boolean isVisited; // Checks if this substring has been counted
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2168_unique_substrings_with_equal_digit_frequency/java/Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach1Test.java)
- [`Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2168_unique_substrings_with_equal_digit_frequency/java/Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach2Test.java)
- [`Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2168_unique_substrings_with_equal_digit_frequency/java/Solution2168_UniqueSubstringsWithEqualDigitFrequency_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
