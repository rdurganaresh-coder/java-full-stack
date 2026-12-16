[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1317 — Convert Integer to the Sum of Two No-Zero Integers (Python)

## 📖 Problem Statement

**No-Zero integer** is a positive integer that **does not contain any`0`** in its decimal representation.

Given an integer `n`, return _a list of two integers_ `[a, b]` _where_ :

  * `a` and `b` are **No-Zero integers**.
  * `a + b = n`



The test cases are generated so that there is at least one valid solution. If there are many valid solutions, you can return any of them.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** [1,1]
    **Explanation:** Let a = 1 and b = 1.
    Both a and b are no-zero integers, and a + b = 2 = n.
    

**Example 2:**
    
    
    **Input:** n = 11
    **Output:** [2,9]
    **Explanation:** Let a = 2 and b = 9.
    Both a and b are no-zero integers, and a + b = 11 = n.
    Note that there are other valid answers as [8, 3] that can be accepted.
    

**Constraints:**

  * `2 <= n <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1317_convert_integer_to_the_sum_of_two_no_zero_integers/Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach1_test.py) · [`Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1317_convert_integer_to_the_sum_of_two_no_zero_integers/Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2_test.py) · [`Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1317_convert_integer_to_the_sum_of_two_no_zero_integers/Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach1.py`](./Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach1.py)

```python
class Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach1:
    def getNoZeroIntegers(self, n: int) -> List[int]:
        for A in range(1, n):
            B = n - A
            if "0" not in str(A) + str(B):
                return [A, B]
        return []
```

### 🐍 Python 2: ✅ Simple & Clean | 📘 Easy Explanation | 🚀 Beats 100% | 🌱 Beginner-Friendly — [`Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2.py`](./Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem asks us to split a given number n into two positive integers that don't contain the digit '0' in their decimal representation. We need to find two "no-zero" integers that sum to n. The approach is to try different splits systematically until we find a valid pair where neither number contains a zero digit.

**Approach**

We'll use a brute force search with validation:
1. **Helper function**: Create a function to check if a number contains the digit '0' by converting to string
2. **Systematic search**: Try all possible splits where i ranges from 1 to n-1, and j = n - i
3. **Validation**: For each pair (i, j), check if both numbers are "no-zero" integers
4. **Early return**: Return the first valid pair we find, as the problem guarantees a solution exists
5. **String-based check**: Use string conversion to easily detect the presence of '0' digit

This approach guarantees finding a solution since we systematically check all possible decompositions.

**Complexity**

- Time complexity: $$O(n \times \log n)$$
  We try O(n) pairs, and each digit check takes O(log n) time for string conversion and search.

- Space complexity: $$O(\log n)$$
  We create temporary strings for digit validation, where string length is proportional to log n.

**One - Liner Code**

_Explanation source: [original post](https://leetcode.com/problems/convert-integer-to-the-sum-of-two-no-zero-integers/solutions/7167008/)_

```python
class Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach2(object):
    def getNoZeroIntegers(self, n):
        def check(x):
            return '0' not in str(x)

        for i in range(1, n):
            j = n - i
            if check(i) and check(j):
                return [i, j]
```

### 🐍 Python 3: Constructive Spilt||beats 100% — [`Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3.py`](./Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Basically, use the concept of subtraction to split; when digit=0, 1, it might borrow from the next digit like subtracton.
[Python is done in the film. Please turn on the english subtitles if necessary]
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `a=0, b= 0, tens=1`
2. Proceed a loop to finish the  job:

3. return `{a, b}`
4. Python code is added
5. C code is done
6. 2nd approach adds the random integers for the splits by using `srand, rand`
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(\log n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++ Py3 C 0ms**

**Randomized code |C++ 0ms**

_Explanation source: [original post](https://leetcode.com/problems/convert-integer-to-the-sum-of-two-no-zero-integers/solutions/7166997/)_

```python
class Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3:
    def getNoZeroIntegers(self, n: int) -> List[int]:
        a, b, tens=0, 0, 1
        while n>0:
            n, d=divmod(n, 10)
            if d==0:
                a+=5*tens
                b+=5*tens
                n-=1
            elif d==1 and n>=1:
                a+=6*tens
                b+=5*tens
                n-=1
            else:
                a+=(d-d//2)*tens
                b+=(d//2)*tens
            tens*=10

        return [a, b]
```
