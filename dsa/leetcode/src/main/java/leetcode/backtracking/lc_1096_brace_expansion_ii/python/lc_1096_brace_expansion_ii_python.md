[← Back to Backtracking](../../README.md)

# 🧩 #1096 — Brace Expansion II (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution1096_BraceExpansionIi_Approach1_test.py`](../../../../../../test/python/backtracking/lc_1096_brace_expansion_ii/Solution1096_BraceExpansionIi_Approach1_test.py) · [`Solution1096_BraceExpansionIi_Approach2_test.py`](../../../../../../test/python/backtracking/lc_1096_brace_expansion_ii/Solution1096_BraceExpansionIi_Approach2_test.py) · [`Solution1096_BraceExpansionIi_Approach3_test.py`](../../../../../../test/python/backtracking/lc_1096_brace_expansion_ii/Solution1096_BraceExpansionIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1096_BraceExpansionIi_Approach1.py`](./Solution1096_BraceExpansionIi_Approach1.py)

```python
class Solution1096_BraceExpansionIi_Approach1:
    def braceExpansionII(self, expression: str) -> List[str]:
        idx = 0
        n = len(expression)

        def is_letter(c: str) -> bool:
            return "a" <= c <= "z"

        # Recursive descent parser
        def expr() -> set:
            nonlocal idx
            ret = set()
            while True:
                # Take the union with the result of term()
                ret |= term()
                # Continue if a comma is matched; otherwise, stop matching
                if idx < n and expression[idx] == ",":
                    idx += 1
                    continue
                else:
                    break
            return ret

        # term -> item | item term
        def term() -> set:
            nonlocal idx
            # Initialize an empty set and take its Cartesian product with subsequent results
            ret = {""}
            # An item starts with { or a lowercase letter; continue matching only when this condition is met
            while idx < n and (
                expression[idx] == "{" or is_letter(expression[idx])
            ):
                sub = item()
                tmp = set()
                for left in ret:
                    for right in sub:
                        tmp.add(left + right)
                ret = tmp
            return ret

        # item -> letter | { expr }
        def item() -> set:
            nonlocal idx
            ret = set()
            if expression[idx] == "{":
                idx += 1
                ret = expr()
            else:
                ret = {expression[idx]}
            idx += 1
            return ret

        ret = expr()
        return sorted(list(ret))
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1096_BraceExpansionIi_Approach2.py`](./Solution1096_BraceExpansionIi_Approach2.py)

```python
class Solution1096_BraceExpansionIi_Approach2:
    def braceExpansionII(self, expression: str) -> List[str]:
        op = []  # Operator stack
        stk = []  # Set stack

        # Pop the operator at the top of the stack and perform the calculation
        def ope():
            l, r = len(stk) - 2, len(stk) - 1
            if op[-1] == "+":
                # Union operation
                stk[l] |= stk[r]
            else:
                # Cartesian product operation
                tmp = set()
                for left in stk[l]:
                    for right in stk[r]:
                        tmp.add(left + right)
                stk[l] = tmp
            op.pop()
            stk.pop()

        for i, ch in enumerate(expression):
            if ch == ",":
                # Keep popping operators from the top of the stack until the stack is empty or its top is not a multiplication sign
                while op and op[-1] == "*":
                    ope()
                op.append("+")
            elif ch == "{":
                # First determine whether a multiplication sign needs to be added, then push { onto the operator stack
                if i > 0 and (
                    expression[i - 1] == "}" or expression[i - 1].isalpha()
                ):
                    op.append("*")
                op.append("{")
            elif ch == "}":
                # Keep popping operators from the top of the stack until its top is {
                while op and op[-1] != "{":
                    ope()
                op.pop()
            else:
                # First determine whether a multiplication sign needs to be added, then push the newly constructed set onto the set stack
                if i > 0 and (
                    expression[i - 1] == "}" or expression[i - 1].isalpha()
                ):
                    op.append("*")
                stk.append({ch})

        while op:
            ope()

        return sorted(stk[-1])
```

### 🐍 Python 3: ᯓ★ Trust me it's not Hard! • Master DFS with Diagram ⚡︎ • Easy Explanation!✈︎ — [`Solution1096_BraceExpansionIi_Approach3.py`](./Solution1096_BraceExpansionIi_Approach3.py)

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

```python
class Solution1096_BraceExpansionIi_Approach3:
    def braceExpansionII(self, expression):
        ans = set()

        def dfs(s):
            r = s.find('}')

            # No braces left
            if r == -1:
                ans.add(s)
                return

            # Find matching '{'
            l = s.rfind('{', 0, r)

            left = s[:l]
            right = s[r + 1:]

            # Content inside { }
            inside = s[l + 1:r]

            for part in inside.split(','):
                dfs(left + part + right)

        dfs(expression)
        return sorted(ans)
```
