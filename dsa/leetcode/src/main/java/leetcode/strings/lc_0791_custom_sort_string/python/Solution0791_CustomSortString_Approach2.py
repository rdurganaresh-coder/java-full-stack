# Problem: Custom Sort String
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/custom-sort-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0791_CustomSortString_Approach2:
    def customSortString(self, order: str, s: str) -> str:
        s_elem_freq = Counter(s)
        s_permutation = []

        for char in order:
            # Elem to be Ordered
            if char in s_elem_freq:
                s_permutation.append(char * s_elem_freq[char])
                del s_elem_freq[char]

        for unordered_elem in s_elem_freq:
            s_permutation.append(unordered_elem * s_elem_freq[unordered_elem])

        return ''.join(s_permutation)
