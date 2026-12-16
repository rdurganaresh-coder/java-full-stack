# Problem: Minimum Operations to Reduce an Integer to 0
# Approach: Solution 
# Source: https://leetcode.com/problems/minimum-operations-to-reduce-an-integer-to-0/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach2:
    def minOperations(self, n: int) -> int:
        ans = 0
        while n>0:
            if (n&3)==3:
                n+=1
                ans +=1
            elif (n&1)==1:
                n-=1
                ans +=1
            n >>= 1
        return ans
