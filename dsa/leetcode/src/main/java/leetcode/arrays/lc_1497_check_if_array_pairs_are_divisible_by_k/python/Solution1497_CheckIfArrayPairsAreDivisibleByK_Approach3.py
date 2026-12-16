# Problem: Check If Array Pairs Are Divisible by k
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/check-if-array-pairs-are-divisible-by-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1497_CheckIfArrayPairsAreDivisibleByK_Approach3:
    def canArrange(self, a: List[int], k: int) -> bool:
        return (c:=Counter(v%k for v in a))[0]%2==0 and all(c[r]==c[k-r] for r in c if r)
