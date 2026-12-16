# Problem: Check If It Is a Good Array
# Approach: Check if it is a Good Array
# Source: https://leetcode.com/problems/check-if-it-is-a-good-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1250_CheckIfItIsAGoodArray_Approach2:
    def isGoodArray(self, nums: List[int]) -> bool:
        return reduce(gcd, nums) == 1
