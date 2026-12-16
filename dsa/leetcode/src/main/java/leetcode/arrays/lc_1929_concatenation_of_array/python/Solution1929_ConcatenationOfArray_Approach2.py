# Problem: Concatenation of Array
# Approach: ⚡2 CLEAN SOLUTIONS🗝️| ✅language specific sol⏳ & universally implementable sol🌌)| BEATS 💯
# Source: https://leetcode.com/problems/concatenation-of-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1929_ConcatenationOfArray_Approach2:
    def getConcatenation(self, nums: List[int]) -> List[int]:
        nums.extend(nums)
        return nums
