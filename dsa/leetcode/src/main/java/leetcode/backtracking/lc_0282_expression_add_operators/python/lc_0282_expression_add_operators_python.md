[← Back to Backtracking](../../README.md)

# 🧩 #282 — Expression Add Operators (Python)

## 📖 Problem Statement

Given a string `num` that contains only digits and an integer `target`, return _**all possibilities** to insert the binary operators _`'+'`_,_`'-'`_, and/or_`'*'`_between the digits of_`num` _so that the resultant expression evaluates to the_`target` _value_.

Note that operands in the returned expressions **should not** contain leading zeros.

**Note** that a number can contain multiple digits.

**Example 1:**
    
    
    **Input:** num = "123", target = 6
    **Output:** ["1*2*3","1+2+3"]
    **Explanation:** Both "1*2*3" and "1+2+3" evaluate to 6.
    

**Example 2:**
    
    
    **Input:** num = "232", target = 8
    **Output:** ["2*3+2","2+3*2"]
    **Explanation:** Both "2*3+2" and "2+3*2" evaluate to 8.
    

**Example 3:**
    
    
    **Input:** num = "3456237490", target = 9191
    **Output:** []
    **Explanation:** There are no expressions that can be created from "3456237490" to evaluate to 9191.
    

**Constraints:**

  * `1 <= num.length <= 10`
  * `num` consists of only digits.
  * `-2^31 <= target <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0282_ExpressionAddOperators_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0282_expression_add_operators/Solution0282_ExpressionAddOperators_Approach1_test.py) · [`Solution0282_ExpressionAddOperators_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0282_expression_add_operators/Solution0282_ExpressionAddOperators_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0282_ExpressionAddOperators_Approach1.py`](./Solution0282_ExpressionAddOperators_Approach1.py)

```python
class Solution0282_ExpressionAddOperators_Approach1:
    def addOperators(self, num: 'str', target: 'int') -> 'List[str]':

        N = len(num)
        answers = []
        def recurse(index, prev_operand, current_operand, value, string):

            # Done processing all the digits in num
            if index == N:

                # If the final value == target expected AND
                # no operand is left unprocessed
                if value == target and current_operand == 0:
                    answers.append("".join(string[1:]))
                return

            # Extending the current operand by one digit
            current_operand = current_operand*10 + int(num[index])
            str_op = str(current_operand)

            # To avoid cases where we have 1 + 05 or 1 * 05 since 05 won't be a
            # valid operand. Hence this check
            if current_operand > 0:

                # NO OP recursion
                recurse(index + 1, prev_operand, current_operand, value, string)

            # ADDITION
            string.append('+'); string.append(str_op)
            recurse(index + 1, current_operand, 0, value + current_operand, string)
            string.pop();string.pop()

            # Can subtract or multiply only if there are some previous operands
            if string:

                # SUBTRACTION
                string.append('-'); string.append(str_op)
                recurse(index + 1, -current_operand, 0, value - current_operand, string)
                string.pop();string.pop()

                # MULTIPLICATION
                string.append('*'); string.append(str_op)
                recurse(index + 1, current_operand * prev_operand, 0, value - prev_operand + (current_operand * prev_operand), string)
                string.pop();string.pop()
        recurse(0, 0, 0, 0, [])    
        return answers
```

### 🐍 Python 2:  Visual Python Solution Using Recursion & Backtracking (Detailed Explanation) — [`Solution0282_ExpressionAddOperators_Approach2.py`](./Solution0282_ExpressionAddOperators_Approach2.py)

#### 📝 Explanation

**Intuition**

 The core idea of this problem is to explore all possible ways of inserting operators (+, -, *) between the digits of the given number string, and check if any of these expressions evaluate to the target value. We use backtracking to try every valid combination.

**Approach**

Backtracking is used to build possible expressions by placing operators between digits.

At each step, we:

Take 1 or more digits from the remaining string.

Add them to the expression with an operator (+, -, *).

Recurse to explore further combinations.

To ensure correctness:

Skip any number with leading zeros (e.g., "05" is invalid).

When we reach the end of the string, we check if the current expression evaluates exactly to the target.

This continues recursively until all valid combinations are tried.

**Complexity**

- Time complexity:
O(3^N)

- Space complexity:
O(3^N*N)

_Explanation source: [original post](https://leetcode.com/problems/expression-add-operators/solutions/6945091/)_

```python
class Solution0282_ExpressionAddOperators_Approach2:
    def addOperators(self, num: str, target: int) -> List[str]:
        lst=[]
        def sub(i,s1,sum1,last):
            if i>=len(num):
                if sum1==target:
                    lst.append(s1)
                return
            for j in range(i,len(num)):
                if j>i and num[i]=="0":
                    return
                curr=int(num[i:j+1])
                if i==0:
                    sub(j+1,s1+str(curr),curr,curr)
                else:
                    sub(j+1,s1+"+"+str(curr),sum1+curr,curr)
                    sub(j+1,s1+"-"+str(curr),sum1-curr,-curr)
                    sub(j+1,s1+"*"+str(curr),sum1-last+(curr*last),curr*last)
        s1=""
        sub(0,s1,0,0)
        return lst
```
