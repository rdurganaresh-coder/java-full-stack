# Problem: Adjacent Increasing Subarrays Detection I
# Approach: Adjacent Increasing Subarrays Detection I | Beat 100% | Java | C++ | C | C# | Python3 | Go | JS | TS
# Source: https://leetcode.com/problems/adjacent-increasing-subarrays-detection-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach2:
    def hasIncreasingSubarrays(self, nums: List[int], k: int) -> bool:
        inc = 1
        prevInc = 0
        maxLen = 0
        for i in range(1, len(nums)):
            if nums[i] > nums[i - 1]:
                inc += 1
            else:
                prevInc = inc
                inc = 1
            maxLen = max(maxLen, max(inc >> 1, min(prevInc, inc)))
            if maxLen >= k:
                return True
        return False
