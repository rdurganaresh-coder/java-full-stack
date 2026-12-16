# Problem: Array Partition
# Approach: ✅✅ Most easy and intuitive solution you will find !! 
# Source: https://leetcode.com/problems/array-partition/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0561_ArrayPartition_Approach1:
    def arrayPairSum(self, nums: List[int]) -> int:
        nums.sort()
        res = 0
        for i in range(0,len(nums),2):
            res += nums[i]
        return res
