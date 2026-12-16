# Problem: Count Subarrays Where Max Element Appears at Least K Times
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/count-subarrays-where-max-element-appears-at-least-k-times/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach2:
    def countSubarrays(self, nums: List[int], k: int) -> int:
        max_element = max(nums)
        indexes_of_max_elements = []
        ans = 0

        for index, element in enumerate(nums):

            if element == max_element:
                indexes_of_max_elements.append(index)

            freq = len(indexes_of_max_elements)
            if freq >= k:
                ans += indexes_of_max_elements[-k] + 1

        return ans
