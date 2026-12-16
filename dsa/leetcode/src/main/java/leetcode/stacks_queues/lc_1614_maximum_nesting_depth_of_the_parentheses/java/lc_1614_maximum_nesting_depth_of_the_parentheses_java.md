<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1614 — Maximum Nesting Depth of the Parentheses

### *Stacks & Queues · String, Stack, Bracket Sequences*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1614** | 🟢 Easy | String, Stack, Bracket Sequences | [`Solution1614_MaximumNestingDepthOfTheParentheses_Approach1.java`](./Solution1614_MaximumNestingDepthOfTheParentheses_Approach1.java) · [`Solution1614_MaximumNestingDepthOfTheParentheses_Approach2.java`](./Solution1614_MaximumNestingDepthOfTheParentheses_Approach2.java) · [`Solution1614_MaximumNestingDepthOfTheParentheses_Approach3.java`](./Solution1614_MaximumNestingDepthOfTheParentheses_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **valid parentheses string** `s`, return the **nesting depth** of __`s`. The nesting depth is the **maximum** number of nested parentheses.

**Example 1:**

**Input:** s = "(1+(2*3)+((8)/4))+1"

**Output:** 3

**Explanation:**

Digit 8 is inside of 3 nested parentheses in the string.

**Example 2:**

**Input:** s = "(1)+((2))+(((3)))"

**Output:** 3

**Explanation:**

Digit 3 is inside of 3 nested parentheses in the string.

**Example 3:**

**Input:** s = "()(())((()()))"

**Output:** 3

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of digits `0-9` and characters `'+'`, `'-'`, `'*'`, `'/'`, `'('`, and `')'`.
  * It is guaranteed that parentheses expression `s` is a VPS.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1614_MaximumNestingDepthOfTheParentheses_Approach1.java`](./Solution1614_MaximumNestingDepthOfTheParentheses_Approach1.java)

```java
import java.util.*;

public class Solution1614_MaximumNestingDepthOfTheParentheses_Approach1 {
    public int maxDepth(String s) {
        int ans = 0;

        Stack<Character> st = new Stack<Character>();
        for (Character c : s.toCharArray()) {
            if (c == '(') {
                st.push(c);
            } else if (c == ')') {
                st.pop();
            }
            
            ans = Math.max(ans, st.size());
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1614_MaximumNestingDepthOfTheParentheses_Approach2.java`](./Solution1614_MaximumNestingDepthOfTheParentheses_Approach2.java)

```java
import java.util.*;

public class Solution1614_MaximumNestingDepthOfTheParentheses_Approach2 {
    public int maxDepth(String s) {
        int ans = 0;
        int openBrackets = 0;

        for (Character c : s.toCharArray()) {
            if (c == '(') {
                openBrackets++;
            } else if (c == ')') {
                openBrackets--;
            }

            ans = Math.max(ans, openBrackets);
        }

        return ans;
    }
}
```

### 💡 Approach 3: 😼 Easier than you think: O(n); Beginner Friendly — [`Solution1614_MaximumNestingDepthOfTheParentheses_Approach3.java`](./Solution1614_MaximumNestingDepthOfTheParentheses_Approach3.java)

#### 📝 Explanation

**Problem Rehearsal**

This problem looks harder than it is. The statement uses several things that make it seem difficult.

**1. Digits and operators**

`s` contains digits and `+ - * /`, so it looks like a math expression we have to parse or evaluate. We never do either. Example 3 `"()(())((()()))"` has no digits at all and still has a valid answer. Remove everything except parentheses from Example 1:

The answer is `3` for both strings.

**2. "Valid parentheses string" (VPS)**

The term reminds us of problems where we have to check whether the brackets are valid. Here the constraints guarantee that `s` is a VPS, so there is nothing to check. We get two properties for free:

- no `)` ever appears without an open `(` before it
- every `(` gets closed by the end of the string

**3. "Nesting depth"**

The word "nesting" suggests trees or recursion. The depth at a position is just the number of `(` that are open at that moment.

**4. The hint**

The hint talks about "the depth of any character". This makes it tempting to compute the depth separately for every character, which leads straight to the brute force below.

**Brute Force and Stack**

**Brute force:** For every `(`, count the `(` minus the `)` before it and add one. Keep the maximum. Every prefix gets counted again, giving $O(n^2)$ time.

**Stack:** Push on `(`, pop on `)`, and track the largest stack size. This takes $O(n)$ time and $O(n)$ space. The stack only ever holds `(` characters, so we never use its contents, only its size.

A stack is needed when there are several bracket types and validity is not guaranteed, because `([)]` has matching counts but is still invalid. That is exactly the case in [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/description/). In our problem there is one bracket type and the string is valid, so storing the size alone is enough.

**Counting Approach**

Keep one integer `depth`:

- `(` opens a new level: `depth++`
- `)` closes the most recent level: `depth--`
- any other character: skip/ignore it

At every index, `depth` equals the number of `(` minus the number of `)` so far. That is exactly the depth from the hint, updated in $O(1)$ per character instead of recounted. Because `s` is a VPS, `depth` never goes below $0$ and ends at $0$.

The answer is the highest value `depth` ever reaches. A new maximum can only appear right after a `(`, since every other character leaves `depth` the same or lowers it. So we only compare there.

Trace for `(()(()))`:

| Index | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| Char | `(` | `(` | `)` | `(` | `(` | `)` | `)` | `)` |
| `depth` | 1 | 2 | 1 | 2 | **3** | 2 | 1 | 0 |

> We keep track of the max depth -> return 3

**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/solutions/8543744/)_

```java
import java.util.*;

public class Solution1614_MaximumNestingDepthOfTheParentheses_Approach3 {
    public int maxDepth(String s) {
        int depth = 0;
        int r = 0;
        for (char c : s.toCharArray()) {
            if (c == ')') {
                depth--;
                continue;
            }
            // Digits and operators
            if (c != '(') continue;
            depth++;
            // New max only possible after '('
            if (depth > r) r = depth;
        }
        return r;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1614_MaximumNestingDepthOfTheParentheses_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1614_maximum_nesting_depth_of_the_parentheses/java/Solution1614_MaximumNestingDepthOfTheParentheses_Approach1Test.java)
- [`Solution1614_MaximumNestingDepthOfTheParentheses_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1614_maximum_nesting_depth_of_the_parentheses/java/Solution1614_MaximumNestingDepthOfTheParentheses_Approach2Test.java)
- [`Solution1614_MaximumNestingDepthOfTheParentheses_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1614_maximum_nesting_depth_of_the_parentheses/java/Solution1614_MaximumNestingDepthOfTheParentheses_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
