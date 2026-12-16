<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1910 — Remove All Occurrences of a Substring

### *Stacks & Queues · String, Stack, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1910** | 🟡 Medium | String, Stack, Simulation | [`Solution1910_RemoveAllOccurrencesOfASubstring_Approach1.java`](./Solution1910_RemoveAllOccurrencesOfASubstring_Approach1.java) · [`Solution1910_RemoveAllOccurrencesOfASubstring_Approach2.java`](./Solution1910_RemoveAllOccurrencesOfASubstring_Approach2.java) · [`Solution1910_RemoveAllOccurrencesOfASubstring_Approach3.java`](./Solution1910_RemoveAllOccurrencesOfASubstring_Approach3.java) | [Open Problem](https://leetcode.com/problems/remove-all-occurrences-of-a-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `s` and `part`, perform the following operation on `s` until **all** occurrences of the substring `part` are removed:

  * Find the **leftmost** occurrence of the substring `part` and **remove** it from `s`.



Return `s` _after removing all occurrences of_`part`.

A **substring** is a contiguous sequence of characters in a string.

**Example 1:**
    
    
    **Input:** s = "daabcbaabcbc", part = "abc"
    **Output:** "dab"
    **Explanation** : The following operations are done:
    - s = "da** _abc_** baabcbc", remove "abc" starting at index 2, so s = "dabaabcbc".
    - s = "daba** _abc_** bc", remove "abc" starting at index 4, so s = "dababc".
    - s = "dab** _abc_** ", remove "abc" starting at index 3, so s = "dab".
    Now s has no occurrences of "abc".
    

**Example 2:**
    
    
    **Input:** s = "axxxxyyyyb", part = "xy"
    **Output:** "ab"
    **Explanation** : The following operations are done:
    - s = "axxx** _xy_** yyyb", remove "xy" starting at index 4 so s = "axxxyyyb".
    - s = "axx** _xy_** yyb", remove "xy" starting at index 3 so s = "axxyyb".
    - s = "ax** _xy_** yb", remove "xy" starting at index 2 so s = "axyb".
    - s = "a** _xy_** b", remove "xy" starting at index 1 so s = "ab".
    Now s has no occurrences of "xy".
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `1 <= part.length <= 1000`
  * `s`​​​​​​ and `part` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1910_RemoveAllOccurrencesOfASubstring_Approach1.java`](./Solution1910_RemoveAllOccurrencesOfASubstring_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Youtube**

**🚀 **Beats 100% | 🔥 Stack-Based Approach 💡 | Easiest Solution Ever | Algorithm Explained**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

We are given a string **s** and a substring **part**. Our task is to **repeatedly remove all occurrences of `part`** from `s` until it no longer exists in `s`.

**Example**

**Input**

**Output**

**Explanation**

We remove **"abc"** step by step:
1️⃣ `"daabcbaabcbc"` → **Remove "abc"** → `"dabaabcbc"`
2️⃣ `"dabaabcbc"` → **Remove "abc"** → `"dababc"`
3️⃣ `"dababc"` → **Remove "abc"** → `"dab"`

✅ **Final Result:** `"dab"`

---

**📝 Dry Run with Stack Operations**

| Step | Character Read | Stack Before | Action | Stack After |
|------|--------------|-------------|--------|-------------|
| 1️⃣  | 'd'          | `[]`        | Add 'd' | `['d']`     |
| 2️⃣  | 'a'          | `['d']`     | Add 'a' | `['d', 'a']` |
| 3️⃣  | 'a'          | `['d', 'a']` | Add 'a' | `['d', 'a', 'a']` |
| 4️⃣  | 'b'          | `['d', 'a', 'a']` | Add 'b' | `['d', 'a', 'a', 'b']` |
| 5️⃣  | 'c'          | `['d', 'a', 'a', 'b']` | Add 'c' & Detect 'abc' | `['d', 'a']` |
| 6️⃣  | 'b'          | `['d', 'a']` | Add 'b' | `['d', 'a', 'b']` |
| 7️⃣  | 'a'          | `['d', 'a', 'b']` | Add 'a' | `['d', 'a', 'b', 'a']` |
| 8️⃣  | 'a'          | `['d', 'a', 'b', 'a']` | Add 'a' | `['d', 'a', 'b', 'a', 'a']` |
| 9️⃣  | 'b'          | `['d', 'a', 'b', 'a', 'a']` | Add 'b' | `['d', 'a', 'b', 'a', 'a', 'b']` |
| 🔟  | 'c'          | `['d', 'a', 'b', 'a', 'a', 'b']` | Add 'c' & Detect 'abc' | `['d', 'a', 'b', 'a']` |
| 1️⃣1️⃣  | 'b'          | `['d', 'a', 'b', 'a']` | Add 'b' | `['d', 'a', 'b', 'a', 'b']` |
| 1️⃣2️⃣  | 'c'          | `['d', 'a', 'b', 'a', 'b']` | Add 'c' & Detect 'abc' | `['d', 'a', 'b']` |

✅ **Final Stack:** `['d', 'a', 'b']` → `"dab"`

---

**🚀 Game Plan**

1️⃣ **Use a Stack-like Structure**
   - Store characters in a **char array** (`resultStack`).
   - Whenever the last characters match `part`, **remove them**.

2️⃣ **Iterate Through the String**
   - Push each character into `resultStack`.
   - If we detect `part` at the end, **remove it**.

3️⃣ **Return the Processed String**
   - Convert `resultStack` into the final result.

---

**🚀 Code Implementation**

**🟢 Java Solution**

**🔵 C++ Solution**

---

**🟣 Python3 Solution**

---

**🟡 C Solution**

---

**🟠 JavaScript Solution**

These solutions provide **O(N) time complexity** using a **stack-based approach**, ensuring efficiency across all languages. 🚀🔥

---

**📊 Complexity Analysis**

- **Time Complexity:** **O(N)** → We iterate through the string **once**, processing each character efficiently.
- **Space Complexity:** **O(N)** → Uses an extra character array **resultStack** of size `N`.

---

**💡 Why This Approach?**

✔️ **Faster than `replaceAll()`** → Avoids repeated string creations.
✔️ **Works in Linear Time** → Efficiently removes `part` occurrences in **O(N)**.
✔️ **Optimized Memory Usage** → Uses a **char array** instead of multiple new strings.

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/remove-all-occurrences-of-a-substring/solutions/6405694/)_

```java
import java.util.*;

