[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #640 — Solve the Equation (Python)

## 📖 Problem Statement

Solve a given equation and return the value of `'x'` in the form of a string `"x=#value"`. The equation contains only `'+'`, `'-'` operation, the variable `'x'` and its coefficient. You should return `"No solution"` if there is no solution for the equation, or `"Infinite solutions"` if there are infinite solutions for the equation.

If there is exactly one solution for the equation, we ensure that the value of `'x'` is an integer.

**Example 1:**
    
    
    **Input:** equation = "x+5-3+x=6+x-2"
    **Output:** "x=2"
    

**Example 2:**
    
    
    **Input:** equation = "x=x"
    **Output:** "Infinite solutions"
    

**Example 3:**
    
    
    **Input:** equation = "2x=x"
    **Output:** "x=0"
    

**Constraints:**

  * `3 <= equation.length <= 1000`
  * `equation` has exactly one `'='`.
  * `equation` consists of integers with an absolute value in the range `[0, 100]` without any leading zeros, and the variable `'x'`.
  * The input is generated that if there is a single solution, it will be an integer.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0640_SolveTheEquation_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0640_solve_the_equation/Solution0640_SolveTheEquation_Approach1_test.py) · [`Solution0640_SolveTheEquation_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0640_solve_the_equation/Solution0640_SolveTheEquation_Approach2_test.py)

### 🐍 Python 1: Solve the Equation — String Parsing & Algebraic Equation Resolution Optimization. — [`Solution0640_SolveTheEquation_Approach1.py`](./Solution0640_SolveTheEquation_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/solve-the-equation/solutions/8121884/)_

```python
class Solution0640_SolveTheEquation_Approach1:
    def solveEquation(self, equation):
        x = a = 0
        side = 1
        for eq, sign, num, isx in re.findall('(=)|([-+]?)(\d*)(x?)', equation):
            if eq:
                side = -1
            elif isx:
                x += side * int(sign + '1') * int(num or 1)
            elif num:
                a -= side * int(sign + num)
        return 'x=%d' % (a / x) if x else 'No solution' if a else 'Infinite solutions'
```

### 🐍 Python 2: 🔍 Solving a Linear Equation in One Variable (Leetcode 640) — [`Solution0640_SolveTheEquation_Approach2.py`](./Solution0640_SolveTheEquation_Approach2.py)

#### 📝 Explanation

**📌Intuition**

We are given a linear equation involving the variable x. Our goal is to rearrange the equation to isolate x and solve for its value. If x cancels out and constants don't match, there's no solution. If both sides cancel out entirely, there are infinite solutions.

**🛠️Approach**

Split the equation at '=' into left and right expressions.

Parse each side to extract:

The total coefficient of x.

The total constant.

Rearrange terms:

Bring all x terms to the left and constants to the right.

Solve:

If x coefficient becomes 0:

If constants match → "Infinite solutions".

If not → "No solution".

Otherwise, return "x=#value".

**⏱️ Complexity**

Time complexity:
O(n)
where n is the length of the input string — we scan each character once during parsing.

Space complexity:
O(n)
for splitting and processing the expression, especially while storing tokens.

_Explanation source: [original post](https://leetcode.com/problems/solve-the-equation/solutions/6924529/)_

```python
class Solution0640_SolveTheEquation_Approach2:
    def solveEquation(self, equation: str) -> str:
        def parse(expr):
            expr = expr.replace('-', '+-')  # Make every term explicit with '+'
            tokens = expr.split('+')
            x_coeff = 0
            const = 0
            for token in tokens:
                if not token:
                    continue
                if 'x' in token:
                    if token == 'x':
                        x_coeff += 1
                    elif token == '-x':
                        x_coeff -= 1
                    else:
                        x_coeff += int(token.replace('x', ''))
                else:
                    const += int(token)
            return x_coeff, const

        left, right = equation.split('=')
        left_x, left_const = parse(left)
        right_x, right_const = parse(right)

        # Move x terms to one side and constants to the other
        total_x = left_x - right_x
        total_const = right_const - left_const

        if total_x == 0:
            if total_const == 0:
                return "Infinite solutions"
            else:
                return "No solution"
        else:
            x_val = total_const // total_x
            return f"x={x_val}"
```
