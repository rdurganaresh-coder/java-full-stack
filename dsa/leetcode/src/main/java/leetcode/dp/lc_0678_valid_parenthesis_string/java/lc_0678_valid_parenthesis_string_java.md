<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #678 — Valid Parenthesis String

### *Dynamic Programming · String, Dynamic Programming, Stack, Greedy, Bracket Sequences*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#678** | 🟡 Medium | String, Dynamic Programming, Stack, Greedy, Bracket Sequences | [`Solution0678_ValidParenthesisString_Approach1.java`](./Solution0678_ValidParenthesisString_Approach1.java) · [`Solution0678_ValidParenthesisString_Approach2.java`](./Solution0678_ValidParenthesisString_Approach2.java) · [`Solution0678_ValidParenthesisString_Approach3.java`](./Solution0678_ValidParenthesisString_Approach3.java) | [Open Problem](https://leetcode.com/problems/valid-parenthesis-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` containing only three types of characters: `'('`, `')'` and `'*'`, return `true` _if_ `s` _is**valid**_.

The following rules define a **valid** string:

  * Any left parenthesis `'('` must have a corresponding right parenthesis `')'`.
  * Any right parenthesis `')'` must have a corresponding left parenthesis `'('`.
  * Left parenthesis `'('` must go before the corresponding right parenthesis `')'`.
  * `'*'` could be treated as a single right parenthesis `')'` or a single left parenthesis `'('` or an empty string `""`.



**Example 1:**
    
    
    **Input:** s = "()"
    **Output:** true
    

**Example 2:**
    
    
    **Input:** s = "(*)"
    **Output:** true
    

**Example 3:**
    
    
    **Input:** s = "(*))"
    **Output:** true
    

**Example 4:**
    
    
    **Input:** s = "("
    **Output:** false
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s[i]` is `'('`, `')'` or `'*'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0678_ValidParenthesisString_Approach1.java`](./Solution0678_ValidParenthesisString_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The idea is to similar to validate a string only contains '(' and ')'. But extend it to tracking the lower and upper bound of valid '(' counts. My thinking process is as following.

scan from left to right, and record counts of unpaired \u2018(\u2019 for all possible cases. For \u2018(\u2019 and \u2018)\u2019, it is straightforward, just increment and decrement all counts, respectively.
When the character is '\\*', there are three cases, \u2018(\u2019, empty, or \u2018)\u2019, we can think those three cases as three branches in the ongoing route.
Take \u201c(**())\u201d as an example. There are 6 chars:
----At step 0: only one count = 1.
----At step 1: the route will be diverted into three branches.
so there are three counts: 1 - 1, 1, 1 + 1 which is 0, 1, 2, for \u2018)\u2019, empty and \u2018(\u2019 respectively.
----At step 2 each route is diverged into three routes again. so there will be 9 possible routes now.
--\tFor count = 0, it will be diverted into 0 \u2013 1, 0, 0 + 1, which is -1, 0, 1, but when the count is -1, that means there are more \u2018)\u2019s than \u2018(\u2019s, and we need to stop early at that route, since it is invalid. we end with 0, 1.
--\tFor count = 1, it will be diverted into 1 \u2013 1, 1, 1 + 1, which is 0, 1, 2
--\tFor count = 2, it will be diverted into 2 \u2013 1, 2, 2 + 1, which is 1, 2, 3
To summarize step 2, we end up with counts of 0,1,2,3
----At step 3, increment all counts --> 1,2,3,4
----At step 4, decrement all counts --> 0,1,2,3
----At step 5, decrement all counts --> -1, 0,1,2,  the route with count -1 is invalid, so stop early at that route. Now we have 0,1,2.
In the very end, we find that there is a route that can reach count == 0. Which means all \u2018(\u2019 and \u2018)\u2019 are cancelled. So, the original String is valid.
Another finding is counts of unpaired \u2018(\u2019 for all valid routes are consecutive integers. So we only need to keep a lower and upper bound of that consecutive integers to save space.
One case doesn\u2019t show up in the example is: if the upper bound is negative, that means all routes have more \u2018)\u2019 than \u2018(\u2019 --> all routes are invalid --> stop and return false.

Hope this explanation helps.

_Explanation source: [original post](https://leetcode.com/problems/valid-parenthesis-string/solutions/107577/)_

```java
import java.util.*;

public class Solution0678_ValidParenthesisString_Approach1 {
    public boolean checkValidString(String s) {
        int n = s.length();
        int[][] memo = new int[n][n];
        for (int[] row: memo) {
            Arrays.fill(row, -1);
        }
        return isValidString(0, 0, s, memo);
    }

