# Problem: Construct the Minimum Bitwise Array II
# Approach: Several branchless ways to remove 1 bit vs 1-liner|beats 100%
# Source: https://leetcode.com/problems/construct-the-minimum-bitwise-array-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach3:
    def minBitwiseArray(self, nums: List[int]) -> List[int]:
        return [ p^((remB:=((p+1)& -(p+1))>>1)|(-(remB==0) & ~p)) for p in nums]
