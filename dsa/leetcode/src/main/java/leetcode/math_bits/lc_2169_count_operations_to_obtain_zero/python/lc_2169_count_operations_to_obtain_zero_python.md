[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2169 — Count Operations to Obtain Zero (Python)

## 📖 Problem Statement

You are given two **non-negative** integers `num1` and `num2`.

In one **operation** , if `num1 >= num2`, you must subtract `num2` from `num1`, otherwise subtract `num1` from `num2`.

  * For example, if `num1 = 5` and `num2 = 4`, subtract `num2` from `num1`, thus obtaining `num1 = 1` and `num2 = 4`. However, if `num1 = 4` and `num2 = 5`, after one operation, `num1 = 4` and `num2 = 1`.



Return _the**number of operations** required to make either_ `num1 = 0` _or_ `num2 = 0`.

**Example 1:**
    
    
    **Input:** num1 = 2, num2 = 3
    **Output:** 3
    **Explanation:** 
    - Operation 1: num1 = 2, num2 = 3. Since num1 < num2, we subtract num1 from num2 and get num1 = 2, num2 = 3 - 2 = 1.
    - Operation 2: num1 = 2, num2 = 1. Since num1 > num2, we subtract num2 from num1.
    - Operation 3: num1 = 1, num2 = 1. Since num1 == num2, we subtract num2 from num1.
    Now num1 = 0 and num2 = 1. Since num1 == 0, we do not need to perform any further operations.
    So the total number of operations required is 3.
    

**Example 2:**
    
    
    **Input:** num1 = 10, num2 = 10
    **Output:** 1
    **Explanation:** 
    - Operation 1: num1 = 10, num2 = 10. Since num1 == num2, we subtract num2 from num1 and get num1 = 10 - 10 = 0.
    Now num1 = 0 and num2 = 10. Since num1 == 0, we are done.
    So the total number of operations required is 1.
    

**Constraints:**

  * `0 <= num1, num2 <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2169_CountOperationsToObtainZero_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2169_count_operations_to_obtain_zero/Solution2169_CountOperationsToObtainZero_Approach1_test.py) · [`Solution2169_CountOperationsToObtainZero_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2169_count_operations_to_obtain_zero/Solution2169_CountOperationsToObtainZero_Approach2_test.py) · [`Solution2169_CountOperationsToObtainZero_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2169_count_operations_to_obtain_zero/Solution2169_CountOperationsToObtainZero_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2169_CountOperationsToObtainZero_Approach1.py`](./Solution2169_CountOperationsToObtainZero_Approach1.py)

```python
class Solution2169_CountOperationsToObtainZero_Approach1:
    def countOperations(self, num1: int, num2: int) -> int:
        res = 0  # total number of subtraction operations
        while num1 and num2:
            # each step of the Euclidean algorithm
            res += num1 // num2
            num1 %= num2
            num1, num2 = num2, num1
        return res
```

### 🐍 Python 2: ☠️Beats 100%☠️ Super Easy Explanation using maths (GCD)🔥🔥 — [`Solution2169_CountOperationsToObtainZero_Approach2.py`](./Solution2169_CountOperationsToObtainZero_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem is mathematically similar to the Euclidean Algorithm used to find the greatest common divisor (GCD).
In each step, we replace the larger number with its remainder when divided by the smaller number, and we count how many subtractions (or operations) that represents.

Instead of repeatedly subtracting n2 from n1 one by one, we use integer division n1 / n2 to count how many times we can subtract it in a single step — optimizing the process.

**Approach**

Initialize a counter c = 0.

While both numbers are positive:

Add n1 / n2 to the count — this represents how many operations it would take to reduce n1 by repeatedly subtracting n2.

Update n1 = n1 % n2 (similar to the Euclidean step).

Swap n1 and n2 so the next step always deals with the larger number first.

When either number becomes 0, stop and return the count.

**Complexity**

- Time complexity:
O(log(min(num1,num2))) — same as the Euclidean algorithm.

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/count-operations-to-obtain-zero/solutions/7336262/)_

```python
class Solution2169_CountOperationsToObtainZero_Approach2:
    def countOperations(self, n1: int, n2: int) -> int:
        c = 0
        while n1 and n2:
            c += n1 // n2
            n1 %= n2
            n1, n2 = n2, n1
        return c
```

### 🐍 Python 3: Recursion with div with remainder-> 1-line ||beats 100% — [`Solution2169_CountOperationsToObtainZero_Approach3.py`](./Solution2169_CountOperationsToObtainZero_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Easy question with less time complexity
A successive subtractions with the same number can be done with division  with remainder.
[This film explains how to using Euclidean Algorithm both in recursion & iteration to solve. Please turn on the English subtitles if necessarray]
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Add an extra parameter `int cnt=0`
2. if `nums1==0 or nums2==0` just return `cnt`
3. WLOG assume `nums1>=nums2`( otherwise just recursively call `countOperations(num2, num1, cnt)`) In fact, this part can be removed in coding.
4. q, r =divmod(nums1, nums2)
5. return `countOperations(num2, r, cnt+q)` exactly like Euclidean Algorithm.
6. Py3 code is made
7. 1-liner is made
8. Py3 1-liner has a more simple form without any extra parameter.
9. Add an iterative C++
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(\log \max(num1, num2))$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(\log \max(num1, num2))$
**Code|C++ Py3 0ms**

**1-line Code|C++0ms|Py3 0ms**

**iterative one |0ms**

_Explanation source: [original post](https://leetcode.com/problems/count-operations-to-obtain-zero/solutions/7335752/)_

```python
class Solution2169_CountOperationsToObtainZero_Approach3:
    def countOperations(self, num1: int, num2: int) -> int:
        def f(x, y, cnt):
            if x==0 or y==0: return cnt
        #    if x<y: return f(y, x, cnt)
            q,r=divmod(x, y)
            return f(y, r, cnt+q)
        return f(num1, num2, 0)
```
