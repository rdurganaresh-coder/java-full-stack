# Problem: Count the Number of Computer Unlocking Permutations
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-the-number-of-computer-unlocking-permutations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach1:
    def countPermutations(self, complexity: List[int]) -> int:
        n = len(complexity)
        for i in range(1, n):
            if complexity[i] <= complexity[0]:
                return 0

        ans, mod = 1, 10**9 + 7
        for i in range(2, n):
            ans = ans * i % mod
        return ans
