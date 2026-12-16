# Problem: Removing Minimum Number of Magic Beans
# Approach: SIMPLE SRUJAN DIMPLE
# Source: https://leetcode.com/problems/removing-minimum-number-of-magic-beans/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


#SHIZUKA 
class Solution2171_RemovingMinimumNumberOfMagicBeans:
    def minimumRemoval(self, nums: List[int]) -> int:
        """
        remove minimum Number of Magic Beans 

        if we remove the bag make rem all equal 
        """
        n=len(nums)
        nums.sort()
        pref=[0]*(n)
        for i in range(n):
            pref[i]=(pref[i-1] if i>0 else 0)+nums[i]
        cnt=float('inf')
        for val in nums:
            #if less than val remove comp 
            ans=0
            idx=bisect.bisect_left(nums,val)
            ans=(pref[idx-1] if idx>0 else 0)
            ans+=pref[-1]-(pref[idx-1] if idx>0 else 0)-(n-idx)*(val)
            cnt=min(cnt,ans)
        return cnt
