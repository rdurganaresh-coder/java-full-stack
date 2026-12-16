# Problem: Number of Substrings With Only 1s
# Approach: single loop-> branchless|beats 100%
# Source: https://leetcode.com/problems/number-of-substrings-with-only-1s/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1513_NumberOfSubstringsWithOnly1s_Approach2:
    def numSub(self, s: str) -> int:
        mod=10**9+7
        count=0
        ans=0
        for c in s:
            is0=c=='0'
            ans+=(-is0 & count*(count+1)//2)
            ans%=mod
            count=(-(not is0) & count+1)
        ans=ans+count*(count+1)//2%mod
        return ans
