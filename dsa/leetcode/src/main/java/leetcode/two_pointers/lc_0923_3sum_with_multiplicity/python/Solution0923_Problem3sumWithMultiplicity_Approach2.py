# Problem: 3Sum With Multiplicity
# Approach: ✅ Six Simple Lines of Code
# Source: https://leetcode.com/problems/3sum-with-multiplicity/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0923_Problem3sumWithMultiplicity_Approach2:
    def threeSumMulti(self, a: List[int], t3: int) -> int:
        z,res = Counter(a),0
        for vi,vj in combinations(sorted(z),2):
            vk = t3-vi-vj
            res += vi<vj<vk and z[vi]*z[vj]*z[vk] or \
                vk==vi and comb(z[vi],2)*z[vj] or vk==vj and comb(z[vj],2)*z[vi]

        return (comb(z[t3/3],3)+res)%(10**9+7)
