# Problem: Circular Permutation in Binary Representation
# Approach: Backtracking solution without using bit manipulation 
# Source: https://leetcode.com/problems/circular-permutation-in-binary-representation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1238_CircularPermutationInBinaryRepresentation_Approach3:
    def circularPermutation(self, n: int, start: int) -> List[int]:
        ans=[]
        l=list(f"{int(bin(start)[2:]):0{n}d}")
        def bt(i,l):
            if i==len(l):
                ans.append(int(''.join(l),2))
                return
            bt(i+1,l)
            l[i]=str(0+(not(int(l[i]))))
            bt(i+1,l)
        bt(0,l)
        return ans
