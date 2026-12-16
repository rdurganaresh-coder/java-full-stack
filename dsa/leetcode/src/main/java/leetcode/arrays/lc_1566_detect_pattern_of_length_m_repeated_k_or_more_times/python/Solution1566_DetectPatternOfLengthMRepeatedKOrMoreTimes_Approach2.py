# Problem: Detect Pattern of Length M Repeated K or More Times
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/detect-pattern-of-length-m-repeated-k-or-more-times/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1566_DetectPatternOfLengthMRepeatedKOrMoreTimes_Approach2:
    def containsPattern(self, a: List[int], m: int, k: int) -> bool:
        return bool(search(rf'(.{{{m}}})\1{{{k-1}}}',''.join(map(chr,a))))
