# Problem: Global and Local Inversions
# Approach: Trust your second intuition (Very easy)
# Source: https://leetcode.com/problems/global-and-local-inversions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0775_GlobalAndLocalInversions_Approach1:
    def isIdealPermutation(self, nums: List[int]) -> bool:
        for i in range(len(nums)):
            if(nums[i]==i or nums[i]-1==i or nums[i]+1==i):
                continue
            else:
                return False
        return True
