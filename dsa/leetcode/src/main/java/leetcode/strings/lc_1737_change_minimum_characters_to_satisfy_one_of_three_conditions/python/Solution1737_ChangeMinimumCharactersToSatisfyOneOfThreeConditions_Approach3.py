# Problem: Change Minimum Characters to Satisfy One of Three Conditions
# Approach: Simple Iteration Problem
# Source: https://leetcode.com/problems/change-minimum-characters-to-satisfy-one-of-three-conditions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach3:
    def minCharacters(self, a: str, b: str) -> int:
        freq_a=[0]*26
        freq_b=[0]*26
        for ch in a:
            freq_a[ord(ch)-97]+=1
        for ch in b:
            freq_b[ord(ch)-97]+=1
        ans=float('inf')
        # str_a<str_b
        tmp=0
        for i in range(1,26):
            for j in range(i,26):
                tmp+=freq_a[j]
            for j in range(0,i):
                tmp+=freq_b[j]
            ans=min(ans,tmp)
            tmp=0
        print(ans)
        # str_a>str_b
        tmp=0
        for i in range(1,26):
            for j in range(0,i):
                tmp+=freq_a[j]
            for j in range(i,26):
                tmp+=freq_b[j]
            ans=min(ans,tmp)
            tmp=0
        print(ans)
        #one distinct 
        ans=min(ans,len(a)-max(freq_a)+len(b)-max(freq_b))
        return ans
