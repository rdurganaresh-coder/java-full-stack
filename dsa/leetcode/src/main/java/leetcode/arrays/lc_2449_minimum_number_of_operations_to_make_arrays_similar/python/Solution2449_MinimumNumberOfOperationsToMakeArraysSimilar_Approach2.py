# Problem: Minimum Number of Operations to Make Arrays Similar
# Approach: [Python3] - One-liner using sort by even and odd numbers but only beat 10%
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-make-arrays-similar/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar_Approach2:
    def makeSimilar(self, nums: list[int], target: list[int]) -> int:
        return sum([x-y for x,y in zip(sorted(nums,key=lambda x: (x%2, x)),sorted(target,key=lambda x: (x%2, x))) if x>y])//2
