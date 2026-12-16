# Problem: Minimum Score by Changing Two Elements
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-score-by-changing-two-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2567_MinimumScoreByChangingTwoElements_Approach1:
    def minimizeSum(self, nums: List[int]) -> int:
        n = len(nums)
        nums.sort()
        return min(
            nums[n - 1] - nums[2], nums[n - 2] - nums[1], nums[n - 3] - nums[0]
        )
