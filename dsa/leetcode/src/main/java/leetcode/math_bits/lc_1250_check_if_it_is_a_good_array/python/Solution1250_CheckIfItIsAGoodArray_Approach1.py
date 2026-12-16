# Problem: Check If It Is a Good Array
# Approach: python3
# Source: https://leetcode.com/problems/check-if-it-is-a-good-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1250_CheckIfItIsAGoodArray_Approach1:
    def isGoodArray(self, nums: List[int]) -> bool:
        ans=nums[0]
        for i in range (1,len(nums)):
            ans=math.gcd(ans,nums[i])
        return ans==1
