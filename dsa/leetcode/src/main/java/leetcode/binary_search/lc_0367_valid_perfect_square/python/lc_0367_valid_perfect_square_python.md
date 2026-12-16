[← Back to Binary Search](../../README.md)

# 🧩 #367 — Valid Perfect Square (Python)

## 📖 Problem Statement

Given a positive integer num, return `true` _if_ `num` _is a perfect square or_ `false` _otherwise_.

A **perfect square** is an integer that is the square of an integer. In other words, it is the product of some integer with itself.

You must not use any built-in library function, such as `sqrt`.

**Example 1:**
    
    
    **Input:** num = 16
    **Output:** true
    **Explanation:** We return true because 4 * 4 = 16 and 4 is an integer.
    

**Example 2:**
    
    
    **Input:** num = 14
    **Output:** false
    **Explanation:** We return false because 3.742 * 3.742 = 14 and 3.742 is not an integer.
    

**Constraints:**

  * `1 <= num <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0367_ValidPerfectSquare_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0367_valid_perfect_square/Solution0367_ValidPerfectSquare_Approach1_test.py) · [`Solution0367_ValidPerfectSquare_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0367_valid_perfect_square/Solution0367_ValidPerfectSquare_Approach2_test.py) · [`Solution0367_ValidPerfectSquare_Approach3_test.py`](../../../../../../test/python/binary_search/lc_0367_valid_perfect_square/Solution0367_ValidPerfectSquare_Approach3_test.py)

### 🐍 Python 1: ✅ Fastest Solution | Unique Mathematical Solution | 0 ms runtime | Beat 100% 🚀🌟 — [`Solution0367_ValidPerfectSquare_Approach1.py`](./Solution0367_ValidPerfectSquare_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
As we have to check square root without using sqrt, **Newton-Rapshson Method** is an efficient way to do so.

It is also called as **Babylonian Method**

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: **O(logn)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:**O(1)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/valid-perfect-square/solutions/6269100/)_

```python
class Solution0367_ValidPerfectSquare_Approach1:
    def isPerfectSquare(self, num: int) -> bool:
        x = num
        while x * x > num:
            x = (x + num // x) // 2
        return x * x == num
```

### 🐍 Python 2: Clean ✅ | Simple ✨ | Beats 💯% | 2-Liner 📝| Easy to Understand 💡  — [`Solution0367_ValidPerfectSquare_Approach2.py`](./Solution0367_ValidPerfectSquare_Approach2.py)

#### 📝 Explanation

**Intuition**

When I first looked at this problem, I thought about finding the square root of the number and checking if it's an integer. My initial idea was to calculate the square root and verify if it's a whole number by checking if it has no decimal part.

**Approach**

The solution attempts to determine if a number is a perfect square:
1. Calculate the square root of the number using the power operator (num ** 0.5)
2. Check if the square root modulo 2 equals 0 or 1
3. If either condition is true, return True; otherwise return False

However, there's a logical issue with this approach - checking `sqrt % 2` only verifies if the square root is even or odd when it's an integer, but doesn't properly check if sqrt itself is an integer. A better approach would be to check if `int(sqrt) ** 2 == num` or `sqrt == int(sqrt)`.

**Complexity**

- Time complexity: $$O(1)$$
  The square root calculation and modulo operations are constant time operations.

- Space complexity: $$O(1)$$
  We only use a single variable to store the square root, regardless of input size.

**Code (Initial approach)**

**Code (2 Liners)**

_Explanation source: [original post](https://leetcode.com/problems/valid-perfect-square/solutions/7293889/)_

```python
class Solution0367_ValidPerfectSquare_Approach2(object):
    def isPerfectSquare(self, num):
        sqrt = num ** 0.5

        if sqrt % 2 == 0 or sqrt % 2 == 1:
            return True
        return False
```

### 🐍 Python 3: NeetCode Python — [`Solution0367_ValidPerfectSquare_Approach3.py`](./Solution0367_ValidPerfectSquare_Approach3.py)

```python
class Solution0367_ValidPerfectSquare_Approach3:
    def isPerfectSquare(self, num: int) -> bool:
        for i in range(1, num+1):
            if i * i == num:
                return True
            if i* i > num:
                return False
    
    
    
    def isPerfectSquare_2(self, num: int) -> bool:
        l ,r = 1, num
        while l <= r:
            mid = (l +r) // 2
            if mid * mid > num:
                r = mid - 1
            elif mid * mid < num:
                l = mid + 1
            else:
                return True
        return False
```
