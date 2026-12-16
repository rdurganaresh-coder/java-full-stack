# Problem: Check if Array is Good
# Approach: Python 3   ||   Three versions   ||   T/S: 99%  /  62%
# Source: https://leetcode.com/problems/check-if-array-is-good/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2784_CheckIfArrayIsGood_Approach3:
    def isGood(self, nums: List[int]) -> bool:

        n = len(nums)

        return sorted(nums) == list(range(1,n))+[n-1]
