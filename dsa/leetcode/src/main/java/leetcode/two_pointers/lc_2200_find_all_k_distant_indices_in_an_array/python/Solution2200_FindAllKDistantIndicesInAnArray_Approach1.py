# Problem: Find All K-Distant Indices in an Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-all-k-distant-indices-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2200_FindAllKDistantIndicesInAnArray_Approach1:
    def findKDistantIndices(
        self, nums: List[int], key: int, k: int
    ) -> List[int]:
        res = []
        n = len(nums)
        # traverse number pairs
        for i in range(n):
            for j in range(n):
                if nums[j] == key and abs(i - j) <= k:
                    res.append(i)
                    break  # early termination to prevent duplicate addition
        return res
