# Problem: Number of Zero-Filled Subarrays
# Approach: N(N+1)/2 vs 1 line|beats 100%
# Source: https://leetcode.com/problems/number-of-zero-filled-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2348_NumberOfZeroFilledSubarrays_Approach2:
    def zeroFilledSubarray(self, nums: List[int]) -> int:
        return (Len:=0) or sum( Len:=Len+1 if x==0 else 0 for x in nums )
