# Problem: Count the Number of Arrays with K Matching Adjacent Elements
# Approach: Combinatorics+Number theory optimized to 0ms
# Source: https://leetcode.com/problems/count-the-number-of-arrays-with-k-matching-adjacent-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach2:
    def countGoodArrays(self, n: int, m: int, k: int) -> int:
        return m*pow(m-1, n-k-1, mod:=10**9+7)*comb(n-1, k)%mod
