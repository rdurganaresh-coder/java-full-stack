<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #385 — Mini Parser

### *Stacks & Queues · String, Stack, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#385** | 🟡 Medium | String, Stack, Depth-First Search | [`Solution0385_MiniParser.java`](./Solution0385_MiniParser.java) | [Open Problem](https://leetcode.com/problems/mini-parser/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string s represents the serialization of a nested list, implement a parser to deserialize it and return _the deserialized_ `NestedInteger`.

Each element is either an integer or a list whose elements may also be integers or other lists.

**Example 1:**
    
    
    **Input:** s = "324"
    **Output:** 324
    **Explanation:** You should return a NestedInteger object which contains a single integer 324.
    

**Example 2:**
    
    
    **Input:** s = "[123,[456,[789]]]"
    **Output:** [123,[456,[789]]]
    **Explanation:** Return a NestedInteger object containing a nested list with 2 elements:
    1. An integer containing value 123.
    2. A nested list containing two elements:
        i.  An integer containing value 456.
        ii. A nested list with one element:
             a. An integer containing value 789
    

**Constraints:**

  * `1 <= s.length <= 5 * 10^4`
  * `s` consists of digits, square brackets `"[]"`, negative sign `'-'`, and commas `','`.
  * `s` is the serialization of valid `NestedInteger`.
  * All the values in the input are in the range `[-10^6, 10^6]`.

---

## ☕ Java Solutions

### 💡 Approach 1: beats 96%, using recursion and stack  — [`Solution0385_MiniParser.java`](./Solution0385_MiniParser.java)

#### 📝 Explanation

**385. Mini Parser**

**Intuition**

The string can represent either:

- A **single integer**, or
- A **nested list** containing integers and other nested lists.

The idea is to parse the string character by character.

- If we encounter digits (or `-`), we build the current integer.
- If we encounter a comma, the current integer (if any) is complete and is added to the current `NestedInteger`.
- If we encounter another `'['`, we recursively parse that complete nested substring.
- At the end, we either:
  - set the value directly (for a single integer), or
  - add the last parsed integer to the list.

Recursion naturally matches the recursive structure of nested lists.

---

**Approach**

1. Check whether the string starts with `'['`.
   - If not, it represents a single integer.
   - Otherwise, it represents a nested list.

2. Traverse the string from left to right.
   - Collect digits (and negative sign) using a `StringBuilder`.
   - On encountering a comma:
     - Convert the accumulated digits into an integer.
     - Add it to the current `NestedInteger`.
   - On encountering `'['`:
     - Find the matching closing bracket using a counter.
     - Recursively deserialize that substring.
     - Add the returned `NestedInteger` to the current list.

3. After traversal, process any remaining number.

4. Return the constructed `NestedInteger`.

---

**Complexity**

- **Time Complexity:**
  `O(n²)` in the worst case because each recursive call creates a substring that is scanned again.

- **Space Complexity:**
  `O(n)` due to recursion depth and temporary strings.

---

**Example**

**Input**

**Parsing**

The parser:

- Reads `123` → adds integer.
- Encounters another `[` → recursively parses `[456,[789]]`.
- Inside that call:
  - Reads `456`.
  - Recursively parses `[789]`.
- Returns the fully constructed nested structure.

---

**Trick**

Recursion is the perfect fit because every nested list has the **same structure** as the original input.

Whenever you encounter `'['`, recursively parse until its matching `']'`, then add the returned `NestedInteger` to the current list.

_Explanation source: [original post](https://leetcode.com/problems/mini-parser/solutions/8429083/)_

```java
import java.util.*;

/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * public interface NestedInteger {
 *     public NestedInteger();
 *     public NestedInteger(int value);
 *     public boolean isInteger();
 *     public Integer getInteger();
 *     public void setInteger(int value);
 *     public void add(NestedInteger ni);
 *     public List<NestedInteger> getList();
 * }
 */

public class Solution0385_MiniParser {

    public NestedInteger deserialize(String s) {

        NestedInteger ns = new NestedInteger();

        int n = s.length();
        int i = 0;

        // Whether current object represents a list
        boolean isList = false;

        // Ignore the outer closing bracket if this is a list
        int t = n;

        if (s.charAt(i) == '[') {
            isList = true;
            i++;
            t--;
        }

        StringBuilder sb = new StringBuilder();

        while (i < t) {

            char c = s.charAt(i);

            // Build the current integer
            if (Character.isDigit(c) || c == '-') {
                sb.append(c);
                i++;
            }

            // Integer completed
            else if (c == ',') {

                isList = true;

                if (sb.length() != 0) {
                    ns.add(new NestedInteger(Integer.parseInt(sb.toString())));
                }

                sb = new StringBuilder();
                i++;
            }

            // Nested list starts
            else if (c == '[') {

                isList = true;

                int count = 1;
                sb.append(c);
                i++;

                // Find the matching closing bracket
                while (count != 0 && i < t) {

                    c = s.charAt(i);
                    sb.append(c);

                    if (c == '[')
                        count++;
                    else if (c == ']')
                        count--;

                    i++;
                }

                // Recursively deserialize the nested list
                ns.add(deserialize(sb.toString()));

                sb = new StringBuilder();
            }
        }

        // Process the final number (if any)
        if (sb.length() != 0) {

            if (isList)
                ns.add(new NestedInteger(Integer.parseInt(sb.toString())));
            else
                ns.setInteger(Integer.parseInt(sb.toString()));
        }

        return ns;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0385_MiniParserTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0385_mini_parser/java/Solution0385_MiniParserTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
