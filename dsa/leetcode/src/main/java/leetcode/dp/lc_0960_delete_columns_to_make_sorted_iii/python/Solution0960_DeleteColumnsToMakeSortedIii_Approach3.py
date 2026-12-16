# Problem: Delete Columns to Make Sorted III
# Approach: ✅ OPTIMAL SOLUTION ✅ 
# Source: https://leetcode.com/problems/delete-columns-to-make-sorted-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0960_DeleteColumnsToMakeSortedIii_Approach3(object):
    def minDeletionSize(self, strs):
        n = len(strs[0])
        m = len(strs)
        dp = [1] * n

        for i in range(1, n):
            for j in range(i):
                ok = True
                for r in range(m):
                    if strs[r][j] > strs[r][i]:
                        ok = False
                        break
                if ok:
                    dp[i] = max(dp[i], dp[j] + 1)

        mx = 0
        for v in dp:
            mx = max(mx, v)
        return n - mx
