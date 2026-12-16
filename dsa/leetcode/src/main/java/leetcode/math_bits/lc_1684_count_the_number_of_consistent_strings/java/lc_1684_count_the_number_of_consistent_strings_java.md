<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1684 — Count the Number of Consistent Strings

### *Bit Manipulation & Math · Array, Hash Table, String, Bit Manipulation, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1684** | 🟢 Easy | Array, Hash Table, String, Bit Manipulation, Counting | [`Solution1684_CountTheNumberOfConsistentStrings_Approach1.java`](./Solution1684_CountTheNumberOfConsistentStrings_Approach1.java) · [`Solution1684_CountTheNumberOfConsistentStrings_Approach2.java`](./Solution1684_CountTheNumberOfConsistentStrings_Approach2.java) · [`Solution1684_CountTheNumberOfConsistentStrings_Approach3.java`](./Solution1684_CountTheNumberOfConsistentStrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-consistent-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `allowed` consisting of **distinct** characters and an array of strings `words`. A string is **consistent** if all characters in the string appear in the string `allowed`.

Return _the number of**consistent** strings in the array _`words`.

**Example 1:**
    
    
    **Input:** allowed = "ab", words = ["ad","bd","aaab","baa","badab"]
    **Output:** 2
    **Explanation:** Strings "aaab" and "baa" are consistent since they only contain characters 'a' and 'b'.
    

**Example 2:**
    
    
    **Input:** allowed = "abc", words = ["a","b","c","ab","ac","bc","abc"]
    **Output:** 7
    **Explanation:** All strings are consistent.
    

**Example 3:**
    
    
    **Input:** allowed = "cad", words = ["cc","acd","b","ba","bac","bad","ac","d"]
    **Output:** 4
    **Explanation:** Strings "cc", "acd", "ac", and "d" are consistent.
    

**Constraints:**

  * `1 <= words.length <= 10^4`
  * `1 <= allowed.length <=^ 26`
  * `1 <= words[i].length <= 10`
  * The characters in `allowed` are **distinct**.
  * `words[i]` and `allowed` contain only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1684_CountTheNumberOfConsistentStrings_Approach1.java`](./Solution1684_CountTheNumberOfConsistentStrings_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The core of the problem is to fnd out if ``all the characters of each words string is present inside the allowed string.``

We can either use`` set to store the allowed string characters or either we can directly use int arr (len(26)) to directly populate the specific character location of the allowed string.``

**1st method:(int arr[])**

Time_complexity:O((words.length*(lengthiest string in words).length)
Space complexity:O(26)

**Mapping String in int array**
In this Approach we simply construct a int or **boolean array ,of length 26** and populate the location of each character in the order ``(A-0)->(Z-26)`` This can be achieved using ``(-\'a\')`` this will subtract 97 from its original value and return the ans;

**Checking the Occurence of elements in the  int array**
thus after storing the location of every letter in the arr we shall check in the words array whether every word string contains the characters from the characters mapped from the previous arr:

``if yes count is incremented.
if no count is not incremented.``

And Hence the result is Obtained..

**2nd Method:(HashSet)->Java**

In this method we just have to repeat the above prcess but this time store it in a Hashset instead of an int array.

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-consistent-strings/solutions/5773718/)_

```java
import java.util.*;

public class Solution1684_CountTheNumberOfConsistentStrings_Approach1 {

    public int countConsistentStrings(String allowed, String[] words) {
        int consistentCount = 0;

        // Iterate through each word in the words array
        for (String word : words) {
            boolean isWordConsistent = true;

            // Check each character in the current word
            for (int i = 0; i < word.length(); i++) {
                char currentChar = word.charAt(i);
                boolean isCharAllowed = false;

                // Check if the current character is in the allowed string
                for (int j = 0; j < allowed.length(); j++) {
                    if (allowed.charAt(j) == currentChar) {
                        isCharAllowed = true;
                        break; // Character found, no need to continue searching
                    }
                }

                // If the character is not allowed, mark the word as inconsistent
                if (!isCharAllowed) {
                    isWordConsistent = false;
                    break; // No need to check remaining characters
                }
            }

            // If the word is consistent, increment the count
            if (isWordConsistent) {
                consistentCount++;
            }
        }

        return consistentCount;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1684_CountTheNumberOfConsistentStrings_Approach2.java`](./Solution1684_CountTheNumberOfConsistentStrings_Approach2.java)

```java
import java.util.*;

public class Solution1684_CountTheNumberOfConsistentStrings_Approach2 {

    public int countConsistentStrings(String allowed, String[] words) {
        // Create a boolean array to mark which characters are allowed
        boolean[] isAllowed = new boolean[26];

        // Mark all characters in 'allowed' as true in the isAllowed array
        for (int i = 0; i < allowed.length(); i++) {
            isAllowed[allowed.charAt(i) - 'a'] = true;
        }

        int consistentCount = 0;

        // Iterate through each word in the words array
        for (String word : words) {
            boolean isConsistent = true;

            // Check each character of the current word
            for (int i = 0; i < word.length(); i++) {
                // If any character is not allowed, mark as inconsistent and break
                if (!isAllowed[word.charAt(i) - 'a']) {
                    isConsistent = false;
                    break;
                }
            }

            // If the word is consistent, increment the count
            if (isConsistent) {
                consistentCount++;
            }
        }

        return consistentCount;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1684_CountTheNumberOfConsistentStrings_Approach3.java`](./Solution1684_CountTheNumberOfConsistentStrings_Approach3.java)

```java
import java.util.*;

public class Solution1684_CountTheNumberOfConsistentStrings_Approach3 {

    public int countConsistentStrings(String allowed, String[] words) {
        // Create a set to store the allowed characters
        Set<Character> allowedChars = new HashSet<>();

        // Populate the set with characters from the 'allowed' string
        for (int i = 0; i < allowed.length(); i++) {
            allowedChars.add(allowed.charAt(i));
        }

        int consistentCount = 0;

        // Iterate through each word in the 'words' array
        for (String word : words) {
            boolean isConsistent = true;

            // Check each character of the current word
            for (int i = 0; i < word.length(); i++) {
                char currentChar = word.charAt(i);

                // If the character is not in the allowedChars set, mark as inconsistent and break
                if (!allowedChars.contains(currentChar)) {
                    isConsistent = false;
                    break;
                }
            }

            // If the word is consistent, increment the count
            if (isConsistent) {
                consistentCount++;
            }
        }

        // Return the total count of consistent strings
        return consistentCount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1684_CountTheNumberOfConsistentStrings_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1684_count_the_number_of_consistent_strings/java/Solution1684_CountTheNumberOfConsistentStrings_Approach1Test.java)
- [`Solution1684_CountTheNumberOfConsistentStrings_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1684_count_the_number_of_consistent_strings/java/Solution1684_CountTheNumberOfConsistentStrings_Approach2Test.java)
- [`Solution1684_CountTheNumberOfConsistentStrings_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1684_count_the_number_of_consistent_strings/java/Solution1684_CountTheNumberOfConsistentStrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
