# Problem: Sum of Good Numbers
# Approach: Python Easy Soltion || Beats 100% 💯|| O(n) || Easy Approach || 0 ms 
# Source: https://leetcode.com/problems/sum-of-good-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3452_SumOfGoodNumbers_Approach2:
    def sumOfGoodNumbers(self, nums: List[int], k: int) -> int:
        res=[]
        for i in range(len(nums)):
            if (i-k<0 or nums[i]>nums[i-k]) and (i+k>=len(nums) or nums[i]>nums[i+k]):
                res.append(nums[i])
        return sum(res)
