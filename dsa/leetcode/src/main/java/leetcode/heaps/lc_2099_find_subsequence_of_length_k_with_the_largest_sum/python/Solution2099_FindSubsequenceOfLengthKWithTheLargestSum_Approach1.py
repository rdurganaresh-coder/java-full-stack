# Problem: Find Subsequence of Length K With the Largest Sum
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-subsequence-of-length-k-with-the-largest-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2099_FindSubsequenceOfLengthKWithTheLargestSum_Approach1:
    def maxSubsequence(self, nums: List[int], k: int) -> List[int]:
        n = len(nums)
        vals = [[i, nums[i]] for i in range(n)]  # auxiliary array
        # sort by numerical value in descending order
        vals.sort(key=lambda x: -x[1])
        # select the first k elements and sort them in ascending order by index
        vals = sorted(vals[:k])
        res = [val for idx, val in vals]  # target subsequence
        return res
