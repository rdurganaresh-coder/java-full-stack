# Problem: Repeated DNA Sequences
# Approach: ✅Finding Repeated DNA Sequences Using Hashing
# Source: https://leetcode.com/problems/repeated-dna-sequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0187_RepeatedDnaSequences_Approach3:
    def findRepeatedDnaSequences(self, s: str) -> List[str]:
        ans, seen = set(), set()
        for i in range(len(s)-9):
            dna = s[i:i+10]
            if dna in seen:
                ans.add(dna)
            else:
                seen.add(dna)
        return list(ans)
