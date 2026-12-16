# Problem: Maximum Length of Repeated Subarray
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/maximum-length-of-repeated-subarray/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0718_MaximumLengthOfRepeatedSubarray_Approach3(object):
    def findLength(self, A, B):
        memo = [[0] * (len(B) + 1) for _ in range(len(A) + 1)]
        for i in range(len(A) - 1, -1, -1):
            for j in range(len(B) - 1, -1, -1):
                if A[i] == B[j]:
                    memo[i][j] = memo[i + 1][j + 1] + 1
        return max(max(row) for row in memo)
