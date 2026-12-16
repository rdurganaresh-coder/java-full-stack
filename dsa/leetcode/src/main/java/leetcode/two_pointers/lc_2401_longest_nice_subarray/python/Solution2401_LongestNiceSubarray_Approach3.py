# Problem: Longest Nice Subarray
# Approach: ✔️ Sliding Window | Python | C++ | Java | JS | C# | Go | Rust | Swift
# Source: https://leetcode.com/problems/longest-nice-subarray/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2401_LongestNiceSubarray_Approach3:
    def longestNiceSubarray(self, nums: List[int]) -> int:
        n = len(nums)
        max_length = 1

        left = 0
        used_bits = 0

        for right in range(n):
            while used_bits & nums[right] != 0:
                used_bits ^= nums[left]
                left += 1

            used_bits |= nums[right]

            max_length = max(max_length, right - left + 1)

        return max_length
