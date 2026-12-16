<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #1096 — Brace Expansion II

### *Backtracking · Hash Table, String, Backtracking, Stack, Breadth-First Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1096** | 🔴 Hard | Hash Table, String, Backtracking, Stack, Breadth-First Search, Sorting | [`Solution1096_BraceExpansionIi_Approach1.java`](./Solution1096_BraceExpansionIi_Approach1.java) · [`Solution1096_BraceExpansionIi_Approach2.java`](./Solution1096_BraceExpansionIi_Approach2.java) · [`Solution1096_BraceExpansionIi_Approach3.java`](./Solution1096_BraceExpansionIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/brace-expansion-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Under the grammar given below, strings can represent a set of lowercase words. Let `R(expr)` denote the set of words the expression represents.

The grammar can best be understood through simple examples:

  * Single letters represent a singleton set containing that word. 
    * `R("a") = {"a"}`
    * `R("w") = {"w"}`
  * When we take a comma-delimited list of two or more expressions, we take the union of possibilities. 
    * `R("{a,b,c}") = {"a","b","c"}`
    * `R("{{a,b},{b,c}}") = {"a","b","c"}` (notice the final set only contains each word at most once)
  * When we concatenate two expressions, we take the set of possible concatenations between two words where the first word comes from the first expression and the second word comes from the second expression. 
    * `R("{a,b}{c,d}") = {"ac","ad","bc","bd"}`
    * `R("a{b,c}{d,e}f{g,h}") = {"abdfg", "abdfh", "abefg", "abefh", "acdfg", "acdfh", "acefg", "acefh"}`



Formally, the three rules for our grammar:

  * For every lowercase letter `x`, we have `R(x) = {x}`.
  * For expressions `e_1, e_2, ... , e_k` with `k >= 2`, we have `R({e_1, e_2, ...}) = R(e_1) ∪ R(e_2) ∪ ...`
  * For expressions `e_1` and `e_2`, we have `R(e_1 + e_2) = {a + b for (a, b) in R(e_1) × R(e_2)}`, where `+` denotes concatenation, and `×` denotes the cartesian product.



Given an expression representing a set of words under the given grammar, return _the sorted list of words that the expression represents_.

**Example 1:**
    
    
    **Input:** expression = "{a,b}{c,{d,e}}"
    **Output:** ["ac","ad","ae","bc","bd","be"]
    

**Example 2:**
    
    
    **Input:** expression = "{{a,z},a{b,c},{ab,z}}"
    **Output:** ["a","ab","ac","z"]
    **Explanation:** Each distinct word is written only once in the final answer.
    

**Constraints:**

  * `1 <= expression.length <= 60`
  * `expression[i]` consists of `'{'`, `'}'`, `','`or lowercase English letters.
  * The given `expression` represents a set of words based on the grammar given in the description.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1096_BraceExpansionIi_Approach1.java`](./Solution1096_BraceExpansionIi_Approach1.java)

```java
import java.util.*;

public class Solution1096_BraceExpansionIi_Approach1 {

    String expression;
    int idx;

    public List<String> braceExpansionII(String expression) {
        this.expression = expression;
        this.idx = 0;
        Set<String> ret = expr();
        return new ArrayList<String>(ret);
    }

    // item -> letter | { expr }
    private Set<String> item() {
        Set<String> ret = new TreeSet<String>();
        if (expression.charAt(idx) == '{') {
            idx++;
            ret = expr();
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(expression.charAt(idx));
            ret.add(sb.toString());
        }
        idx++;
        return ret;
    }

    // term -> item | item term
    private Set<String> term() {
        // Initialize an empty set and take its Cartesian product with subsequent results
        Set<String> ret = new TreeSet<String>() {
            {
                add("");
            }
        };
        // An item starts with { or a lowercase letter; continue matching only when this condition is met
        while (
            idx < expression.length() &&
            (expression.charAt(idx) == '{' ||
                Character.isLetter(expression.charAt(idx)))
        ) {
            Set<String> sub = item();
            Set<String> tmp = new TreeSet<String>();
            for (String left : ret) {
                for (String right : sub) {
                    tmp.add(left + right);
                }
            }
            ret = tmp;
        }
        return ret;
    }

