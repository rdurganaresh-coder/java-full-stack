# Problem: Maximum XOR After Operations
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/maximum-xor-after-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2317_MaximumXorAfterOperations_Approach2:
    def maximumXOR(self, a: List[int]) -> int:
        return reduce(or_,a)
