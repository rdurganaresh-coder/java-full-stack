[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #326 — Power of Three (Python)

## 📖 Problem Statement

Given an integer `n`, return _`true` if it is a power of three. Otherwise, return `false`_.

An integer `n` is a power of three, if there exists an integer `x` such that `n == 3^x`.

**Example 1:**
    
    
    **Input:** n = 27
    **Output:** true
    **Explanation:** 27 = 3^3
    

**Example 2:**
    
    
    **Input:** n = 0
    **Output:** false
    **Explanation:** There is no x where 3^x = 0.
    

**Example 3:**
    
    
    **Input:** n = -1
    **Output:** false
    **Explanation:** There is no x where 3^x = (-1).
    

**Constraints:**

  * `-2^31 <= n <= 2^31 - 1`



**Follow up:** Could you solve it without loops/recursion?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0326_PowerOfThree_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0326_power_of_three/Solution0326_PowerOfThree_Approach1_test.py) · [`Solution0326_PowerOfThree_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0326_power_of_three/Solution0326_PowerOfThree_Approach2_test.py) · [`Solution0326_PowerOfThree_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0326_power_of_three/Solution0326_PowerOfThree_Approach3_test.py)

### 🐍 Python 1: 🔥🚀 100% Fast & Easy 🧩| 💡💡Power of Three Check 🧩|  Lightning Fast & Intuitive Solution 🚀✨💡 — [`Solution0326_PowerOfThree_Approach1.py`](./Solution0326_PowerOfThree_Approach1.py)

#### 📝 Explanation

**Intuition, Approach, and Complexity for "Power of Three"**

**Intuition**

To understand if a number `n` is a power of three, think about what that really means:

- A power of three is any number you get when you multiply 3 by itself some number of times.
- For example, 3^0 = 1, 3^1 = 3, 3^2 = 9, 3^3 = 27, and so on.
- So, if `n` is a power of three, you should be able to keep dividing it by 3 without leaving any remainder until you eventually reach 1.
- If at any point, dividing by 3 leaves a remainder, or you reach a number less than 1 before hitting 1 exactly, then `n` is NOT a power of three.

**Approach**

1. **Edge case**: If `n` is less than or equal to 0, immediately return `false` because powers of three are always positive.

2. **Repeated Division**:
   - While `n` is divisible by 3 (i.e., `n % 3 == 0`), divide `n` by 3.
   - Keep doing this until `n` is no longer divisible by 3.

3. **Check result**:
   - After this division process, if `n` has become exactly 1, it means `n` was a power of three.
   - Otherwise, it is not.

**Why does this work?**

Because powers of three have a prime factorization containing only 3s. Dividing by 3 strips one factor of 3 at a time. If the original number contains only 3s as prime factors, dividing repeatedly by 3 will eventually reduce it to 1.

---

**Complexity Analysis**

- **Time Complexity**: O(log₃ n)
  - Each division reduces `n` by a factor of 3.
  - The number of times you can divide by 3 until you reach 1 is approximately the logarithm base 3 of `n`.

- **Space Complexity**: O(1)
  - We use only a few variables to perform the calculation; no extra space is needed.

---

This simple approach is efficient and easy to understand, making it perfect for the given problem.

_Explanation source: [original post](https://leetcode.com/problems/power-of-three/solutions/7073228/)_

```python
# Python
class Solution0326_PowerOfThree_Approach1:
    def isPowerOfThree(self, n: int) -> bool:
        if n <= 0:
            return False
        while n % 3 == 0:
            n //= 3
        return n == 1
```

### 🐍 Python 2: Power of Three - Simple Tricks — [`Solution0326_PowerOfThree_Approach2.py`](./Solution0326_PowerOfThree_Approach2.py)

#### 📝 Explanation

**DYNAMIC APPROACHES O(log₃n )**

**TERNARY CONVERSION**

Since the Power of Three in base$-3$ (ternary) can be represented as:

><small>It is similar to base-2, where the power of two has a single 1 followed by trailing 0's</small>.

However, unlike binary, a ternary number can have a $2$ as one of it's digits.

---
We can use this fact to determine if a $n$ is a Power of Three:
Simply check:

$if$ the base$-3$ representation of $n$:
- contains a $2$,
`ex: 1202011`
- or there are multiple $1's$
`ex: 1011`

  − return $\color{orange}false$;
---
- Otherwise, if there is only a single $1$ (can be followed by zeroes)
`ex: 1000000`

  − return $\color{lightgreen}true$;

---

See the Examples:

---
Implementation:

Or simply, we can return `true` if the ternary form is a '$1$' followed by only '$0$'s via any string matching approach:

---

**USING Repeated Division / Recursion**

* We repeatedly divide $n$ by $3$ while $n$ is divisible by $3$ without a remainder.
* After the loop, we verify if the remaining value is $1$.
  - if yes, we conclude $n$ is indeed a power of three.

---

- Same logic, but we use recursion.

---

**STATIC APPROACHES: O(1)**

**Divisibility by Maximum Power of Three**

Given the constraints:
- We use the largest power of three within $32$-bit integer range.
- If $n$ divides this number evenly and is positive, then $n$ must be a power of three.

---

**Look Up Table**

**Log-3**

---

_Explanation source: [original post](https://leetcode.com/problems/power-of-three/solutions/7073222/)_

```python
class Solution0326_PowerOfThree_Approach2:
    def isPowerOfThree(self, n: int) -> bool:
        if n <= 0:
            return False
        count1 = 0
        while n > 0:
            digit = n % 3
            if digit == 1:
                count1 += 1
                if count1 > 1:
                    return False
            if digit == 2:
                return False
            n //= 3
        return count1 == 1
```

### 🐍 Python 3: Easy N%n==0 vs 1-liner||beats 100% — [`Solution0326_PowerOfThree_Approach3.py`](./Solution0326_PowerOfThree_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Let `N` be the largest power of p=3 $< 2^{31}$
Then test if `N%n==0`. This method works because p=3 is prime; same method can be applied for any prime power.
1-liner is written by recursion with tenary.
C++ & Python are made.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on the English subtitles if necessay]
1. The computation for `N` is using $N=3^e$ for the largest $e$  satisfying
$$
3^e\leq 2^{31}-1 \implies e\log(3)\leq \log(2^{31}-1)\implies e\leq \frac{\log(2^{31}-1)}{\log(3)}
$$

For avoid of rounding error for exponent ` e`, it can be revised as `int e=log(INT_MAX)/log(3)+epsilon;` where `double epsilon=1e-10` for instance; but for p=3 it's not necessary. In fact `e=19, N=1162261467`

2. return `n>0 && N%n==0`
3. C++ uses recursion which is written in 1 line with tenary.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(\log n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
recursive 1-liner: $O(\log n)$
**Code||C++ 0ms|C++ 1-line variant done in film**

**Code|C++1-liner|Py3 recursion**

**C++ using loop**

_Explanation source: [original post](https://leetcode.com/problems/power-of-three/solutions/7073196/)_

```python
class Solution0326_PowerOfThree_Approach3:
    def isPowerOfThree(self, n: int) -> bool:
        e=log(1<<31)/log(3)//1
        N=pow(3, e)
        return n>0 and N%n==0
```
