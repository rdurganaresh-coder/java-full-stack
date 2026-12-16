<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2109 — Adding Spaces to a String

### *Sliding Window & Two Pointers · Array, Two Pointers, String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2109** | 🟡 Medium | Array, Two Pointers, String, Simulation | [`Solution2109_AddingSpacesToAString_Approach1.java`](./Solution2109_AddingSpacesToAString_Approach1.java) · [`Solution2109_AddingSpacesToAString_Approach2.java`](./Solution2109_AddingSpacesToAString_Approach2.java) | [Open Problem](https://leetcode.com/problems/adding-spaces-to-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `s` and a **0-indexed** integer array `spaces` that describes the indices in the original string where spaces will be added. Each space should be inserted **before** the character at the given index.

  * For example, given `s = "EnjoyYourCoffee"` and `spaces = [5, 9]`, we place spaces before `'Y'` and `'C'`, which are at indices `5` and `9` respectively. Thus, we obtain `"Enjoy **_Y_** our _**C**_ offee"`.



Return****_the modified string**after** the spaces have been added._

**Example 1:**
    
    
    **Input:** s = "LeetcodeHelpsMeLearn", spaces = [8,13,15]
    **Output:** "Leetcode Helps Me Learn"
    **Explanation:** 
    The indices 8, 13, and 15 correspond to the underlined characters in "Leetcode _**H**_ elps _**M**_ e _**L**_ earn".
    We then place spaces before those characters.
    

**Example 2:**
    
    
    **Input:** s = "icodeinpython", spaces = [1,5,7,9]
    **Output:** "i code in py thon"
    **Explanation:**
    The indices 1, 5, 7, and 9 correspond to the underlined characters in "i _**c**_ ode _**i**_ n _**p**_ y _**t**_ hon".
    We then place spaces before those characters.
    

**Example 3:**
    
    
    **Input:** s = "spacing", spaces = [0,1,2,3,4,5,6]
    **Output:** " s p a c i n g"
    **Explanation:**
    We are also able to place spaces before the first character of the string.
    

**Constraints:**

  * `1 <= s.length <= 3 * 10^5`
  * `s` consists only of lowercase and uppercase English letters.
  * `1 <= spaces.length <= 3 * 10^5`
  * `0 <= spaces[i] <= s.length - 1`
  * All the values of `spaces` are **strictly increasing**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2109_AddingSpacesToAString_Approach1.java`](./Solution2109_AddingSpacesToAString_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires adding spaces to a string at specified indices. A straightforward approach is to build the new string piece by piece, inserting spaces at the given positions.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use a StringBuilder to efficiently build the result string.
2. Start with the substring from the beginning of the original string to the first space position.
3. Iterate through the spaces array:
\t- Append a space
\t- Append the substring between the current space position and the next one
4. After the loop, append the final space and the remaining part of the string.
5. Convert the StringBuilder to a string and return it.

**Complexity**

- Time complexity: O(n+m), where:
   - n is the length of the string s.
   - m is the length of the spaces array.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n+m)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Code Option-01 (Beats 51.48%)**

**Code Option-02 (Beats 95.41%)**

**Code Option-03 (Beats 98.36%)**

**Code Option-04 (Beats 100%)**

_Explanation source: [original post](https://leetcode.com/problems/adding-spaces-to-a-string/solutions/6106383/)_

```java
import java.util.*;

public class Solution2109_AddingSpacesToAString_Approach1 {

    public String addSpaces(String s, int[] spaces) {
        // StringBuilder for efficient string construction
        StringBuilder result = new StringBuilder();
        int spaceIndex = 0;

        for (int stringIndex = 0; stringIndex < s.length(); stringIndex++) {
            if (
                spaceIndex < spaces.length && stringIndex == spaces[spaceIndex]
            ) {
                // Insert space at the correct position
                result.append(' ');
                spaceIndex++;
            }
            // Append the current character
            result.append(s.charAt(stringIndex));
        }
        return result.toString();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2109_AddingSpacesToAString_Approach2.java`](./Solution2109_AddingSpacesToAString_Approach2.java)

```java
import java.util.*;

public class Solution2109_AddingSpacesToAString_Approach2 {

    public String addSpaces(String s, int[] spaces) {
        // Pre-allocate array with exact final size
        char[] result = new char[s.length() + spaces.length];
        int spaceIndex = 0;
        int writeIndex = 0;

        for (int stringIndex = 0; stringIndex < s.length(); ++stringIndex) {
            if (
                spaceIndex < spaces.length && stringIndex == spaces[spaceIndex]
            ) {
                // Insert space at the correct position
                result[writeIndex++] = ' ';
                ++spaceIndex;
            }
            // Write the current character
            result[writeIndex++] = s.charAt(stringIndex);
        }

        return new String(result);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2109_AddingSpacesToAString_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2109_adding_spaces_to_a_string/java/Solution2109_AddingSpacesToAString_Approach1Test.java)
- [`Solution2109_AddingSpacesToAString_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2109_adding_spaces_to_a_string/java/Solution2109_AddingSpacesToAString_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
