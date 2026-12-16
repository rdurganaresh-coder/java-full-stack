[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1016 — Binary String With Substrings Representing 1 To N (Python)

## 📖 Problem Statement

Given a binary string `s` and a positive integer `n`, return `true` _if the binary representation of all the integers in the range_`[1, n]`_are**substrings** of _`s` _, or_`false` _otherwise_.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "0110", n = 3
    **Output:** true
    

**Example 2:**
    
    
    **Input:** s = "0110", n = 4
    **Output:** false
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s[i]` is either `'0'` or `'1'`.
  * `1 <= n <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1016_BinaryStringWithSubstringsRepresenting1ToN_test.py`](../../../../../../test/python/two_pointers/lc_1016_binary_string_with_substrings_representing_1_to_n/Solution1016_BinaryStringWithSubstringsRepresenting1ToN_test.py)

### 🐍 Python 1: Python3 | Detailed Sliding Window Solution | Two Solutions!!! | Optimized!!! 🔥🔥🔥 — [`Solution1016_BinaryStringWithSubstringsRepresenting1ToN.py`](./Solution1016_BinaryStringWithSubstringsRepresenting1ToN.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this question with a sliding window approach.

For each number from 1 to `n`, we iterate backward. This is because, larger number are more likely to fail, so if we fail early we can bail-out early and solve it slightly faster.

We set the current:
1. `target`: The current binary string we're checking whether the string `s` contains.
2. `length`: The length of the `target`, which is used for shrinking window in the sliding window portion.
3. `valid`: The mark that make sure we return early if we didn't find a binary string.
4. `left`: The index we use as the first character of the current string in the sliding window logic.

Then we do typical sliding window logic where we set a new pointer `right`, and iterate further. We shrink the window when our window size is too large. If we were able to generate the current string using sliding window, we can set `valid` to true to prevent early return. Outside of the sliding window loop, we simply check if `valid` is false, and if it was we would return false early. If everything passes, then we can return true.

---

The more optimized version of this is to use the checking utility in python. Here we only create `target`, and simply uses the one liner code to check if the `target` is in `s`. If it was true we would continue, if it wasn't, we would return false.

This makes it much more efficient and faster.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n*m*logn)$$  -- Pure sliding window
$$O(n*m)$$  -- Optimized version
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(logn)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/binary-string-with-substrings-representing-1-to-n/solutions/7631723/)_

```python
class Solution1:
    def queryString(self, s: str, n: int) -> bool:
        for num in range(n, 0, -1):
            target = bin(num)[2:]
            length = len(target)
            left = 0
            valid = False
            for right in range(len(s)):
                while right - left + 1 > length:
                    left += 1

                if s[left:right+1] == target:
                    valid = True
                    break

            if not valid:
                return False
        return True
```
