<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #22 — Generate Parentheses

### *Dynamic Programming · String, Dynamic Programming, Backtracking, Bracket Sequences*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#22** | 🟡 Medium | String, Dynamic Programming, Backtracking, Bracket Sequences | [`Solution0022_GenerateParentheses_Approach1.java`](./Solution0022_GenerateParentheses_Approach1.java) · [`Solution0022_GenerateParentheses_Approach2.java`](./Solution0022_GenerateParentheses_Approach2.java) | [Open Problem](https://leetcode.com/problems/generate-parentheses/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given `n` pairs of parentheses, write a function to _generate all combinations of well-formed parentheses_.

**Example 1:**
    
    
    **Input:** n = 3
    **Output:** ["((()))","(()())","(())()","()(())","()()()"]
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** ["()"]
    

**Constraints:**

  * `1 <= n <= 8`

---

## ☕ Java Solutions

### 💡 Approach 1: N - 1 Backtracking || Bitmasking + ASCII Tricks || No Precomputation ||  Beats 100% — [`Solution0022_GenerateParentheses_Approach1.java`](./Solution0022_GenerateParentheses_Approach1.java)

#### 📝 Explanation

**Approach 1 : DFS | Implicit Backtracking**

**Intuition**

A $valid~parentheses$ string must:

* Start with $“(”$, and end with $“)”$.
* Also, the number of $closing$ parentheses cannot exceed the number of $opening$ parentheses at any point.

Since the $“(~...~)”$ are fixed, we can simply start with $“(”$ and add the final $“)”$ after all remaining parentheses have been placed.

> Because the search space grows exponentially, fixing the first $“(”$ and final $“)”$ reduces the number of possible strings from $4^n$ to $4^{n-1}$.
Saving up to $73.3\%$ runtime when $n=8$.

---

Let:

* $O$ = remaining $opening$ parentheses $“(”$.
* $C$ = remaining $closing$ parentheses $“)”$.

Where the $count$ of each type starts at $n$.

---
At every state, we decide whether we can append $“(”$ and/or $“)”$:

- Since the remaining $closing$ parentheses must be enough to match the remaining $opening$ parentheses:
  * Append $“)”$ when $C \ge O$.

- The number of $opening$ parentheses should not exceed $n$, so essentially when remaining count of $O$ still exists:
  - Append $“(”$ when $O > 0$.
{:align=center}

Finally, when both $O$ and $C$ reach $0$:
- The remaining $n-1$ opening and closing parentheses have all been placed:
- Because the final $“)”$ is fixed, we append it and store the resulting string.

---
The recursive calls implicitly perform the $backtracking$:
- Each state explores every $valid$ choice, then returns to the previous state to explore the next state.

**Time and Space Complexity:**
- $\mathcal{O}(kC_k)=\mathcal{O}\left(\dfrac{4^{k}}{\sqrt{k}}\right)$

> where $C_k$ is the [Catalan Number](https://en.wikipedia.org/wiki/Catalan_number), and $k = n-1$.
---

**Approach 2 : Bitmasking + ASCII Hacks**

**Intuition**

We can represent each parentheses string with a $bitmask$, where:

* $0$ represents $“(”$.
* $1$ represents $“)”$.

A valid string contains the same number of $opening$ and $closing$ parentheses.
Therefore, we only need bitmasks with a fixed number of set bits.

---

**The Gosper's Hack**

In this case, we will utilize [Gosper's Hack](https://rosettacode.org/wiki/Gosper%27s_hack) to generate parenthesis string of $fixed~size$ of $n \times 2$.

$\text{For Example:}$

- Let's consider $n=3$, which means we use an integer with a  $bit–length$ of $6$, and $hamming~weight$ of $3$:

{:align=center}

Starting from $000111$, we can generate the $next$ valid bit $state$ directly:

$$
\begin{aligned}
000111
\rightarrow
001011
\rightarrow
001101
\rightarrow
001110
\rightarrow
010011
\rightarrow
010101
\rightarrow
010110
\rightarrow\cdots
\end{aligned}
$$

- Gosper's Hack is an elegant technique for iterating through all $combinations$ with exactly $K$ bits set.

- Each next combination is generated in $O(1)$ time using bit manipulation, without checking the intermediate bit patterns.

---

**General Pattern**

There are $3$ simple and straightforward steps for moving to the next $state$:
1. Find the rightmost $1$-bit that can be moved left into a $0$-bit.
2. Move that $1$-bit left one position.
3. Move all $1$-bits that are to the right of that bit all the way to the right.

{:align=center}

---
**Core Logic**

For each generated mask, we scan its bits and update the parentheses balance:

$$
\begin{aligned}
0 &\rightarrow ^+1 \\
1 &\rightarrow ^-1
\end{aligned}
$$

If the balance becomes $negative$, the parentheses sequence is invalid.
- Otherwise, we $include$ the valid sequence to the final result.

---
**Skipping**

The first $“(”$ and final $“)”$ are fixed, so they do not need to be generated.

After fixing them, we only generate the remaining $n-1$ pairs.
Thus, the bitmask contains $n-1$ set bits and has $2n-2$ bits.

---
**Time Complexity:** $\mathcal{O}\left(4^{n-1}(\sqrt{n-1})\right)$
**Space Complexity:** $\mathcal{O}\left(\dfrac{4^{n-1}}{\sqrt{n-1}}\right)$

_Explanation source: [original post](https://leetcode.com/problems/generate-parentheses/solutions/8551073/)_

```java
import java.util.*;

public class Solution0022_GenerateParentheses_Approach1 {
    List<String> res = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        if (n-- == 1) return List.of("()");
        dfs(n, n, "(");

        return res;
    }

    private void dfs(int O, int C, String s) {
        if (O == 0 && C == 0) {
            res.add(s + ")");
            return;
        }

        if (O > 0)
            dfs(O - 1, C, s + "(");

        if (C >= O)
            dfs(O, C - 1, s + ")");
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0022_GenerateParentheses_Approach2.java`](./Solution0022_GenerateParentheses_Approach2.java)

```java
import java.util.*;

package arrays;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

public class Solution0022_GenerateParentheses_Approach2 {

    public static void main(String[] args) {
        Solution sol = new Solution0022_GenerateParentheses_Approach2();
        sol.generateParenthesis(3);
    }

    Stack<Character> stack = new Stack<>();
    List<String> res = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        backtrack(0, 0, n);
        return res;
    }

    private void backtrack(int openN, int closedN, int n) {
        if (openN == closedN && closedN == n) {
            StringBuilder sb = new StringBuilder();
            for (Character c: stack) {
                sb.append(c);
            }
            res.add(sb.toString());
        }
        if (openN < n) {
            stack.push('(');
            backtrack(openN + 1, closedN, n);
            stack.pop();
        }
        if (closedN < openN) {
            stack.push(')');
            backtrack(openN, closedN + 1, n);
            stack.pop();
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0022_GenerateParentheses_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0022_generate_parentheses/java/Solution0022_GenerateParentheses_Approach1Test.java)
- [`Solution0022_GenerateParentheses_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0022_generate_parentheses/java/Solution0022_GenerateParentheses_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
