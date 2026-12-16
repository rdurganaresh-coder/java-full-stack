[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2217 — Find Palindrome With Fixed Length (Python)

## 📖 Problem Statement

Given an integer array `queries` and a **positive** integer `intLength`, return _an array_ `answer` _where_ `answer[i]` _is either the_`queries[i]^th` _smallest**positive palindrome** of length_ `intLength` _or_ `-1` _if no such palindrome exists_.

A **palindrome** is a number that reads the same backwards and forwards. Palindromes cannot have leading zeros.

**Example 1:**
    
    
    **Input:** queries = [1,2,3,4,5,90], intLength = 3
    **Output:** [101,111,121,131,141,999]
    **Explanation:**
    The first few palindromes of length 3 are:
    101, 111, 121, 131, 141, 151, 161, 171, 181, 191, 202, ...
    The 90^th palindrome of length 3 is 999.
    

**Example 2:**
    
    
    **Input:** queries = [2,4,6], intLength = 4
    **Output:** [1111,1331,1551]
    **Explanation:**
    The first six palindromes of length 4 are:
    1001, 1111, 1221, 1331, 1441, and 1551.
    

**Constraints:**

  * `1 <= queries.length <= 5 * 10^4`
  * `1 <= queries[i] <= 10^9`
  * `1 <= intLength <= 15`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2217_FindPalindromeWithFixedLength_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2217_find_palindrome_with_fixed_length/Solution2217_FindPalindromeWithFixedLength_Approach1_test.py) · [`Solution2217_FindPalindromeWithFixedLength_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2217_find_palindrome_with_fixed_length/Solution2217_FindPalindromeWithFixedLength_Approach2_test.py)

### 🐍 Python 1: [Python3] Math solution with explanation — [`Solution2217_FindPalindromeWithFixedLength_Approach1.py`](./Solution2217_FindPalindromeWithFixedLength_Approach1.py)

#### 📝 Explanation

Taking into account the palindrome property, we want to work with only half of the digits, and get the rest as the same half, but in reverse order. For this purpose, we have a **helper** function, in which for even numbers the order of the left side is changed to receive the right part, and for odd numbers the last digit is removed and the order is also changed.
Also, we want to precompute the number of palindromes for a given length **intLength** to avoid the case where the ordinal exceeds the possible number of palindromes.
Runtime leaves a lot to be desired, but hopefully the explanations will be helpful.

_Explanation source: [original post](https://leetcode.com/problems/find-palindrome-with-fixed-length/solutions/2178890/)_

```python
class Solution2217_FindPalindromeWithFixedLength_Approach1:
    def kthPalindrome(self, queries: List[int], intLength: int) -> List[int]:
        ans = []
        limit = [10, 19]

        for i in range(3, intLength + 1):
            limit.append(limit[-1] + 9 * (10 ** int((i - 1) / 2)))

        def helper(num):
            left = str(num)

            if intLength % 2 == 0:
                right = str(num)[::-1]
            else:
                right = str(num)[:-1][::-1]

            return int(left + right)

        if intLength % 2 == 0:
            digits = intLength // 2 - 1
        else:
            digits = intLength // 2

        for i in queries:
            if i <= limit[intLength - 1]:
                half = 10 ** digits + i - 1
                tmp = helper(half)

                if len(str(tmp)) <= intLength:
                    ans.append(tmp)
                else:
                    ans.append(-1)
            else:
                ans.append(-1)

        return ans
```

### 🐍 Python 2: Just implementation  — [`Solution2217_FindPalindromeWithFixedLength_Approach2.py`](./Solution2217_FindPalindromeWithFixedLength_Approach2.py)

#### 📝 Explanation

**Intuition**

Take the half and mirror it

_Explanation source: [original post](https://leetcode.com/problems/find-palindrome-with-fixed-length/solutions/6612693/)_

```python
class Solution2217_FindPalindromeWithFixedLength_Approach2:
    def kthPalindrome(self, queries: List[int], intLength: int) -> List[int]:
        half_length = (intLength + 1) // 2
        start = 10 ** (half_length - 1)
        end = 10 ** half_length - 1

        result = []
        for q in queries:
            half_number = start + q - 1
            if half_number > end:
                result.append(-1)
            else:
                second_half = str(half_number)[:-1] if intLength % 2 else str(half_number)
                result.append(int(str(half_number) + second_half[::-1]))

        return result
```
