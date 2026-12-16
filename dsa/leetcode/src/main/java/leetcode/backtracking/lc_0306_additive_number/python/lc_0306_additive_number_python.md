[← Back to Backtracking](../../README.md)

# 🧩 #306 — Additive Number (Python)

## 📖 Problem Statement

An **additive number** is a string whose digits can form an **additive sequence**.

A valid **additive sequence** should contain **at least** three numbers. Except for the first two numbers, each subsequent number in the sequence must be the sum of the preceding two.

Given a string containing only digits, return `true` if it is an **additive number** or `false` otherwise.

**Note:** Numbers in the additive sequence **cannot** have leading zeros, so sequence `1, 2, 03` or `1, 02, 3` is invalid.

**Example 1:**
    
    
    **Input:** "112358"
    **Output:** true
    **Explanation:** 
    The digits can form an additive sequence: 1, 1, 2, 3, 5, 8. 
    1 + 1 = 2, 1 + 2 = 3, 2 + 3 = 5, 3 + 5 = 8
    

**Example 2:**
    
    
    **Input:** "199100199"
    **Output:** true
    **Explanation:** 
    The additive sequence is: 1, 99, 100, 199. 
    1 + 99 = 100, 99 + 100 = 199
    

**Constraints:**

  * `1 <= num.length <= 35`
  * `num` consists only of digits.



**Follow up:** How would you handle overflow for very large input integers?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0306_AdditiveNumber_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0306_additive_number/Solution0306_AdditiveNumber_Approach1_test.py) · [`Solution0306_AdditiveNumber_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0306_additive_number/Solution0306_AdditiveNumber_Approach2_test.py)

### 🐍 Python 1: 0ms solution, explained in comments — [`Solution0306_AdditiveNumber_Approach1.py`](./Solution0306_AdditiveNumber_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/additive-number/solutions/7052306/)_

```python
class Solution0306_AdditiveNumber_Approach1:
    def isAdditiveNumber(self, num: str) -> bool:
        n = len(num)

        # Try every split for first two numbers
        for i in range(1, n):
            for j in range(i+1, n):
                num1, num2 = num[:i], num[i:j]

                # Skip if any number has leading zero (except "0" itself)
                if (len(num1) > 1 and num1[0] == '0') or (len(num2) > 1 and num2[0] == '0'):
                    continue

                n1, n2 = int(num1), int(num2)
                k = j
                while k < n:
                    next_num = n1 + n2
                    next_num_str = str(next_num)
                    if not num.startswith(next_num_str, k):
                        break
                    k += len(next_num_str)
                    n1, n2 = n2, next_num  # move window

                if k == n:
                    return True
        return False
```

### 🐍 Python 2: Quadratic solution with constant memory — [`Solution0306_AdditiveNumber_Approach2.py`](./Solution0306_AdditiveNumber_Approach2.py)

#### 📝 Explanation

**Intuition**

We can rephrase this problem:
Given a string $$S$$ of length $$n$$, find two initial integers a$$0 = S[0 ... i]$$, and $$a1 = S[i+1 ... j] $$(inclusive) where $$0 <= i < j < n-1$$ and we can split the string $$S[j+1 ... n-1]$$ into strings $$a2, a3, ... , ak$$ where each $$ai = a(i-1) + a(i-2)$$

Now the only challenge is finding a0, and a1.

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
$$O(n^2)$$

- Space complexity:
 $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/additive-number/solutions/6968299/)_

```python
"""
Given a string S of length n.

Find two initial integers a0 = S[0 ... i], and a1 = S[i+1 ... j] (inclusive)
where 0 <= i < j < n-1

and we can split the string S[j+1 ... n-1]

into strings a2, a3, ... , ak

where each ai = a(i-1) + a(i-2)

Now the only challenge is finding a0, and a1.
Numbers in the additive sequence cannot have leading zeros, so sequence 1, 2, 03 or 1, 02, 3 is invalid.
"""


class Solution0306_AdditiveNumber_Approach2:
    def isAdditiveNumber(self, num: str) -> bool:


        #Check if num is a valid additive subsequence with a0, and a1 as the initital numbers
        def check(a0, a1, num):
            i = 0
            #Similar to fibonnaci sequence
            while i < len(num):
                a0 = int(a0)
                a1 = int(a1)

                res = str(a0 + a1)
                j = 0

                while i < len(num) and j < len(res) and res[j] == num[i]:
                    j, i = j+1, i+1
                if j < len(res):
                    return False
                #Update the two numbers
                a0, a1 = a1, res

            return True

        #Helper function, checks if a number is invalid (starts with a leading 0 and other digits)

        def invalid(x):
            return x[0] == '0' and len(x) > 1


        n = len(num)


        #Try each possible pair of initial numbers.
        for j in range(1, n-1):
            for i in range(0, j):
                a0 = num[:i+1]
                a1 = num[i+1:j+1]

                if invalid(a0) or invalid(a1):
                    continue

                if check(a0,a1,num[j+1:]): return True

        return False
```
