<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1249 — Minimum Remove to Make Valid Parentheses

### *Stacks & Queues · String, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1249** | 🟡 Medium | String, Stack | [`Solution1249_MinimumRemoveToMakeValidParentheses.java`](./Solution1249_MinimumRemoveToMakeValidParentheses.java) | [Open Problem](https://leetcode.com/problems/minimum-remove-to-make-valid-parentheses/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string s of `'('` , `')'` and lowercase English characters.

Your task is to remove the minimum number of parentheses ( `'('` or `')'`, in any positions ) so that the resulting _parentheses string_ is valid and return **any** valid string.

Formally, a _parentheses string_ is valid if and only if:

  * It is the empty string, contains only lowercase characters, or
  * It can be written as `AB` (`A` concatenated with `B`), where `A` and `B` are valid strings, or
  * It can be written as `(A)`, where `A` is a valid string.



**Example 1:**
    
    
    **Input:** s = "lee(t(c)o)de)"
    **Output:** "lee(t(c)o)de"
    **Explanation:** "lee(t(co)de)" , "lee(t(c)ode)" would also be accepted.
    

**Example 2:**
    
    
    **Input:** s = "a)b(c)d"
    **Output:** "ab(c)d"
    

**Example 3:**
    
    
    **Input:** s = "))(("
    **Output:** ""
    **Explanation:** An empty string is also valid.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is either `'('` , `')'`, or lowercase English letter.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1249_MinimumRemoveToMakeValidParentheses.java`](./Solution1249_MinimumRemoveToMakeValidParentheses.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

*Note: Code is Re Formatted using chatgpt for bettter Comments and variable names so that you can better understand..*
**Personal opinion**

Leetcode is trying to teach us Stack DS so before doing this you should try the daily problem of day before yesterday
https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/description/ and then yesterday
https://leetcode.com/problems/make-the-string-great/description/
and then this problem.
i hope next day we will get another problem of stack DS.
**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Imagine a shoe store where each customer needs a matching pair of shoes.

**Preparing:**

- The store manager sets up empty shelves for left and right shoes (startPart and endPart).
- They get a list of all customers\' shoe requests (char[] arr).
- They have a counter to track the number of customers who still need a left shoe (openParenthesesCount).

**First Pass: Finding Extra Right Shoes:**

- The manager goes through the list one customer at a time.
- If a customer needs a left shoe (arr[i] == \'(\'), they increase the counter.
- If a customer needs a right shoe (`arr[i] == \')\'), they check:
- If no customers need left shoes (openParenthesesCount == 0), the right shoe is extra (arr[i] = \'*\'). They mark it for return.
- If there are customers needing left shoes, a pair is made, and the counter goes down.

**Second Pass: Finding Extra Left Shoes:**

- The manager starts from the end of the list, looking for extra left shoes.
- If a customer needs a left shoe (arr[i] == \'(\') and there are still customers needing right shoes (openParenthesesCount > 0), the left shoe is extra. They mark it for return.

 **Arranging the Shelves:**

- The manager takes all non-marked shoes (arr[i] != \'*\') and puts them neatly on the shelves.

**Displaying the Shoes:**

- They beautifully display the matching pairs from the shelves (result).

**Approach**

<!-- Describe your approach to solving the problem. -->
**Initialization:**
- Initialize pointers for the start and end of the string, variables to store the start and end parts of the string, and the final result. Convert the input string into a character array for easier manipulation.

**First Pass:**
- Iterate through the string from left to right. Track the count of open parentheses encountered. If an excess closing parenthesis is encountered (i.e., a closing parenthesis with no matching opening parenthesis), mark it with \'*\'. Keep track of the count of open parentheses encountered.

**Second Pass:**
- Iterate through the string from right to left. If there are excess opening parentheses remaining (i.e., opening parentheses with no matching closing parenthesis), mark them with \'*\'.

**Filtering:**
- Filter out the marked characters (\'*\') from the character array, leaving only the valid parentheses.

**Construct Result:**
- Construct the result string from the filtered character array.

**Return Result:**
- Return the final result string, which contains the minimum number of parentheses required to make the input string valid.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n)

**Approach -1  Without Stack**

**Approach -2 With Stack**

_Explanation source: [original post](https://leetcode.com/problems/minimum-remove-to-make-valid-parentheses/solutions/4980158/)_

```java
import java.util.*;

public class Solution1249_MinimumRemoveToMakeValidParentheses {
    public String minRemoveToMakeValid(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1249_MinimumRemoveToMakeValidParenthesesTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1249_minimum_remove_to_make_valid_parentheses/java/Solution1249_MinimumRemoveToMakeValidParenthesesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
