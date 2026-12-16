# Problem: Delete Columns to Make Sorted
# Approach: Columnwise transversal|beats 100%
# Source: https://leetcode.com/problems/delete-columns-to-make-sorted/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0944_DeleteColumnsToMakeSorted_Approach1:
    def minDeletionSize(self, strs: List[str]) -> int:
        return sum(list(col)!=sorted(col) for col in zip(*strs))
