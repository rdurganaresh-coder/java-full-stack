# Problem: Largest Number At Least Twice of Others
# Approach: easy solution 0ms and 100%beats || beginer friendly || sorting @@@
# Source: https://leetcode.com/problems/largest-number-at-least-twice-of-others/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0747_LargestNumberAtLeastTwiceOfOthers_Approach2:
    def dominantIndex(self, nums: List[int]) -> int:
        nums1=sorted(nums)
        res=[]
        num=nums1[-1]
        for i in range(len(nums)-1):
            res.append(nums1[i]*2)
        for j in range(len(res)):
            if num>=res[i]:
                return nums.index(num)
        return -1
