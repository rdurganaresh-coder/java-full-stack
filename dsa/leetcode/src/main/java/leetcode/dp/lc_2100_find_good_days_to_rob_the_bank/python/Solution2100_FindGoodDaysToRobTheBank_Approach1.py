# Problem: Find Good Days to Rob the Bank
# Approach: ✅ Three Simple Lines of Code
# Source: https://leetcode.com/problems/find-good-days-to-rob-the-bank/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2100_FindGoodDaysToRobTheBank_Approach1:
    def goodDaysToRobBank(self, a: List[int], t: int) -> List[int]:
        f = lambda a:[*accumulate(pairwise(a),lambda q,p:(q+1)*ge(*p),initial=0)]
        l, r = f(a), f(a[::-1])[::-1]
        return [i for i in range(len(a)) if l[i]>=t<=r[i]]
