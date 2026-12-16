# Problem: Count Beautiful Splits in an Array
# Approach: Handling double counting in z-function
# Source: https://leetcode.com/problems/count-beautiful-splits-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3388_CountBeautifulSplitsInAnArray_Approach2:
    def beautifulSplits(self, nums: List[int]) -> int:
        cnt=0
        def z_func(s,offset):
            n=len(s)-offset
            z=[0]*n
            l,r=0,0
            for i in range(1,n):
                if i<r:z[i]=min(r-i,z[i-l])
                while i+z[i]<n and s[i+z[i]+offset]==s[z[i]+offset]:z[i]+=1
                if i+z[i]>r:l,r=i,i+z[i]
            return z

        n=len(nums)
        z=z_func(nums,0)
        for i in range(1,n):cnt+=(z[i]>=i)*(n-i-i)
        for offset in range(1,n-1):
            z2=z_func(nums,offset)
            for i in range(1,len(z2)):
                cnt+=(z2[i]>=i) and (not z[offset]>=offset or i<offset)
        return cnt
