# Problem: Custom Sort String
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/custom-sort-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0791_CustomSortString_Approach1:
    def customSortString(self, order: str, s: str) -> str:
        # Create a list from s to allow modification (strings are immutable in Python)
        result = list(s)

        # Sort using the index in order as the key
        result.sort(key=lambda c: order.index(c) if c in order else len(order))

        # Concatenate the list into a string
        return ''.join(result)
