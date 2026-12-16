# Problem: Minimum Difference in Sums After Removal of Elements
# Approach: 2 heaps +DP||C++68ms Beats 99.23%|Py3
# Source: https://leetcode.com/problems/minimum-difference-in-sums-after-removal-of-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2:
    def minimumDifference(self, nums: List[int]) -> int:
        n=len(nums)//3
        diff=[0]*(n+1)
        heapify(pqL:=[-x for x in nums[:n]])
        heapify(pqR:=nums[2*n:])
        Sum=sum(nums[:n])
        ans=Sum
        for i in range(n, 2*n+1):
            diff[i-n]=Sum
            x=nums[i]
            if x>=-pqL[0]: continue
            Sum+=x+pqL[0]
            heapreplace(pqL, -x)
        Sum=sum(nums[2*n:])
        ans-=Sum
        for i in range(2*n-1, n-2, -1):
            diff[i-n+1]-=Sum
            ans=min(ans, diff[i-n+1])
            x=nums[i]
            if x<=pqR[0]: continue
            Sum+=x-pqR[0]
            heapreplace(pqR, x)
        return ans
