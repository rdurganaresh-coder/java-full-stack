# Problem: Delete Columns to Make Sorted III
# Approach: DP + Longest Valid Column Subsequence | Python | With illustration
# Source: https://leetcode.com/problems/delete-columns-to-make-sorted-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0960_DeleteColumnsToMakeSortedIii_Approach2:
    def minDeletionSize(self, strs: list[str]) -> int:
        m = len(strs[0])
        dp = [1] * m

        for i in range(m):
            for j in range(i):
                if all(row[j] <= row[i] for row in strs):
                    dp[i] = max(dp[i], dp[j] + 1)

        return m - max(dp)
