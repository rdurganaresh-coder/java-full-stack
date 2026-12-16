[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #738 — Monotone Increasing Digits (Python)

## 📖 Problem Statement

An integer has **monotone increasing digits** if and only if each pair of adjacent digits `x` and `y` satisfy `x <= y`.

Given an integer `n`, return _the largest number that is less than or equal to_`n` _with**monotone increasing digits**_.

**Example 1:**
    
    
    **Input:** n = 10
    **Output:** 9
    

**Example 2:**
    
    
    **Input:** n = 1234
    **Output:** 1234
    

**Example 3:**
    
    
    **Input:** n = 332
    **Output:** 299
    

**Constraints:**

  * `0 <= n <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0738_MonotoneIncreasingDigits_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0738_monotone_increasing_digits/Solution0738_MonotoneIncreasingDigits_Approach1_test.py) · [`Solution0738_MonotoneIncreasingDigits_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0738_monotone_increasing_digits/Solution0738_MonotoneIncreasingDigits_Approach2_test.py)

### 🐍 Python 1: Python3 | Optimal Greedy Solution 🔥🔥🔥 — [`Solution0738_MonotoneIncreasingDigits_Approach1.py`](./Solution0738_MonotoneIncreasingDigits_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I used a greedy approach to solve this problem.

First we turn the number into a array of its digits.Then we setup a variable `index` which tracks the index that the array stops following the rule of being increasing.

Then going to the greedy logic, while `index` remains valid, and the numbers was wrong, we continue to back track the find the index before the digit was wrong. We simply decrease that digit by one and change everything else to its right into 9s. That's just simple math here. Then we return everything in the array back together into a string then to an integer and return the new one if the the original number wasn't monotonic increasing.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/monotone-increasing-digits/solutions/7508688/)_

```python
class Solution0738_MonotoneIncreasingDigits_Approach1:
    def monotoneIncreasingDigits(self, n: int) -> int:
        arr = list(str(n))
        size = len(arr)
        index = -1
        for i in range(size-1):
            if arr[i] > arr[i+1]:
                index = i
                break

        while index > 0 and arr[index-1] >= arr[index]:  # While wrong
            index -= 1  # Find the index that breaks off from right to wrong

        arr[index] = str(int(arr[index]) - 1)
        for i in range(index+1, size):
            arr[i] = "9"

        return int("".join(arr)) if index != -1 else n
```

### 🐍 Python 2: Easy solution — [`Solution0738_MonotoneIncreasingDigits_Approach2.py`](./Solution0738_MonotoneIncreasingDigits_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/monotone-increasing-digits/solutions/7153612/)_

```python
class Solution0738_MonotoneIncreasingDigits_Approach2:
    def monotoneIncreasingDigits(self, n: int) -> int:
        k=str(n)
        l=list(k)
        c=len(l)
        for i in range(len(l)-1,0,-1):
            if l[i-1]>l[i]:
                l[i-1] = str(int(l[i-1]) - 1)
                c=i
        for i in range(c,len(k)):
            l[i]='9'
        return int("".join(l))
```
