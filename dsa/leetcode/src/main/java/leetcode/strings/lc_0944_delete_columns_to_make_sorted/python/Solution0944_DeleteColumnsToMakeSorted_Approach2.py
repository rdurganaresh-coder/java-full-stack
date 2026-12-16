# Problem: Delete Columns to Make Sorted
# Approach: 🌟 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
# Source: https://leetcode.com/problems/delete-columns-to-make-sorted/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0944_DeleteColumnsToMakeSorted_Approach2:
    def minDeletionSize(self, strs):
        rows = len(strs)
        cols = len(strs[0])
        deletions = 0

        for c in range(cols):
            for r in range(rows - 1):
                if strs[r][c] > strs[r + 1][c]:
                    deletions += 1
                    break

        return deletions
