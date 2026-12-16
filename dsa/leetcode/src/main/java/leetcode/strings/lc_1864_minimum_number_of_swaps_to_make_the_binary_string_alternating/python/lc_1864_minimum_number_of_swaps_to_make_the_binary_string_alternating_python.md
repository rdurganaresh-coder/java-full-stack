[← Back to Strings](../../README.md)

# 🧩 #1864 — Minimum Number of Swaps to Make the Binary String Alternating (Python)

## 📖 Problem Statement

Given a binary string `s`, return _the**minimum** number of character swaps to make it **alternating** , or _`-1` _if it is impossible._

The string is called **alternating** if no two adjacent characters are equal. For example, the strings `"010"` and `"1010"` are alternating, while the string `"0100"` is not.

Any two characters may be swapped, even if they are **not adjacent**.

**Example 1:**
    
    
    **Input:** s = "111000"
    **Output:** 1
    **Explanation:** Swap positions 1 and 4: "1 _1_ 10 _0_ 0" -> "1 _0_ 10 _1_ 0"
    The string is now alternating.
    

**Example 2:**
    
    
    **Input:** s = "010"
    **Output:** 0
    **Explanation:** The string is already alternating, no swaps are needed.
    

**Example 3:**
    
    
    **Input:** s = "1110"
    **Output:** -1
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s[i]` is either `'0'` or `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating_test.py`](../../../../../../test/python/strings/lc_1864_minimum_number_of_swaps_to_make_the_binary_string_alternating/Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating_test.py)

### 🐍 Python 1: Easy Problem, can be solved using basics — [`Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating.py`](./Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating.py)

#### 📝 Explanation

Time Complexity: O(n)
Space Complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-binary-string-alternating/solutions/7340140/)_

```python
class Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating:
    def minSwaps(self, s: str) -> int:
        n = len(s)
        one_count = 0
        zero_count = 0
        ans = float('inf')

        # Count the number of '1's and '0's
        for i in s:
            if i == '1':
                one_count += 1
            else:
                zero_count += 1

        # If difference > 1, alternating pattern is impossible
        if abs(one_count - zero_count) > 1:
            return -1

        # Determine which character should start the alternating sequence
        x = '0' if zero_count > one_count else '1'
        temp = 0

        # Case 1: Odd-length string → only one valid starting character
        if n % 2 != 0:
            for i in range(0, n, 2):
                if s[i] != x:
                    temp += 1
            ans = min(ans, temp)

        # Case 2: Even-length string → both '0101..' and '1010..' are possible
        else:
            p1 = 0  # Mismatch count if we start with 'x'
            p2 = 0  # Mismatch count if we start with the opposite char

            for i in range(0, n, 2):
                if s[i] != x:
                    p1 += 1
                else:
                    p2 += 1

            ans = min(ans, p1, p2)

        return ans
```
