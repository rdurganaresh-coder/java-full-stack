<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #921 — Minimum Add to Make Parentheses Valid

### *Stacks & Queues · String, Stack, Greedy, Bracket Sequences*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#921** | 🟡 Medium | String, Stack, Greedy, Bracket Sequences | [`Solution0921_MinimumAddToMakeParenthesesValid_Approach1.java`](./Solution0921_MinimumAddToMakeParenthesesValid_Approach1.java) · [`Solution0921_MinimumAddToMakeParenthesesValid_Approach2.java`](./Solution0921_MinimumAddToMakeParenthesesValid_Approach2.java) · [`Solution0921_MinimumAddToMakeParenthesesValid_Approach3.java`](./Solution0921_MinimumAddToMakeParenthesesValid_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A parentheses string is valid if and only if:

  * It is the empty string,
  * It can be written as `AB` (`A` concatenated with `B`), where `A` and `B` are valid strings, or
  * It can be written as `(A)`, where `A` is a valid string.



You are given a parentheses string `s`. In one move, you can insert a parenthesis at any position of the string.

  * For example, if `s = "()))"`, you can insert an opening parenthesis to be `"(**(**)))"` or a closing parenthesis to be `"())**)**)"`.



Return _the minimum number of moves required to make_`s` _valid_.

**Example 1:**
    
    
    **Input:** s = "())"
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** s = "((("
    **Output:** 3
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s[i]` is either `'('` or `')'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0921_MinimumAddToMakeParenthesesValid_Approach1.java`](./Solution0921_MinimumAddToMakeParenthesesValid_Approach1.java)

```java
import java.util.*;

public class Solution0921_MinimumAddToMakeParenthesesValid_Approach1 {

    public int minAddToMakeValid(String s) {
        int openBrackets = 0;
        int minAddsRequired = 0;

        for (char c : s.toCharArray()) {
            if (c == '(') {
                openBrackets++;
            } else {
                // If an open bracket exists, match it with the closing one
                // If not, we need to add an open bracket.
                if (openBrackets > 0) {
                    openBrackets--;
                } else {
                    minAddsRequired++;
                }
            }
        }

        // Add the remaining open brackets as closing brackets would be required.
        return minAddsRequired + openBrackets;
    }
}
```

### 💡 Approach 2: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0921_MinimumAddToMakeParenthesesValid_Approach2.java`](./Solution0921_MinimumAddToMakeParenthesesValid_Approach2.java)

#### 📝 Explanation

---

**Approach**

1. Keep two counters:
   - `open` → unmatched `(`.
   - `add` → insertions needed so far.

2. Go through the string once:
   - If the character is `(`, increase `open`.
   - If it is `)`:
     - If `open > 0`, match it with an existing `(` and decrease `open`.
     - Otherwise, no `(` is available, so add one insertion to `add`.

3. After the loop:
   - Any remaining `open` values are unmatched `(`.
   - Each one needs a `)`, so return `add + open`.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/solutions/8558121/)_

```java
import java.util.*;

public class Solution0921_MinimumAddToMakeParenthesesValid_Approach2 {
    public int minAddToMakeValid(String s) {
        int open = 0, add = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                open++;
            } else {
                if (open > 0) {
                    open--;
                } else {
                    add++;
                }
            }
        }
        return add + open;
    }
}
```

### 💡 Approach 3: ✅ Every Bracket Needs a Partner | Branchless | 1 Line | Beats 100% — [`Solution0921_MinimumAddToMakeParenthesesValid_Approach3.java`](./Solution0921_MinimumAddToMakeParenthesesValid_Approach3.java)

#### 📝 Explanation

**Approach 1: Straightforward**

**Intuition**

Scan left to right and pair each  with an earlier unmatched . Only two kinds of brackets stay unpaired:
- a  with no  before it to close, which needs an inserted ;
- a  that is still open at the end, which needs an inserted .

The answer is the sum of the two.

**Approach**

Keep two counters:
- :  waiting to be closed;
- :  we had to insert for a unmatched .

For each character:
1. : one more is waiting, so .
2.  and something is waiting: close it, so .
3.  and nothing is waiting: we must insert a , so .

At the end, each still-open  needs a , so return .

Example :  opens,  closes it, the next  has nothing to close (), and the last  stays open (). The answer is .

**Complexity**

- Time complexity: $O(n)$.
- Space complexity: $O(1)$.

**Approach 2: Walk the Stairs | Branchless**

Picture the running balance ( for ,  for ) as a path:

- its **lowest point** dips below  by the number of unmatched , which is ;
- from that lowest point to the end, it climbs by the number of  that never close, which is .

Total: $(-\text{lowest}) + (\text{end} - \text{lowest}) = \text{end} - 2 \cdot \text{lowest}$.

**1 Line**

We can wrap the same formula with

Same formula; stores the walk, so $O(n)$ space.

Thanks to [@StefanPochmann](https://leetcode.com/u/StefanPochmann/) for the `" (".find` trick!

_Explanation source: [original post](https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/solutions/8558398/)_

```java
import java.util.*;

public class Solution0921_MinimumAddToMakeParenthesesValid_Approach3 {
    public int minAddToMakeValid(String s) {
        int opened = 0, added = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '(') opened++;
            else if (opened > 0) opened--;  // close a pending "("
            else added++;  // ")" with nothing to close -> add a "("
        }
        return added + opened;  // still-open "(" need a ")" each
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0921_MinimumAddToMakeParenthesesValid_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0921_minimum_add_to_make_parentheses_valid/java/Solution0921_MinimumAddToMakeParenthesesValid_Approach1Test.java)
- [`Solution0921_MinimumAddToMakeParenthesesValid_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0921_minimum_add_to_make_parentheses_valid/java/Solution0921_MinimumAddToMakeParenthesesValid_Approach2Test.java)
- [`Solution0921_MinimumAddToMakeParenthesesValid_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0921_minimum_add_to_make_parentheses_valid/java/Solution0921_MinimumAddToMakeParenthesesValid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
