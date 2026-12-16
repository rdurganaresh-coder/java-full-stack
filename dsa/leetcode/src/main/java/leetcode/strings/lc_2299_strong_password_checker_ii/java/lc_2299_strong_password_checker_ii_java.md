<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2299 — Strong Password Checker II

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2299** | 🟢 Easy | String | [`Solution2299_StrongPasswordCheckerIi.java`](./Solution2299_StrongPasswordCheckerIi.java) | [Open Problem](https://leetcode.com/problems/strong-password-checker-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A password is said to be **strong** if it satisfies all the following criteria:

  * It has at least `8` characters.
  * It contains at least **one lowercase** letter.
  * It contains at least **one uppercase** letter.
  * It contains at least **one digit**.
  * It contains at least **one special character**. The special characters are the characters in the following string: `"!@#$%^&*()-+"`.
  * It does **not** contain `2` of the same character in adjacent positions (i.e., `"aab"` violates this condition, but `"aba"` does not).



Given a string `password`, return `true` _if it is a**strong** password_. Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** password = "IloveLe3tcode!"
    **Output:** true
    **Explanation:** The password meets all the requirements. Therefore, we return true.
    

**Example 2:**
    
    
    **Input:** password = "Me+You--IsMyDream"
    **Output:** false
    **Explanation:** The password does not contain a digit and also contains 2 of the same character in adjacent positions. Therefore, we return false.
    

**Example 3:**
    
    
    **Input:** password = "1aB!"
    **Output:** false
    **Explanation:** The password does not meet the length requirement. Therefore, we return false.

**Constraints:**

  * `1 <= password.length <= 100`
  * `password` consists of letters, digits, and special characters: `"!@#$%^&*()-+"`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2299_StrongPasswordCheckerIi.java`](./Solution2299_StrongPasswordCheckerIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Method 1: Use HashSet to count conditions**

**Q & A**

Q: Does the `HashSet` in the codes really cost space `O(1)`?
A: Java `HashSet` is implemented on `HashMap`, which has an initial size of `16`. The size will not increase since the load factor `4 / 16 < 0.75`. Generally speaking, space `O(16) = O(1)`.

If you really wanted to optimize space, which is not really needed here, you could call `new HashSet<>(4, 1)`, here `4` and `1` are initial size and load factor respectively. -- credit to **@Ricola**.

**End of Q & A**

----

Use `s`, `l`, `u`, and `d` to indicate special characters, lower case, upper case and digits respectively; Put the characters into a `HashSet` to count the conditions met.

----

**Method 2: 6 passes**

Credit to **@SunnyvaleCA** for the following Python 3 code:

**Analysis:**

Time: `O(n)`, space: `O(1)`, where `n = password.length()`.

_Explanation source: [original post](https://leetcode.com/problems/strong-password-checker-ii/solutions/2138969/)_

```java
import java.util.*;

public class Solution2299_StrongPasswordCheckerIi {
    public boolean strongPasswordCheckerII(String password) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2299_StrongPasswordCheckerIiTest.java`](../../../../../../test/java/leetcode/strings/lc_2299_strong_password_checker_ii/java/Solution2299_StrongPasswordCheckerIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
