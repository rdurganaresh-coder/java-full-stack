# Problem: Repeated DNA Sequences
# Approach: Python3 | beats 96.46%🔥| Sliding window
# Source: https://leetcode.com/problems/repeated-dna-sequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0187_RepeatedDnaSequences_Approach1:
    def findRepeatedDnaSequences(self, s: str) -> List[str]:
        left = 0
        res = []
        n = len(s)
        count = {}

        for right in range(9, n):
            curr = s[left:right+1]
            if curr not in count:
                count[curr] = 1
            else:
                if count[curr] == 1:
                    res.append(curr[:])
                    count[curr] += 1
            left += 1
        return res
