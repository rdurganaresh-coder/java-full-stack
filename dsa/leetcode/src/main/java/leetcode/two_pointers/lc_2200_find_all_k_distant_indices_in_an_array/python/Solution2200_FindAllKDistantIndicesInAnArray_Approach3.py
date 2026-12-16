# Problem: Find All K-Distant Indices in an Array
# Approach: 2-pointer vs Line sweep||C++ Py3 beats 100%
# Source: https://leetcode.com/problems/find-all-k-distant-indices-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2200_FindAllKDistantIndicesInAnArray_Approach3:
    def findKDistantIndices(self, nums: List[int], key: int, k: int) -> List[int]:
        n=len(nums)
        ans=[]
        j=0
        for i, x in enumerate(nums):
            if x==key:
                up=min(n-1, i+k)
                j=max(j, i-k)
                while j<=up:
                    ans.append(j)
                    j+=1
        return ans
