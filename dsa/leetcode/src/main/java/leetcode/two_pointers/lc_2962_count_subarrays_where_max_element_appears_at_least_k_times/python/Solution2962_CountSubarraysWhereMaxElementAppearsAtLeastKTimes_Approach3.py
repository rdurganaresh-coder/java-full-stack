# Problem: Count Subarrays Where Max Element Appears at Least K Times
# Approach: 🔥BEATS 💯%🎯 | Space: O(1) |✨SUPER EASY BEGINNERS👏| JAVA | JS | C | C++ | PYTHON | DART
# Source: https://leetcode.com/problems/count-subarrays-where-max-element-appears-at-least-k-times/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        max_el = max(nums)
        count = 0
        l = 0
        max_found = 0
        n = len(nums)

        for r in range(n):
            if nums[r] == max_el:
                max_found += 1

            while max_found == k:
                count += n - r
                if nums[l] == max_el:
                    max_found -= 1
                l += 1

        return count
