[← Back to Dynamic Programming](../../README.md)

# 🧩 #1896 — Minimum Cost to Change the Final Value of Expression (Python)

## 📖 Problem Statement

You are given a **valid** boolean expression as a string `expression` consisting of the characters `'1'`,`'0'`,`'&'` (bitwise **AND** operator),`'|'` (bitwise **OR** operator),`'('`, and `')'`.

  * For example, `"()1|1"` and `"(1)&()"` are **not valid** while `"1"`, `"(((1))|(0))"`, and `"1|(0&(1))"` are **valid** expressions.



Return _the**minimum cost** to change the final value of the expression_.

  * For example, if `expression = "1|1|(0&0)&1"`, its **value** is `1|1|(0&0)&1 = 1|1|0&1 = 1|0&1 = 1&1 = 1`. We want to apply operations so that the**new** expression evaluates to `0`.



The **cost** of changing the final value of an expression is the **number of operations** performed on the expression. The types of **operations** are described as follows:

  * Turn a `'1'` into a `'0'`.
  * Turn a `'0'` into a `'1'`.
  * Turn a `'&'` into a `'|'`.
  * Turn a `'|'` into a `'&'`.



**Note:** `'&'` does **not** take precedence over `'|'` in the **order of calculation**. Evaluate parentheses **first** , then in **left-to-right** order.

**Example 1:**
    
    
    **Input:** expression = "1&(0|1)"
    **Output:** 1
    **Explanation:** We can turn "1&(0 _**|**_ 1)" into "1&(0 _**&**_ 1)" by changing the '|' to a '&' using 1 operation.
    The new expression evaluates to 0. 
    

**Example 2:**
    
    
    **Input:** expression = "(0&0)&(0&0&0)"
    **Output:** 3
    **Explanation:** We can turn "(0 _**& 0**_)**_&_**(0&0&0)" into "(0 _**|1**_)_**|**_(0&0&0)" using 3 operations.
    The new expression evaluates to 1.
    

**Example 3:**
    
    
    **Input:** expression = "(0|(1|0&1))"
    **Output:** 1
    **Explanation:** We can turn "(0|(_**1**_ |0&1))" into "(0|(_**0**_ |0&1))" using 1 operation.
    The new expression evaluates to 0.

**Constraints:**

  * `1 <= expression.length <= 10^5`
  * `expression` only contains `'1'`,`'0'`,`'&'`,`'|'`,`'('`, and `')'`
  * All parentheses are properly matched.
  * There will be no empty parentheses (i.e: `"()"` is not a substring of `expression`).

---

## 🐍 Python Solutions

**Python tests:** [`Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach1_test.py`](../../../../../../test/python/dp/lc_1896_minimum_cost_to_change_the_final_value_of_expression/Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach1_test.py) · [`Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach2_test.py`](../../../../../../test/python/dp/lc_1896_minimum_cost_to_change_the_final_value_of_expression/Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach2_test.py) · [`Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach3_test.py`](../../../../../../test/python/dp/lc_1896_minimum_cost_to_change_the_final_value_of_expression/Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach3_test.py)

### 🐍 Python 1: Minimum Cost to Change the Final Value of Expression. — [`Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach1.py`](./Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-change-the-final-value-of-expression/solutions/8142616/)_

```python
class Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach1:
    def minOperationsToFlip(self, expression: str) -> int:
        loc = {}
        stack = []
        for i in reversed(range(len(expression))):
            if expression[i] == ")": stack.append(i)
            elif expression[i] == "(": loc[stack.pop()] = i 

        def fn(lo, hi): 
            """Return value and min op to change value."""
            if lo == hi: return int(expression[lo]), 1
            if expression[hi] == ")" and loc[hi] == lo: return fn(lo+1, hi-1) # strip parenthesis 
            mid = loc.get(hi, hi) - 1 
            v, c = fn(mid+1, hi)
            vv, cc = fn(lo, mid-1)
            if expression[mid] == "|": 
                val = v | vv 
                if v == vv == 0: chg = min(c, cc)
                elif v == vv == 1: chg = 1 + min(c, cc)
                else: chg = 1 
            else: # expression[k] == "&"
                val = v & vv
                if v == vv == 0: chg = 1 + min(c, cc)
                elif v == vv == 1: chg = min(c, cc)
                else: chg = 1
            return val, chg

        return fn(0, len(expression)-1)[1]
```

