[← Back to Strings](../../README.md)

# 🧩 #1869 — Longer Contiguous Segments of Ones than Zeros (Python)

## 📖 Problem Statement

Given a binary string `s`, return `true` _if the**longest** contiguous segment of _`1`'_s is**strictly longer** than the **longest** contiguous segment of _`0`'_s in_`s`, or return `false` _otherwise_.

  * For example, in `s = "_11_ 01 _000_ 10"` the longest continuous segment of `1`s has length `2`, and the longest continuous segment of `0`s has length `3`.



Note that if there are no `0`'s, then the longest continuous segment of `0`'s is considered to have a length `0`. The same applies if there is no `1`'s.

**Example 1:**
    
    
    **Input:** s = "1101"
    **Output:** true
    **Explanation:**
    The longest contiguous segment of 1s has length 2: "_11_ 01"
    The longest contiguous segment of 0s has length 1: "11 _0_ 1"
    The segment of 1s is longer, so return true.
    

**Example 2:**
    
    
    **Input:** s = "111000"
    **Output:** false
    **Explanation:**
    The longest contiguous segment of 1s has length 3: "_111_ 000"
    The longest contiguous segment of 0s has length 3: "111 _000_ "
    The segment of 1s is not longer, so return false.
    

**Example 3:**
    
    
    **Input:** s = "110100010"
    **Output:** false
    **Explanation:**
    The longest contiguous segment of 1s has length 2: "_11_ 0100010"
    The longest contiguous segment of 0s has length 3: "1101 _000_ 10"
    The segment of 1s is not longer, so return false.
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s[i]` is either `'0'` or `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1_test.py`](../../../../../../test/python/strings/lc_1869_longer_contiguous_segments_of_ones_than_zeros/Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1_test.py) · [`Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach2_test.py`](../../../../../../test/python/strings/lc_1869_longer_contiguous_segments_of_ones_than_zeros/Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach2_test.py)

### 🐍 Python 1: 1869. Longer Contiguous Segments of Ones..., Time complexity: O(N), Space complexity: O(1) — [`Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1.py`](./Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longer-contiguous-segments-of-ones-than-zeros/solutions/6165813/)_

```python
from collections import defaultdict

class Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach1:
    def checkZeroOnes(self, s: str) -> bool:
        len_s = len(s)

        max_len_contiguous_segement_of_ones = 0
        running_len_contiguous_segment_of_ones = 0
        prev_b = None
        i = 0
        while (i < len_s):
            b = s[i]
            if (prev_b is not None and prev_b == b == '1'):
                running_len_contiguous_segment_of_ones += 1
                max_len_contiguous_segement_of_ones = max(max_len_contiguous_segement_of_ones, running_len_contiguous_segment_of_ones)
            elif ((prev_b is None or prev_b is '0') and b == '1'):
                running_len_contiguous_segment_of_ones = 1
                max_len_contiguous_segement_of_ones = max(max_len_contiguous_segement_of_ones, running_len_contiguous_segment_of_ones)
            else:
                running_len_contiguous_segment_of_ones = 0

            prev_b = b
            i += 1

        max_len_contiguous_segement_of_zeros = 0
        running_len_contiguous_segment_of_zeros = 0
        prev_b = None
        i = 0
        while (i < len_s):
            b = s[i]
            if (prev_b is not None and prev_b == b == '0'):
                running_len_contiguous_segment_of_zeros += 1
                max_len_contiguous_segement_of_zeros = max(max_len_contiguous_segement_of_zeros, running_len_contiguous_segment_of_zeros)
            elif ((prev_b is None or prev_b is '1') and b == '0'):
                running_len_contiguous_segment_of_zeros = 1
                max_len_contiguous_segement_of_zeros = max(max_len_contiguous_segement_of_zeros, running_len_contiguous_segment_of_zeros)
            else:
                running_len_contiguous_segment_of_zeros = 0

            prev_b = b
            i += 1

        return max_len_contiguous_segement_of_ones > max_len_contiguous_segement_of_zeros
```

### 🐍 Python 2: Very simple solution. — [`Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach2.py`](./Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach2.py)

```python
class Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach2:
    def checkZeroOnes(self, s: str) -> bool:
        max_ones = 0
        max_zeros = 0

        current_ones = 0
        current_zeros = 0

        for char in s:
            if char == '1':
                current_ones += 1
                max_zeros = max(max_zeros, current_zeros)
                current_zeros = 0
            else:
                current_zeros += 1
                max_ones = max(max_ones, current_ones)
                current_ones = 0

        max_ones = max(max_ones, current_ones)
        max_zeros = max(max_zeros, current_zeros)

        return max_ones > max_zeros
```
