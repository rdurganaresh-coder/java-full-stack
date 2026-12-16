# Problem: Unit Conversion I
# Approach: Easy Python Solution | Faster than 100% | O(n)
# Source: https://leetcode.com/problems/unit-conversion-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3528_UnitConversionI_Approach2:
    def baseUnitConversions(self, conversions: List[List[int]]) -> List[int]:
        ret = [1] * (len(conversions)+1)

        for c in conversions:
            ret[c[1]] = (ret[c[0]]*c[2]) % 1000000007

        return ret
