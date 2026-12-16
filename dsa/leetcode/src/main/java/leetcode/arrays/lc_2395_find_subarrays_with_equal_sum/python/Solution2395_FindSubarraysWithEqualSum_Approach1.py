# Problem: Find Subarrays With Equal Sum
# Approach: 100% Beats || Easy and Beginner Friendly || Hash Map ||
# Source: https://leetcode.com/problems/find-subarrays-with-equal-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2395_FindSubarraysWithEqualSum_Approach1:
    def findSubarrays(self, nums: List[int]) -> bool:
        i=0
        freq={}
        if len(nums)<3:
            return False;
        else:
            for i in range(len(nums)-1):
                s=nums[i]+nums[i+1]
                freq[s]=freq.get(s,0)+1
                if freq.get(s,0)>1:
                    return True
                else:
                    freq[s]=freq.get(s,0)+1        
        return False
