<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1190 — Reverse Substrings Between Each Pair of Parentheses

### *Stacks & Queues · String, Stack, Bracket Sequences*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1190** | 🟡 Medium | String, Stack, Bracket Sequences | [`Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1.java`](./Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1.java) · [`Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2.java`](./Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2.java) · [`Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach3.java`](./Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach3.java) | [Open Problem](https://leetcode.com/problems/reverse-substrings-between-each-pair-of-parentheses/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` that consists of lower case English letters and brackets.

Reverse the strings in each pair of matching parentheses, starting from the innermost one.

Your result should **not** contain any brackets.

**Example 1:**
    
    
    **Input:** s = "(abcd)"
    **Output:** "dcba"
    

**Example 2:**
    
    
    **Input:** s = "(u(love)i)"
    **Output:** "iloveu"
    **Explanation:** The substring "love" is reversed first, then the whole string is reversed.
    

**Example 3:**
    
    
    **Input:** s = "(ed(et(oc))el)"
    **Output:** "leetcode"
    **Explanation:** First, we reverse the substring "oc", then "etco", and finally, the whole string.
    

**Constraints:**

  * `1 <= s.length <= 2000`
  * `s` only contains lower case English characters and parentheses.
  * It is guaranteed that all parentheses are balanced.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1.java`](./Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1.java)

```java
import java.util.*;

public class Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1 {

    public String reverseParentheses(String s) {
        Stack<Integer> openParenthesesIndices = new Stack<>();
        StringBuilder result = new StringBuilder();

        for (char currentChar : s.toCharArray()) {
            if (currentChar == '(') {
                // Store the current length as the start index for future reversal
                openParenthesesIndices.push(result.length());
            } else if (currentChar == ')') {
                int start = openParenthesesIndices.pop();
                // Reverse the substring between the matching parentheses
                reverse(result, start, result.length() - 1);
            } else {
                // Append non-parenthesis characters to the processed string
                result.append(currentChar);
            }
        }

        return result.toString();
    }

    private void reverse(StringBuilder sb, int start, int end) {
        while (start < end) {
            char temp = sb.charAt(start);
            sb.setCharAt(start++, sb.charAt(end));
            sb.setCharAt(end--, temp);
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2.java`](./Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2.java)

```java
import java.util.*;

public class Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2 {

    public String reverseParentheses(String s) {
        int n = s.length();
        Stack<Integer> openParenthesesIndices = new Stack<>();
        int[] pair = new int[n];

        // First pass: Pair up parentheses
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == '(') {
                openParenthesesIndices.push(i);
            }
            if (s.charAt(i) == ')') {
                int j = openParenthesesIndices.pop();
                pair[i] = j;
                pair[j] = i;
            }
        }

        // Second pass: Build the result string
        StringBuilder result = new StringBuilder();
        for (
            int currIndex = 0, direction = 1;
            currIndex < n;
            currIndex += direction
        ) {
            if (s.charAt(currIndex) == '(' || s.charAt(currIndex) == ')') {
                currIndex = pair[currIndex];
                direction = -direction;
            } else {
                result.append(s.charAt(currIndex));
            }
        }

        return result.toString();
    }
}
```

### 💡 Approach 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach3.java`](./Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach3.java)

#### 📝 Explanation

---

**Approach**

1. First, I use a stack to find the matching position of every pair of parentheses.

2. When I find `(`, I store its index in the stack.

3. When I find `)`, I take the last opening parenthesis from the stack and store both indexes as a pair.

4. Now I start from the beginning of the string and move forward.

5. If I find a normal character, I add it to the answer.

6. If I find a parenthesis, I jump to its matching parenthesis and change the direction.

7. So, every time I enter a pair of parentheses, the direction changes. This lets me read the characters in reverse without actually reversing the substring.

8. I keep doing this until the index goes outside the string.

9. Finally, I return the characters collected in the result.

---

_Explanation source: [original post](https://leetcode.com/problems/reverse-substrings-between-each-pair-of-parentheses/solutions/8542095/)_

```java
import java.util.*;

public class Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach3 { 
    public String reverseParentheses(String s) { 
        int n = s.length();
        int[] pair = new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == '(') st.push(i);
            else if (s.charAt(i) == ')') {
                int j = st.pop();
                pair[i] = j;
                pair[j] = i;
            }
        }
        StringBuilder res = new StringBuilder();
        int i = 0, dir = 1;
        while (i >= 0 && i < n) {
            if (s.charAt(i) == '(' || s.charAt(i) == ')') {
                i = pair[i];
                dir = -dir;
            } else {
                res.append(s.charAt(i));
            }
            i += dir;
        }
        return res.toString();
    } 
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1190_reverse_substrings_between_each_pair_of_parentheses/java/Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach1Test.java)
- [`Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1190_reverse_substrings_between_each_pair_of_parentheses/java/Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach2Test.java)
- [`Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1190_reverse_substrings_between_each_pair_of_parentheses/java/Solution1190_ReverseSubstringsBetweenEachPairOfParentheses_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
