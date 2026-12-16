# Problem: Reorder Data in Log Files
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/reorder-data-in-log-files/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0937_ReorderDataInLogFiles_Approach2:
    def reorderLogFiles(self, logs: List[str]) -> List[str]:

        def get_key(log):
            _id, rest = log.split(" ", maxsplit=1)
            return (0, rest, _id) if rest[0].isalpha() else (1, )

        return sorted(logs, key=get_key)
