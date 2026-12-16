# Problem: Check If All 1's Are at Least Length K Places Away
# Approach: Check i-last-1<k if s[i]==1||beats 100%
# Source: https://leetcode.com/problems/check-if-all-1s-are-at-least-length-k-places-away/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1437_CheckIfAll1SAreAtLeastLengthKPlacesAway_Approach2:
    def kLengthApart(self, nums: List[int], k: int) -> bool:
        n, last=len(nums), -(1<<30)
        for i, x in enumerate(nums):
            if x==1:
                if i-last-1<k: return False
                last=i
        return True
