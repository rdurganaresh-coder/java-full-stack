# Problem: Count Submatrices With Equal Frequency of X and Y
# Approach: ✅ Two Simple Lines of Code
# Source: https://leetcode.com/problems/count-submatrices-with-equal-frequency-of-x-and-y/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2:
    def numberOfSubmatrices(self, g: List[List[str]]) -> int:
        p = (accumulate(map({'X':1,'Y':1j,'.':0}.get,r)) for r in g)
        return sum(0<q.real==q.imag for c in zip(*p) for q in accumulate(c))
