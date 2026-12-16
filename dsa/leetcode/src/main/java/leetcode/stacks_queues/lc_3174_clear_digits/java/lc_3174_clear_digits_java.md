<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #3174 — Clear Digits

### *Stacks & Queues · String, Stack, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3174** | 🟢 Easy | String, Stack, Simulation | [`Solution3174_ClearDigits_Approach1.java`](./Solution3174_ClearDigits_Approach1.java) · [`Solution3174_ClearDigits_Approach2.java`](./Solution3174_ClearDigits_Approach2.java) · [`Solution3174_ClearDigits_Approach3.java`](./Solution3174_ClearDigits_Approach3.java) | [Open Problem](https://leetcode.com/problems/clear-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`.

Your task is to remove **all** digits by doing this operation repeatedly:

  * Delete the _first_ digit and the **closest** **non-digit** character to its _left_.



Return the resulting string after removing all digits.

**Note** that the operation _cannot_ be performed on a digit that does not have any non-digit character to its left.

**Example 1:**

**Input:** s = "abc"

**Output:** "abc"

**Explanation:**

There is no digit in the string.

**Example 2:**

**Input:** s = "cb34"

**Output:** ""

**Explanation:**

First, we apply the operation on `s[2]`, and `s` becomes `"c4"`.

Then we apply the operation on `s[1]`, and `s` becomes `""`.

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists only of lowercase English letters and digits.
  * The input is generated such that it is possible to delete all digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3174_ClearDigits_Approach1.java`](./Solution3174_ClearDigits_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Youtube**

---

**🚀 **Beats 100% | 🔥 Stack-Based Approach 💡 | Easiest Solution Ever | Algorithm Explained**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

We are given a string **s** and need to **remove all digits**, along with the **closest non-digit character to their left**.

**Example**

**Input**

**Output**

**Explanation**

| Step | Character | Stack Before | Action | Stack After |
|------|----------|-------------|--------|-------------|
| 1️⃣  | 'a'      | `[]`        | Add 'a' | `['a']`     |
| 2️⃣  | '1'      | `['a']`     | Remove 'a' | `[]`     |
| 3️⃣  | 'b'      | `[]`        | Add 'b' | `['b']`     |
| 4️⃣  | '2'      | `['b']`     | Remove 'b' | `[]`     |
| 5️⃣  | 'c'      | `[]`        | Add 'c' | `['c']`     |
| 6️⃣  | '3'      | `['c']`     | Remove 'c' | `[]`     |
| 7️⃣  | 'd'      | `[]`        | Add 'd' | `['d']`     |
| 8️⃣  | '4'      | `['d']`     | Remove 'd' | `[]`     |

✅ **Final Result:** `""` (empty string)

---

**📝 Game Plan**

1️⃣ **Use a Stack-like Structure**
   - Store only **non-digit characters**.
   - When a **digit** is found, remove the most recent **non-digit** character.

2️⃣ **Iterate Through the String**
   - If it's a **digit**, pop the last character from the stack.
   - Otherwise, push the character onto the stack.

3️⃣ **Return the Remaining Characters**
   - After processing all characters, join the stack into the final string.

---

**🚀 Code Implementations**

**🟢 Java Solution**

---

**🟣 C++ Solution**

---

**🔵 C Solution**

---

**🟡 Python 3 Solution**

---

**🟠 JavaScript Solution**

---

**📊 Complexity Analysis**

- **Time Complexity:** **O(n)** → We process each character once.
- **Space Complexity:** **O(n)** → Worst case stores all non-digit characters.

---

**💡 Why This Works Like Magic?**

✔️ **Efficient and Optimal** – No nested loops or unnecessary operations.
✔️ **Uses a Single Pass** – Avoids extra iterations, making it **fast**.
✔️ **Works in All Major Languages** – Simple and clean implementation.

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/clear-digits/solutions/6400261/)_

```java
import java.util.*;

public class Solution3174_ClearDigits_Approach1 {

    public String clearDigits(String s) {
        int charIndex = 0;

        StringBuilder sb = new StringBuilder(s);

        // Until we reach the end of the string
        while (charIndex < sb.length()) {
            if (Character.isDigit(sb.charAt(charIndex))) {
                // Remove the digit from the string
                sb.deleteCharAt(charIndex);
                // Remove the character to the left of the digit
                sb.deleteCharAt(charIndex - 1);
                // Adjust the index to account for the removed character
                charIndex--;
            } else {
                // Move to the next character if it's not a digit
                charIndex++;
            }
        }
        return sb.toString();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3174_ClearDigits_Approach2.java`](./Solution3174_ClearDigits_Approach2.java)

```java
import java.util.*;

public class Solution3174_ClearDigits_Approach2 {

    public String clearDigits(String s) {
        StringBuilder answer = new StringBuilder();

        // Iterate over each character in the input string
        for (int charIndex = 0; charIndex < s.length(); charIndex++) {
            // If the current character is a digit
            if (Character.isDigit(s.charAt(charIndex))) {
                // Remove the last character
                answer.setLength(answer.length() - 1);
            } else {
                // If the character is not a digit, add it to the answer
                answer.append(s.charAt(charIndex));
            }
        }

        return answer.toString();
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3174_ClearDigits_Approach3.java`](./Solution3174_ClearDigits_Approach3.java)

```java
import java.util.*;

public class Solution3174_ClearDigits_Approach3 {

    public String clearDigits(String s) {
        // This variable keeps track of the actual length of the resulting string
        int answerLength = 0;
        char[] charArray = s.toCharArray();

        // Iterate through each character in the input string
        for (int charIndex = 0; charIndex < s.length(); charIndex++) {
            // If the current character is a digit
            if (Character.isDigit(s.charAt(charIndex))) {
                // Decrement answerLength to remove the last character from the result
                answerLength--;
            } else {
                // Place the character in the "answer" portion of the string
                charArray[answerLength++] = s.charAt(charIndex);
            }
        }

        // Resize the string to match the actual length of the answer
        s = new String(charArray, 0, answerLength);

        return s;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3174_ClearDigits_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3174_clear_digits/java/Solution3174_ClearDigits_Approach1Test.java)
- [`Solution3174_ClearDigits_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3174_clear_digits/java/Solution3174_ClearDigits_Approach2Test.java)
- [`Solution3174_ClearDigits_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3174_clear_digits/java/Solution3174_ClearDigits_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
