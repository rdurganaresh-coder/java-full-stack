# Problem: Find Closest Number to Zero
# Approach: Optimal Solution Just 4 Lines  T.C  O(N) & S.C O(1) 
# Source: https://leetcode.com/problems/find-closest-number-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2239_FindClosestNumberToZero_Approach2:
    def findClosestNumber(self, nums: List[int]) -> int:
        ans=float('inf')
        for num in nums:
            ans=min(abs(num),ans) 
        return ans if ans in nums else -ans
