# Problem: Count Almost Equal Pairs II
# Approach: Intuitive | generating atmost 2 swaps with optimised recursion
# Source: https://leetcode.com/problems/count-almost-equal-pairs-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3267_CountAlmostEqualPairsIi_Approach2:
    def countPairs(self, nums: List[int]) -> int:
        freq=Counter()

        def generate_atmost_swaps(l,swaps_left,start_index=0):
            if swaps_left<0:return
            seen.add(''.join(l))
            n=len(l)
            for i in range(start_index,n):
                for j in range(i+1,n):
                    if l[i]==l[j]:continue
                    l[i],l[j]=l[j],l[i]
                    generate_atmost_swaps(l,swaps_left-1,i+1)
                    l[i],l[j]=l[j],l[i] # backtrack

        res=0
        for num in nums:
            num=str(num).zfill(7) # normalise to 7 digits
            res+=freq[num]
            seen=set()
            generate_atmost_swaps(list(num),2)
            for x in seen:freq[x]+=1
        return res
