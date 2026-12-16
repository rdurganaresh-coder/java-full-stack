# Problem: Count Subarrays Where Max Element Appears at Least K Times
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-subarrays-where-max-element-appears-at-least-k-times/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach1:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        max_element = max(nums)
        ans = start = max_elements_in_window = 0

        for end in range(len(nums)):
            if nums[end] == max_element:
                max_elements_in_window += 1
            while max_elements_in_window == k:
                if nums[start] == max_element:
                    max_elements_in_window -= 1
                start += 1
            ans += start
        return ans
