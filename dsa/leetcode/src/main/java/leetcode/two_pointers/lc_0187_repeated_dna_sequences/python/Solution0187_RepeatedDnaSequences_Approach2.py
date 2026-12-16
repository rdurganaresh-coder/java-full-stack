# Problem: Repeated DNA Sequences
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/repeated-dna-sequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0187_RepeatedDnaSequences_Approach2:
    def findRepeatedDnaSequences(self, s: str) -> list[str]:
        seen = set()
        repeated = set()
        for i in range(len(s) - 9):
            seq = s[i:i + 10]
            if seq in seen:
                repeated.add(seq)
            else:
                seen.add(seq)
        return list(repeated)
