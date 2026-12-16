[← Back to Stacks & Queues](../../README.md)

# 🧩 #770 — Basic Calculator IV (Python)

## 📖 Problem Statement

Given an expression such as `expression = "e + 8 - a + 5"` and an evaluation map such as `{"e": 1}` (given in terms of `evalvars = ["e"]` and `evalints = [1]`), return a list of tokens representing the simplified expression, such as `["-1*a","14"]`

  * An expression alternates chunks and symbols, with a space separating each chunk and symbol.
  * A chunk is either an expression in parentheses, a variable, or a non-negative integer.
  * A variable is a string of lowercase letters (not including digits.) Note that variables can be multiple letters, and note that variables never have a leading coefficient or unary operator like `"2x"` or `"-x"`.



Expressions are evaluated in the usual order: brackets first, then multiplication, then addition and subtraction.

  * For example, `expression = "1 + 2 * 3"` has an answer of `["7"]`.



The format of the output is as follows:

  * For each term of free variables with a non-zero coefficient, we write the free variables within a term in sorted order lexicographically. 
    * For example, we would never write a term like `"b*a*c"`, only `"a*b*c"`.
  * Terms have degrees equal to the number of free variables being multiplied, counting multiplicity. We write the largest degree terms of our answer first, breaking ties by lexicographic order ignoring the leading coefficient of the term. 
    * For example, `"a*a*b*c"` has degree `4`.
  * The leading coefficient of the term is placed directly to the left with an asterisk separating it from the variables (if they exist.) A leading coefficient of 1 is still printed.
  * An example of a well-formatted answer is `["-2*a*a*a", "3*a*a*b", "3*b*b", "4*a", "5*c", "-6"]`.
  * Terms (including constant terms) with coefficient `0` are not included. 
    * For example, an expression of `"0"` has an output of `[]`.



**Note:** You may assume that the given expression is always valid. All intermediate results will be in the range of `[-2^31, 2^31 - 1]`.

**Example 1:**
    
    
    **Input:** expression = "e + 8 - a + 5", evalvars = ["e"], evalints = [1]
    **Output:** ["-1*a","14"]
    

**Example 2:**
    
    
    **Input:** expression = "e - 8 + temperature - pressure", evalvars = ["e", "temperature"], evalints = [1, 12]
    **Output:** ["-1*pressure","5"]
    

**Example 3:**
    
    
    **Input:** expression = "(e + 8) * (e - 8)", evalvars = [], evalints = []
    **Output:** ["1*e*e","-64"]
    

**Constraints:**

  * `1 <= expression.length <= 250`
  * `expression` consists of lowercase English letters, digits, `'+'`, `'-'`, `'*'`, `'('`, `')'`, `' '`.
  * `expression` does not contain any leading or trailing spaces.
  * All the tokens in `expression` are separated by a single space.
  * `0 <= evalvars.length <= 100`
  * `1 <= evalvars[i].length <= 20`
  * `evalvars[i]` consists of lowercase English letters.
  * `evalints.length == evalvars.length`
  * `-100 <= evalints[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0770_BasicCalculatorIv_test.py`](../../../../../../test/python/stacks_queues/lc_0770_basic_calculator_iv/Solution0770_BasicCalculatorIv_test.py)

### 🐍 Python 1: Symbolic Expression Evaluation with Variable Substitution (LeetCode 770) — [`Solution0770_BasicCalculatorIv.py`](./Solution0770_BasicCalculatorIv.py)

#### 📝 Explanation

**Intuition**

Treat each algebraic term as `(coefficient, sorted list of variables)`. Use a map/dictionary keyed by the sorted list of variables to combine like terms. Parse the expression using tokenization + stack-based (shunting-yard style) evaluation honoring parentheses and operator precedence (`*` > `+`/`-`). Substitute known variable values into constants before simplifying.

---

**Approach**

