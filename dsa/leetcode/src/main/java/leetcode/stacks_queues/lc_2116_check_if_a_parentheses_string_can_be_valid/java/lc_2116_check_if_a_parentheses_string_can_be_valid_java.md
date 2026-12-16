<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2116 — Check if a Parentheses String Can Be Valid

### *Stacks & Queues · String, Stack, Greedy, Bracket Sequences*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2116** | 🟡 Medium | String, Stack, Greedy, Bracket Sequences | [`Solution2116_CheckIfAParenthesesStringCanBeValid_Approach1.java`](./Solution2116_CheckIfAParenthesesStringCanBeValid_Approach1.java) · [`Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2.java`](./Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2.java) · [`Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3.java`](./Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-a-parentheses-string-can-be-valid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A parentheses string is a **non-empty** string consisting only of `'('` and `')'`. It is valid if **any** of the following conditions is **true** :

  * It is `()`.
  * It can be written as `AB` (`A` concatenated with `B`), where `A` and `B` are valid parentheses strings.
  * It can be written as `(A)`, where `A` is a valid parentheses string.



You are given a parentheses string `s` and a string `locked`, both of length `n`. `locked` is a binary string consisting only of `'0'`s and `'1'`s. For **each** index `i` of `locked`,

  * If `locked[i]` is `'1'`, you **cannot** change `s[i]`.
  * But if `locked[i]` is `'0'`, you **can** change `s[i]` to either `'('` or `')'`.



Return `true` _if you can make`s` a valid parentheses string_. Otherwise, return `false`.

**Example 1:**

![](./images/lc_2116_check_if_a_parentheses_string_can_be_valid_img1.png)
    
    
    **Input:** s = "))()))", locked = "010100"
    **Output:** true
    **Explanation:** locked[1] == '1' and locked[3] == '1', so we cannot change s[1] or s[3].
    We change s[0] and s[4] to '(' while leaving s[2] and s[5] unchanged to make s valid.

**Example 2:**
    
    
    **Input:** s = "()()", locked = "0000"
    **Output:** true
    **Explanation:** We do not need to make any changes because s is already valid.
    

**Example 3:**
    
    
    **Input:** s = ")", locked = "0"
    **Output:** false
    **Explanation:** locked permits us to change s[0]. 
    Changing s[0] to either '(' or ')' will not make s valid.
    

**Example 4:**
    
    
    **Input:** s = "(((())(((())", locked = "111111010111"
    **Output:** true
    **Explanation:** locked permits us to change s[6] and s[8]. 
    We change s[6] and s[8] to ')' to make s valid.
    

**Constraints:**

  * `n == s.length == locked.length`
  * `1 <= n <= 10^5`
  * `s[i]` is either `'('` or `')'`.
  * `locked[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2116_CheckIfAParenthesesStringCanBeValid_Approach1.java`](./Solution2116_CheckIfAParenthesesStringCanBeValid_Approach1.java)

```java
import java.util.*;

public class Solution2116_CheckIfAParenthesesStringCanBeValid_Approach1 {

    public boolean canBeValid(String s, String locked) {
        int length = s.length();

        // If length of string is odd, return false.
        if (length % 2 == 1) {
            return false;
        }

        Stack<Integer> openBrackets = new Stack<>();
        Stack<Integer> unlocked = new Stack<>();

        // Iterate through the string to handle '(' and ')'
        for (int i = 0; i < length; i++) {
            if (locked.charAt(i) == '0') {
                unlocked.push(i);
            } else if (s.charAt(i) == '(') {
                openBrackets.push(i);
            } else if (s.charAt(i) == ')') {
                if (!openBrackets.empty()) {
                    openBrackets.pop();
                } else if (!unlocked.empty()) {
                    unlocked.pop();
                } else {
                    return false;
                }
            }
        }

        // Match remaining open brackets with unlocked characters
        while (
            !openBrackets.empty() &&
            !unlocked.empty() &&
            openBrackets.peek() < unlocked.peek()
        ) {
            openBrackets.pop();
            unlocked.pop();
        }

        if (!openBrackets.empty()) {
            return false;
        }

        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2.java`](./Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2.java)

```java
import java.util.*;

public class Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2 {

    public boolean canBeValid(String s, String locked) {
        int length = s.length();

        // If length of string is odd, return false.
        if (length % 2 == 1) {
            return false;
        }
        int openBrackets = 0;
        int unlocked = 0;

        // Iterate through the string to handle '(' and ')'.
        for (int i = 0; i < length; i++) {
            if (locked.charAt(i) == '0') {
                unlocked++;
            } else if (s.charAt(i) == '(') {
                openBrackets++;
            } else if (s.charAt(i) == ')') {
                if (openBrackets > 0) {
                    openBrackets--;
                } else if (unlocked > 0) {
                    unlocked--;
                } else {
                    return false;
                }
            }
        }

        // Match remaining open brackets with unlocked characters.
        int balance = 0;
        for (int i = length - 1; i >= 0; i--) {
            if (locked.charAt(i) == '0') {
                balance--;
                unlocked--;
            } else if (s.charAt(i) == '(') {
                balance++;
                openBrackets--;
            } else if (s.charAt(i) == ')') {
                balance--;
            }
            if (balance > 0) {
                return false;
            }
        }

        if (openBrackets > 0) {
            return false;
        }

        return true;
    }
}
```

