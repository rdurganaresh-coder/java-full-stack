<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1957 — Delete Characters to Make Fancy String

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1957** | 🟢 Easy | String | [`Solution1957_DeleteCharactersToMakeFancyString_Approach1.java`](./Solution1957_DeleteCharactersToMakeFancyString_Approach1.java) · [`Solution1957_DeleteCharactersToMakeFancyString_Approach2.java`](./Solution1957_DeleteCharactersToMakeFancyString_Approach2.java) · [`Solution1957_DeleteCharactersToMakeFancyString_Approach3.java`](./Solution1957_DeleteCharactersToMakeFancyString_Approach3.java) | [Open Problem](https://leetcode.com/problems/delete-characters-to-make-fancy-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **fancy string** is a string where no **three** **consecutive** characters are equal.

Given a string `s`, delete the **minimum** possible number of characters from `s` to make it **fancy**.

Return _the final string after the deletion_. It can be shown that the answer will always be **unique**.

**Example 1:**
    
    
    **Input:** s = "le _e_ etcode"
    **Output:** "leetcode"
    **Explanation:**
    Remove an 'e' from the first group of 'e's to create "leetcode".
    No three consecutive characters are equal, so return "leetcode".
    

**Example 2:**
    
    
    **Input:** s = "_a_ aab _aa_ aa"
    **Output:** "aabaa"
    **Explanation:**
    Remove an 'a' from the first group of 'a's to create "aabaaaa".
    Remove two 'a's from the second group of 'a's to create "aabaa".
    No three consecutive characters are equal, so return "aabaa".
    

**Example 3:**
    
    
    **Input:** s = "aab"
    **Output:** "aab"
    **Explanation:** No three consecutive characters are equal, so return "aab".
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1957_DeleteCharactersToMakeFancyString_Approach1.java`](./Solution1957_DeleteCharactersToMakeFancyString_Approach1.java)

```java
import java.util.*;

public class Solution1957_DeleteCharactersToMakeFancyString_Approach1 {

    public String makeFancyString(String s) {
        char prev = s.charAt(0);
        int frequency = 1;
        StringBuilder ans = new StringBuilder();
        ans.append(s.charAt(0));
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == prev) {
                // If the current character is equal to the previous character, increment the
                // frequency.
                frequency++;
            } else {
                // Otherwise, we can restart the frequency counter with 1, and store the current
                // character's value in prev.
                prev = s.charAt(i);
                frequency = 1;
            }
            // If the frequency counter has value less than 3, add the character to the
            // answer string.
            if (frequency < 3) ans.append(s.charAt(i));
        }
        return ans.toString();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1957_DeleteCharactersToMakeFancyString_Approach2.java`](./Solution1957_DeleteCharactersToMakeFancyString_Approach2.java)

```java
import java.util.*;

public class Solution1957_DeleteCharactersToMakeFancyString_Approach2 {

    public String makeFancyString(String s) {
        // If the size of the string is less than 3, return it.
        if (s.length() < 3) {
            return s;
        }

        // Convert to char array for mutability.
        char[] arr = s.toCharArray();
        int j = 2;

        // Iterate from the 3rd character onwards.
        for (int i = 2; i < s.length(); ++i) {
            // If the current character is not equal to the previously inserted
            // two characters, then we can add it to the array.
            if (arr[i] != arr[j - 1] || arr[i] != arr[j - 2]) {
                arr[j++] = arr[i];
            }
        }

        // Return only the valid portion of the array.
        return new String(arr, 0, j);
    }
}
```

### 💡 Approach 3: Delete Characters to Make Fancy String || beats 100% — [`Solution1957_DeleteCharactersToMakeFancyString_Approach3.java`](./Solution1957_DeleteCharactersToMakeFancyString_Approach3.java)

#### 📝 Explanation

---

---

$\textbf{SOLUTION EXPLAINED}$

𝓘𝓝𝓟𝓤𝓣: 𝓼 = "𝓵𝓮𝓮𝓮𝓽𝓬𝓸𝓸𝓭𝓮"

<div align = center>

</div>

$\color{lightgreen}\text{1. Convert to Character Array}$

Convert the input string $\text{s}$ to a character array:

This allows in-place manipulation.

---

$\color{lightgreen}\text{2. Initialize State Variables}$

Set initial state:

- $\text{last} = \text{chars}[0]$
  Holds the last seen character
- $\text{count} = 1$
  Counts current consecutive occurrences of $\text{last}$
- $\text{pos} = 1$
  Pointer for the next valid character position in $\text{chars}$

---

$\color{lightgreen}\text{3. Traverse and Build Result}$

Iterate over the array from index $1$ to $\text{chars.length} - 1$:

**Inside the loop**

1. If $\text{chars}[i] \neq \text{last}$:
   - Reset $\text{count} = 0$
   - Update $\text{last} = \text{chars}[i]$

   $$
   \text{if (chars}[i] \neq \text{last)} \Rightarrow \text{reset count}
   $$

2. Increment $\text{count}$:

   $$
   \text{count} \leftarrow \text{count} + 1
   $$

3. If $\text{count} > 2$, skip current character:

   $$
   \text{if (count} > 2) \Rightarrow \text{continue;}
   $$

4. Otherwise, assign current character to position $\text{pos}$ and increment $\text{pos}$:

   $$
   \text{chars}[pos++] = \text{chars}[i]
   $$

---

$\color{lightgreen}\text{4. Return Valid Prefix}$

After the loop, return only the valid prefix:

This creates a new string from the valid characters built up to index $\text{pos} - 1$.

---

$\textbf{ANOTHER APPROACH: using .repeat()}$

---

---

Input: s = "𝓵𝓮𝓮𝓮𝓽𝓬𝓸𝓭𝓮"

---

$Time~Complexity: O(n)$
$Space~Complexity: O(1)~to~O(n)$ depends on language

_Explanation source: [original post](https://leetcode.com/problems/delete-characters-to-make-fancy-string/solutions/6983637/)_

```java
import java.util.*;

//𝓟𝓵𝓮𝓪𝓼𝓮 𝓤𝓟𝓥𝓞𝓣𝓔 𝓲𝓯 𝓲𝓽 𝓱𝓮𝓵𝓹𝓼👍🏻
public class Solution1957_DeleteCharactersToMakeFancyString_Approach3 {
    public String makeFancyString(String s) {
        char[] chars = s.toCharArray();
        char last = chars[0];
        int count = 1;
        int pos = 1;

        for (int i = 1; i < chars.length; i++) {
            if (chars[i] != last) {
                last = chars[i];
                count = 0;
            }

            if (++count > 2) continue;

            chars[pos++] = chars[i];
        }

        return new String(chars, 0, pos);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1957_DeleteCharactersToMakeFancyString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1957_delete_characters_to_make_fancy_string/java/Solution1957_DeleteCharactersToMakeFancyString_Approach1Test.java)
- [`Solution1957_DeleteCharactersToMakeFancyString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1957_delete_characters_to_make_fancy_string/java/Solution1957_DeleteCharactersToMakeFancyString_Approach2Test.java)
- [`Solution1957_DeleteCharactersToMakeFancyString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1957_delete_characters_to_make_fancy_string/java/Solution1957_DeleteCharactersToMakeFancyString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
