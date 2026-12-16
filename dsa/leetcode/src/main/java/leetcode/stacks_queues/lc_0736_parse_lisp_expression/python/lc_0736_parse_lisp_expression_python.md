[← Back to Stacks & Queues](../../README.md)

# 🧩 #736 — Parse Lisp Expression (Python)

## 📖 Problem Statement

You are given a string expression representing a Lisp-like expression to return the integer value of.

The syntax for these expressions is given as follows.

  * An expression is either an integer, let expression, add expression, mult expression, or an assigned variable. Expressions always evaluate to a single integer.
  * (An integer could be positive or negative.)
  * A let expression takes the form `"(let v_1 e_1 v_2 e_2 ... v_n e_n expr)"`, where let is always the string `"let"`, then there are one or more pairs of alternating variables and expressions, meaning that the first variable `v_1` is assigned the value of the expression `e_1`, the second variable `v_2` is assigned the value of the expression `e_2`, and so on sequentially; and then the value of this let expression is the value of the expression `expr`.
  * An add expression takes the form `"(add e_1 e_2)"` where add is always the string `"add"`, there are always two expressions `e_1`, `e_2` and the result is the addition of the evaluation of `e_1` and the evaluation of `e_2`.
  * A mult expression takes the form `"(mult e_1 e_2)"` where mult is always the string `"mult"`, there are always two expressions `e_1`, `e_2` and the result is the multiplication of the evaluation of e1 and the evaluation of e2.
  * For this question, we will use a smaller subset of variable names. A variable starts with a lowercase letter, then zero or more lowercase letters or digits. Additionally, for your convenience, the names `"add"`, `"let"`, and `"mult"` are protected and will never be used as variable names.
  * Finally, there is the concept of scope. When an expression of a variable name is evaluated, within the context of that evaluation, the innermost scope (in terms of parentheses) is checked first for the value of that variable, and then outer scopes are checked sequentially. It is guaranteed that every expression is legal. Please see the examples for more details on the scope.



**Example 1:**
    
    
    **Input:** expression = "(let x 2 (mult x (let x 3 y 4 (add x y))))"
    **Output:** 14
    **Explanation:** In the expression (add x y), when checking for the value of the variable x,
    we check from the innermost scope to the outermost in the context of the variable we are trying to evaluate.
    Since x = 3 is found first, the value of x is 3.
    

**Example 2:**
    
    
    **Input:** expression = "(let x 3 x 2 x)"
    **Output:** 2
    **Explanation:** Assignment in let statements is processed sequentially.
    

**Example 3:**
    
    
    **Input:** expression = "(let x 1 y 2 x (add x y) (add x y))"
    **Output:** 5
    **Explanation:** The first (add x y) evaluates as 3, and is assigned to x.
    The second (add x y) evaluates as 3+2 = 5.
    

**Constraints:**

  * `1 <= expression.length <= 2000`
  * There are no leading or trailing spaces in `expression`.
  * All tokens are separated by a single space in `expression`.
  * The answer and all intermediate calculations of that answer are guaranteed to fit in a **32-bit** integer.
  * The expression is guaranteed to be legal and evaluate to an integer.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0736_ParseLispExpression_test.py`](../../../../../../test/python/stacks_queues/lc_0736_parse_lisp_expression/Solution0736_ParseLispExpression_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution0736_ParseLispExpression.py`](./Solution0736_ParseLispExpression.py)

```python
class Solution0736_ParseLispExpression:
    def evaluate(self, expression: str) -> int:
        def isnum(t):
            return t[0] == '-' or t[0].isdigit()

        def lookup(v, env):
            for d in reversed(env):
                if v in d:
                    return d[v]
            return 0

        def toks(s):
            res = []
            i = 0
            n = len(s)
            bal = 0
            st = 0
            while i < n:
                c = s[i]
                if c == '(':
                    bal += 1
                elif c == ')':
                    bal -= 1
                elif c == ' ' and bal==0:
                    if st < i:
                        res.append(s[st:i])
                    st = i+1
                i += 1
            if st < n:
                res.append(s[st:])
            return res

        def evals(e, env):
            if e[0] != '(':
                return int(e) if isnum(e) else lookup(e, env)
            inner = e[1:-1]
            parts = toks(inner)
            op = parts[0]
            if op == 'add':
                return evals(parts[1], env)+evals(parts[2], env)
            if op == 'mult':
                return evals(parts[1], env)*evals(parts[2], env)
            loc = {}
            env.append(loc)
            i = 1
            while i < len(parts)-1:
                v = parts[i]
                val = evals(parts[i+1], env)
                loc[v] = val
                i += 2
            ans = evals(parts[-1], env)
            env.pop()
            return ans
        return evals(expression, [])
```
