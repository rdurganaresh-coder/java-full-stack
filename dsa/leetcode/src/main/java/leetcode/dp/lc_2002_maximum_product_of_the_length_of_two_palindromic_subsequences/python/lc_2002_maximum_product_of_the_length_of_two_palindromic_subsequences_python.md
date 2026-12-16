[← Back to Dynamic Programming](../../README.md)

# 🧩 #2002 — Maximum Product of the Length of Two Palindromic Subsequences (Python)

## 📖 Problem Statement

Given a string `s`, find two **disjoint palindromic subsequences** of `s` such that the **product** of their lengths is **maximized**. The two subsequences are **disjoint** if they do not both pick a character at the same index.

Return _the**maximum** possible **product** of the lengths of the two palindromic subsequences_.

A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters. A string is **palindromic** if it reads the same forward and backward.

**Example 1:**

![example-1](../java/images/lc_2002_maximum_product_of_the_length_of_two_palindromic_subsequences_img1.png)
    
    
    **Input:** s = "leetcodecom"
    **Output:** 9
    **Explanation** : An optimal solution is to choose "ete" for the 1^st subsequence and "cdc" for the 2^nd subsequence.
    The product of their lengths is: 3 * 3 = 9.
    

**Example 2:**
    
    
    **Input:** s = "bb"
    **Output:** 1
    **Explanation** : An optimal solution is to choose "b" (the first character) for the 1^st subsequence and "b" (the second character) for the 2^nd subsequence.
    The product of their lengths is: 1 * 1 = 1.
    

**Example 3:**
    
    
    **Input:** s = "accbcaxxcxx"
    **Output:** 25
    **Explanation** : An optimal solution is to choose "accca" for the 1^st subsequence and "xxcxx" for the 2^nd subsequence.
    The product of their lengths is: 5 * 5 = 25.
    

**Constraints:**

  * `2 <= s.length <= 12`
  * `s` consists of lowercase English letters only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1_test.py`](../../../../../../test/python/dp/lc_2002_maximum_product_of_the_length_of_two_palindromic_subsequences/Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1_test.py) · [`Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2_test.py`](../../../../../../test/python/dp/lc_2002_maximum_product_of_the_length_of_two_palindromic_subsequences/Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2_test.py)

### 🐍 Python 1: python backtracking with bitmask precomputations and pruning — [`Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1.py`](./Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-subsequences/solutions/8132416/)_

```python
class Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1:
    def maxProduct(self, s: str) -> int:
        max_product = 0

        # precompute palindrome lengths of size 2^N 
        # (iterate thru mask from 0 to 2^N - 1, if mask is a palindrome, store its length else 0)
        def get_pal_len(mask, s):
            # Create the subsequence using bits set in the mask
            sub = "".join(s[i] for i in range(len(s)) if (mask >> i) & 1)

            # Return length if it's a palindrome, otherwise 0
            return len(sub) if sub == sub[::-1] else 0

        n = len(s)
        # Stores length at index 'mask'
        pal_lengths = [get_pal_len(mask, s) for mask in range(1 << n)]


        def backtrack(s, idx, sub1, sub2):
            nonlocal max_product

            # base case: reached the end, both are disjoint and palindromes
            if idx == len(s) and sub1 & sub2 == 0 and pal_lengths[sub1] > 0 and pal_lengths[sub2] > 0:
                max_product = max(max_product,  pal_lengths[sub1] * pal_lengths[sub2])
                return

            sub_1_len = sub1.bit_count()
            sub_2_len = sub2.bit_count()
            remaining_chars = len(s) - idx

            # pruning condition 1: Cannot form non-empty subsequences
            if ((sub_1_len == 0 and remaining_chars == 0) or 
                (sub_2_len == 0 and remaining_chars == 0)):
                return

            # pruning condition 2: upper bound
            # max. possible prod given total available chars
            total = sub_1_len + sub_2_len + remaining_chars
            max_possible = (total // 2) * (total - total // 2)  # floor * ceil
            if max_possible <= max_product:
                return

            if idx < len(s):
                # 3 cases: add to sub1, add to sub2, or skip
                sub1 ^= (1 << idx)
                backtrack(s, idx + 1, sub1, sub2)
                sub1 ^= (1 << idx)

                sub2 ^= (1 << idx)
                backtrack(s, idx + 1, sub1, sub2)
                sub2 ^= (1 << idx)

                backtrack(s, idx + 1, sub1, sub2)

        backtrack(s, 0, 0, 0)
        return max_product
```

### 🐍 Python 2: NeetCode Python — [`Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2.py`](./Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2.py)

```python
"""
Time Complexity: O(2^N)
Space Complexity: O(2^N)
"""
class Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach2:
    def maxProduct(self, s):
        n = len(s)
        
        first, last = [0]*(1<<n), [0]*(1<<n)
        
        for i in range(n):
            for j in range(1<<i, 1<<(i+1)):
                first[j] = i

        for i in range(n):
            for j in range(1<<i, 1<<n, 1<<(i+1)):
                last[j] = i
        
        memo = {}

        def dp(m):
            if m in memo:
                return memo[m]

            if m & (m-1) == 0: return m != 0
            l, f = last[m], first[m]
            lb, fb = 1<<l, 1<<f
            memo[m] = max(dp(m-lb), dp(m-fb), dp(m-lb-fb) + (s[l] == s[f]) * 2)
            return memo[m]
       
        ans = 0
        for m in range(1, 1<<n):
            ans = max(ans, dp(m)*dp((1<<n) - 1 - m))
            
        return ans
```
