# Problem: Find Score of an Array After Marking All Elements
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/find-score-of-an-array-after-marking-all-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach3:
    def findScore(self, nums: List[int]) -> int:
        ans = 0
        i = 0
        while i < len(nums):
            current_start = i
            while i + 1 < len(nums) and nums[i + 1] < nums[i]:
                i += 1
            current_index = i
            while current_index >= current_start:
                ans += nums[current_index]
                current_index -= 2
            i += 2
        return ans
