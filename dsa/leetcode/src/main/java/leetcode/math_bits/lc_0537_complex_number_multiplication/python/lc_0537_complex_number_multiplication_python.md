[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #537 — Complex Number Multiplication (Python)

## 📖 Problem Statement

A [complex number](https://en.wikipedia.org/wiki/Complex_number) can be represented as a string on the form `"**real** +**imaginary** i"` where:

  * `real` is the real part and is an integer in the range `[-100, 100]`.
  * `imaginary` is the imaginary part and is an integer in the range `[-100, 100]`.
  * `i^2 == -1`.



Given two complex numbers `num1` and `num2` as strings, return _a string of the complex number that represents their multiplications_.

**Example 1:**
    
    
    **Input:** num1 = "1+1i", num2 = "1+1i"
    **Output:** "0+2i"
    **Explanation:** (1 + i) * (1 + i) = 1 + i2 + 2 * i = 2i, and you need convert it to the form of 0+2i.
    

**Example 2:**
    
    
    **Input:** num1 = "1+-1i", num2 = "1+-1i"
    **Output:** "0+-2i"
    **Explanation:** (1 - i) * (1 - i) = 1 + i2 - 2 * i = -2i, and you need convert it to the form of 0+-2i.
    

**Constraints:**

  * `num1` and `num2` are valid complex numbers.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0537_ComplexNumberMultiplication_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0537_complex_number_multiplication/Solution0537_ComplexNumberMultiplication_Approach1_test.py) · [`Solution0537_ComplexNumberMultiplication_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0537_complex_number_multiplication/Solution0537_ComplexNumberMultiplication_Approach2_test.py)

### 🐍 Python 1: Beats 100 % .less lines of code — [`Solution0537_ComplexNumberMultiplication_Approach1.py`](./Solution0537_ComplexNumberMultiplication_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
Bacic multiplication
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(1)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(1)

_Explanation source: [original post](https://leetcode.com/problems/complex-number-multiplication/solutions/8119027/)_

```python
class Solution0537_ComplexNumberMultiplication_Approach1:
    def complexNumberMultiply(self, num1: str, num2: str) -> str:
        num1=num1.split('+')
        num2=num2.split('+')
        a=int(num1[0])
        b=int(num2[0])
        c=int(num1[1][:-1]) #take magnitude of imaginary part from num1
        d=int(num2[1][:-1]) #take magnitude of imaginary part from num2
        res=''
        res+=str((a*b)-(c*d))
        res+='+'
        res+=str((a*d)+(b*c))
        res+='i'
        return res

#let num1 be in form (a+ci)
#let num2 be in form (b+di)
#multiplying both get result as (ab-cd)+(ad+bc)i
```

### 🐍 Python 2: python3 solution beats 100%  — [`Solution0537_ComplexNumberMultiplication_Approach2.py`](./Solution0537_ComplexNumberMultiplication_Approach2.py)

```python
class Solution0537_ComplexNumberMultiplication_Approach2:
    def complexNumberMultiply(self, num1: str, num2: str) -> str:
        a1, b1 = num1.split("+")
        a2, b2 = num2.split("+")

        a1 = int(a1)
        a2 = int(a2)
        b1 = int(b1[:-1])
        b2 = int(b2[:-1])

        real = a1*a2 - b1*b2
        imaginary = a1*b2 + a2*b1

        return str(real) + "+" + str(imaginary) + "i"
```
