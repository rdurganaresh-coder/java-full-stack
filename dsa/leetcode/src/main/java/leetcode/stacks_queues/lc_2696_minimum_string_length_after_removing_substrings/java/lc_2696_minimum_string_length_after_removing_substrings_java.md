<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2696 — Minimum String Length After Removing Substrings

### *Stacks & Queues · String, Stack, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2696** | 🟢 Easy | String, Stack, Simulation | [`Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1.java`](./Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1.java) · [`Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach2.java`](./Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach2.java) · [`Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3.java`](./Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-string-length-after-removing-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting only of **uppercase** English letters.

You can apply some operations to this string where, in one operation, you can remove **any** occurrence of one of the substrings `"AB"` or `"CD"` from `s`.

Return _the**minimum** possible length of the resulting string that you can obtain_.

**Note** that the string concatenates after removing the substring and could produce new `"AB"` or `"CD"` substrings.

**Example 1:**
    
    
    **Input:** s = "ABFCACDB"
    **Output:** 2
    **Explanation:** We can do the following operations:
    - Remove the substring "_AB_ FCACDB", so s = "FCACDB".
    - Remove the substring "FCA _CD_ B", so s = "FCAB".
    - Remove the substring "FC _AB_ ", so s = "FC".
    So the resulting length of the string is 2.
    It can be shown that it is the minimum length that we can obtain.

**Example 2:**
    
    
    **Input:** s = "ACBBD"
    **Output:** 5
    **Explanation:** We cannot do any operations on the string so the length remains the same.
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists only of uppercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1.java`](./Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

We aim to either remove characters that match specific patterns or retain them if no match is found.

This process is efficiently handled using a `stack`, where we `pop` characters when a pattern is detected and `append` them when no pattern is formed.

**Approach**

Reading the string from left to right, we evaluate each character, deciding whether to add it to the stack or remove a prior character.
- `if`: If the stack isn\u2019t empty, we compare the current character with the one at the top of the stack.
- `else if`: If they form a pattern like "AB" or "CD," we pop the stack and skip pushing the current character, effectively removing both.
- `else`: If no pattern is formed, we simply push the current character onto the stack.

At the end of this process, the characters left in the stack represent the shortest possible version of the string after all removable patterns have been eliminated.

**Complexity**

- Time complexity: `O(N)`

- Space complexity: `O(N)`

_Explanation source: [original post](https://leetcode.com/problems/minimum-string-length-after-removing-substrings/solutions/5879675/)_

```java
import java.util.*;

public class Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1 {

    public int minLength(String s) {
        // Continue processing while "AB" or "CD" substrings exist
        while (s.contains("AB") || s.contains("CD")) {
            if (s.contains("AB")) {
                // Remove all occurrences of "AB"
                s = s.replace("AB", "");
            } else if (s.contains("CD")) {
                // Remove all occurrences of "CD"
                s = s.replace("CD", "");
            }
        }

        return s.length();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach2.java`](./Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach2.java)

```java
import java.util.*;

public class Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach2 {

    public int minLength(String s) {
        Stack<Character> stack = new Stack<>();

        // Iterate over each character in the input string
        for (int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);

            // If the stack is empty, simply push the current character
            if (stack.isEmpty()) {
                stack.push(currentChar);
                continue;
            }

            // Check for "AB" pattern, remove the pair by popping from the stack
            if (currentChar == 'B' && stack.peek() == 'A') {
                stack.pop();
            }
            // Check for "CD" pattern, remove the pair by popping from the stack
            else if (currentChar == 'D' && stack.peek() == 'C') {
                stack.pop();
            }
            // Otherwise, push the current character onto the stack
            else {
                stack.push(currentChar);
            }
        }

        return stack.size();
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3.java`](./Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3.java)

```java
import java.util.*;

public class Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3 {

    public int minLength(String s) {
        int writePtr = 0;
        char[] charArray = s.toCharArray();

        // Iterate over each character in the string
        for (int readPtr = 0; readPtr < s.length(); readPtr++) {
            // Write the current character to the current write position
            charArray[writePtr] = charArray[readPtr];

            // Check if we have a valid pattern to remove
            if (
                writePtr > 0 &&
                (charArray[writePtr - 1] == 'A' ||
                    charArray[writePtr - 1] == 'C') &&
                charArray[writePtr] == charArray[writePtr - 1] + 1
            ) {
                writePtr--;
            } else {
                writePtr++; // No match, so move the write pointer forward
            }
        }

        // The writePtr now represents the length of the remaining string
        return writePtr;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2696_minimum_string_length_after_removing_substrings/java/Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach1Test.java)
- [`Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2696_minimum_string_length_after_removing_substrings/java/Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach2Test.java)
- [`Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2696_minimum_string_length_after_removing_substrings/java/Solution2696_MinimumStringLengthAfterRemovingSubstrings_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
