# Problem: Summary Ranges
# Approach: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ ||
# Source: https://leetcode.com/problems/summary-ranges/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0228_SummaryRanges:
    def summaryRanges(self, nums):
        result = []
        if not nums:
            return result

        start = nums[0]
        for i in range(1, len(nums) + 1):
            if i == len(nums) or nums[i] != nums[i - 1] + 1:
                if start == nums[i - 1]:
                    result.append(str(start))
                else:
                    result.append(f"{start}->{nums[i - 1]}")
                if i < len(nums):
                    start = nums[i]
        return result
