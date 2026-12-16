# Problem: Minimum Operations to Collect Elements
# Approach: 🌟 Beats 100.00% || Simplest Solution For Beginners 💯🔥
# Source: https://leetcode.com/problems/minimum-operations-to-collect-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2869_MinimumOperationsToCollectElements:
    def minOperations(self, nums: List[int], k: int) -> int:
        occurrence_array = []
        result = 0
        for i in range(len(nums) - 1, -1, -1):
            if nums[i] not in occurrence_array and nums[i] <= k:
                occurrence_array.append(nums[i])
                if len(occurrence_array) == k:
                    break
            result += 1
        return result + 1