public class Solution1910_RemoveAllOccurrencesOfASubstring_Approach1 {

    public String removeOccurrences(String s, String part) {
        // Continue removing occurrences of 'part' as long as it exists in 's'
        while (s.contains(part)) {
            // Find the index of the leftmost occurrence of 'part'
            int partStartIndex = s.indexOf(part);

            // Remove the substring 'part' from 's' by concatenating the segments before and after 'part'
            s =
                s.substring(0, partStartIndex) +
                s.substring(partStartIndex + part.length());
        }
        // Return the updated string after all occurrences are removed
        return s;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1910_RemoveAllOccurrencesOfASubstring_Approach2.java`](./Solution1910_RemoveAllOccurrencesOfASubstring_Approach2.java)

```java
import java.util.*;

public class Solution1910_RemoveAllOccurrencesOfASubstring_Approach2 {

    public String removeOccurrences(String s, String part) {
        Stack<Character> stk = new Stack<>();
        int strLength = s.length();
        int partLength = part.length();

        // Iterate through each character in the string
        for (int index = 0; index < strLength; index++) {
            // Push current character to stack
            stk.push(s.charAt(index));

            // If stack size is greater than or equal to the part length, check for match
            if (stk.size() >= partLength && checkMatch(stk, part, partLength)) {
                // Pop the characters matching 'part' from the stack
                for (int j = 0; j < partLength; j++) {
                    stk.pop();
                }
            }
        }

        // Convert stack to string with correct order
        StringBuilder result = new StringBuilder();
        while (!stk.isEmpty()) {
            result.append(stk.pop());
        }
        result.reverse();

        return result.toString();
    }

    // Helper function to check if the top of the stack matches the 'part'
    private boolean checkMatch(
        Stack<Character> stk,
        String part,
        int partLength
    ) {
        Stack<Character> temp = new Stack<>();
        temp.addAll(stk); // Copy the stack to avoid modifying the original

        // Iterate through part from right to left
        for (int partIndex = partLength - 1; partIndex >= 0; partIndex--) {
            // If current stack top doesn't match expected character
            if (temp.isEmpty() || temp.peek() != part.charAt(partIndex)) {
                return false;
            }
            temp.pop();
        }
        return true;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1910_RemoveAllOccurrencesOfASubstring_Approach3.java`](./Solution1910_RemoveAllOccurrencesOfASubstring_Approach3.java)

```java
import java.util.*;

public class Solution1910_RemoveAllOccurrencesOfASubstring_Approach3 {

    public String removeOccurrences(String s, String part) {
        // Precompute KMP longest prefix-suffix array for the pattern
        int[] kmpLPS = computeLongestPrefixSuffix(part);

        // Using stack to track characters and support pattern matching
        Stack<Character> charStack = new Stack<>();

        // Array to store pattern matching indices during traversal
        int[] patternIndexes = new int[s.length() + 1];

        for (
            int strIndex = 0, patternIndex = 0;
            strIndex < s.length();
            strIndex++
        ) {
            char currentChar = s.charAt(strIndex);
            charStack.push(currentChar);

            if (currentChar == part.charAt(patternIndex)) {
                // Track the next pattern index when characters match
                patternIndexes[charStack.size()] = ++patternIndex;

                if (patternIndex == part.length()) {
                    // Remove entire matched pattern from stack
                    int remainingLength = part.length();
                    while (remainingLength != 0) {
                        charStack.pop();
                        remainingLength--;
                    }

                    // Restore pattern index for next potential match
                    patternIndex = charStack.isEmpty()
                        ? 0
                        : patternIndexes[charStack.size()];
                }
            } else {
                if (patternIndex != 0) {
                    // Backtrack pattern matching using KMP LPS
                    strIndex--;
                    patternIndex = kmpLPS[patternIndex - 1];
                    charStack.pop();
                } else {
                    // Reset pattern index tracking when no match is possible
                    patternIndexes[charStack.size()] = 0;
                }
            }
        }

        // Convert remaining stack characters to result string
        StringBuilder result = new StringBuilder();
        while (!charStack.isEmpty()) {
            result.append(charStack.pop());
        }

        return result.reverse().toString();
    }

    private int[] computeLongestPrefixSuffix(String pattern) {
        // Array to store the longest proper prefix which is also a suffix
        int[] lps = new int[pattern.length()];

        // Initialize tracking variables for prefix and current position
        for (int current = 1, prefixLength = 0; current < pattern.length();) {
            // If characters match, extend the prefix length
            if (pattern.charAt(current) == pattern.charAt(prefixLength)) {
                // Store the length of matching prefix
                lps[current] = ++prefixLength;
                current++;
            }
            // If characters don't match and we're not at the start of the pattern
            else if (prefixLength != 0) {
                // Backtrack to the previous longest prefix-suffix
                prefixLength = lps[prefixLength - 1];
            }
            // If no match and no prefix to backtrack
            else {
                // No prefix-suffix match found
                lps[current] = 0;
                current++;
            }
        }

        // Return the computed longest prefix-suffix array
        return lps;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1910_RemoveAllOccurrencesOfASubstring_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1910_remove_all_occurrences_of_a_substring/java/Solution1910_RemoveAllOccurrencesOfASubstring_Approach1Test.java)
- [`Solution1910_RemoveAllOccurrencesOfASubstring_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1910_remove_all_occurrences_of_a_substring/java/Solution1910_RemoveAllOccurrencesOfASubstring_Approach2Test.java)
- [`Solution1910_RemoveAllOccurrencesOfASubstring_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1910_remove_all_occurrences_of_a_substring/java/Solution1910_RemoveAllOccurrencesOfASubstring_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
