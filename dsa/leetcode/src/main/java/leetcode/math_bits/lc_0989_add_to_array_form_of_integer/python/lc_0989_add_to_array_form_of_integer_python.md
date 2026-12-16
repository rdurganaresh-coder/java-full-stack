[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #989 — Add to Array-Form of Integer (Python)

## 📖 Problem Statement

The **array-form** of an integer `num` is an array representing its digits in left to right order.

  * For example, for `num = 1321`, the array form is `[1,3,2,1]`.



Given `num`, the **array-form** of an integer, and an integer `k`, return _the**array-form** of the integer_ `num + k`.

**Example 1:**
    
    
    **Input:** num = [1,2,0,0], k = 34
    **Output:** [1,2,3,4]
    **Explanation:** 1200 + 34 = 1234
    

**Example 2:**
    
    
    **Input:** num = [2,7,4], k = 181
    **Output:** [4,5,5]
    **Explanation:** 274 + 181 = 455
    

**Example 3:**
    
    
    **Input:** num = [2,1,5], k = 806
    **Output:** [1,0,2,1]
    **Explanation:** 215 + 806 = 1021
    

**Constraints:**

  * `1 <= num.length <= 10^4`
  * `0 <= num[i] <= 9`
  * `num` does not contain any leading zeros except for the zero itself.
  * `1 <= k <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0989_AddToArrayFormOfInteger_test.py`](../../../../../../test/python/math_bits/lc_0989_add_to_array_form_of_integer/Solution0989_AddToArrayFormOfInteger_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0989_AddToArrayFormOfInteger.py`](./Solution0989_AddToArrayFormOfInteger.py)

```python
class Solution0989_AddToArrayFormOfInteger(object):
    def addToArrayForm(self, A, K):
        A[-1] += K
        for i in xrange(len(A) - 1, -1, -1):
            carry, A[i] = divmod(A[i], 10)
            if i: A[i-1] += carry
        if carry:
            A = map(int, str(carry)) + A
        return A
```
