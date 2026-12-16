# Problem: Number of Ways to Rearrange Sticks With K Sticks Visible
# Approach: JUST FOR ED PURPOSE O(N**4) SOLUTION
# Source: https://leetcode.com/problems/number-of-ways-to-rearrange-sticks-with-k-sticks-visible/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1:
    def rearrangeSticks(self, n: int, k: int) -> int:
        #arraning n sticks such that only k sticks are visible 
        #ob1
        #visible sticks doesnot mean LIS always 
        #ob2
        #this is also similar to the rank thing 
        #1 0 2 
        #we can only see 2 sticks (ranking must be done)
        #but my question is how will i know for a given arrangement
        #how many sticks i can see
        #to see the stick at index i the height(i)>prefix_max(height(i-1))

        #given n is 1000 
        #let me do a thing try solving in n**3 way again 
        #then reduce it 
        mod=10**9+7
        used=set()
        @cache
        def dp(idx,pref_max,k):
            if k<0:
                return  0 
            if idx==n:
                if k==0:
                    return 1 
                return 0
            ans=0 
            for val in range(1,n+1):
                if val not in used:
                    used.add(val)
                    ans+=dp(idx+1,max(pref_max,val),k-(1 if (val>pref_max) else 0))
                    used.remove(val)
                    ans%=mod
            return ans%mod
        ans=dp(0,0,k)
        dp.cache_clear()
        return ans%mod
