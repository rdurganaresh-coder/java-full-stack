<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #20 — Valid Parentheses

### *Stacks & Queues · String, Stack, Bracket Sequences*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#20** | 🟢 Easy | String, Stack, Bracket Sequences | [`Solution0020_ValidParentheses_Approach1.java`](./Solution0020_ValidParentheses_Approach1.java) · [`Solution0020_ValidParentheses_Approach2.java`](./Solution0020_ValidParentheses_Approach2.java) · [`Solution0020_ValidParentheses_Approach3.java`](./Solution0020_ValidParentheses_Approach3.java) | [Open Problem](https://leetcode.com/problems/valid-parentheses/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` containing just the characters `'('`, `')'`, `'{'`, `'}'`, `'['` and `']'`, determine if the input string is valid.

An input string is valid if:

  1. Open brackets must be closed by the same type of brackets.
  2. Open brackets must be closed in the correct order.
  3. Every close bracket has a corresponding open bracket of the same type.



**Example 1:**

**Input:** s = "()"

**Output:** true

**Example 2:**

**Input:** s = "()[]{}"

**Output:** true

**Example 3:**

**Input:** s = "(]"

**Output:** false

**Example 4:**

**Input:** s = "([])"

**Output:** true

**Example 5:**

**Input:** s = "([)]"

**Output:** false

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s` consists of parentheses only `'()[]{}'`.

---

## ☕ Java Solutions

### 💡 Approach 1: 100% Beats 0ms || Stack || Beginner Friendly || Python || Java || C++ — [`Solution0020_ValidParentheses_Approach1.java`](./Solution0020_ValidParentheses_Approach1.java)

#### 📝 Explanation

**Intuition**

We need to check if every opening bracket has a corresponding closing bracket in the correct order. A stack is a natural choice because it follows Last-In-First-Out (LIFO), which matches the bracket pairing rule.
**Approach**

1. Traverse the string character by character.

2. If it is an opening bracket ((, [, {), push it onto the stack.

3. If it is a closing bracket (), ], }):

4. Check if the stack is empty → if yes, return False.

5. Otherwise, pop from the stack and ensure the popped element matches the type of closing bracket.

6. If not matching, return False.

7. At the end, if the stack is empty, return True; otherwise, False.
**Complexity**

Time complexity:
O(n) — we traverse the string once.

Space complexity:
O(n) — in the worst case, all characters are opening brackets stored in the stack.

_Explanation source: [original post](https://leetcode.com/problems/valid-parentheses/solutions/7108838/)_

```java
import java.util.*;