1. Tokenize the expression into numbers, variable names, operators and parentheses.
2. Use two stacks: `vals` (polynomial maps) and `ops` (operators).
3. When encountering a token:

   * If a number → create a constant polynomial `{(): value}`.
   * If a variable:

     * If in evalmap → substitute to constant `{(): value}`.
     * Else → single-variable term `{(var,): 1}`.
   * If operator/parenthesis → handle precedence and stack operations.
4. Implement `add`, `sub`, `mul` operating on polynomial maps.
5. After full evaluation, sort terms by degree descending and lexicographically, format output strings.

---

**Complexity**

* **Time complexity:** Worst-case `O(n * t^2)` where `n` = tokens and `t` = number of distinct terms (multiplications can cause blow-up). Sorting final terms costs `O(t log t)`.
* **Space complexity:** `O(t)` to store polynomial terms.

---

**Programming Languages**

---

**Result**

* Correctly parses and evaluates algebraic expressions with variables, integers, parentheses, addition, subtraction, and multiplication.
* Substitutes given variables with their corresponding integer values before simplification.
* Outputs the fully simplified polynomial as a list of terms sorted by degree (descending) and lexicographically for equal degrees.

---

_Explanation source: [original post](https://leetcode.com/problems/basic-calculator-iv/solutions/7060378/)_

```python
from collections import defaultdict
from typing import List

class Solution0770_BasicCalculatorIv:
    def basicCalculatorIV(self, expression: str, evalvars: List[str], evalints: List[int]) -> List[str]:
        evalmap = dict(zip(evalvars, evalints))

        def combine(poly):
            # remove zero coefficients and sum like terms
            res = defaultdict(int)
            for k, v in poly.items():
                if v != 0:
                    res[k] += v
            return {k: v for k, v in res.items() if v != 0}

        def add(p1, p2):
            res = defaultdict(int, p1)
            for k, v in p2.items():
                res[k] += v
            return combine(res)

        def sub(p1, p2):
            res = defaultdict(int, p1)
            for k, v in p2.items():
                res[k] -= v
            return combine(res)

        def mul(p1, p2):
            res = defaultdict(int)
            for k1, v1 in p1.items():
                for k2, v2 in p2.items():
                    merged = tuple(sorted(k1 + k2))
                    res[merged] += v1 * v2
            return combine(res)

        def parse_token(tok):
            # integer literal?
            if tok.lstrip('-').isdigit():
                return {(): int(tok)}
            # substituted variable?
            if tok in evalmap:
                return {(): evalmap[tok]}
            # symbolic variable
            return {(tok,): 1}

        # tokenize (preserve parentheses and operators)
        tokens = []
        buf = ''
        for ch in expression:
            if ch.isalnum():
                buf += ch
            else:
                if buf:
                    tokens.append(buf); buf = ''
                if ch in '+-*()':
                    tokens.append(ch)
                # ignore spaces
        if buf:
            tokens.append(buf)

        # parse using stacks
        def apply_op(vals, ops):
            op = ops.pop()
            b = vals.pop(); a = vals.pop()
            if op == '+': vals.append(add(a, b))
            elif op == '-': vals.append(sub(a, b))
            else: vals.append(mul(a, b))

        vals, ops = [], []
        prec = {'+':1, '-':1, '*':2}
        i = 0
        while i < len(tokens):
            tok = tokens[i]
            if tok == '(':
                ops.append(tok)
            elif tok == ')':
                while ops and ops[-1] != '(':
                    apply_op(vals, ops)
                ops.pop()
            elif tok in prec:
                while ops and ops[-1] in prec and prec[ops[-1]] >= prec[tok]:
                    apply_op(vals, ops)
                ops.append(tok)
            else:
                vals.append(parse_token(tok))
            i += 1
        while ops:
            apply_op(vals, ops)
        poly = vals[-1] if vals else {}

        # sort: degree desc, then lexicographically
        items = sorted(poly.items(), key=lambda iv: (-len(iv[0]), iv[0]))
        ans = []
        for vars_tuple, coeff in items:
            if coeff == 0: continue
            if vars_tuple:
                ans.append(str(coeff) + '*' + '*'.join(vars_tuple))
            else:
                ans.append(str(coeff))
        return ans
```
