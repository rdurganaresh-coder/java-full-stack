# Problem: Sum of Floored Pairs
# Approach: Python3/C++ Fenwick Tree Solution 
# Source: https://leetcode.com/problems/sum-of-floored-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


mod=10**9+7
class Solution1862_SumOfFlooredPairs_Approach1:
    def sumOfFlooredPairs(self, nums: List[int]) -> int:
        mx,res=max(nums),0
        tree=[0]*4*mx
        cnt=Counter(nums)

        def addVal(idx,val):
            idx+=1
            while idx<len(tree):
                tree[idx]+=val
                idx+=idx&(-idx)

        def getVal(idx):
            res,idx=0,idx+1
            while idx>0:
                res+=tree[idx]
                idx-=idx&(-idx)
            return res            

        for i in nums:
            addVal(i,1)

        for i in range(1,mx+1):
            freq=cnt[i]  
            if not freq:continue          
            for j in range(i,mx+1,i):                
                d=j//i                
                left,right=max(0,j),min(mx,j+i-1)                
                tot=getVal(right)-getVal(left-1)
                res+=freq*tot*d
                res%=mod

        return res
