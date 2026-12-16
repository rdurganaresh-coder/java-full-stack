<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1541 — Minimum Insertions to Balance a Parentheses String

### *Stacks & Queues · String, Stack, Greedy, Bracket Sequences*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1541** | 🟡 Medium | String, Stack, Greedy, Bracket Sequences | [`Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach1.java`](./Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach1.java) · [`Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2.java`](./Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2.java) · [`Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3.java`](./Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-insertions-to-balance-a-parentheses-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a parentheses string `s` containing only the characters `'('` and `')'`. A parentheses string is **balanced** if it can be formed using the following rules:

  * The empty string is balanced.
  * If `A` is balanced, then `'('` \+ `A` \+ `'))'` is balanced.
  * If `A` and `B` are balanced, then their concatenation is balanced.



In other words, every left parenthesis `'('` must have a corresponding pair of two consecutive right parentheses `'))'` that comes after it, and every right parenthesis must belong to exactly one such matching pair.

For example, `"())"`, `"())(())))"` and `"(())())))"` are balanced, while `")()"`, `"()))"` and `"(()))"` are not balanced.

You can insert the characters `'('` and `')'` at any position of the string to balance it if needed.

Return the **minimum** number of insertions needed to make `s` balanced.

**Example 1:**

**Input:** s = "(()))"

**Output:** 1

**Explanation:**

The second `'('` is matched with two consecutive `')'`, but the first `'('` has only one matching `')'`. We need to insert one more `')'` at the end to make the string `"(())))"`, which is balanced.

**Example 2:**

**Input:** s = "())"

**Output:** 0

**Explanation:**

The string is already balanced because its `'('` is followed by two consecutive `')'`, and both right parentheses belong to that matching pair.

**Example 3:**

**Input:** s = "))())("

**Output:** 3

**Explanation:**

Insert `'('` at the beginning to match the first `'))'`, and insert `'))'` at the end to match the last `'('`. Three insertions are needed in total.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of `'('` and `')'` only.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach1.java`](./Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach1.java)

```java
import java.util.*;

public class Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach1 {

    public int minInsertions(String s) {
        int insertions = 0;
        int leftCount = 0;
        int length = s.length();
        int index = 0;
        while (index < length) {
            char c = s.charAt(index);
            if (c == '(') {
                leftCount++;
                index++;
            } else {
                if (leftCount > 0) {
                    leftCount--;
                } else {
                    insertions++;
                }
                if (index < length - 1 && s.charAt(index + 1) == ')') {
                    index += 2;
                } else {
                    insertions++;
                    index++;
                }
            }
        }
        insertions += leftCount * 2;
        return insertions;
    }
}
```

### 💡 Approach 2: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2.java`](./Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2.java)

#### 📝 Explanation

---

**Approach**

1. Use two counters: `ans` for insertions and `x` for unmatched `'('`.
2. Traverse the string:
   - If the current character is `'('`, increment `x`.
   - If it is `')'`, check the next character:
     - If the next character is also `')'`, skip it and treat them as a pair.
     - Otherwise, increment `ans` to insert the missing `')'`.
   - If `x == 0`, insert a missing `'('` and increment `ans`. Otherwise, decrement `x`.
3. After the loop, each unmatched `'('` needs two `')'`, so add `2 * x` to `ans`.
4. Return `ans`.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-insertions-to-balance-a-parentheses-string/solutions/8563518/)_

```java
import java.util.*;

public class Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2 {
    public int minInsertions(String s) {
        int ans = 0, x = 0;
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            if (s.charAt(i) == '(') {
                ++x;
            } else {
                if (i < n - 1 && s.charAt(i + 1) == ')') {
                    ++i;
                } else {
                    ++ans;
                }
                if (x == 0) {
                    ++ans;
                } else {
                    --x;
                }
            }
        }
        ans += x << 1;
        return ans;
    }
}
```

### 💡 Approach 3: [Using Stack🔥] | Beginner Friendly Explanation🚀 | Java, Python3, C++, JavaScript — [`Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3.java`](./Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3.java)

#### 📝 Explanation

**Intuition**

We need to make a given string of parentheses **balanced** by inserting the minimum number of characters.
- A valid **balanced** sequence consists of pairs `"()"` or `"()))"`.
- We use a **stack** to track open parentheses `'('` and count the required insertions.

Key Observations:
1. Each `'('` requires exactly **two** `')'` to balance it.
2. If a `')'` is found:
   - If another `')'` follows, it's already a valid `"))"` pair.
   - If **not**, we need **one extra `')'`** to form a valid pair.
3. If an **unmatched `'('`** remains, it requires **two `')'`** to balance.

**Approach**

1. **Iterate through the string**:
   - If `'('` is found, **push it to stack**.
   - If `')'` is found:
     - If it has another `')'` after it → **Pair is valid** (move `i++`).
     - If it **does not** → **One more `')'` is needed** (increment `count`).
2. If stack has unmatched `'('`, each needs **two `')'`** to balance.

**Complexity**

- **Time Complexity:** $$O(n)$$ (single pass through `s`).
- **Space Complexity:** $$O(n)$$ (stack usage in worst case).

_Explanation source: [original post](https://leetcode.com/problems/minimum-insertions-to-balance-a-parentheses-string/solutions/6573854/)_

```java
import java.util.*;

import java.util.Stack;

public class Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3 {
    public int minInsertions(String s) {
        Stack<Character> stack = new Stack<>();
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push('('); // Push opening bracket
            } else {
                if (stack.isEmpty()) {
                    // No matching '(' found
                    if (i != s.length() - 1 && s.charAt(i + 1) == ')') {
                        count++; // One insertion needed
                        i++; // Skip next ')'
                    } else {
                        count += 2; // Need two insertions
                    }
                } else {
                    // Matching '(' found
                    if (i != s.length() - 1 && s.charAt(i + 1) == ')') {
                        stack.pop();
                        i++; // Skip next ')'
                    } else {
                        count++; // Need one more ')'
                        stack.pop();
                    }
                }
            }
        }

        return count + stack.size() * 2; // Each unmatched '(' needs two ')'
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1541_minimum_insertions_to_balance_a_parentheses_string/java/Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach1Test.java)
- [`Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1541_minimum_insertions_to_balance_a_parentheses_string/java/Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach2Test.java)
- [`Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1541_minimum_insertions_to_balance_a_parentheses_string/java/Solution1541_MinimumInsertionsToBalanceAParenthesesString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
