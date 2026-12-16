<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3306 — Count of Substrings Containing Every Vowel and K Consonants II

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3306** | 🟡 Medium | Hash Table, String, Sliding Window | [`Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach1.java`](./Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach1.java) · [`Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach2.java`](./Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach2.java) · [`Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3.java`](./Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-of-substrings-containing-every-vowel-and-k-consonants-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `word` and a **non-negative** integer `k`.

Return the total number of substrings of `word` that contain every vowel (`'a'`, `'e'`, `'i'`, `'o'`, and `'u'`) **at least** once and **exactly** `k` consonants.

**Example 1:**

**Input:** word = "aeioqq", k = 1

**Output:** 0

**Explanation:**

There is no substring with every vowel.

**Example 2:**

**Input:** word = "aeiou", k = 0

**Output:** 1

**Explanation:**

The only substring with every vowel and zero consonants is `word[0..4]`, which is `"aeiou"`.

**Example 3:**

**Input:** word = "ieaouqqieaouqq", k = 1

**Output:** 3

**Explanation:**

The substrings with every vowel and one consonant are:

  * `word[0..5]`, which is `"ieaouq"`.
  * `word[6..11]`, which is `"qieaou"`.
  * `word[7..12]`, which is `"ieaouq"`.



**Constraints:**

  * `5 <= word.length <= 2 * 10^5`
  * `word` consists only of lowercase English letters.
  * `0 <= k <= word.length - 5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach1.java`](./Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach1.java)

```java
import java.util.*;

public class Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach1 {

    public long countOfSubstrings(String word, int k) {
        long numValidSubstrings = 0;
        int start = 0;
        int end = 0;
        // keep track of counts of vowels and consonants
        HashMap<Character, Integer> vowelCount = new HashMap<>();
        int consonantCount = 0;

        // compute index of next consonant for all indices
        int[] nextConsonant = new int[word.length()];
        int nextConsonantIndex = word.length();
        for (int i = word.length() - 1; i >= 0; i--) {
            nextConsonant[i] = nextConsonantIndex;
            if (!isVowel(word.charAt(i))) {
                nextConsonantIndex = i;
            }
        }

        // start sliding window
        while (end < word.length()) {
            // insert new letter
            char newLetter = word.charAt(end);

            // update counts
            if (isVowel(newLetter)) {
                vowelCount.put(
                    newLetter,
                    vowelCount.getOrDefault(newLetter, 0) + 1
                );
            } else {
                consonantCount++;
            }

            // shrink window if too many consonants in our window
            while (consonantCount > k) {
                char startLetter = word.charAt(start);
                if (isVowel(startLetter)) {
                    vowelCount.put(
                        startLetter,
                        vowelCount.get(startLetter) - 1
                    );
                    if (vowelCount.get(startLetter) == 0) {
                        vowelCount.remove(startLetter);
                    }
                } else {
                    consonantCount--;
                }
                start++;
            }

            // while we have a valid window, try to shrink it
            while (
                start < word.length() &&
                vowelCount.keySet().size() == 5 &&
                consonantCount == k
            ) {
                // count the current valid substring, as well as valid substrings produced by appending more vowels
                numValidSubstrings += nextConsonant[end] - end;
                char startLetter = word.charAt(start);
                if (isVowel(startLetter)) {
                    vowelCount.put(
                        startLetter,
                        vowelCount.get(startLetter) - 1
                    );
                    if (vowelCount.get(startLetter) == 0) {
                        vowelCount.remove(startLetter);
                    }
                } else {
                    consonantCount--;
                }

                start++;
            }
            end++;
        }

        return numValidSubstrings;
    }

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach2.java`](./Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach2.java)

