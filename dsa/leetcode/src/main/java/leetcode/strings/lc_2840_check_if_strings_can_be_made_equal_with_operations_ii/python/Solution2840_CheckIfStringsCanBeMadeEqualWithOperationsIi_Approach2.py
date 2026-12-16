# Problem: Check if Strings Can be Made Equal With Operations II
# Approach: 1 Freq Array|beats 100%
# Source: https://leetcode.com/problems/check-if-strings-can-be-made-equal-with-operations-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2840_CheckIfStringsCanBeMadeEqualWithOperationsIi_Approach2:
    def checkStrings(self, s1: str, s2: str) -> bool:
        freq=[0]*52
        n=len(s1)
        for i in range(n):
            iOdd=i&1
            freq[iOdd*26+ord(s1[i])-97]+=1
            freq[iOdd*26+ord(s2[i])-97]-=1
        return all(x==0 for x in freq)