### 🐍 Python 2: 1896. Minimum Cost to Change the Final Value of Expression — [`Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach2.py`](./Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-change-the-final-value-of-expression/solutions/6287502/)_

```python
class Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach2:
    def minOperationsToFlip(self, expression: str):
        def create_parentheses_map(expression):
            stack, map_pairs = [], {}
            for idx, char in enumerate(expression):
                if char == "(":
                    stack.append(idx)
                elif char == ")":
                    open_idx = stack.pop()
                    map_pairs[idx] = open_idx
            return map_pairs

        def evaluate_expression(start, end):
            if start == end:
                return int(expression[start]), 1

            matching_start = map_pairs.get(end, end)
            if matching_start == start:
                return evaluate_expression(start + 1, end - 1)

            left_value, left_operations = evaluate_expression(start, matching_start - 2)
            right_value, right_operations = evaluate_expression(matching_start, end)
            operator = expression[matching_start - 1]

            operations_count = 1 if left_value + right_value == 1 else min(left_operations, right_operations) + (left_value ^ (operator == "&"))
            operation_result = {"|": lambda a, b: a | b, "&": lambda a, b: a & b}[operator](left_value, right_value)

            return operation_result, operations_count

        map_pairs = create_parentheses_map(expression)
        return evaluate_expression(0, len(expression) - 1)[1]
```

### 🐍 Python 3: Expression Tree + dfs — [`Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach3.py`](./Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach3.py)

#### 📝 Explanation

Build an expression tree as is done in Q1597. Build Binary Expression Tree From Infix Expression, what is left is to consider how many steps you need to change each operater node, which can be divided into 8 cases.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-change-the-final-value-of-expression/solutions/6183248/)_

```python
class Node(object):
    def __init__(self, val=" ", left=None, right=None):
         self.val = val
         self.left = left
         self.right = right


class Solution1896_MinimumCostToChangeTheFinalValueOfExpression_Approach3:
    def expTree(self, s: str) -> 'Node':
        stack = []
        postfix = ''
        for a in s:
            if a.isdigit():
                postfix+=a
            elif a in '|&':
                while stack and stack[-1]!='(':
                    postfix+=stack.pop()
                stack.append(a)
            elif a == '(':
                stack.append(a)
            else:
                while stack and stack[-1]!='(':
                    postfix+=stack.pop()
                stack.pop()
        while stack:
            postfix+=stack.pop()
        def helper(p):
            n = len(p)
            stack = []
            for i in range(n):
                if p[i] in '|&':
                    r = stack.pop()
                    l = stack.pop()
                    currnode = Node(p[i])
                    currnode.left = l
                    currnode.right = r
                    stack.append(currnode)
                else:
                    stack.append(Node(p[i]))
            return stack[0]

        return helper(postfix)
    def minOperationsToFlip(self, expression):
        root = self.expTree(expression)
        def dfs(node):
            if node.val in '01':
                return int(node.val),1
            else:
                v1,c1 = dfs(node.left)
                v2,c2 = dfs(node.right)
                op = node.val
                if op == '&': 
                    v = v1&v2
                    if (v1,v2) == (1,1):
                        return v,min(c1,c2)
                    elif (v1,v2) == (1,0):
                        return v,1
                    elif (v1,v2) == (0,1):
                        return v,1
                    else:
                        return v,min(c1,c2)+1
                if op == '|': 
                    v = v1|v2
                    if (v1,v2) == (1,1):
                        return v,min(c1,c2)+1
                    elif (v1,v2) == (1,0):
                        return v,1
                    elif (v1,v2) == (0,1):
                        return v,1
                    else:
                        return v,min(c1,c2)


        return dfs(root)[1]
```
