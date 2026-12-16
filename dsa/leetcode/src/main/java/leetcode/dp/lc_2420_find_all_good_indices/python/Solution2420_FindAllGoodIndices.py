# Problem: Find All Good Indices
# Approach: ✅ Three Simple Lines of Code
# Source: https://leetcode.com/problems/find-all-good-indices/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2420_FindAllGoodIndices:
    def goodIndices(self, a: List[int], k: int) -> List[int]:
        f = lambda a:[*accumulate(pairwise(a),lambda q,p:1+q*ge(*p),initial=1)]
        b,w = f(a),f(a[::-1])[::-1]
        return [i for i in range(1,len(a)-1) if b[i-1]>=k<=w[i+1]]
