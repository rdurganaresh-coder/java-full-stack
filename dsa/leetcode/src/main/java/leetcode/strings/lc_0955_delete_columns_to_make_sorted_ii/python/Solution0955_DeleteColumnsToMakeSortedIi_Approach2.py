# Problem: Delete Columns to Make Sorted II
# Approach: ✅ OPTIMAL APPROACH ✅ ⚡ CODE WITH EXPLANATION ⚡
# Source: https://leetcode.com/problems/delete-columns-to-make-sorted-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0955_DeleteColumnsToMakeSortedIi_Approach2(object):
    def minDeletionSize(self, strs):
        n = len(strs)
        m = len(strs[0])

        # resolved[i] means strs[i] < strs[i+1] is already fixed
        resolved = [False] * (n - 1)
        unresolved = n - 1
        deletions = 0

        for col in range(m):
            if unresolved == 0:
                break

            need_delete = False

            # Check for violation
            for row in range(n - 1):
                if not resolved[row] and strs[row][col] > strs[row + 1][col]:
                    need_delete = True
                    break

            if need_delete:
                deletions += 1
                continue

            # Update resolved pairs
            for row in range(n - 1):
                if not resolved[row] and strs[row][col] < strs[row + 1][col]:
                    resolved[row] = True
                    unresolved -= 1

        return deletions
