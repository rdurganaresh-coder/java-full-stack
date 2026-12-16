# Problem: Put Marbles in Bags
# Approach: ✔️ Easy | Sorting | Python | C++ | Java | JS |C# |Go |Rust |Swift |Kotlin |Ruby |PHP |Scala |Dart...
# Source: https://leetcode.com/problems/put-marbles-in-bags/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2551_PutMarblesInBags_Approach2:
    def putMarbles(self, weights: List[int], k: int) -> int:
        if k == 1:
            return 0

        pair_sums = []
        for i in range(len(weights) - 1):
            pair_sums.append(weights[i] + weights[i + 1])

        pair_sums.sort()

        min_score = sum(pair_sums[:k-1])
        max_score = sum(pair_sums[-(k-1):])

        return max_score - min_score