    private boolean isValidString(int index, int openCount, String str, int[][] memo) {
        // If reached end of the string, check if all brackets are balanced
        if (index == str.length()) {
            return (openCount == 0);
        }
        // If already computed, return memoized result
        if (memo[index][openCount] != -1) {
            return memo[index][openCount] == 1;
        }
        boolean isValid = false;
        // If encountering '*', try all possibilities
        if (str.charAt(index) == '*') {
            isValid |= isValidString(index + 1, openCount + 1, str, memo); // Treat '*' as '('
            if (openCount > 0) {
                isValid |= isValidString(index + 1, openCount - 1, str, memo); // Treat '*' as ')'
            }
            isValid |= isValidString(index + 1, openCount, str, memo); // Treat '*' as empty
        } else {
            // Handle '(' and ')'
            if (str.charAt(index) == '(') {
                isValid = isValidString(index + 1, openCount + 1, str, memo); // Increment count for '('
            } else if (openCount > 0) {
                isValid = isValidString(index + 1, openCount - 1, str, memo); // Decrement count for ')'
            }
        }

        // Memoize and return the result
        memo[index][openCount] = isValid ? 1 : 0;
        return isValid;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0678_ValidParenthesisString_Approach2.java`](./Solution0678_ValidParenthesisString_Approach2.java)

```java
import java.util.*;

public class Solution0678_ValidParenthesisString_Approach2 {
    public boolean checkValidString(String s) {
        int n = s.length();
        // dp[i][j] represents if the substring starting from index i is valid with j opening brackets
        boolean[][] dp = new boolean[n + 1][n + 1];

        // base case: an empty string with 0 opening brackets is valid
        dp[n][0] = true;

        for (int index = n - 1; index >= 0; index--) {
            for (int openBracket = 0; openBracket < n; openBracket++) {
                boolean isValid = false;

                // '*' can represent '(' or ')' or '' (empty)
                if (s.charAt(index) == '*') {
                    isValid |= dp[index + 1][openBracket + 1]; // try '*' as '('
                    // opening brackets to use '*' as ')'
                    if (openBracket > 0) {
                        isValid |= dp[index + 1][openBracket - 1]; // try '*' as ')'
                    }
                    isValid |= dp[index + 1][openBracket]; // ignore '*'
                } else {
                    // If the character is not '*', it can be '(' or ')'
                    if (s.charAt(index) == '(') {
                        isValid |= dp[index + 1][openBracket + 1]; // try '('
                    } else if (openBracket > 0) {
                        isValid |= dp[index + 1][openBracket - 1]; // try ')'
                    }
                }
                dp[index][openBracket] = isValid;
            }
        }

        return dp[0][0]; // check if the entire string is valid with no excess opening brackets
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0678_ValidParenthesisString_Approach3.java`](./Solution0678_ValidParenthesisString_Approach3.java)

```java
import java.util.*;

public class Solution0678_ValidParenthesisString_Approach3 {
    public boolean checkValidString(String s) {
        // Stacks to store indices of open brackets and asterisks
        Stack<Integer> openBrackets = new Stack < > ();
        Stack<Integer> asterisks = new Stack < > ();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // If current character is an open bracket, push its index onto the stack
            if (ch == '(') {
                openBrackets.push(i);
            }
            // If current character is an asterisk, push its index onto the stack
            else if (ch == '*') {
                asterisks.push(i);
                // current character is a closing bracket ')'
            } else {
                // If there are open brackets available, use them to balance the closing bracket
                if (!openBrackets.empty()) {
                    openBrackets.pop();
                // If no open brackets are available, use an asterisk to balance the closing bracket
                } else if (!asterisks.isEmpty()) {
                    asterisks.pop();
                } else {
                    return false;
                }
            }
        }

        // Check if there are remaining open brackets and asterisks that can balance them
        while (!openBrackets.isEmpty() && !asterisks.isEmpty()) {
            // If an open bracket appears after an asterisk, it cannot be balanced, return false
            if (openBrackets.pop() > asterisks.pop()) {
                return false; // '*' before '(' which cannot be balanced.
            }
        }

        // If all open brackets are matched and there are no unmatched open brackets left, return true
        return openBrackets.isEmpty();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0678_ValidParenthesisString_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0678_valid_parenthesis_string/java/Solution0678_ValidParenthesisString_Approach1Test.java)
- [`Solution0678_ValidParenthesisString_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0678_valid_parenthesis_string/java/Solution0678_ValidParenthesisString_Approach2Test.java)
- [`Solution0678_ValidParenthesisString_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0678_valid_parenthesis_string/java/Solution0678_ValidParenthesisString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
