[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2844 — Minimum Operations to Make a Special Number (Python)

## 📖 Problem Statement

You are given a **0-indexed** string `num` representing a non-negative integer.

In one operation, you can pick any digit of `num` and delete it. Note that if you delete all the digits of `num`, `num` becomes `0`.

Return _the**minimum number of operations** required to make_ `num` _special_.

An integer `x` is considered **special** if it is divisible by `25`.

**Example 1:**
    
    
    **Input:** num = "2245047"
    **Output:** 2
    **Explanation:** Delete digits num[5] and num[6]. The resulting number is "22450" which is special since it is divisible by 25.
    It can be shown that 2 is the minimum number of operations required to get a special number.

**Example 2:**
    
    
    **Input:** num = "2908305"
    **Output:** 3
    **Explanation:** Delete digits num[3], num[4], and num[6]. The resulting number is "2900" which is special since it is divisible by 25.
    It can be shown that 3 is the minimum number of operations required to get a special number.

**Example 3:**
    
    
    **Input:** num = "10"
    **Output:** 1
    **Explanation:** Delete digit num[0]. The resulting number is "0" which is special since it is divisible by 25.
    It can be shown that 1 is the minimum number of operations required to get a special number.
    
    

**Constraints:**

  * `1 <= num.length <= 100`
  * `num` only consists of digits `'0'` through `'9'`.
  * `num` does not contain any leading zeros.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2844_MinimumOperationsToMakeASpecialNumber_test.py`](../../../../../../test/python/math_bits/lc_2844_minimum_operations_to_make_a_special_number/Solution2844_MinimumOperationsToMakeASpecialNumber_test.py)

### 🐍 Python 1: Python 3   ||  reversed str, w/explanation   ||   T/S: 99% / 64% — [`Solution2844_MinimumOperationsToMakeASpecialNumber.py`](./Solution2844_MinimumOperationsToMakeASpecialNumber.py)

#### 📝 Explanation

Here's the plan:
1. We reverse the string`num` so we can iterate left to right.
1. We set `ans` to one of the two possible edge case answers.
1. We look for digit pairs `{"00", "25", "50", "75"}` in reverse order.
1. For each pair, we note `j`, the index of the second digit because `j-1` gives us the number of moves required, and we update `ans` as necessary.
2. Once index`i` is at least the currrent `ans`, we break and return`ans`

[https://leetcode.com/problems/minimum-operations-to-make-a-special-number/submissions/1963980336/](https://leetcode.com/problems/minimum-operations-to-make-a-special-number/submissions/1963980336/)

I could be wrong, but I think that time complexity is *O*(*N*^2) and space complexity is *O*(*N*), in which *N* ~ `len(num)`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-a-special-number/solutions/3998848/)_

```python
class Solution2844_MinimumOperationsToMakeASpecialNumber:
    def minimumOperations(self, num: str) -> int:

        n, num = len(num), num[::-1]                # <-- 1.
        ans = n - ("0" in num)                      # <-- 2.

        for i in range(n):
            if i > ans: break                       # <-- 5.

            if num[i] in "05":                      #
                                                    #
                for j in range(i+1,n):              # <-- 3.
                    if (num[j] + num[i] in          #
                        {"00", "25", "50", "75"}):  #

                        ans = min(ans, j-1)         # <-- 4.
        return ans
```
