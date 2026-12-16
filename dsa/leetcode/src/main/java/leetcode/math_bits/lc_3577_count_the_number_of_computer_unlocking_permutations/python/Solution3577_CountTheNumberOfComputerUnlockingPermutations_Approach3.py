# Problem: Count the Number of Computer Unlocking Permutations
# Approach: do what the hint says|beats 100%
# Source: https://leetcode.com/problems/count-the-number-of-computer-unlocking-permutations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3577_CountTheNumberOfComputerUnlockingPermutations_Approach3:
    def countPermutations(self, x: List[int]) -> int:
        return 0 if x[0]>=min(x[1:]) else factorial(len(x)-1)%(10**9+7)
