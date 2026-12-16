# Problem: K-th Smallest Prime Fraction
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/k-th-smallest-prime-fraction/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0786_KThSmallestPrimeFraction_Approach3:
    def kthSmallestPrimeFraction(self, a: List[int], k: int) -> List[int]:
        return nsmallest(k,product(a,a),lambda q:q[0]/q[1])[-1]
