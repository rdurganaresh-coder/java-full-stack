# Problem: Find N Unique Integers Sum up to Zero
# Approach: C++ iota|Py3 1-liner||beats 100%
# Source: https://leetcode.com/problems/find-n-unique-integers-sum-up-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1304_FindNUniqueIntegersSumUpToZero_Approach3:
    def sumZero(self, n: int) -> List[int]:
        return list(range(-(n>>1), 0))+list(range((n&1)==0, (n>>1)+1))
