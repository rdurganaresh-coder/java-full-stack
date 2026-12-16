<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2955 — Number of Same-End Substrings

### *Strings · Array, Hash Table, String, Counting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2955** | 🟡 Medium | Array, Hash Table, String, Counting, Prefix Sum | [`Solution2955_NumberOfSameEndSubstrings_Approach1.java`](./Solution2955_NumberOfSameEndSubstrings_Approach1.java) · [`Solution2955_NumberOfSameEndSubstrings_Approach2.java`](./Solution2955_NumberOfSameEndSubstrings_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-same-end-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/number-of-same-end-substrings/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2955_NumberOfSameEndSubstrings_Approach1.java`](./Solution2955_NumberOfSameEndSubstrings_Approach1.java)

```java
import java.util.*;

public class Solution2955_NumberOfSameEndSubstrings_Approach1 {

    public int[] sameEndSubstringCount(String s, int[][] queries) {
        // Map to store each character and its positions in the string 's'
        Map<Character, List<Integer>> charPositionsMap = new HashMap<>();

        // Traverse the string and store the index of each character in the map
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            charPositionsMap.putIfAbsent(c, new ArrayList<>());
            charPositionsMap.get(c).add(i);
        }

        int numQueries = queries.length;
        int[] result = new int[numQueries]; // Array to store the result for each query

        // Process each query
        for (int i = 0; i < numQueries; i++) {
            int leftIndex = queries[i][0];
            int rightIndex = queries[i][1];
            int countSameEndSubstrings = 0;

            // For each unique character in the string, calculate the number of same-end substrings
            for (char c : charPositionsMap.keySet()) {
                List<Integer> positions = charPositionsMap.get(c);

                // Get the number of occurrences of the character within the range [leftIndex, rightIndex]
                int leftBound = findFirstGE(positions, leftIndex);
                int rightBound = findFirstGT(positions, rightIndex);
                int numOccurrences = rightBound - leftBound;

                // Calculate the number of same-end substrings for this character
                countSameEndSubstrings +=
                    (numOccurrences * (numOccurrences + 1)) / 2;
            }

            // Store the result for this query
            result[i] = countSameEndSubstrings;
        }

        return result;
    }

    // Custom binary search to find the first index in 'arr' where element >= 'target'
    private int findFirstGE(List<Integer> arr, int target) {
        int left = 0;
        int right = arr.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr.get(mid) < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    // Custom binary search to find the first index in 'arr' where element > 'target'
    private int findFirstGT(List<Integer> arr, int target) {
        int left = 0;
        int right = arr.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr.get(mid) <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2955_NumberOfSameEndSubstrings_Approach2.java`](./Solution2955_NumberOfSameEndSubstrings_Approach2.java)

```java
import java.util.*;

public class Solution2955_NumberOfSameEndSubstrings_Approach2 {

    public int[] sameEndSubstringCount(String s, int[][] queries) {
        int n = s.length();
        // 2D array to store prefix sum of character frequencies for each character 'a' to 'z'
        int[][] charFreqPrefixSum = new int[26][n];

        // Fill the frequency array
        for (int i = 0; i < n; i++) {
            charFreqPrefixSum[s.charAt(i) - 'a'][i]++;
        }

        // Convert the frequency array into a prefix sum array
        for (int i = 0; i < 26; i++) {
            for (int j = 1; j < n; j++) {
                charFreqPrefixSum[i][j] += charFreqPrefixSum[i][j - 1];
            }
        }

        int[] results = new int[queries.length];

        // Process each query
        for (int i = 0; i < queries.length; i++) {
            int leftIndex = queries[i][0];
            int rightIndex = queries[i][1];
            int countSameEndSubstrings = 0;

            // For each character, calculate the frequency of occurrences within the query range
            for (int charIndex = 0; charIndex < 26; charIndex++) {
                // Calculate frequency within the query range
                int leftFreq = (leftIndex == 0)
                    ? 0
                    : charFreqPrefixSum[charIndex][leftIndex - 1];
                int rightFreq = charFreqPrefixSum[charIndex][rightIndex];
                int frequencyInRange = rightFreq - leftFreq;

                // Calculate the number of same-end substrings for this character
                countSameEndSubstrings +=
                    (frequencyInRange * (frequencyInRange + 1)) / 2;
            }

            results[i] = countSameEndSubstrings;
        }

        return results;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2955_NumberOfSameEndSubstrings_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2955_number_of_same_end_substrings/java/Solution2955_NumberOfSameEndSubstrings_Approach1Test.java)
- [`Solution2955_NumberOfSameEndSubstrings_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2955_number_of_same_end_substrings/java/Solution2955_NumberOfSameEndSubstrings_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
