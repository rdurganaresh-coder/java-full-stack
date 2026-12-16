# Problem: Max Dot Product of Two Subsequences
# Approach: Simple Choice Taking
# Source: https://leetcode.com/problems/max-dot-product-of-two-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1458_MaxDotProductOfTwoSubsequences_Approach1:
    def maxDotProduct(self, nums1: List[int], nums2: List[int]) -> int:

        memo = {}

        # max dot product of two subsequences starting at i,j
        def dp(i,j):

            if i == len(nums1) or j == len(nums2):
                return float("-inf") # if we are passed the boundary, dont pick anything from there.

            if (i,j) in memo:
                return memo[(i,j)]

            take = nums1[i] * nums2[j]
            res = max(
            # take i,j. move forward
                take + dp(i+1, j+1),

            # take this subsequence and just end.
                take,

            # skip i: i+1,j
                dp(i+1,j),

            # skip j: i,j+1
                dp(i,j+1),
            )

            memo[(i,j)] = res

            return memo[(i,j)]

        return dp(0,0)
