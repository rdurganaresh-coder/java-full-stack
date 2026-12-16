[← Back to Strings](../../README.md)

# 🧩 #2232 — Minimize Result by Adding Parentheses to Expression (Python)

## 📖 Problem Statement

You are given a **0-indexed** string `expression` of the form `"<num1>+<num2>"` where `<num1>` and `<num2>` represent positive integers.

Add a pair of parentheses to `expression` such that after the addition of parentheses, `expression` is a **valid** mathematical expression and evaluates to the **smallest** possible value. The left parenthesis **must** be added to the left of `'+'` and the right parenthesis **must** be added to the right of `'+'`.

Return `expression` _after adding a pair of parentheses such that_`expression` _evaluates to the**smallest** possible value._ If there are multiple answers that yield the same result, return any of them.

The input has been generated such that the original value of `expression`, and the value of `expression` after adding any pair of parentheses that meets the requirements fits within a signed 32-bit integer.

**Example 1:**
    
    
    **Input:** expression = "247+38"
    **Output:** "2(47+38)"
    **Explanation:** The expression evaluates to 2 * (47 + 38) = 2 * 85 = 170.
    Note that "2(4)7+38" is invalid because the right parenthesis must be to the right of the '+'.
    It can be shown that 170 is the smallest possible value.
    

**Example 2:**
    
    
    **Input:** expression = "12+34"
    **Output:** "1(2+3)4"
    **Explanation:** The expression evaluates to 1 * (2 + 3) * 4 = 1 * 5 * 4 = 20.
    

**Example 3:**
    
    
    **Input:** expression = "999+999"
    **Output:** "(999+999)"
    **Explanation:** The expression evaluates to 999 + 999 = 1998.
    

