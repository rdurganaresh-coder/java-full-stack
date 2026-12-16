[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2566 — Maximum Difference by Remapping a Digit (Python)

## 📖 Problem Statement

You are given an integer `num`. You know that Bob will sneakily **remap** one of the `10` possible digits (`0` to `9`) to another digit.

Return _the difference between the maximum and minimum values Bob can make by remapping**exactly** **one** digit in _`num`.

**Notes:**

  * When Bob remaps a digit d1 to another digit d2, Bob replaces all occurrences of `d1` in `num` with `d2`.
  * Bob can remap a digit to itself, in which case `num` does not change.
  * Bob can remap different digits for obtaining minimum and maximum values respectively.
  * The resulting number after remapping can contain leading zeroes.



**Example 1:**
    
    
    **Input:** num = 11891
    **Output:** 99009
    **Explanation:** 
    To achieve the maximum value, Bob can remap the digit 1 to the digit 9 to yield 99899.
    To achieve the minimum value, Bob can remap the digit 1 to the digit 0, yielding 890.
    The difference between these two numbers is 99009.
    

**Example 2:**
    
    
    **Input:** num = 90
    **Output:** 99
    **Explanation:**
    The maximum value that can be returned by the function is 99 (if 0 is replaced by 9) and the minimum value that can be returned by the function is 0 (if 9 is replaced by 0).
    Thus, we return 99.

**Constraints:**

  * `1 <= num <= 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2566_MaximumDifferenceByRemappingADigit_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2566_maximum_difference_by_remapping_a_digit/Solution2566_MaximumDifferenceByRemappingADigit_Approach1_test.py) · [`Solution2566_MaximumDifferenceByRemappingADigit_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2566_maximum_difference_by_remapping_a_digit/Solution2566_MaximumDifferenceByRemappingADigit_Approach2_test.py) · [`Solution2566_MaximumDifferenceByRemappingADigit_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2566_maximum_difference_by_remapping_a_digit/Solution2566_MaximumDifferenceByRemappingADigit_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2566_MaximumDifferenceByRemappingADigit_Approach1.py`](./Solution2566_MaximumDifferenceByRemappingADigit_Approach1.py)

```python
class Solution2566_MaximumDifferenceByRemappingADigit_Approach1:
    def minMaxDifference(self, num: int) -> int:
        s = str(num)
        t = s
        pos = 0
        while pos < len(s) and s[pos] == "9":
            pos += 1
        if pos < len(s):
            s = s.replace(s[pos], "9")
        t = t.replace(t[0], "0")
        return int(s) - int(t)
```

### 🐍 Python 2: Greedy digits in single loop without string ||C++ Py3 beats 100% — [`Solution2566_MaximumDifferenceByRemappingADigit_Approach2.py`](./Solution2566_MaximumDifferenceByRemappingADigit_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It's marked as easy, but a good exercise.
The string operations are not not in use, rather other way direct on the number `num`.

Python code is also made which does not use binary search but pow & log10.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Define a function `static consteval array<int, 10> pow10()` which will compute the powers of ten in the compile time
2. In `int minMaxDifference(int num)` the array `constexpr array<int, 10> tens=pow10()` is computed
3. Let the binary search apply, `T=*upper_bound(tens.begin(), tens.end(), num)/10` instead of `T=pow(10, [log10(num)])`
4. Declare `bool seeA=0, seeB=0` as to mark wether the number a & b are seen
5. Let `a=-1, b=-1, x=0, y=0`
6. Proceed the loop as follows

7. `x-y` is max-min which is the answer
8. Python code is made
9. Thanks to @aitachii pointing out not using seeA, seeB; a 2nd C++ code is made
**Real RUN for testcase**

num=12345611

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(\log num)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(10)$ for `tens`
**Code || 1st 2nd versions of C++ 0ms**

**Python|0ms**

_Explanation source: [original post](https://leetcode.com/problems/maximum-difference-by-remapping-a-digit/solutions/6840908/)_

```python
class Solution2566_MaximumDifferenceByRemappingADigit_Approach2:
    def minMaxDifference(self, num: int) -> int:
        T=pow(10, int(log10(num)))
        seeA, seeB= False, False
        a, b, x, y=-1, -1, 0, 0
        t=T
        while t>=1:
            d, num=divmod(num, t)
            if not seeA and d!=9:
                a=d
                seeA=True
                x+=9*t
            elif seeA and d==a:
                x+=9*t
            else:
                x+=d*t
            if not seeB and d!=0:
                b=d
                seeB=True
            elif d!=b:
                y+=d*t
            t//=10
        return x-y
```

### 🐍 Python 3: Python | easy solution 😁😁 — [`Solution2566_MaximumDifferenceByRemappingADigit_Approach3.py`](./Solution2566_MaximumDifferenceByRemappingADigit_Approach3.py)

```python
class Solution2566_MaximumDifferenceByRemappingADigit_Approach3:
    def minMaxDifference(self, num: int) -> int:
        s = str(num)

        max_s = s
        for ch in s:
            if ch != '9':
                max_s = s.replace(ch, '9')
                break

        min_s = s
        for ch in s:
            if ch != '0':
                min_s = s.replace(ch, '0')
                break

        return int(max_s) - int(min_s)
```
