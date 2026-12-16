# Problem: Make Array Non-decreasing
# Approach: 10 line python solution, beginner friendly optimal approach!🌟
# Source: https://leetcode.com/problems/make-array-non-decreasing/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3523_MakeArrayNonDecreasing_Approach3:
    def maximumPossibleSize(self, nums: List[int]) -> int:

        ans=len(nums)
        i=1
        oldI = 0
        while(i<len(nums)):
            if(nums[i]>=nums[oldI]):
                i+=1;
                oldI=i-1;
                pass
            else:
                ans-=1
                i+=1
        return ans
