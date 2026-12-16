# Problem: Count Subarrays With Fixed Bounds
# Approach: Sliding window in single loop||beats 100%
# Source: https://leetcode.com/problems/count-subarrays-with-fixed-bounds/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2444_CountSubarraysWithFixedBounds_Approach3:
    def countSubarrays(self, nums: List[int], minK: int, maxK: int) -> int:
        ans=0
        maxi, mini, s, l=-1, -1, len(nums), 0
        for r, x in enumerate(nums):
            if x<minK or x>maxK:
                l=r+1
                continue
            if x==maxK: maxi=r
            if x==minK: mini=r
            ans+=max((min(maxi, mini)-l+1),0)
        return ans