    // expr -> term | term, expr
    private Set<String> expr() {
        Set<String> ret = new TreeSet<String>();
        while (true) {
            // Take the union with the result of term()
            ret.addAll(term());
            // Continue if a comma is matched; otherwise, stop matching
            if (idx < expression.length() && expression.charAt(idx) == ',') {
                idx++;
                continue;
            } else {
                break;
            }
        }
        return ret;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1096_BraceExpansionIi_Approach2.java`](./Solution1096_BraceExpansionIi_Approach2.java)

```java
import java.util.*;

public class Solution1096_BraceExpansionIi_Approach2 {

    public List<String> braceExpansionII(String expression) {
        Deque<Character> op = new ArrayDeque<Character>();
        List<Set<String>> stk = new ArrayList<Set<String>>();

        for (int i = 0; i < expression.length(); i++) {
            if (expression.charAt(i) == ',') {
                // Keep popping operators from the top of the stack until the stack is empty or its top is not a multiplication sign
                while (!op.isEmpty() && op.peek() == '*') {
                    ope(op, stk);
                }
                op.push('+');
            } else if (expression.charAt(i) == '{') {
                // First determine whether a multiplication sign needs to be added, then push { onto the operator stack
                if (
                    i > 0 &&
                    (expression.charAt(i - 1) == '}' ||
                        Character.isLetter(expression.charAt(i - 1)))
                ) {
                    op.push('*');
                }
                op.push('{');
            } else if (expression.charAt(i) == '}') {
                // Keep popping operators from the top of the stack until its top is {
                while (!op.isEmpty() && op.peek() != '{') {
                    ope(op, stk);
                }
                op.pop();
            } else {
                // First determine whether a multiplication sign needs to be added, then push the newly constructed set onto the set stack
                if (
                    i > 0 &&
                    (expression.charAt(i - 1) == '}' ||
                        Character.isLetter(expression.charAt(i - 1)))
                ) {
                    op.push('*');
                }
                StringBuilder sb = new StringBuilder();
                sb.append(expression.charAt(i));
                stk.add(
                    new TreeSet<String>() {
                        {
                            add(sb.toString());
                        }
                    }
                );
            }
        }

        while (!op.isEmpty()) {
            ope(op, stk);
        }
        return new ArrayList<String>(stk.get(stk.size() - 1));
    }

    // Pop the operator at the top of the stack and perform the calculation
    public void ope(Deque<Character> op, List<Set<String>> stk) {
        int l = stk.size() - 2,
            r = stk.size() - 1;
        if (op.peek() == '+') {
            stk.get(l).addAll(stk.get(r));
        } else {
            Set<String> tmp = new TreeSet<String>();
            for (String left : stk.get(l)) {
                for (String right : stk.get(r)) {
                    tmp.add(left + right);
                }
            }
            stk.set(l, tmp);
        }
        op.pop();
        stk.remove(stk.size() - 1);
    }
}
```

### 💡 Approach 3: ᯓ★ Trust me it's not Hard! • Master DFS with Diagram ⚡︎ • Easy Explanation!✈︎ — [`Solution1096_BraceExpansionIi_Approach3.java`](./Solution1096_BraceExpansionIi_Approach3.java)

#### 📝 Explanation

***Do hard things now when you have the choice... So you can do hard things later when you don't!***

**[ᯓ★ Jump To Code!](#code)**

**⧉ Intuition**

**Example**

**⧉ Approach With Visualization!**

**The Recursion Flow**

**Full Recursion for the Example**

---
**ᯓ★ Complexity**

- `K` = number of words generated during recursion
- `L` = maximum length of a generated word
- `U` = number of unique final words

**Time complexity:**

**Space complexity:**

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/brace-expansion-ii/solutions/8538930/)_

```java
import java.util.*;

public class Solution1096_BraceExpansionIi_Approach3 {
    TreeSet<String> ans = new TreeSet<>();

    void dfs(String s) {
        int r = s.indexOf('}');

        // No braces left
        if (r == -1) {
            ans.add(s);
            return;
        }

        // Find matching '{'
        int l = s.lastIndexOf('{', r);

        String left = s.substring(0, l);
        String right = s.substring(r + 1);

        // Content inside { }
        String inside = s.substring(l + 1, r);

        for (String part : inside.split(",")) {
            dfs(left + part + right);
        }
    }

    public List<String> braceExpansionII(String expression) {
        dfs(expression);
        return new ArrayList<>(ans);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1096_BraceExpansionIi_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1096_brace_expansion_ii/java/Solution1096_BraceExpansionIi_Approach1Test.java)
- [`Solution1096_BraceExpansionIi_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1096_brace_expansion_ii/java/Solution1096_BraceExpansionIi_Approach2Test.java)
- [`Solution1096_BraceExpansionIi_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1096_brace_expansion_ii/java/Solution1096_BraceExpansionIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
