# Problem: Distribute Candies Among Children II
# Approach: 3 objects to choose n, Inclusion-Exclusion with Manuscript|beats 100%
# Source: https://leetcode.com/problems/distribute-candies-among-children-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2929_DistributeCandiesAmongChildrenIi_Approach3:
    def distributeCandies(self, n: int, limit: int) -> int:
        def H3(n):
            return 0 if n<0 else (n+2)*(n+1)//2
        return H3(n)-3*H3(n-limit-1)+3*H3(n-2*(limit+1))-H3(n-3*(limit+1))
