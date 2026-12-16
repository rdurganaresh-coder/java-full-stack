<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3498 — Reverse Degree of a String

### *Strings · String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3498** | 🟢 Easy | String, Simulation | [`Solution3498_ReverseDegreeOfAString_Approach1.java`](./Solution3498_ReverseDegreeOfAString_Approach1.java) · [`Solution3498_ReverseDegreeOfAString_Approach2.java`](./Solution3498_ReverseDegreeOfAString_Approach2.java) · [`Solution3498_ReverseDegreeOfAString_Approach3.java`](./Solution3498_ReverseDegreeOfAString_Approach3.java) | [Open Problem](https://leetcode.com/problems/reverse-degree-of-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, calculate its **reverse degree**.

The **reverse degree** is calculated as follows:

  1. For each character, multiply its position in the _reversed_ alphabet (`'a'` = 26, `'b'` = 25, ..., `'z'` = 1) with its position in the string **(1-indexed)**.
  2. Sum these products for all characters in the string.



Return the **reverse degree** of `s`.

**Example 1:**

**Input:** s = "abc"

**Output:** 148

**Explanation:**

Letter | Index in Reversed Alphabet | Index in String | Product  
---|---|---|---  
`'a'` | 26 | 1 | 26  
`'b'` | 25 | 2 | 50  
`'c'` | 24 | 3 | 72  
  
The reversed degree is `26 + 50 + 72 = 148`.

**Example 2:**

**Input:** s = "zaza"

**Output:** 160

**Explanation:**

Letter | Index in Reversed Alphabet | Index in String | Product  
---|---|---|---  
`'z'` | 1 | 1 | 1  
`'a'` | 26 | 2 | 52  
`'z'` | 1 | 3 | 3  
`'a'` | 26 | 4 | 104  
  
The reverse degree is `1 + 52 + 3 + 104 = 160`.

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3498_ReverseDegreeOfAString_Approach1.java`](./Solution3498_ReverseDegreeOfAString_Approach1.java)

```java
import java.util.*;

public class Solution3498_ReverseDegreeOfAString_Approach1 {

    public int reverseDegree(String s) {
        int ans = 0;
        for (int i = 1; i <= s.length(); i++) {
            ans += (26 - (s.charAt(i - 1) - 'a')) * i;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Python3 ||  iteration      || T/S: 99% / 90% — [`Solution3498_ReverseDegreeOfAString_Approach2.java`](./Solution3498_ReverseDegreeOfAString_Approach2.java)

#### 📝 Explanation

[https://leetcode.com/problems/reverse-degree-of-a-string/submissions/1590244511/](https://leetcode.com/problems/reverse-degree-of-a-string/submissions/1590244511/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(s)`.

_Explanation source: [original post](https://leetcode.com/problems/reverse-degree-of-a-string/solutions/6593254/)_

```java
import java.util.*;

public class Solution3498_ReverseDegreeOfAString_Approach2 {
    public int reverseDegree(String s) {
        int ans = 0, idx = 1;
        for (char ch : s.toCharArray()) {
            ans += (123 - (int) ch) * idx;
            idx++;}
        return ans;}
}
```

### 💡 Approach 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution3498_ReverseDegreeOfAString_Approach3.java`](./Solution3498_ReverseDegreeOfAString_Approach3.java)

#### 📝 Explanation

---

**Approach**

I start with a variable that will hold the final answer and set it to zero.
I walk through the string from left to right using a normal index.
For each character I calculate its reverse-alphabet value by subtracting its distance from 'a' from 26.
I multiply that value by the current 1-based position.
I add the product to the running total.
When the loop finishes, the total is the reverse degree, so I return it.

---

_Explanation source: [original post](https://leetcode.com/problems/reverse-degree-of-a-string/solutions/8530338/)_

```java
import java.util.*;

public class Solution3498_ReverseDegreeOfAString_Approach3 { 
    public int reverseDegree(String s) { 
        int ans = 0;
        for (int i = 0; i < s.length(); ++i) {
            ans += (26 - (s.charAt(i) - 'a')) * (i + 1);
        }
        return ans;
    } 
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3498_ReverseDegreeOfAString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3498_reverse_degree_of_a_string/java/Solution3498_ReverseDegreeOfAString_Approach1Test.java)
- [`Solution3498_ReverseDegreeOfAString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3498_reverse_degree_of_a_string/java/Solution3498_ReverseDegreeOfAString_Approach2Test.java)
- [`Solution3498_ReverseDegreeOfAString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3498_reverse_degree_of_a_string/java/Solution3498_ReverseDegreeOfAString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
