# Problem: Subarrays Distinct Element Sum of Squares I
# Approach: 2C++& 1 Python
# Source: https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach3:
    def sumCounts(self, nums: List[int]) -> int:
        n, ans=len(nums), 0
        for l in range(n):
            seen, cnt=0, 0
            for x in nums[l:]:
                cnt+=((seen>>x)&1)==0
                seen|=(1<<x)
                ans+=cnt*cnt
        return ans
