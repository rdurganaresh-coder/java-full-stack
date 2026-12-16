# Problem: Number of Zero-Filled Subarrays
# Approach: Zero-Filled Subarrays | 100 % Beat | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS
# Source: https://leetcode.com/problems/number-of-zero-filled-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2348_NumberOfZeroFilledSubarrays_Approach1:
    def zeroFilledSubarray(self, nums: List[int]) -> int:
        cnt, streak = 0, 0
        for num in nums:
            if num == 0:
                streak += 1
                cnt += streak
            else:
                streak = 0
        return cnt