**Constraints:**

  * `3 <= expression.length <= 10`
  * `expression` consists of digits from `'1'` to `'9'` and `'+'`.
  * `expression` starts and ends with digits.
  * `expression` contains exactly one `'+'`.
  * The original value of `expression`, and the value of `expression` after adding any pair of parentheses that meets the requirements fits within a signed 32-bit integer.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach1_test.py`](../../../../../../test/python/strings/lc_2232_minimize_result_by_adding_parentheses_to_expression/Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach1_test.py) · [`Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach2_test.py`](../../../../../../test/python/strings/lc_2232_minimize_result_by_adding_parentheses_to_expression/Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach2_test.py) · [`Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach3_test.py`](../../../../../../test/python/strings/lc_2232_minimize_result_by_adding_parentheses_to_expression/Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach3_test.py)

### 🐍 Python 1: Two for loop, truly O(N^2), not using eval or expression — [`Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach1.py`](./Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach1.py)

#### 📝 Explanation

**Intuition**

Most of the solution here use something like a two pointer here. However, in the inner loop the use eval() or string slicing with int(s[:i]), which can make the total time complexity O(N³):

O(N²) combinations of split positions.

O(N) to parse substrings to integers using int().

**Approach**

Instead of slicing strings and parsing integers repeatedly, I build the numbers digit-by-digit while iterating through possible split points. This avoids unnecessary conversions and gives a true O(N²) time complexity.

Key ideas:

Use left_in, left_out, right_in, and right_out to track parts of the expression.

Use integer math to compute the current total value without eval or slicing.

Track the best (left_in_size, right_in_size) that minimizes the result.

**Complexity**

- Time complexity:
O(N^2)

- Space complexity:
O(1), aside from the final output string.

_Explanation source: [original post](https://leetcode.com/problems/minimize-result-by-adding-parentheses-to-expression/solutions/7018230/)_

```python
class Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach1:
    def minimizeResult(self, expression: str) -> str:
        left, right = expression.split("+")
        left_in = 0
        left_out = int(left)
        min_num = int(left) + int(right)
        res = (len(left), len(right))
        left_10 = 10**(-1) # (10**(left_in_size-1))
        for left_in_size in range(1, len(left)+1):
            left_10 *= 10
            left_in += int(left[-left_in_size])*left_10
            left_out = max(left_out // 10, 1)
            right_in = 0
            right_out = int(right)
            right_10 = (10**(len(right))) # (10**(len(right)-right_in_size))
            for right_in_size in range(1, len(right)+1):
                right_10 /= 10
                right_in = right_in*10 + int(right[right_in_size-1])
                right_out = max(right_out % right_10, 1)
                this_num = left_out * (left_in + right_in) * right_out
                if this_num < min_num:
                    res = (left_in_size, right_in_size)
                    min_num = this_num
        return left[:(len(left)-res[0])] + "(" + left[len(left)-res[0]:] + "+" + right[:res[1]] + ")" + right[res[1]:]
```

### 🐍 Python 2: Python DFS Easy + Correct Complexity — [`Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach2.py`](./Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**read problem**: we are only moving either our "(" to the left or ")" to the right of the + sign. which leads to thinking decision tree where we either move left or move right.
**Approach**

<!-- Describe your approach to solving the problem. -->
Hint: Do self.min_output last in the interview. You want to identify whether or not self.min_expr is the correct number if you have test cases. Afterwards its just copy and past from the expression subsets above.

**DFS/RECURSION**

 1. We want to calculate first the num on the left and the right of the ***"+"***
 2. Next need to calcuate multiplication, its left to right  ->>
 3. multiply the outside numbers (num to left and right of parenthesis)
 4. check min total ! cool beans
 5. now we take our paths! (either move left or move right)

**Complexity**

- Time complexity: O(N^2)

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N) call stack
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimize-result-by-adding-parentheses-to-expression/solutions/6806836/)_

```python
class Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach2:
    def minimizeResult(self, expression: str) -> str:

        plus = expression.index("+")

        self.min_expr = float('inf')
        self.min_output = ""
        def dfs(left, right):
            if left < 0 or right >= len(expression):
                return

            left_add = int(expression[left:plus])
            right_add = int(expression[plus + 1: right + 1])

            add = left_add + right_add

            left_mult = int(expression[0:left]) if left != 0 else 1
            right_mult = int(expression[right + 1:]) if right + 1 < len(expression) else 1

            if(left_mult * add * right_mult < self.min_expr):
                self.min_output = expression[0:left] + "(" + expression[left:plus] + "+" + expression[plus + 1: right + 1] + ")" + expression[right + 1:]
                self.min_expr = left_mult * add * right_mult

            dfs(left - 1, right)
            dfs(left, right + 1)

        dfs(plus - 1, plus + 1)
        return self.min_output
```

### 🐍 Python 3: Intuitive python solution — [`Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach3.py`](./Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach3.py)

#### 📝 Explanation

**Intuition**

Initially I was thinking of solving this problem recursively with a top-down approach by generating every possible combination of paranthesis but that does not make sense as we are never exploring the same state multiple times, therefore there is no need of using memoization as well.

The problem input size is really small that we can simply just generate them all in bruteforce way (nested for loops) and track the minimum

**Approach**

Here the hint helped me greatly to notice a general pattern form, but you can deduce it with this example

**Complexity**

- Time complexity:
$$O(n^2)$$
- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/minimize-result-by-adding-parentheses-to-expression/solutions/7582286/)_

```python
class Solution2232_MinimizeResultByAddingParenthesesToExpression_Approach3:
    def minimizeResult(self, expression: str) -> str:
        operand = "+"
        split_expression = expression.split(operand)
        left_term, right_term = split_expression[0], split_expression[1]

        min_result = float('inf')
        min_expression = ''


        for i in range(len(right_term), 0, -1):
            right_r =  right_term[i:]
            left_r = right_term[0:i]

            for j in range(len(left_term)):
                left_l = left_term[:j]
                right_l =  left_term[j:]


                curr_res = int(left_l or "1") * (int(right_l or "1") + int(left_r or "1")) * int(right_r or "1")

                if curr_res < min_result:
                    min_result = curr_res
                    min_expression = f"{left_l}({right_l}+{left_r}){right_r}"




        return min_expression




        return min_expression
```
