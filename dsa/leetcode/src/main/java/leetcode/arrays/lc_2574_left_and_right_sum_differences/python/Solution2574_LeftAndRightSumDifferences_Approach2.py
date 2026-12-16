# Problem: Left and Right Sum Differences
# Approach: Compute running sums & reuse nums->1-liner|beats 100%
# Source: https://leetcode.com/problems/left-and-right-sum-differences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2574_LeftAndRightSumDifferences_Approach2:
    def leftRightDifference(self, nums: List[int]) -> List[int]:
        return (L:=list(accumulate(nums, initial=0))) and [abs(L[-1]-x-2*l) for l, x in zip(L, nums)]
