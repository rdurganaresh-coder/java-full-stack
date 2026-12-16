<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1639 — Number of Ways to Form a Target String Given a Dictionary

### *Dynamic Programming · Array, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1639** | 🔴 Hard | Array, String, Dynamic Programming | [`Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach1.java`](./Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach1.java) · [`Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach2.java`](./Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach2.java) · [`Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach3.java`](./Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-form-a-target-string-given-a-dictionary/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a list of strings of the **same length** `words` and a string `target`.

Your task is to form `target` using the given `words` under the following rules:

  * `target` should be formed from left to right.
  * To form the `i^th` character (**0-indexed**) of `target`, you can choose the `k^th` character of the `j^th` string in `words` if `target[i] = words[j][k]`.
  * Once you use the `k^th` character of the `j^th` string of `words`, you **can no longer** use the `x^th` character of any string in `words` where `x <= k`. In other words, all characters to the left of or at index `k` become unusuable for every string.
  * Repeat the process until you form the string `target`.



**Notice** that you can use **multiple characters** from the **same string** in `words` provided the conditions above are met.

Return _the number of ways to form`target` from `words`_. Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** words = ["acca","bbbb","caca"], target = "aba"
    **Output:** 6
    **Explanation:** There are 6 ways to form target.
    "aba" -> index 0 ("_a_ cca"), index 1 ("b _b_ bb"), index 3 ("cac _a_ ")
    "aba" -> index 0 ("_a_ cca"), index 2 ("bb _b_ b"), index 3 ("cac _a_ ")
    "aba" -> index 0 ("_a_ cca"), index 1 ("b _b_ bb"), index 3 ("acc _a_ ")
    "aba" -> index 0 ("_a_ cca"), index 2 ("bb _b_ b"), index 3 ("acc _a_ ")
    "aba" -> index 1 ("c _a_ ca"), index 2 ("bb _b_ b"), index 3 ("acc _a_ ")
    "aba" -> index 1 ("c _a_ ca"), index 2 ("bb _b_ b"), index 3 ("cac _a_ ")
    

**Example 2:**
    
    
    **Input:** words = ["abba","baab"], target = "bab"
    **Output:** 4
    **Explanation:** There are 4 ways to form target.
    "bab" -> index 0 ("_b_ aab"), index 1 ("b _a_ ab"), index 2 ("ab _b_ a")
    "bab" -> index 0 ("_b_ aab"), index 1 ("b _a_ ab"), index 3 ("baa _b_ ")
    "bab" -> index 0 ("_b_ aab"), index 2 ("ba _a_ b"), index 3 ("baa _b_ ")
    "bab" -> index 1 ("a _b_ ba"), index 2 ("ba _a_ b"), index 3 ("baa _b_ ")
    

**Constraints:**

  * `1 <= words.length <= 1000`
  * `1 <= words[i].length <= 1000`
  * All strings in `words` have the same length.
  * `1 <= target.length <= 1000`
  * `words[i]` and `target` contain only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach1.java`](./Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Video Solution (`Aryan Mittal`) - Link in LeetCode Profile**

`Number of Ways to Form a Target String Given a Dictionary` by `Aryan Mittal`

**Approach & Intution**

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-form-a-target-string-given-a-dictionary/solutions/3421540/)_

```java
import java.util.*;

public class Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach1 {

    public int numWays(String[] words, String target) {
        int wordLength = words[0].length();
        int targetLength = target.length();

        // Initialize DP table and frequency table
        int[][] dp = new int[wordLength][targetLength];
        for (int i = 0; i < wordLength; i++) {
            Arrays.fill(dp[i], -1);
        }
        int[][] charFrequency = new int[wordLength][26];

        // Store the frequency of every character at each index in the words
        for (String word : words) {
            for (int j = 0; j < wordLength; j++) {
                int character = word.charAt(j) - 'a';
                charFrequency[j][character]++;
            }
        }

        return (int) getWords(words, target, 0, 0, dp, charFrequency);
    }

