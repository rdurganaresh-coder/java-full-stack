# Problem: Number of Zero-Filled Subarrays
# Approach: Video SOlution Attached Solution Of the Day
# Source: https://leetcode.com/problems/number-of-zero-filled-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2348_NumberOfZeroFilledSubarrays_Approach3:
    def zeroFilledSubarray(self, nums: List[int]) -> int:
        total =0
        count =0
        for n in nums:
            if n ==0:
                count=count+1
            else:
                total += count * (count + 1) // 2
                count=0
        total += count * (count + 1) // 2
        return total
