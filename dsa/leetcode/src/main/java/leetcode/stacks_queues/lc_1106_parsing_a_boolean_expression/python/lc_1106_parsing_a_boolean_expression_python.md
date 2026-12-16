[← Back to Stacks & Queues](../../README.md)

# 🧩 #1106 — Parsing A Boolean Expression (Python)

## 📖 Problem Statement

A **boolean expression** is an expression that evaluates to either `true` or `false`. It can be in one of the following shapes:

  * `'t'` that evaluates to `true`.
  * `'f'` that evaluates to `false`.
  * `'!(subExpr)'` that evaluates to **the logical NOT** of the inner expression `subExpr`.
  * `'&(subExpr_1, subExpr_2, ..., subExpr_n)'` that evaluates to **the logical AND** of the inner expressions `subExpr_1, subExpr_2, ..., subExpr_n` where `n >= 1`.
  * `'|(subExpr_1, subExpr_2, ..., subExpr_n)'` that evaluates to **the logical OR** of the inner expressions `subExpr_1, subExpr_2, ..., subExpr_n` where `n >= 1`.



Given a string `expression` that represents a **boolean expression** , return _the evaluation of that expression_.

It is **guaranteed** that the given expression is valid and follows the given rules.

**Example 1:**
    
    
    **Input:** expression = "&(|(f))"
    **Output:** false
    **Explanation:** 
    First, evaluate |(f) --> f. The expression is now "&(f)".
    Then, evaluate &(f) --> f. The expression is now "f".
    Finally, return false.
    

**Example 2:**
    
    
    **Input:** expression = "|(f,f,f,t)"
    **Output:** true
    **Explanation:** The evaluation of (false OR false OR false OR true) is true.
    

**Example 3:**
    
    
    **Input:** expression = "!(&(f,t))"
    **Output:** true
    **Explanation:** 
    First, evaluate &(f,t) --> (false AND true) --> false --> f. The expression is now "!(f)".
    Then, evaluate !(f) --> NOT false --> true. We return true.
    

**Constraints:**

  * `1 <= expression.length <= 2 * 10^4`
  * expression[i] is one following characters: `'('`, `')'`, `'&'`, `'|'`, `'!'`, `'t'`, `'f'`, and `','`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1106_ParsingABooleanExpression_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_1106_parsing_a_boolean_expression/Solution1106_ParsingABooleanExpression_Approach1_test.py) · [`Solution1106_ParsingABooleanExpression_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_1106_parsing_a_boolean_expression/Solution1106_ParsingABooleanExpression_Approach2_test.py) · [`Solution1106_ParsingABooleanExpression_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_1106_parsing_a_boolean_expression/Solution1106_ParsingABooleanExpression_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1106_ParsingABooleanExpression_Approach1.py`](./Solution1106_ParsingABooleanExpression_Approach1.py)

```python
class Solution1106_ParsingABooleanExpression_Approach1:
    def parseBoolExpr(self, expression: str) -> bool:
        # Repeatedly simplify the expression by evaluating subexpressions
        while len(expression) > 1:
            start = max(
                expression.rfind("!"),
                expression.rfind("&"),
                expression.rfind("|"),
            )
            end = expression.find(")", start)
            sub_expr = expression[start : end + 1]
            result = self._evaluate_sub_expr(sub_expr)
            expression = expression[:start] + result + expression[end + 1 :]

        return expression == "t"

    def _evaluate_sub_expr(self, sub_expr: str) -> str:
        # Extract the operator and the enclosed values
        op = sub_expr[0]
        values = sub_expr[2:-1]

        # Apply logical operations based on the operator
        if op == "!":
            return "f" if values == "t" else "t"
        if op == "&":
            return "f" if "f" in values else "t"
        if op == "|":
            return "t" if "t" in values else "f"

        return "f"  # This point should never be reached
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1106_ParsingABooleanExpression_Approach2.py`](./Solution1106_ParsingABooleanExpression_Approach2.py)

```python
class Solution1106_ParsingABooleanExpression_Approach2:
    def parseBoolExpr(self, expression: str) -> bool:
        index = [
            0
        ]  # using a list because python variables are pass by object reference
        return self._evaluate(expression, index)

    # Recursively parse and evaluate the boolean expression
    def _evaluate(self, expr: str, index: list) -> bool:
        curr_char = expr[index[0]]
        index[0] += 1

        # Base cases: true ('t') or false ('f')
        if curr_char == "t":
            return True
        if curr_char == "f":
            return False

        # Handle NOT operation '!(...)'
        if curr_char == "!":
            index[0] += 1  # skip '('
            result = not self._evaluate(expr, index)
            index[0] += 1  # skip ')'
            return result

        # Handle AND '&(...)' and OR '|(...)'
        values = []
        index[0] += 1  # skip '('
        while expr[index[0]] != ")":
            if expr[index[0]] != ",":
                values.append(
                    self._evaluate(expr, index)
                )  # collect results of subexpressions
            else:
                index[0] += 1  # skip commas
        index[0] += 1  # skip ')'

        # Manual AND operation: returns false if any value is false
        if curr_char == "&":
            return all(values)

        # Manual OR operation: returns true if any value is true
        if curr_char == "|":
            return any(values)

        return False  # this point should never be reached
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1106_ParsingABooleanExpression_Approach3.py`](./Solution1106_ParsingABooleanExpression_Approach3.py)

```python
class Solution1106_ParsingABooleanExpression_Approach3:
    def parseBoolExpr(self, expression: str) -> bool:
        st = deque()

        # Traverse the entire expression
        for curr_char in expression:
            if curr_char == ")":
                values = []

                # Gather all values inside the parentheses
                while st[-1] != "(":
                    values.append(st.pop())
                st.pop()  # Remove '('
                op = st.pop()  # Remove the operator

                # Evaluate the subexpression and push the result back
                result = self._evaluate_sub_expr(op, values)
                st.append(result)
            elif curr_char != ",":
                st.append(curr_char)  # Push non-comma characters into the stack

        # Final result is on the top of the stack
        return st[-1] == "t"

    # Evaluates a subexpression based on the operator and list of values
    def _evaluate_sub_expr(self, op, values):
        if op == "!":
            return "f" if values[0] == "t" else "t"

        # AND: return 'f' if any value is 'f', otherwise return 't'
        if op == "&":
            for value in values:
                if value == "f":
                    return "f"
            return "t"

        # OR: return 't' if any value is 't', otherwise return 'f'
        if op == "|":
            for value in values:
                if value == "t":
                    return "t"
            return "f"

        return "f"  # This point should never be reached
```
