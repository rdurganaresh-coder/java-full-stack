# Problem: K Radius Subarray Averages
# Approach: w Explanation||C++/Python/C solutions Sliding Window|| Beats 98.25%
# Source: https://leetcode.com/problems/k-radius-subarray-averages/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2090_KRadiusSubarrayAverages:
    def getAverages(self, nums: List[int], k: int) -> List[int]:
        n=len(nums)
        avg=[-1]*n
        k2_1=2*k+1
        if k2_1>n: return avg
        # wsum=sum(nums[0:k2_1])
        wsum=0
        for x in nums[0:k2_1]:
            wsum+=x
        # Can replace by sum()
        avg[k]=wsum//k2_1
        for i in range(k+1, n-k):
            wsum+=nums[k+i]-nums[i-k-1]
            avg[i]=wsum//k2_1
        return avg
