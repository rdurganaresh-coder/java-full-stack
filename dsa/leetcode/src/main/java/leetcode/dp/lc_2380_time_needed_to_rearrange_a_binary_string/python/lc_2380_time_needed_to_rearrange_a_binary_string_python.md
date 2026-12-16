[← Back to Dynamic Programming](../../README.md)

# 🧩 #2380 — Time Needed to Rearrange a Binary String (Python)

## 📖 Problem Statement

You are given a binary string `s`.

In one second, **all** occurrences of `"01"` are **simultaneously** replaced with `"10"`. This process **repeats** until no occurrences of `"01"` exist.

Return the number of seconds needed to complete this process.

**Example 1:**
    
    
    **Input:** s = "0110101"
    **Output:** 4
    **Explanation:** 
    After one second, s becomes "1011010".
    After another second, s becomes "1101100".
    After the third second, s becomes "1110100".
    After the fourth second, s becomes "1111000".
    No occurrence of "01" exists any longer, and the process needed 4 seconds to complete,
    so we return 4.
    

**Example 2:**
    
    
    **Input:** s = "11100"
    **Output:** 0
    **Explanation:**
    No occurrence of "01" exists in s, and the processes needed 0 seconds to complete,
    so we return 0.
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s[i]` is either `'0'` or `'1'`.



**Follow up:**

Can you solve this problem in O(n) time complexity?

---

## 🐍 Python Solutions

**Python tests:** [`Solution2380_TimeNeededToRearrangeABinaryString_test.py`](../../../../../../test/python/dp/lc_2380_time_needed_to_rearrange_a_binary_string/Solution2380_TimeNeededToRearrangeABinaryString_test.py)

### 🐍 Python 1: DP - Intuition explained - O(N) — [`Solution2380_TimeNeededToRearrangeABinaryString.py`](./Solution2380_TimeNeededToRearrangeABinaryString.py)

#### 📝 Explanation

**Intuition**

What's actually happening?
"01" → "10" means every 1 is bubbling left past 0s. Think of it from the 1's perspective — each 1 wants to move as far left as possible.
For a single 1 with zeros to its left:

Simple. A 1 with k zeros to its left takes exactly k seconds.
Now what about multiple 1s?
"0011"

But they can't occupy the same position! The right 1 has to wait for the left 1 to move out of the way first. So right 1 takes max(left_1_time + 1, its_own_zeros) = max(2+1, 2) = 3.
This is exactly seconds = max(seconds + 1, zeros) — each new 1 either:

Moves independently: takes zeros steps (when it has more zeros to pass than previous 1 needed)
Gets blocked by previous 1: takes prev_seconds + 1 (has to wait one extra second for the 1 ahead to clear)

Tracing "0110101" visually:

The answer is the last/maximum seconds value = 4. ✓
One line summary:

Each 1 takes zeros_to_its_left seconds if moving freely, but can't finish before the previous 1 finishes — so it waits at least prev + 1. We take the max of both.

_Explanation source: [original post](https://leetcode.com/problems/time-needed-to-rearrange-a-binary-string/solutions/7587595/)_

```python
class Solution2380_TimeNeededToRearrangeABinaryString:
    def secondsToRemoveOccurrences(self, s: str) -> int:

        # count = 0
        # while '01' in s:
        #     s = s.replace('01', '10')
        #     count+=1
        # return count

        zeros = 0
        seconds = 0
        for c in s:
            if c == '0':
                zeros += 1
            elif c == '1' and zeros > 0:  # c == '1' with zeros to its left
                seconds = max(seconds + 1, zeros)
        return seconds
```
