# Problem: Count the Hidden Sequences
# Approach: 1 liner py3 vs C++ loop||beats 100%
# Source: https://leetcode.com/problems/count-the-hidden-sequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2145_CountTheHiddenSequences_Approach2:
    def numberOfArrays(self, diff: List[int], lower: int, upper: int) -> int:
        return (K:=list(accumulate(diff, initial=0))) and max(0, upper-lower+1-max(K)+min(K))
