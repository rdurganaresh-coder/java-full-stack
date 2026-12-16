<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #434 — Number of Segments in a String

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#434** | 🟢 Easy | String | [`Solution0434_NumberOfSegmentsInAString_Approach1.java`](./Solution0434_NumberOfSegmentsInAString_Approach1.java) · [`Solution0434_NumberOfSegmentsInAString_Approach2.java`](./Solution0434_NumberOfSegmentsInAString_Approach2.java) · [`Solution0434_NumberOfSegmentsInAString_Approach3.java`](./Solution0434_NumberOfSegmentsInAString_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-segments-in-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return _the number of segments in the string_.

A **segment** is defined to be a contiguous sequence of **non-space characters**.

**Example 1:**
    
    
    **Input:** s = "Hello, my name is John"
    **Output:** 5
    **Explanation:** The five segments are ["Hello,", "my", "name", "is", "John"]
    

**Example 2:**
    
    
    **Input:** s = "Hello"
    **Output:** 1
    

**Constraints:**

  * `0 <= s.length <= 300`
  * `s` consists of lowercase and uppercase English letters, digits, or one of the following characters `"!@#$%^&*()_+-=',.:"`.
  * The only space character in `s` is `' '`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0434_NumberOfSegmentsInAString_Approach1.java`](./Solution0434_NumberOfSegmentsInAString_Approach1.java)

```java
import java.util.*;

public class Solution0434_NumberOfSegmentsInAString_Approach1 {
    public int countSegments(String s) {
        String trimmed = s.trim();
        if (trimmed.equals("")) {
            return 0;
        }
        return trimmed.split("\\s+").length;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0434_NumberOfSegmentsInAString_Approach2.java`](./Solution0434_NumberOfSegmentsInAString_Approach2.java)

```java
import java.util.*;

public class Solution0434_NumberOfSegmentsInAString_Approach2 {
    public int countSegments(String s) {
        int segmentCount = 0;

        for (int i = 0; i < s.length(); i++) {
            if ((i == 0 || s.charAt(i-1) == ' ') && s.charAt(i) != ' ') {
                segmentCount++;
            }
        }

        return segmentCount;
    }
}
```

### 💡 Approach 3: Clean ✅ | Simple ✨ | Beats 💯% 🔥 | Easy to Understand 💡 | Efficient ⚡ | 2 Approaches 🔄 — [`Solution0434_NumberOfSegmentsInAString_Approach3.java`](./Solution0434_NumberOfSegmentsInAString_Approach3.java)

#### 📝 Explanation

---
**Approach 1 - For Python**

---

**Intuition**

When I first looked at this problem, I realized that counting segments is essentially counting words separated by spaces. Python's `split()` method does exactly this - it splits a string by whitespace and returns a list of non-empty words, making this a one-liner solution.

**Approach**

The solution leverages Python's built-in string method:
1. Use the `split()` method on the string without any arguments
2. By default, `split()` splits on any whitespace (spaces, tabs, newlines) and automatically removes empty strings from the result
3. This gives us a list containing only the actual segments (words)
4. Return the length of this list, which represents the count of segments

This approach handles multiple consecutive spaces, leading/trailing spaces, and other edge cases automatically.

**Complexity**

- Time complexity: $$O(n)$$
  where n is the length of the string. The `split()` method needs to scan through the entire string once to identify segments.

- Space complexity: $$O(n)$$
  where n is the length of the string. In the worst case (no spaces), `split()` creates a list containing the entire string as one element. With multiple segments, it stores all the segments.

**Approach 2 - For Other Language**

---

**Intuition**

When I first thought about this problem in C, I realized we need to manually track when we're inside a segment (word) versus when we're in whitespace. The key insight is that we increment our count only when we transition from whitespace to a non-space character, marking the start of a new segment.

**Approach**

The solution uses a state-based traversal of the string:
1. Initialize a counter to track the number of segments
2. Use a flag `inSegment` to track whether we're currently inside a word or not
3. Iterate through each character in the string using pointer arithmetic
4. For each character:
   - If it's not a space AND we're not currently in a segment, we've found a new segment start: Increment the counter set `inSegment` to 1 to mark that we're now inside a word
   - If it's a space, set `inSegment` to 0 to mark that we're outside any segment
5. Move to the next character by incrementing the pointer
6. Return the total count after processing all characters

This approach correctly handles multiple consecutive spaces and leading/trailing spaces.

**Complexity**

- Time complexity: $$O(n)$$
  where n is the length of the string. We traverse the string once, examining each character exactly once.

- Space complexity: $$O(1)$$
  We only use two integer variables (count and inSegment) regardless of the input size.

**Please note that all the code was written entirely by me. The explanation of the solution has been rephrased by AI to enhance clarity and understanding. Thank you for your understanding.**

_Explanation source: [original post](https://leetcode.com/problems/number-of-segments-in-a-string/solutions/7318430/)_

```java
import java.util.*;

public class Solution0434_NumberOfSegmentsInAString_Approach3 {
    public int countSegments(String s) {
        int count = 0;
        boolean inSegment = false;
        for (char c : s.toCharArray()) {
            if (c != ' ' && !inSegment) {
                count++;
                inSegment = true;
            } else if (c == ' ') {
                inSegment = false;
            }
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0434_NumberOfSegmentsInAString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0434_number_of_segments_in_a_string/java/Solution0434_NumberOfSegmentsInAString_Approach1Test.java)
- [`Solution0434_NumberOfSegmentsInAString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0434_number_of_segments_in_a_string/java/Solution0434_NumberOfSegmentsInAString_Approach2Test.java)
- [`Solution0434_NumberOfSegmentsInAString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0434_number_of_segments_in_a_string/java/Solution0434_NumberOfSegmentsInAString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
