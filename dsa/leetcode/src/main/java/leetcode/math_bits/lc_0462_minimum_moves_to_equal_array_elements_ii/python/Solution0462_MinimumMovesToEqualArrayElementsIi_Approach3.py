# Problem: Minimum Moves to Equal Array Elements II
# Approach: God is Great 512
# Source: https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0462_MinimumMovesToEqualArrayElementsIi_Approach3:
    def minMoves2(self, nums: List[int]) -> int:
        l=len(nums)
        if l==1:
            return 0
        nums.sort()
        mid=nums[l//2]
        res=0
        for i in nums:
            res+=abs(i-mid)
        return res
