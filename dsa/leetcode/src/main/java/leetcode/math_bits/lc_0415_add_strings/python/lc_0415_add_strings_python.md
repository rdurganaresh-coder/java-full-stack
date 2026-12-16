[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #415 — Add Strings (Python)

## 📖 Problem Statement

Given two non-negative integers, `num1` and `num2` represented as string, return _the sum of_ `num1` _and_ `num2` _as a string_.

You must solve the problem without using any built-in library for handling large integers (such as `BigInteger`). You must also not convert the inputs to integers directly.

**Example 1:**
    
    
    **Input:** num1 = "11", num2 = "123"
    **Output:** "134"
    

**Example 2:**
    
    
    **Input:** num1 = "456", num2 = "77"
    **Output:** "533"
    

**Example 3:**
    
    
    **Input:** num1 = "0", num2 = "0"
    **Output:** "0"
    

**Constraints:**

  * `1 <= num1.length, num2.length <= 10^4`
  * `num1` and `num2` consist of only digits.
  * `num1` and `num2` don't have any leading zeros except for the zero itself.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0415_AddStrings_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0415_add_strings/Solution0415_AddStrings_Approach1_test.py) · [`Solution0415_AddStrings_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0415_add_strings/Solution0415_AddStrings_Approach2_test.py)

### 🐍 Python 1: simple solution — [`Solution0415_AddStrings_Approach1.py`](./Solution0415_AddStrings_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Given two non-negative integers, num1 and num2 represented as string, return the sum of num1 and num2 as a string.

You must solve the problem without using any built-in library for handling large integers (such as BigInteger). You must also not convert the inputs to integers directly.
**Approach**

<!-- Describe your approach to solving the problem. -->
So our approach is simple so we have to get the ascii values of the string numbers adn we apply the sum.
Now we would be having the carry so we would include that. From last we have to consider that characters from both numbers and add them.
By doin sum/10 we would get the number which has to be carried and sum510 which has to be the last units digit number which is fixed.
this process will be continued untill we have no more characters left in both the strings and even  no carry left.
Because some time we would have no digits left but still we would have carry like :-
999
+999
............
1000

At last the result which we append is actually in reverse so we have to convert that in to string and reverse it.
As we are using string Builder we can change the strings in java.

**Complexity**

- Time complexity: O(max(n, m)), where n is the length of num1 and m is the length of num2
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(max(n, m))
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/add-strings/solutions/7043072/)_

```python
class Solution0415_AddStrings_Approach1:
    def addStrings(self, num1: str, num2: str) -> str:
        i, j, carry = len(num1) - 1, len(num2) - 1, 0
        result = ""

        while i >= 0 or j >= 0 or carry:
            d1 = int(num1[i]) if i >= 0 else 0
            d2 = int(num2[j]) if j >= 0 else 0
            total = d1 + d2 + carry
            carry = total // 10
            result = str(total % 10) + result
            i -= 1
            j -= 1
        return result
```

### 🐍 Python 2: 💯✅BEST SOLUTION🗝️| BEATS 100% 🍨| (C++/Java/Python/Javascript) — [`Solution0415_AddStrings_Approach2.py`](./Solution0415_AddStrings_Approach2.py)

#### 📝 Explanation

**Intuition**

To add two large numbers represented as strings, we simulate manual addition from the least significant digit to the most significant digit, managing the carry at each step.

**Approach**

1. Initialize two pointers `i` and `j` to point to the last characters of `num1` and `num2` respectively.
2. Set `carry` to 0 and prepare an empty string `result` to store the output.
3. While either pointer is within bounds of their respective strings or `carry` is non-zero:
   - Fetch the current digit from `num1` if `i` is valid, otherwise use 0.
   - Fetch the current digit from `num2` if `j` is valid, otherwise use 0.
   - Compute the sum of the two digits and the carry.
   - Extract the least significant digit of the sum and append it to the `result`.
   - Update the carry to be the most significant digit of the sum.
   - Decrement both pointers `i` and `j`.
4. After exiting the loop, reverse the `result` string to reflect the correct order of the sum.
5. Return the `result`.

**Complexity**

- **Time Complexity:**
  - `O(max(m, n))`, where `m` and `n` are the lengths of `num1` and `num2`.
- **Space Complexity:**
  - `O(max(m, n))`, for storing the result string.

_Explanation source: [original post](https://leetcode.com/problems/add-strings/solutions/6272553/)_

```python
class Solution0415_AddStrings_Approach2:
    def addStrings(self, num1: str, num2: str) -> str:
        sys.set_int_max_str_digits(10000)
        return str(int(num1)+int(num2))
"""
class Solution0415_AddStrings_Approach2:
    def addStrings(self, num1: str, num2: str) -> str:
        i, j = len(num1) - 1, len(num2) - 1
        carry = 0
        result = []

        while i >= 0 or j >= 0 or carry:
            digit1 = int(num1[i]) if i >= 0 else 0
            digit2 = int(num2[j]) if j >= 0 else 0

            total = digit1 + digit2 + carry
            carry = total // 10

            result.append(str(total % 10))

            i -= 1
            j -= 1

        return ''.join(result[::-1])
"""
```