public class Solution0020_ValidParentheses_Approach1 {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (ch == ')' && top != '(') {
                    return false;
                }
                if (ch == ']' && top != '[') {
                    return false;
                }
                if (ch == '}' && top != '{') {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
```

### 💡 Approach 2: 【Video】2 ways to solve this question — [`Solution0020_ValidParentheses_Approach2.java`](./Solution0020_ValidParentheses_Approach2.java)

#### 📝 Explanation

**Intuition**

Using Stack

---

**Solution Video Link**

**[⭐️ 20. Valid Parentheses video is available from here](https://youtu.be/-CGiyb1Loyc)**

**You can understand my solution with visialization and I have more +450 videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

We use `HashMap` and `Stack`. We know valid combination, so initialize the combination with `HashMap` before we iterate through the input string.

`Stack` has only open parentheses. When a close parenthesis comes, we use it as a key to find valid open parenthesis in the `mapping`. If the two parentheses(current parenthesis and the latest parenthesis in `Stack`) are not valid combination, we should return `False`.

At last, if `Stack` is empty, we should return `True`.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

**Solution 2**

We can solve this question with `Stack` only. If `Stack` has some parenthesis, we check the latest parenthesis in `Stack` and current parenthesis are valid combination.

If true, just pop the parenthesis from the `Stack` and move next, if false, add current parenthesis to the `Stack`.

At last, if `Stack` is empty, return `True`.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**Next Question**

**[⭐️ 21. Merge Two Sorted Lists video is available from here](https://youtu.be/eaRfv5VY7sI)**

_Explanation source: [original post](https://leetcode.com/problems/valid-parentheses/solutions/7358823/)_

```java
import java.util.*;

public class Solution0020_ValidParentheses_Approach2 {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> mapping = new HashMap<>();
        mapping.put(')', '(');
        mapping.put('}', '{');
        mapping.put(']', '[');

        for (char c : s.toCharArray()) {
            if (mapping.containsValue(c)) {
                stack.push(c);
            } else if (mapping.containsKey(c)) {
                if (stack.isEmpty() || mapping.get(c) != stack.pop()) {
                    return false;
                }
            }
        }

        return stack.isEmpty();        
    }
}
```

### 💡 Approach 3: 🚀✨ Best Solution Ever! 💡 Easy Implementation💻, Multi-Language 🌍 Your Coding MVP 🏆 — [`Solution0020_ValidParentheses_Approach3.java`](./Solution0020_ValidParentheses_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

The problem asks whether a string containing parentheses (`()`, `{}`, `[]`) is valid, meaning:
1. Every opening bracket has a corresponding and correctly ordered closing bracket.
2. The brackets are nested properly.

To achieve this, we can use a **stack data structure** to keep track of the opening brackets and check if the corresponding closing brackets match.

---

**🚶‍♂️ Step-by-Step Approach**

1. Create a dictionary to map closing brackets to their corresponding opening brackets for quick lookups: `hash = {')': '(', ']': '[', '}': '{'}`.
2. Initialize an empty stack. This will store opening brackets as they appear in the string.
3. Loop through each character in the string:
   - If it’s an opening bracket (`(`, `{`, `[`), push it onto the stack.
   - If it’s a closing bracket (`)`, `}`, `]`), check the top of the stack:
     - If the stack is empty or the top element doesn’t match the corresponding opening bracket, the string is invalid.
     - Otherwise, pop the top element of the stack (i.e., remove the matching opening bracket).
4. After the loop, if the stack is not empty, it means there are unmatched opening brackets, so return `False`.
5. Otherwise, the string is valid, so return `True`.

---

**🕰️ Complexity**

- **Time Complexity**: $$O(n)$$, where $$n$$ is the length of the string. Each character is processed once.
- **Space Complexity**: $$O(n)$$, as the stack may store all the characters in the worst case (e.g., all opening brackets).

---

**🔍 Dry Run**

**Input: `"({[]})"`**

1. **Step 1**: Initialize `stack = []` and `hash = {')': '(', ']': '[', '}': '{'}`.
2. **Step 2**: Iterate through the string:
   - `'('`: Push onto the stack → `stack = ['(']`.
   - `'{'`: Push onto the stack → `stack = ['(', '{']`.
   - `'['`: Push onto the stack → `stack = ['(', '{', '[']`.
   - `']'`: Matches `[` (top of the stack). Pop → `stack = ['(', '{']`.
   - `'}'`: Matches `{` (top of the stack). Pop → `stack = ['(']`.
   - `')'`: Matches `(` (top of the stack). Pop → `stack = []`.
3. **Step 3**: Stack is empty. Return `True`.

---

**🌐 Code in Multiple Languages**

**🐍 Python**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**☕ Java**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**💻 C++**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🖥️ C**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🖥️ JavaScript**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🏁 Go**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🎯 C**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🍎 Swift**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---

**🌐 TypeScript**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

---
**🚀 Kotlin**

**If this helped you, don't forget to ***upvote⬆️***! 😊**

_Explanation source: [original post](https://leetcode.com/problems/valid-parentheses/solutions/6315696/)_

```java
import java.util.*;

import java.util.Stack;

public class Solution0020_ValidParentheses_Approach3 {
    public boolean isValid(String s) {
        // Stack to store opening brackets
        Stack<Character> stack = new Stack<>();
        // Loop through the characters in the string
        for (char c : s.toCharArray()) {
            // Push opening brackets onto the stack
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                // If the stack is empty or doesn't match, return false
                if (stack.isEmpty() || 
                   (c == ')' && stack.pop() != '(') || 
                   (c == '}' && stack.pop() != '{') || 
                   (c == ']' && stack.pop() != '[')) {
                    return false;
                }
            }
        }
        // Return true if the stack is empty
        return stack.isEmpty();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0020_ValidParentheses_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0020_valid_parentheses/java/Solution0020_ValidParentheses_Approach1Test.java)
- [`Solution0020_ValidParentheses_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0020_valid_parentheses/java/Solution0020_ValidParentheses_Approach2Test.java)
- [`Solution0020_ValidParentheses_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0020_valid_parentheses/java/Solution0020_ValidParentheses_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
