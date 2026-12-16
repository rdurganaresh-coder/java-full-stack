# Problem: Minimum Number of Operations to Make Word K-Periodic
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-make-word-k-periodic/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter

class Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic:
    def minimumOperationsToMakeKPeriodic(self, word: str, k: int) -> int:
        n = len(word)
        blocks = [word[i:i+k] for i in range(0, n, k)]
        freq = Counter(blocks)
        return len(blocks) - max(freq.values())
