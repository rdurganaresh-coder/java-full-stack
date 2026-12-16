# Problem: Adjacent Increasing Subarrays Detection I
# Approach: Simple Solution | O(n) Time Complexity
# Source: https://leetcode.com/problems/adjacent-increasing-subarrays-detection-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach3:
    def hasIncreasingSubarrays(self, nums: List[int], k: int) -> bool:
        knew = k - 1
        if knew == 0:
            return True
        for j in range(k + 1, len(nums)):
            if nums[j] > nums[j - 1] and nums[j - k] > nums[j - k - 1]:
                knew -= 1
            else:
                knew = k - 1
            if knew == 0:
                return True
        return False