    private long getWords(
        String[] words,
        String target,
        int wordsIndex,
        int targetIndex,
        int[][] dp,
        int[][] charFrequency
    ) {
        int MOD = 1000000007;

        // If the target is fully matched
        if (targetIndex == target.length()) return 1;

        // If we have no more columns in the words or not enough columns left to match
        // the target
        if (
            wordsIndex == words[0].length() ||
            words[0].length() - wordsIndex < target.length() - targetIndex
        ) return 0;

        // If already computed, return the stored result
        if (
            dp[wordsIndex][targetIndex] != -1
        ) return dp[wordsIndex][targetIndex];

        long countWays = 0;
        int curPos = target.charAt(targetIndex) - 'a';

        // Don't match any character of the target with the current word column
        countWays += getWords(
            words,
            target,
            wordsIndex + 1,
            targetIndex,
            dp,
            charFrequency
        );

        // Match the current character of the target with the current word column
        countWays +=
            charFrequency[wordsIndex][curPos] *
            getWords(
                words,
                target,
                wordsIndex + 1,
                targetIndex + 1,
                dp,
                charFrequency
            );

        // Store the result in dp and return the answer
        dp[wordsIndex][targetIndex] = (int) (countWays % MOD);

        return dp[wordsIndex][targetIndex];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach2.java`](./Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach2.java)

```java
import java.util.*;

public class Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach2 {

    public int numWays(String[] words, String target) {
        int wordLength = words[0].length();
        int targetLength = target.length();
        final int MOD = 1000000007;

        // Step 1: Calculate frequency of each character at every index in
        // "words".
        int[][] charFrequency = new int[wordLength][26];
        for (String word : words) {
            for (int j = 0; j < wordLength; ++j) {
                charFrequency[j][word.charAt(j) - 'a']++;
            }
        }

        // Step 2: Initialize a DP table.
        long[][] dp = new long[wordLength + 1][targetLength + 1];

        // Base case: There is one way to form an empty target string.
        for (int currWord = 0; currWord <= wordLength; ++currWord) {
            dp[currWord][0] = 1;
        }

        // Step 3: Fill the DP table.
        for (int currWord = 1; currWord <= wordLength; ++currWord) {
            for (int currTarget = 1; currTarget <= targetLength; ++currTarget) {
                // Carry over the previous value (not using this index of
                // "words").
                dp[currWord][currTarget] = dp[currWord - 1][currTarget];

                // Add ways using the current index of "words" if the characters
                // match.
                int curPos = target.charAt(currTarget - 1) - 'a';
                dp[currWord][currTarget] +=
                    (charFrequency[currWord - 1][curPos] *
                        dp[currWord - 1][currTarget - 1]) %
                    MOD;
                dp[currWord][currTarget] %= MOD;
            }
        }

        // Step 4: The result is in dp[wordLength][targetLength].
        return (int) dp[wordLength][targetLength];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach3.java`](./Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach3.java)

```java
import java.util.*;

public class Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach3 {

    public int numWays(String[] words, String target) {
        int wordLength = words[0].length();
        int targetLength = target.length();

        final int MOD = 1_000_000_007;

        //Step 1: Calculate frequency of each character at every index in "words".
        int[][] charFrequency = new int[wordLength][26];
        for (String word : words) {
            for (int j = 0; j < wordLength; j++) {
                charFrequency[j][word.charAt(j) - 'a']++;
            }
        }

        //Step 2: Initialize two DP arrays: prev and curr.
        long[] prevCount = new long[targetLength + 1];
        long[] currCount = new long[targetLength + 1];

        //Base case: There is one way to form an empty target string.
        prevCount[0] = 1;

        //Step 3: Fill the DP arrays.
        for (int currWord = 1; currWord <= wordLength; currWord++) {
            // Copy the previous row into the current row for DP.
            System.arraycopy(prevCount, 0, currCount, 0, currCount.length);
            for (int currTarget = 1; currTarget <= targetLength; currTarget++) {
                // If characters match, add the number of ways.
                int curPos = target.charAt(currTarget - 1) - 'a';
                currCount[currTarget] +=
                    (1L *
                        charFrequency[currWord - 1][curPos] *
                        prevCount[currTarget - 1]) %
                    MOD;
                currCount[currTarget] %= MOD;
            }
            // Move current row to previous row for the next iteration.
            System.arraycopy(currCount, 0, prevCount, 0, prevCount.length);
        }

        //Step 4: The result is in prev[targetLength].
        return (int) prevCount[targetLength];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1639_number_of_ways_to_form_a_target_string_given_a_dictionary/java/Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach1Test.java)
- [`Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1639_number_of_ways_to_form_a_target_string_given_a_dictionary/java/Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach2Test.java)
- [`Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1639_number_of_ways_to_form_a_target_string_given_a_dictionary/java/Solution1639_NumberOfWaysToFormATargetStringGivenADictionary_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
