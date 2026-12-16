<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #709 — To Lower Case

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#709** | 🟢 Easy | String | [`Solution0709_ToLowerCase.java`](./Solution0709_ToLowerCase.java) | [Open Problem](https://leetcode.com/problems/to-lower-case/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return _the string after replacing every uppercase letter with the same lowercase letter_.

**Example 1:**
    
    
    **Input:** s = "Hello"
    **Output:** "hello"
    

**Example 2:**
    
    
    **Input:** s = "here"
    **Output:** "here"
    

**Example 3:**
    
    
    **Input:** s = "LOVELY"
    **Output:** "lovely"
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of printable ASCII characters.

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript — [`Solution0709_ToLowerCase.java`](./Solution0709_ToLowerCase.java)

#### 📝 Explanation

**🧠 Intuition**

We are given a string `s`, and our task is to convert **all uppercase letters to lowercase**.

Example:

---

**⚙️ Approach 1: Built-in Method (Easy Way)**

Most languages provide a built-in function:

This directly converts all uppercase letters to lowercase.

✔ Simple
✔ Clean
✔ Recommended in real-world coding

---

**⚙️ Approach 2: Manual ASCII Conversion (Your Approach)**

**Idea**

Each character has an ASCII value.

Difference:

So:

---

**Algorithm**

1️⃣ Traverse each character of the string

2️⃣ Check if it is uppercase:

3️⃣ Convert it:

4️⃣ Otherwise keep it unchanged

---

**Step-by-Step Example**

Process:

Result:

---

**⏱️ Complexity Analysis**

**Time Complexity**

We traverse the string once.

---

**Space Complexity**

We create a new string.

---

**💻 Code**

---

**✅ Key Idea**

Uppercase letters lie between:

Lowercase letters lie between:

So we convert using:

This allows us to manually convert characters without using built-in functions.

_Explanation source: [original post](https://leetcode.com/problems/to-lower-case/solutions/7658697/)_

```java
import java.util.*;

public class Solution0709_ToLowerCase {
    public String toLowerCase(String s) {

        // Manual ASCII conversion

        String result = "";

        for(int i = 0; i < s.length(); i++){

            char ch = s.charAt(i);

            if(65 <= ch && ch <= 90){
                result += (char)(ch + 32);
            }
            else{
                result += ch;
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0709_ToLowerCaseTest.java`](../../../../../../test/java/leetcode/strings/lc_0709_to_lower_case/java/Solution0709_ToLowerCaseTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