### 💡 Approach 3: ✅🔥Simple Balance -> 2 Methods Detailed Solution  — [`Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3.java`](./Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

The problem involves determining if a string of parentheses (`s`) can be rearranged into a valid format using unlocked positions. A valid string must satisfy:
- Every `)` has a matching `(` before it.
- The total count of `(` and `)` is balanced.

Key observation:
Unlocked positions (`locked[i] == '0'`) can act as either `(` or `)`, which provides flexibility. This flexibility can be managed using stacks to track indices of open parentheses and unlocked positions.
**13 Jan Solution [Leetcode](https://leetcode.com/problems/minimum-length-of-string-after-operations/solutions/6271294/simple-even-odd-count-detailed-explanation/)**

---

**🚀 Approach 1**

**Step 1: Handle Odd-Length Strings**

- A valid parentheses string must have an even length. If `s.length()` is odd, immediately return `false`.

**Step 2: Traverse String and Use Stacks**

- Use two stacks:
  - `openIndices` to store indices of locked `(`.
  - `unlockedIndices` to store indices of unlocked positions (`locked[i] == '0'`).
- For every character:
  - If it’s unlocked, push its index to `unlockedIndices`.
  - If it’s `(`, push its index to `openIndices`.
  - If it’s `)`, try to match it:
    - First, use any available `(` from `openIndices`.
    - If `openIndices` is empty, use an unlocked position from `unlockedIndices`.
    - If both are empty, return `false` (unmatched `)`).

**Step 3: Match Remaining Open Parentheses with Unlocked Positions**

- After the traversal, there might still be unmatched `(` in `openIndices`.
- Use available indices from `unlockedIndices` to match them.
- Ensure the indices of unlocked positions come **after** the open parentheses they match.

**Step 4: Final Check**

- If `openIndices` is empty after matching, return `true`; otherwise, return `false`.

---
**⏱️ Complexity**

- **Time Complexity**:
  $$O(n)$$ — Single traversal of the string and stack operations are $O(1)$.

- **Space Complexity**:
  $$O(n)$$ — Stacks store indices of unmatched parentheses or unlocked positions.

**Approach 2**

1. **Check from left to right**:
   - Traverse the string, treating every `(` and unlocked position (`0`) as potential open brackets.
   - If the number of close brackets `)` exceeds the available open brackets, the string cannot be valid.

2. **Check from right to left**:
   - Traverse the string in reverse, treating every `)` and unlocked position (`0`) as potential close brackets.
   - If the number of open brackets `(` exceeds the available close brackets, the string cannot be valid.

3. If both passes succeed, it means the flexible positions can accommodate the required parentheses to balance the string.

**Complexity**

- **Time complexity**:
  $$O(n)$$ - Each pass (left-to-right and right-to-left) processes the string in linear time.

- **Space complexity**:
  $$O(1)$$ - No additional space is used other than a few integer counters.
**[Telegram](https://t.me/leetmath)**

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/check-if-a-parentheses-string-can-be-valid/solutions/6267067/)_

```java
import java.util.*;

import java.util.Stack;

public class Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3 {
    public boolean canBeValid(String s, String locked) {
        int stringLength = s.length();
        if (stringLength % 2 == 1) {
            return false;
        }

        Stack<Integer> openIndices = new Stack<>();
        Stack<Integer> unlockedIndices = new Stack<>();

        // Traverse the string
        for (int i = 0; i < stringLength; i++) {
            if (locked.charAt(i) == '0') {
                unlockedIndices.push(i);
            } else if (s.charAt(i) == '(') {
                openIndices.push(i);
            } else if (s.charAt(i) == ')') {
                if (!openIndices.isEmpty()) {
                    openIndices.pop();
                } else if (!unlockedIndices.isEmpty()) {
                    unlockedIndices.pop();
                } else {
                    return false;
                }
            }
        }

        // Match remaining open parentheses
        while (!openIndices.isEmpty() && !unlockedIndices.isEmpty() &&
               openIndices.peek() < unlockedIndices.peek()) {
            openIndices.pop();
            unlockedIndices.pop();
        }

        // Final check
        if (openIndices.isEmpty() && !unlockedIndices.isEmpty()) {
            return unlockedIndices.size() % 2 == 0;
        }

        return openIndices.isEmpty();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2116_CheckIfAParenthesesStringCanBeValid_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2116_check_if_a_parentheses_string_can_be_valid/java/Solution2116_CheckIfAParenthesesStringCanBeValid_Approach1Test.java)
- [`Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2116_check_if_a_parentheses_string_can_be_valid/java/Solution2116_CheckIfAParenthesesStringCanBeValid_Approach2Test.java)
- [`Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2116_check_if_a_parentheses_string_can_be_valid/java/Solution2116_CheckIfAParenthesesStringCanBeValid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
