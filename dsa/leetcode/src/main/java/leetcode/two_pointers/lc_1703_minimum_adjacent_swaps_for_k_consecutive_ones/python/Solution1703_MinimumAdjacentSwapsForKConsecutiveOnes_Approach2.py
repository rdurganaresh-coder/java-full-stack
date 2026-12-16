# Problem: Minimum Adjacent Swaps for K Consecutive Ones
# Approach: Minimum Adjacent Swaps for K Consecutive Ones — Sliding Window & Index Tracking Optimization.
# Source: https://leetcode.com/problems/minimum-adjacent-swaps-for-k-consecutive-ones/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes_Approach2:
    def minMoves(self, nums: List[int], k: int) -> int:
        ii = val = 0 
        ans = inf
        loc = [] # location of 1s
        for i, x in enumerate(nums): 
            if x: 
                loc.append(i)
                m = (ii + len(loc) - 1)//2 # median 
                val += loc[-1] - loc[m] - (len(loc)-ii)//2 # adding right 
                if len(loc) - ii > k: 
                    m = (ii + len(loc))//2 # updated median 
                    val -= loc[m] - loc[ii] - (len(loc)-ii)//2 # removing left 
                    ii += 1
                if len(loc)-ii == k: ans = min(ans, val) # len(ones) - ii effective length
        return ans
