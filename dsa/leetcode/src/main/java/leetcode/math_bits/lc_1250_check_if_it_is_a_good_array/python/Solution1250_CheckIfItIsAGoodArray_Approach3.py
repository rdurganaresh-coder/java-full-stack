# Problem: Check If It Is a Good Array
# Approach: Simple One Liner Python Solution - Beats 100%
# Source: https://leetcode.com/problems/check-if-it-is-a-good-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from math import gcd

class Solution1250_CheckIfItIsAGoodArray_Approach3:
    def isGoodArray(self, nums: list[int]) -> bool:

        return gcd(*nums) == 1