```java
import java.util.*;

public class Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach2 {

    public long countOfSubstrings(String word, int k) {
        return atLeastK(word, k) - atLeastK(word, k + 1);
    }

    private long atLeastK(String word, int k) {
        long numValidSubstrings = 0;
        int start = 0;
        int end = 0;
        // keep track of counts of vowels and consonants
        HashMap<Character, Integer> vowelCount = new HashMap<>();
        int consonantCount = 0;

        // start sliding window
        while (end < word.length()) {
            // insert new letter
            char newLetter = word.charAt(end);

            // update counts
            if (isVowel(newLetter)) {
                vowelCount.put(
                    newLetter,
                    vowelCount.getOrDefault(newLetter, 0) + 1
                );
            } else {
                consonantCount++;
            }

            // shrink window while we have a valid substring
            while (vowelCount.size() == 5 && consonantCount >= k) {
                numValidSubstrings += word.length() - end;
                char startLetter = word.charAt(start);
                if (isVowel(startLetter)) {
                    vowelCount.put(
                        startLetter,
                        vowelCount.get(startLetter) - 1
                    );
                    if (vowelCount.get(startLetter) == 0) {
                        vowelCount.remove(startLetter);
                    }
                } else {
                    consonantCount--;
                }
                start++;
            }

            end++;
        }

        return numValidSubstrings;
    }

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}
```

### 💡 Approach 3: Beats 100% | Java, C++, C, Python3, C#, JS, TS | Optimized Approach — [`Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3.java`](./Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3.java)

#### 📝 Explanation

---

**🚀 **Beats 100% | Sliding Window + Two Pointers | Optimized Approach**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

We are given a string **word** and an integer **k**.
We need to count the number of substrings that:
✅ Contain **every vowel** at least once (`a, e, i, o, u`).
✅ Have **exactly k consonants**.

---

**🔍 Approach Explanation**

🔹 **Sliding Window + Two Pointers**: We expand the window until conditions are met, then shrink to find all valid substrings efficiently.
🔹 **Frequency Arrays**: Used to track vowels and consonants efficiently.
🔹 **Extra Consonants Handling**: We move `left` when consonants exceed `k`.
🔹 **Counting Extra Left**: To count all substrings ending at `right` efficiently.

---

**⏳ Complexity Analysis**

- **Time Complexity:** `O(N)`, where `N` is the length of `word`.
- **Space Complexity:** `O(1)`, since we use fixed extra space.

---

**📝 Code Implementation**

**🔵 Java Solution**

---

**🟢 C++ Solution**

---

**🟣 Python3 Solution**

---

**🔴 C Solution**

---

**🟠 C# Solution**

---

**🟡 JavaScript Solution**

---

**🟣 TypeScript Solution**

---

**🔼 Please Upvote**

💡 **Let me know if you want further optimizations! 🚀🔥**

---

_Explanation source: [original post](https://leetcode.com/problems/count-of-substrings-containing-every-vowel-and-k-consonants-ii/solutions/6519195/)_

```java
import java.util.*;

public class Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3 {
    public long countOfSubstrings(String word, int k) {
        int[][] frequencies = new int[2][128];
        frequencies[0]['a'] = 1;
        frequencies[0]['e'] = 1;
        frequencies[0]['i'] = 1;
        frequencies[0]['o'] = 1;
        frequencies[0]['u'] = 1;

        long response = 0;
        int currentK = 0, vowels = 0, extraLeft = 0;

        for (int right = 0, left = 0; right < word.length(); right++) {
            char rightChar = word.charAt(right);

            if (frequencies[0][rightChar] == 1) {
                if (++frequencies[1][rightChar] == 1) vowels++;
            } else {
                currentK++;
            }

            while (currentK > k) {
                char leftChar = word.charAt(left);
                if (frequencies[0][leftChar] == 1) {
                    if (--frequencies[1][leftChar] == 0) vowels--;
                } else {
                    currentK--;
                }
                left++;
                extraLeft = 0;
            }

            while (vowels == 5 && currentK == k && left < right && frequencies[0][word.charAt(left)] == 1 && frequencies[1][word.charAt(left)] > 1) {
                extraLeft++;
                frequencies[1][word.charAt(left)]--;
                left++;
            }

            if (currentK == k && vowels == 5) {
                response += (1 + extraLeft);
            }
        }

        return response;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3306_count_of_substrings_containing_every_vowel_and_k_consonants_ii/java/Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach1Test.java)
- [`Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3306_count_of_substrings_containing_every_vowel_and_k_consonants_ii/java/Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach2Test.java)
- [`Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3306_count_of_substrings_containing_every_vowel_and_k_consonants_ii/java/Solution3306_CountOfSubstringsContainingEveryVowelAndKConsonantsIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
