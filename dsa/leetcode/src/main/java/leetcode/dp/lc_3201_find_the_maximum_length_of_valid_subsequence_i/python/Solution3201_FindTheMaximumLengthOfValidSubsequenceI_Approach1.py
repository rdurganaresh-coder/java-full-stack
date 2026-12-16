# Problem: Find the Maximum Length of Valid Subsequence I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3201_FindTheMaximumLengthOfValidSubsequenceI_Approach1:
    def maximumLength(self, nums: List[int]) -> int:
        res = 0
        for pattern in [[0, 0], [0, 1], [1, 0], [1, 1]]:
            cnt = 0
            for num in nums:
                if num % 2 == pattern[cnt % 2]:
                    cnt += 1
            res = max(res, cnt)
        return res
