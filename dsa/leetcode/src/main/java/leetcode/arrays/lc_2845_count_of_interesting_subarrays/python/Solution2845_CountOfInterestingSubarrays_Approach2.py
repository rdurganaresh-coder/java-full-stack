# Problem: Count of Interesting Subarrays
# Approach: Prefix Sum+hashmap vs vector/array|Beats 100%
# Source: https://leetcode.com/problems/count-of-interesting-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2845_CountOfInterestingSubarrays_Approach2:
    def countInterestingSubarrays(self, nums: List[int], modulo: int, k: int) -> int:
        n=len(nums)
        mp=defaultdict(int)
        mp[0]=1
        ans, prefix=0, 0
        for i, x in enumerate(nums):
            prefix+=(x%modulo==k)
            ans+=mp[(prefix+modulo-k)%modulo]
            mp[prefix%modulo]+=1
        return ans
