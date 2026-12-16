# Problem: Delete Columns to Make Sorted III
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/delete-columns-to-make-sorted-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0960_DeleteColumnsToMakeSortedIii_Approach1(object):
    def minDeletionSize(self, A):
        W = len(A[0])
        dp = [1] * W
        for i in xrange(W-2, -1, -1):
            for j in xrange(i+1, W):
                if all(row[i] <= row[j] for row in A):
                    dp[i] = max(dp[i], 1 + dp[j])

        return W - max(dp)
