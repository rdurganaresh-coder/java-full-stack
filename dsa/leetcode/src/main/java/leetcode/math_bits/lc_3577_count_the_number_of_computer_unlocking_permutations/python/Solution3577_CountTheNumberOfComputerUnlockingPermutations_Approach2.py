# Problem: Count the Number of Computer Unlocking Permutations
# Approach: ✅ MOST OPTIMAL ✅ ⚡EXPLAINED⚡
# Source: https://leetcode.com/problems/count-the-number-of-computer-unlocking-permutations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach2(object):
    MOD = 10**9 + 7

    def countPermutations(self, complexity):
        n = len(complexity)
        first = complexity[0]

        for i in range(1, n):
            if complexity[i] <= first:
                return 0

        fact = 1
        for i in range(2, n):
            fact = (fact * i) % self.MOD

        return fact
