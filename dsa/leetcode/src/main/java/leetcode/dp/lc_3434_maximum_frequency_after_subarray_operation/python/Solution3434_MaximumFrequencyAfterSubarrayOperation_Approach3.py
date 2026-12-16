# Problem: Maximum Frequency After Subarray Operation
# Approach: ✅Easy to understand✅ Beats 100%
# Source: https://leetcode.com/problems/maximum-frequency-after-subarray-operation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3434_MaximumFrequencyAfterSubarrayOperation_Approach3:
    def maxFrequency(self, nums: List[int], k: int) -> int:
        m=0
        c=nums.count(k)
        for i in range(1,51):
            if(i!=k):
                n=0
                v=0
                for j in nums:
                    if(j==k):
                        v-=1
                    elif(j==i):
                        v+=1
                    v=max(v,0)
                    n=max(n,v)
                m=max(m,n)
        return m+c
