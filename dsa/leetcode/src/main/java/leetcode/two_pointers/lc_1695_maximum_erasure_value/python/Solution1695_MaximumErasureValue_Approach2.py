# Problem: Maximum Erasure Value
# Approach: 2 versions of Sliding window+ bitset|beats 100%
# Source: https://leetcode.com/problems/maximum-erasure-value/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1695_MaximumErasureValue_Approach2:
    def maximumUniqueSubarray(self, nums: List[int]) -> int:
        n=len(nums)
        hasX=[False]*(max(nums)+1)
        ans, wsum=0, 0
        l, r=0, 0
        for l, x in enumerate(nums):
            while r<n and not hasX[(y:=nums[r])]:
                hasX[y]=True
                wsum+=y
                r+=1
            ans=max(ans, wsum)
            hasX[x]=False
            wsum-=x
            if r>=n-1: break
        return ans
