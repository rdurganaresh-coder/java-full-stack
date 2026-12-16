<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #394 — Decode String

### *Stacks & Queues · String, Stack, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#394** | 🟡 Medium | String, Stack, Recursion | [`Solution0394_DecodeString_Approach1.java`](./Solution0394_DecodeString_Approach1.java) · [`Solution0394_DecodeString_Approach2.java`](./Solution0394_DecodeString_Approach2.java) | [Open Problem](https://leetcode.com/problems/decode-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an encoded string, return its decoded string.

The encoding rule is: `k[encoded_string]`, where the `encoded_string` inside the square brackets is being repeated exactly `k` times. Note that `k` is guaranteed to be a positive integer.

You may assume that the input string is always valid; there are no extra white spaces, square brackets are well-formed, etc. Furthermore, you may assume that the original data does not contain any digits and that digits are only for those repeat numbers, `k`. For example, there will not be input like `3a` or `2[4]`.

The test cases are generated so that the length of the output will never exceed `10^5`.

**Example 1:**
    
    
    **Input:** s = "3[a]2[bc]"
    **Output:** "aaabcbc"
    

**Example 2:**
    
    
    **Input:** s = "3[a2[c]]"
    **Output:** "accaccacc"
    

**Example 3:**
    
    
    **Input:** s = "2[abc]3[cd]ef"
    **Output:** "abcabccdcdcdef"
    

**Constraints:**

  * `1 <= s.length <= 30`
  * `s` consists of lowercase English letters, digits, and square brackets `'[]'`.
  * `s` is guaranteed to be **a valid** input.
  * All the integers in `s` are in the range `[1, 300]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Recursive Decode DFS | Complete Guide | Multiple Languages | Beat 100% ✔️ — [`Solution0394_DecodeString_Approach1.java`](./Solution0394_DecodeString_Approach1.java)

#### 📝 Explanation

<!-- # 🎯 Decode String Problem - The Ultimate Guide

Hey there! Let's break down this awesome string decoding problem step by step. It's like unwrapping nested gift boxes! 🎁 -->

**What's This Problem About?**

We’re given a string encoded with the following rules:
- A number `k` followed by `[...]` means repeat the substring inside the brackets `k` times.
- Input is always valid and may contain nested patterns.

We need to decode strings that look like `3[a]2[bc]` into `aaabcbc`. Think of it as:
- Numbers tell us "how many times to repeat"
- Square brackets contain "what to repeat"
- We can have nested brackets (boxes inside boxes!)

**Strategy**

We're going to use **recursion** - it's perfect for nested structures. Here's the approach:

**Visual Flow Chart**

**Examples Cases**

**Example 1: `"3[a]2[bc]"`**

**Example 2: `"3[a2[c]]"` (The Nested One!)**

**Test Cases Walkthrough**

Let's test our logic with different scenarios:

**Test Case 1: Simple**

**Test Case 2: Multiple segments**

**Test Case 3: Mixed with regular chars**

**Test Case 4: Deep nesting**

**Key Insights**

1. **Recursion is Perfect**: Each `[...]` is like a subproblem
2. **Index by Reference**: We pass `i` by reference so all recursive calls share the same position
3. **State Management**: Each recursive level has its own `result` and `num`
4. **Natural Parsing**: We process characters one by one, making decisions based on what we see

<!-- ## 🔧 The Code (With Human-Like Comments!)

 -->

**Why this solution?**

- **Time Complexity**: $$O(n)$$ where n is the final decoded length
- **Space Complexity**: $$O(n)$$ for recursion stack and result string
- **Elegant**: Handles nesting naturally with recursion
- **Clean**: Each level only worries about its own scope

<!-- The beauty is in how recursion naturally handles the nested structure - each `[...]` becomes its own little world that gets resolved and passed back up! 🚀 -->

_Explanation source: [original post](https://leetcode.com/problems/decode-string/solutions/7175313/)_

```java
import java.util.*;

public class Solution0394_DecodeString_Approach1 {
    int i = 0;
    public String decodeString(String s) {
        i = 0;
        return decode(s);
    }
    private String decode(String s) {
        StringBuilder res = new StringBuilder();
        int num = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
                i++;
            } else if (c == '[') {
                i++;
                String inner = decode(s);
                for (int k = 0; k < num; k++) res.append(inner);
                num = 0;
            } else if (c == ']') {
                i++;
                return res.toString();
            } else {
                res.append(c);
                i++;
            }
        }
        return res.toString();
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0394_DecodeString_Approach2.java`](./Solution0394_DecodeString_Approach2.java)

```java
import java.util.*;

public class Solution0394_DecodeString_Approach2 {
    
    int index = 0; 
    
    public String decodeString(String s) {
        
        StringBuilder decoded = new StringBuilder();
        while (index < s.length() && s.charAt(index) != ']') {
            
            // character is a letter of encoded
            if (!Character.isDigit(s.charAt(index))) decoded.append(s.charAt(index++));
            
            // character is number or [ ]
            else {
                int k = 0;
                
                // case: number
                while (index < s.length() && Character.isDigit(s.charAt(index))) k = k * 10 + s.charAt(index++) - '0';
                
                // case: [
                index++;
                String answer = decodeString(s);
                
                // case: ]
                index++;
                
                // add k*encoded to decoded
                while (k-- > 0) decoded.append(answer);
            }
        }
        return new String(decoded);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0394_DecodeString_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0394_decode_string/java/Solution0394_DecodeString_Approach1Test.java)
- [`Solution0394_DecodeString_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0394_decode_string/java/Solution0394_DecodeString_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
