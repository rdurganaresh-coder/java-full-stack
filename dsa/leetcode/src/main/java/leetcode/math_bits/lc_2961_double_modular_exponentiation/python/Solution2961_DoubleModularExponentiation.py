# Problem: Double Modular Exponentiation
# Approach: 💥 Fastest Approach | pow() Magic | Clean & Clear Python Solution 🚀
# Source: https://leetcode.com/problems/double-modular-exponentiation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2961_DoubleModularExponentiation:
    def getGoodIndices(self, variables: List[List[int]], target: int) -> List[int]:
        r=[]
        for i in range(len(variables)):
            a=variables[i]
            b=pow(pow(a[0],a[1],10),a[2],a[3])
            if b==target:
                r.append(i)
        return r
